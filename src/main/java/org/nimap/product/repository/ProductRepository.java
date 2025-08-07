package org.nimap.product.repository;

import org.nimap.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{
   
	@Transactional
	@Modifying
	@Query("UPDATE Product p SET p.pname = :pname, p.price = :pprice WHERE p.pid = :pid")
	public int isUpdate(@Param("pname") String pname, @Param("pprice") String pprice, @Param("pid") Integer pid);

}
