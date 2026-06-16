package com.patent.common.mybatis.page;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.patent.common.core.domain.PageQuery;

/**
 * 分页工具类
 */
public class PageUtil {

    private PageUtil() {}

    /**
     * 构建 MyBatis-Plus 分页对象
     */
    public static <T> Page<T> buildPage(PageQuery query) {
        Page<T> page = new Page<>(query.getPage(), query.getPageSize());
        // 排序
        if (query.getOrderBy() != null && !query.getOrderBy().isBlank()) {
            boolean asc = !"DESC".equalsIgnoreCase(query.getOrderDirection());
            page.addOrder(asc
                    ? com.baomidou.mybatisplus.core.toolkit.StringUtils.isNotBlank(query.getOrderBy())
                    ? com.baomidou.mybatisplus.core.metadata.OrderItem.asc(query.getOrderBy())
                    : null
                    : com.baomidou.mybatisplus.core.metadata.OrderItem.desc(query.getOrderBy()));
        }
        return page;
    }

    /**
     * 构建分页结果
     */
    public static <T> PageResult<T> toPageResult(IPage<T> page) {
        PageResult<T> result = new PageResult<>();
        result.setPage((int) page.getCurrent());
        result.setPageSize((int) page.getSize());
        result.setTotal(page.getTotal());
        result.setPages((int) page.getPages());
        result.setRecords(page.getRecords());
        return result;
    }
}
