package com.example.manageadmin.model.vo.resource;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

/**
 * 资源树形结构 VO
 * 用于展示树形资源数据
 */
@Data
public class ResourceTreeVO {
    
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
     * 1-正常，0-禁用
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
    
    /**
     * 子资源列表
     * 用于构建树形结构
     */
    private List<ResourceTreeVO> children;
    
    /**
     * 是否为叶子节点
     */
    private Boolean isLeaf;
    
    /**
     * 层级深度
     */
    private Integer level;
}
