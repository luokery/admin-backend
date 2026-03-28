package com.example.manageadmin.mapper.mybatis;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.manageadmin.model.po.ResourceType;

import java.util.List;

/**
 * 资源类型 Mapper
 */
@Mapper
public interface ResourceTypeMapper {
    
    /**
     * 插入资源类型
     */
    int insert(ResourceType resourceType);
    
    /**
     * 根据编号更新资源类型
     */
    int update(ResourceType resourceType);
    
    /**
     * 根据编号删除资源类型 (逻辑删除)
     */
    int deleteById(@Param("resourceTypeNo") String resourceTypeNo);
    
    /**
     * 根据编号查询资源类型
     */
    ResourceType findById(@Param("resourceTypeNo") String resourceTypeNo);
    
    /**
     * 根据代码查询资源类型
     */
    ResourceType findByCode(@Param("resourceTypeCode") String resourceTypeCode);
    
    /**
     * 查询所有资源类型
     */
    List<ResourceType> findAll();
    
    /**
     * 检查编号是否存在
     */
    boolean existsById(@Param("resourceTypeNo") String resourceTypeNo);
    
    /**
     * 检查代码是否存在
     */
    boolean existsByCode(@Param("resourceTypeCode") String resourceTypeCode);
}
