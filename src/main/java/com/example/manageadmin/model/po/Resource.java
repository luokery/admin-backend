package com.example.manageadmin.model.po;

import java.time.LocalDate;

import lombok.Data;

/**
 * 资源实体类 - 支持树形结构
 * 对应表: tbl_resource
 */
@Data
public class Resource {
    
    /**
     * 资源编号 (主键)
     */
    private String resourceNo;
    
    /**
     * 资源类型编号
     */
    private String resourceTypeNo;
    
    /**
     * 资源名称
     */
    private String resourceName;
    
    /**
     * 资源代码 (唯一)
     */
    private String resourceCode;
    
    /**
     * 父资源编号
     * 用于构建树形结构，根节点为 "0"
     */
    private String resourceParentNo;
    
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
     * 版本号 (乐观锁)
     */
    private Integer version;
    
    /**
     * 逻辑删除标记
     * 0-未删除，删除时置为原ID值
     */
    private String deleteId;
    
    /**
     * 创建用户
     */
    private String crtUser;
    
    /**
     * 创建时间
     */
    private LocalDate crtTime;
    
    /**
     * 更新时间
     */
    private LocalDate lstUpdTime;
    
    /**
     * 权限标识
     * 如：system:user:add
     */
    private String perms;
    
    /**
     * 是否可见
     */
    private Boolean visible;
    
    /**
     * 状态
     * 1-正常，0-禁用
     */
    private Integer status;
}
