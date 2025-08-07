package org.nimap.product.controller;

import java.util.List;

import org.nimap.product.model.Product;
import org.nimap.product.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping(value = "/api/products")

public class ProductController {

	private final ProductService pserv;

	public ProductController(ProductService pserv) {
		this.pserv = pserv;
	}

	@PostMapping(value = "/addProduct")
	public String saveProduct(@RequestBody Product p) {

		System.out.println(p);
		boolean isSaved = pserv.saveProduct(p);
		if (isSaved) {
			return "Product added successfully";
		} else {
			return "Failed to add product";
		}
	}

	@GetMapping(value = "/allproduct")
	public List<Product> getAllProducts() {
		List<Product> productList = pserv.getAllProduct();
		if (productList != null && !productList.isEmpty()) {
			return productList; // List<Product>
		} else {
			return null;
		}
	}

	@DeleteMapping(value = "/delete/{pid}")
	public String deleteById(@PathVariable("pid") Integer id) {
		boolean b = pserv.deleteById(id);
		if (b) {
			return "Record deleted";
		} else {
			return "Record Not Found";
		}
	}

	
	@PutMapping(value = "/update/{pname}/{pprice}/{pid}")
	public String updateById(@PathVariable("pname") String pname, @PathVariable("pprice") String pprice,
			@PathVariable("pid") Integer pid) {
		int b = pserv.isUpdate(pname, pprice, pid);
		if (b > 0) {
			return "Record is updated";
		} else {
			return "Record not updated";
		}
	}

}
