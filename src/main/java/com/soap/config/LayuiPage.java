package com.soap.config;
public class LayuiPage {
    private int page=0; // 当前页码
    private int limit=10; // 每页显示的记录数

    // Getters and Setters
    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }
}
