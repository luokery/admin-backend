package com.example.manageadmin.model.dto.resource;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 资源类型创建 DTO
 */
@Data
public class ResourceTypeCreateDTO {
    
    /**
     * 资源类型编号 (主键)
     */
    @NotBlank(message = "资源类型编号不能为空")
    private String resourceTypeNo;
    
    /**
     * 资源类型名称
     */
    @NotBlank(message = "资源类型名称不能为空")
    private String resourceTypeName;
    
    /**
     * 资源类型代码
     * directory-目录，menu-菜单，button-按钮
     */
    @NotBlank(message = "资源类型代码不能为空")
    private String resourceTypeCode;
    
    /**
     * 排序
     */
    private Integer sort;
}
