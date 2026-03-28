package com.example.manageadmin.model.dto.resource;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 资源类型更新 DTO
 */
@Data
public class ResourceTypeUpdateDTO {
    
    /**
     * 资源类型编号 (主键)
     */
    @NotBlank(message = "资源类型编号不能为空")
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
}
