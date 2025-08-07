package org.nimap.category.repository;

import org.nimap.category.model.category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<category,Integer>{


	public category  findByName(String name);

	
}
