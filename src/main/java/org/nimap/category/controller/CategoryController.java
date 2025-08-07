package org.nimap.category.controller;

import java.util.List;

import org.nimap.category.model.category;
import org.nimap.category.service.categoryservice;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/api/category")
public class CategoryController {

	@Autowired
	categoryservice cserv;

	@PostMapping(value = "/addCategory")
	public String addCategory(@RequestBody category category) {

		System.out.println("Received category: " + category);

		boolean isAdded = cserv.addCategory(category);
		if (isAdded) {
			return "Category Added Successfully";
		} else {
			return "Failed to add category due to an internal error.";
		}
	}

	@GetMapping(value = "/getAllCategory")
	public List<category> getAllCategory() {

		List<category> list = cserv.getAllCategory();
		if (list != null) {
			return list;
		} else {
			return null;
		}

	}

	@DeleteMapping(value = "/deleteById/{id}")
	public String DdeleteById(@PathVariable("id") Integer id) {

		boolean b = cserv.deleteById(id);
		if (b) {
			return "Record Deleted";
		} else {
			return "Record Not Deleted";
		}
	}

	@PutMapping(value = "/updateRecById/{cname}/{cid}")
	public String updateById(@PathVariable("cname") String cname, @PathVariable("cid") Integer cid) {
		boolean b = cserv.updateById(cname, cid);
		if (b) {
			return "Record Updated Succesfully";
		} else {
			return "Record not Update";
		}
	}

	
}