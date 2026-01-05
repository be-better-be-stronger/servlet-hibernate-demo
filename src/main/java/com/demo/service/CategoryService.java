package com.demo.service;

import java.util.List;

import com.demo.entity.Category;

public interface CategoryService {
	List<Category> getAll();
    Category getById(Integer id);
    Category getByIdWithProducts(Integer id);

    void create(String name);
    void update(Integer id, String name);
    void delete(Integer categoryId);

}
