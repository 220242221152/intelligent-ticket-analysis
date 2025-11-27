package com.zdsc.entity.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 分页查询参数
 *
 * @author zdsc
 */
@Data
public class PageQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 当前页码
     */
    private Integer pageNum = 1;

    /**
     * 每页记录数
     */
    private Integer pageSize = 10;

    /**
     * 排序字段
     */
    private String orderBy;

    /**
     * 排序方式：asc/desc
     */
    private String sortOrder = "desc";
}
