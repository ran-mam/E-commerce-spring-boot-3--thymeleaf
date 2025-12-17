package com.backend.mam.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.backend.mam.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

	List<Product> findByIsActiveTrue();

	Page<Product> findByIsActiveTrue(Pageable pageable);

	@Query("SELECT p FROM Product p INNER JOIN p.category c WHERE c.name=:name")
	List<Product> findByCategory(@Param("name") String category);

	@Query("SELECT p FROM Product p INNER JOIN p.category c "
			+ "WHERE p.title LIKE %:title% OR c.name LIKE %:name%")
	List<Product> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(@Param("title") String title,
			@Param("name") String category);

	@Query("SELECT p FROM Product p INNER JOIN p.category c WHERE c.name=:name")
	Page<Product> findByCategory(Pageable pageable, @Param("name") String category);

	@Query("SELECT p FROM Product p INNER JOIN p.category c  "
			+ "WHERE p.title LIKE %:title% OR c.name LIKE %:name%")
	Page<Product> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(@Param("title") String title,
			@Param("name") String category,
			Pageable pageable);

	@Query("SELECT p FROM Product p INNER JOIN p.category c  "
			+ "WHERE p.isActive=true AND p.title LIKE %:title% OR c.name LIKE %:name%")
	Page<Product> findByisActiveTrueAndTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(
			@Param("title") String title, @Param("name") String category,
			Pageable pageable);

}
