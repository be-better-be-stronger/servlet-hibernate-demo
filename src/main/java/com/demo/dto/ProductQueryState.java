package com.demo.dto;

import com.demo.util.RequestUtils;

import jakarta.servlet.http.HttpServletRequest;

public class ProductQueryState {
	private final int page;
    private final int size;
    private final String q;       // null nếu không có
    private final Integer cat;    // null nếu không có
    private final String sort;    // luôn có: id/name/price/stock/category
    private final String dir;     // luôn có: asc/desc

    public ProductQueryState(int page, int size, String q, Integer cat, String sort, String dir) {
        this.page = page;
        this.size = size;
        this.q = q;
        this.cat = cat;
        this.sort = sort;
        this.dir = dir;
    }
    
    public static ProductQueryState from(HttpServletRequest req) {
        ProductQueryState s = new ProductQueryState(
        		RequestUtils.paramIntOrDefault(req, "page", 1),
        		RequestUtils.paramIntOrDefault(req, "size", 10),
        		RequestUtils.paramTrimToNull(req, "q"),
        		RequestUtils.paramIntOrNull(req, "cat"),
        		RequestUtils.paramTrimToNull(req, "sort"),
        		RequestUtils.paramTrimToNull(req, "dir")
        );
        return s;
    }

    public int getPage() { return page; }
    public int getSize() { return size; }
    public String getQ() { return q; }
    public Integer getCat() { return cat; }
    public String getSort() { return sort; }
    public String getDir() { return dir; }
}
