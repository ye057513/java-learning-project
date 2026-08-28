package org.example.rest;

import java.util.List;

/**
 * 分页统一响应 VO：Controller 层不暴露 MyBatis-Plus 的 Page
 * TODO 清单：
 * 1. 四个私有字段：List<T> records、long total、int page、int size
 * 2. 全参构造器 PageResult(List<T> records, long total, int page, int size)
 * 3. 四个字段的 getter 和 setter
 */
public class PageResult<T> {
    private int page;
    private List<T> records;
    private long total;
    private int size;
    public PageResult(List<T> records, long total, int page, int size) {
        this.records = records;
        this.total = total;
        this.size = size;
        this.page = page;
    }

    public void setPage(int page) { this.page = page; }
    public int getPage() { return page; }
    public void setRecords(List<T> records){ this.records = records; }

    public List<T> getRecords() {
        return records;
    }
    public void setTotal(long total) {
        this.total = total;
    }

    public long getTotal() {
        return total;
    }
    public void setSize(int size) {
        this.size = size;
    }
    public int getSize() { return size; }
}
