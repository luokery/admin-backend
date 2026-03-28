package com.example.manageadmin.model.dto.resource;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 资源创建 DTO
 */
@Data
public class ResourceCreateDTO {
    
    /**
     * 资源编号 (主键)
     */
    @NotBlank(message = "资源编号不能为空")
    private String resourceNo;
    
    /**
     * 资源类型编号
     */
    @NotBlank(message = "资源类型不能为空")
    private String resourceTypeNo;
    
    /**
     * 资源名称
     */
    @NotBlank(message = "资源名称不能为空")
    private String resourceName;
    
    /**
     * 资源代码 (唯一)
     */
    @NotBlank(message = "资源代码不能为空")
    private String resourceCode;
    
    /**
     * 父资源编号
     * 根节点传 "0"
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
}
