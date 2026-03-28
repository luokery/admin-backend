package com.example.manageadmin.mapper.mybatis;

import com.example.manageadmin.model.po.Resource;
import com.example.manageadmin.model.vo.resource.ResourceQueryVO;
import com.example.manageadmin.model.vo.resource.ResourceTreeVO;
import com.example.manageadmin.model.vo.resource.ResourceVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 资源 Mapper
 */
@Mapper
public interface ResourceMapper {
    
    /**
     * 插入资源
     */
    int insert(Resource resource);
    
    /**
     * 根据编号更新资源
     */
    int update(Resource resource);
    
    /**
     * 根据编号删除资源 (逻辑删除)
     */
    int deleteById(@Param("resourceNo") String resourceNo);
    
    /**
     * 根据编号查询资源
     */
    Resource findById(@Param("resourceNo") String resourceNo);
    
    /**
     * 根据代码查询资源
     */
    Resource findByCode(@Param("resourceCode") String resourceCode);
    
    /**
     * 查询所有资源
     */
    List<Resource> findAll();
    
    /**
     * 根据条件查询资源列表
     */
    List<Resource> findByCondition(ResourceQueryVO query);
    
    /**
     * 根据父编号查询子资源列表
     */
    List<Resource> findByParentNo(@Param("resourceParentNo") String resourceParentNo);
    
    /**
     * 查询所有资源 (带类型名称，用于构建树)
     */
    List<ResourceTreeVO> findAllWithTypeName();
    
    /**
     * 根据条件查询资源详情列表
     */
    List<ResourceVO> findVOByCondition(ResourceQueryVO query);
    
    /**
     * 检查编号是否存在
     */
    boolean existsById(@Param("resourceNo") String resourceNo);
    
    /**
     * 检查代码是否存在
     */
    boolean existsByCode(@Param("resourceCode") String resourceCode);
    
    /**
     * 检查是否有子资源
     */
    boolean hasChildren(@Param("resourceNo") String resourceNo);
    
    /**
     * 统计资源总数
     */
    long count();
    
    /**
     * 根据状态统计资源数量
     */
    long countByStatus(@Param("status") Integer status);
}
