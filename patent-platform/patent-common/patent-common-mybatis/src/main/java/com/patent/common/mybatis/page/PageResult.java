package com.patent.common.mybatis.page;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 统一分页结果
 */
@Data
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 当前页码 */
    private Integer page;
    /** 每页条数 */
    private Integer pageSize;
    /** 总记录数 */
    private Long total;
    /** 总页数 */
    private Integer pages;
    /** 数据列表 */
    private List<T> records;
}
