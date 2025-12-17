package com.backend.mam.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.backend.mam.model.Category;

public interface CategoryService {

	public Category saveCategory(Category category);

	public Boolean existCategory(String name);

	public List<Category> getAllCategories();

	public Boolean deleteCategory(int id);

	public Category getCategoryById(int id);

	public List<Category> getAllActiveCategories();

	public Page<Category> getAllCategoriesPagination(Integer pageNo,Integer pageSize);

}
