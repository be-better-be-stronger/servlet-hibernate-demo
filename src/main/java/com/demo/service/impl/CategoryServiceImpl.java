package com.demo.service.impl;

import java.util.List;


import com.demo.dao.CategoryDao;
import com.demo.dao.impl.CategoryDaoImpl;
import com.demo.entity.Category;
import com.demo.exception.ConflictException;
import com.demo.persistence.TxTemplate;
import com.demo.service.CategoryService;
import com.demo.validator.Require;

public class CategoryServiceImpl implements CategoryService{

	private final CategoryDao categoryDao = new CategoryDaoImpl();

    @Override
    public List<Category> getAll() {
        return TxTemplate.execute(s -> {
        	s.setDefaultReadOnly(true);
        	return categoryDao.findAll(s);
        });
    }

    @Override
    public Category getById(Integer id) {
    	Integer cId = Require.positive(id, "categoryId");
    	return TxTemplate.execute(s -> {
    		Category c = Require.found(categoryDao.findById(s, cId), 
    				"Category not found");
    		return c;
    	});
    }

    /**
     * Dùng cho /categories/detail
     * -> đã FETCH JOIN products
     * -> tránh N+1 + LazyInitializationException
     */
	@Override
	public Category getByIdWithProducts(Integer id) {
		Integer cId = Require.positive(id, "id");
        return TxTemplate.execute(s -> {
        	s.setDefaultReadOnly(true);
        	return Require.found(categoryDao.findById(s, cId), "Category not found");
        });
	}

	@Override
	public void create(String name) {
		String cName = Require.notNull(name, "name");
        TxTemplate.execute(s -> {
        	if(categoryDao.existsByName(s, cName)) 
        		throw new ConflictException("Category name already exists");
        	Category category = new Category();
        	category.setName(cName);
        	categoryDao.create(s, category);
        	return null;
        });		
	}

	@Override
	public void update(Integer id, String name) {
		Integer cId = Require.positive(id, "id");
		String cName = Require.notNull(name, "name");
		TxTemplate.execute(s -> {
			Category c = Require.found(categoryDao.findById(s, cId), 
					"Category not found");
			c.setName(cName);
			return null;
		});
		
	}

	@Override
	public void delete(Integer categoryId) {
		Integer cId = Require.positive(categoryId, "categoryId");
       TxTemplate.execute(s -> {
    	   Category c = Require.found(categoryDao.findById(s, cId), "Category not found");
    	   if (!c.getProducts().isEmpty()) {
    	        throw new ConflictException("Cannot delete category because it has products");
    	    }
    	   categoryDao.delete(s, c);
    	   return null;
       });
		
	}
	
}
