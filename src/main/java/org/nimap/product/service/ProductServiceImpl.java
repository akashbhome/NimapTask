package org.nimap.product.service;

import java.util.List;
import java.util.Optional;

import org.nimap.product.model.Product;
import org.nimap.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository prepo;

	public ProductServiceImpl(ProductRepository prepo) {
		this.prepo = prepo;
	}

	public boolean saveProduct(Product p) {

		Product pp = prepo.save(p);
		if (pp != null) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public List<Product> getAllProduct() {

		return prepo.findAll();
	}

	@Override

	public boolean deleteById(Integer id) {

		Optional<Product> o = prepo.findById(id);
		if (o.isPresent()) {
			prepo.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

	@Override
	public int isUpdate(String pname, String pprice, Integer pid) {

		return prepo.isUpdate(pname, pprice, pid);
	}

}
