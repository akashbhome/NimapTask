package org.nimap.product.service;

import java.util.List;

import org.nimap.product.model.Product;

public interface ProductService {

	boolean saveProduct(Product p);

	List<Product> getAllProduct();


	boolean deleteById(Integer id);

	int isUpdate(String pname, String pprice, Integer pid);

}
