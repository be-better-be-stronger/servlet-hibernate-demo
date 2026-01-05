package com.demo.service.impl;

import java.util.List;
import java.util.Set;


import com.demo.dao.ProductDao;
import com.demo.dao.impl.ProductDaoImpl;
import com.demo.dto.PageResult;
import com.demo.dto.ProductDTO;
import com.demo.dto.ProductQueryState;
import com.demo.entity.Category;
import com.demo.entity.Product;
import com.demo.exception.BadRequestException;
import com.demo.persistence.TxTemplate;
import com.demo.service.ProductService;
import com.demo.validator.Require;

public class ProductServiceImpl implements ProductService{
	private final ProductDao productDao = new ProductDaoImpl();

    @Override
    public List<Product> getAllProducts() {
        return TxTemplate.execute(s -> {
        	return productDao.findAllWithCategory(s);
        });
    }

	@Override
	public ProductDTO getProductDetail(Integer id) {
		Integer pId = Require.positive(id, "id");
		return TxTemplate.execute(s -> {
			Product p = Require.found(productDao.findByIdWithCategory(s, pId), 
					"Product not found");
			return toDTO(p);
		});
	}
	
	@Override
	public PageResult<ProductDTO> getProducts(int page, int size, String q, Integer cat, String sort, String dir) {
//		clamp input
		if (page < 1) page = 1;
	    if (size < 1) size = 10;
	    if(size > 100) size = 100;	    
	    
//	   normalize q/cat (optional enterprise)
//	    if (q != null) { q = q.trim(); if (q.isBlank()) q = null; }
	    if (cat != null && cat <= 0) cat = null;
	    
//	    normalize sort/dir
	    if (sort == null || sort.isBlank()) sort = "id";
	    if (dir == null || dir.isBlank()) dir = "desc";	    
	    dir = "asc".equalsIgnoreCase(dir) ? "asc" : "desc";
	    
//	    whitelist
	    sort = sort.toLowerCase();
	    Set<String> ALLOWED_SORTS = Set.of("id", "name", "price", "stock", "category");
	    if (!ALLOWED_SORTS.contains(sort)) {
	    	sort = "id";
	        dir = "desc";
	    }
       
//	    count DB
	    long totalItems = productDao.count(q, cat);
	    
//	    calculate totalPages
	    int totalPages = (int) Math.ceil((double) totalItems / size);
	    if (totalPages < 1) totalPages = 1;
	    
//	    clamp page theo data
	    if (page > totalPages) {
	        page = totalPages;
	    }

//	    query data
	    var products = productDao.findPage(page, size, q, cat, sort, dir);
	    
//	    map Entity -> DTO
	    List<ProductDTO> items = products.stream()
	            .map(this::toDTO)
	            .toList();

	    var state = new ProductQueryState(page, size, q, cat, sort, dir);
//	    return PageResult<DTO>
	    return new PageResult<>(items, page, size, totalItems, state);
	}
	
	private ProductDTO toDTO(Product p) {
	    return new ProductDTO(
	        p.getId(),
	        p.getName(),
	        p.getPrice(),
	        p.getStock(),
	        p.getCategory() != null ? p.getCategory().getId() : null,
	        p.getCategory() != null ? p.getCategory().getName() : null
	    );
	}

	@Override
	public ProductDTO getEdit(Integer id) {
		Integer pId = Require.positive(id, "id");
		return TxTemplate.execute(s -> {
			Product p = Require.found(productDao.findByIdWithCategory(s, pId), 
					"Product not found");
		    return toDTO(p);
		});
	}

	@Override
	public void update(ProductDTO dto) {
		// validate basic
	    if (dto == null || dto.getId() == null || dto.getId() <= 0) throw new BadRequestException("Invalid id");
	    if (dto.getName() == null || dto.getName().trim().isEmpty()) throw new BadRequestException("Name required");
	    if (dto.getPrice() == null || dto.getPrice().signum() < 0) throw new BadRequestException("Price invalid");
	    if (dto.getStock() == null || dto.getStock() < 0) throw new BadRequestException("Stock invalid");
	    if (dto.getCategoryId() == null || dto.getCategoryId() <= 0) throw new BadRequestException("Category required");

	    // map dto -> entity
	    Product p = new Product();
	    p.setId(dto.getId());
	    p.setName(dto.getName().trim());
	    p.setPrice(dto.getPrice());
	    p.setStock(dto.getStock());

	    Category c = new Category();
	    c.setId(dto.getCategoryId());
	    p.setCategory(c); // attach bằng id là đủ

	    productDao.update(p);		
	}
	
	@Override
	public boolean deactivateById(Integer id) {
	    Integer pId = Require.positive(id, "id");
	    return TxTemplate.execute(s -> {
	    	Product p = Require.found(productDao.findById(s, pId), 
	    			"Product not found");
	    	if(!p.isActive()) return true;
	    	p.setActive(false);
	    	return true;
	    });
	}

	@Override
	public void create(ProductDTO dto) {
	    if (dto == null) throw new BadRequestException("Invalid data");
	    if (dto.getName() == null || dto.getName().trim().isEmpty()) throw new BadRequestException("Name required");
	    if (dto.getPrice() == null || dto.getPrice().signum() < 0) throw new BadRequestException("Price invalid");
	    if (dto.getStock() == null || dto.getStock() < 0) throw new BadRequestException("Stock invalid");
	    if (dto.getCategoryId() == null || dto.getCategoryId() <= 0) throw new BadRequestException("Category required");

	    TxTemplate.execute(s -> {
	    	Product p = new Product();
		    p.setName(dto.getName().trim());
		    p.setPrice(dto.getPrice());
		    p.setStock(dto.getStock());
		 
		    Category c = new Category();
		    c.setId(dto.getCategoryId());
		    p.setCategory(c);

		    productDao.insert(s, p);
	    	return null;
	    });
	}



}
