package com.example.manageadmin.model.vo.resource;

import java.time.LocalDate;

import lombok.Data;

/**
 * 资源类型 VO
 */
@Data
public class ResourceTypeVO {
    
    /**
     * 资源类型编号
     */
    private String resourceTypeNo;
    
    /**
     * 资源类型名称
     */
    private String resourceTypeName;
    
    /**
     * 资源类型代码
     */
    private String resourceTypeCode;
    
    /**
     * 排序
     */
    private Integer sort;
    
    /**
     * 创建时间
     */
    private LocalDate crtTime;
    
    /**
     * 更新时间
     */
    private LocalDate lstUpdTime;
}
