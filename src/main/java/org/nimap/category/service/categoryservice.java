package org.nimap.category.service;

import java.util.List;

import org.nimap.category.model.category;

public interface categoryservice {

	boolean addCategory(category c);



	boolean deleteById(Integer id);

	boolean updateById(String cname, Integer cid);

	List<category> getAllCategory();

}
