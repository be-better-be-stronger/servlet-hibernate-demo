package com.demo.dto;

import java.util.List;

public class PageResult<T> {
    private final List<T> items;
    private final int page;        // 1-based
    private final int pageSize;
    private final long totalItems;
    private final int totalPages;
    
    private final ProductQueryState state;

    public PageResult(List<T> items, int page, int pageSize, long totalItems, ProductQueryState state) {
        this.items = items;
        this.page = page;
        this.pageSize = pageSize;
        this.totalItems = totalItems;
        this.totalPages = (int) Math.ceil((double) totalItems / pageSize);
        this.state = state;
    }

    public List<T> getItems() { return items; }
    public int getPage() { return page; }
    public int getPageSize() { return pageSize; }
    public long getTotalItems() { return totalItems; }
    public int getTotalPages() { return totalPages; }
    public ProductQueryState getState() { return state; }
}

