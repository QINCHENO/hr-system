package com.hrm.util;

import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * 分页工具类
 */
public class PageUtil {
    
    /**
     * 封装分页结果
     */
    public static <T> PageResult<T> buildPageResult(List<T> list) {
        PageInfo<T> pageInfo = new PageInfo<>(list);
        
        PageResult<T> result = new PageResult<>();
        result.setList(pageInfo.getList());
        result.setPageNum(pageInfo.getPageNum());
        result.setPageSize(pageInfo.getPageSize());
        result.setTotal(pageInfo.getTotal());
        result.setPages(pageInfo.getPages());
        result.setHasNextPage(pageInfo.isHasNextPage());
        result.setHasPreviousPage(pageInfo.isHasPreviousPage());
        
        return result;
    }
    
    /**
     * 计算起始索引
     */
    public static int calculateStartIndex(int pageNum, int pageSize) {
        return (pageNum - 1) * pageSize;
    }
    
    /**
     * 计算总页数
     */
    public static int calculateTotalPages(long total, int pageSize) {
        if (pageSize <= 0) {
            return 0;
        }
        return (int) Math.ceil((double) total / pageSize);
    }
    
    /**
     * 验证分页参数
     */
    public static void validatePageParams(Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageNum < 1) {
            throw new IllegalArgumentException("页码必须大于0");
        }
        if (pageSize == null || pageSize < 1 || pageSize > Constants.MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("每页条数必须在1-" + Constants.MAX_PAGE_SIZE + "之间");
        }
    }
    
    /**
     * 分页结果封装类
     */
    public static class PageResult<T> {
        private List<T> list;
        private int pageNum;
        private int pageSize;
        private long total;
        private int pages;
        private boolean hasNextPage;
        private boolean hasPreviousPage;
        
        // getter和setter
        public List<T> getList() { return list; }
        public void setList(List<T> list) { this.list = list; }
        
        public int getPageNum() { return pageNum; }
        public void setPageNum(int pageNum) { this.pageNum = pageNum; }
        
        public int getPageSize() { return pageSize; }
        public void setPageSize(int pageSize) { this.pageSize = pageSize; }
        
        public long getTotal() { return total; }
        public void setTotal(long total) { this.total = total; }
        
        public int getPages() { return pages; }
        public void setPages(int pages) { this.pages = pages; }
        
        public boolean isHasNextPage() { return hasNextPage; }
        public void setHasNextPage(boolean hasNextPage) { this.hasNextPage = hasNextPage; }
        
        public boolean isHasPreviousPage() { return hasPreviousPage; }
        public void setHasPreviousPage(boolean hasPreviousPage) { this.hasPreviousPage = hasPreviousPage; }
    }
}