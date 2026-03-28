package com.example.manageadmin.model.po;

import java.time.LocalDate;

import lombok.Data;

/**
 * 资源类型实体类
 * 对应表: tbl_resource_type
 */
@Data
public class ResourceType {
    
    /**
     * 资源类型编号 (主键)
     */
    private String resourceTypeNo;
    
    /**
     * 资源类型名称
     */
    private String resourceTypeName;
    
    /**
     * 资源类型代码
     * directory-目录，menu-菜单，button-按钮
     */
    private String resourceTypeCode;
    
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
}
