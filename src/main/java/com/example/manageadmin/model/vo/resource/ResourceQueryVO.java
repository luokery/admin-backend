package com.example.manageadmin.model.vo.resource;

import lombok.Data;

/**
 * 资源查询 VO
 */
@Data
public class ResourceQueryVO {
    
    /**
     * 资源名称 (模糊查询)
     */
    private String resourceName;
    
    /**
     * 资源类型编号
     */
    private String resourceTypeNo;
    
    /**
     * 状态
     */
    private Integer status;
    
    /**
     * 是否可见
     */
    private Boolean visible;
    
    /**
     * 父资源编号
     */
    private String resourceParentNo;
}
