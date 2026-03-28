package com.example.manageadmin.model.vo.resource;

import java.time.LocalDate;

import lombok.Data;

/**
 * 资源详情 VO
 */
@Data
public class ResourceVO {
    
    /**
     * 资源编号
     */
    private String resourceNo;
    
    /**
     * 资源类型编号
     */
    private String resourceTypeNo;
    
    /**
     * 资源类型名称
     */
    private String resourceTypeName;
    
    /**
     * 资源名称
     */
    private String resourceName;
    
    /**
     * 资源代码
     */
    private String resourceCode;
    
    /**
     * 父资源编号
     */
    private String resourceParentNo;
    
    /**
     * 父资源名称
     */
    private String parentResourceName;
    
    /**
     * 资源路径
     */
    private String resourcePath;
    
    /**
     * 图标
     */
    private String icon;
    
    /**
     * 排序
     */
    private Integer sort;
    
    /**
     * 权限标识
     */
    private String perms;
    
    /**
     * 是否可见
     */
    private Boolean visible;
    
    /**
     * 状态
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    private LocalDate crtTime;
    
    /**
     * 更新时间
     */
    private LocalDate lstUpdTime;
}
