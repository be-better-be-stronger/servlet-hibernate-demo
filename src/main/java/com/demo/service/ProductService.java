package com.demo.service;

import java.util.List;

import com.demo.dto.PageResult;
import com.demo.dto.ProductDTO;
import com.demo.entity.Product;

public interface ProductService {
	List<Product> getAllProducts();
	ProductDTO getProductDetail(Integer id);    
    PageResult<ProductDTO> getProducts(int page, int size, String q, Integer cat, String sort, String dir);
    ProductDTO getEdit(Integer id);
    void update(ProductDTO dto);
    boolean deactivateById(Integer id);
    void create(ProductDTO dto);

}
