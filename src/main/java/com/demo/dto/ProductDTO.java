package com.demo.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import com.demo.util.RequestUtils;

import jakarta.servlet.http.HttpServletRequest;

public class ProductDTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer id;
	private String name;
	private BigDecimal price;
	private Integer stock;

	private Integer categoryId;
	private String categoryName;

	public ProductDTO() {
	}

	public ProductDTO(Integer id, String name, BigDecimal price, Integer stock, Integer categoryId, String categoryName) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.stock = stock;
		this.categoryId = categoryId;
		this.categoryName = categoryName;
	}

	public static ProductDTO from(HttpServletRequest req) {
		ProductDTO p = new ProductDTO(
				RequestUtils.paramIntOrNull(req, "id"),
				RequestUtils.paramTrimToNull(req, "name"),
				RequestUtils.paramBigDecimalOrNull(req, "price"),
				RequestUtils.paramIntOrNull(req, "stock"),
				RequestUtils.paramIntOrNull(req, "categoryId"),
				RequestUtils.paramTrimToNull(req, "categoryName")
		);
		return p;
	}
	// ===== Getter =====
	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public Integer getStock() {
		return stock;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}
}
