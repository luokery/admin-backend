package com.example.manageadmin.repository;

import com.example.manageadmin.mapper.mybatis.ResourceMapper;
import com.example.manageadmin.model.po.Resource;
import com.example.manageadmin.model.vo.resource.ResourceQueryVO;
import com.example.manageadmin.model.vo.resource.ResourceTreeVO;
import com.example.manageadmin.model.vo.resource.ResourceVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 资源 Repository
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class ResourceRepository {
    
    private final ResourceMapper resourceMapper;
    
    /**
     * 保存资源
     */
    public int save(Resource resource) {
        return resourceMapper.insert(resource);
    }
    
    /**
     * 更新资源
     */
    public int update(Resource resource) {
        return resourceMapper.update(resource);
    }
    
    /**
     * 根据编号删除资源
     */
    public int deleteById(String resourceNo) {
        return resourceMapper.deleteById(resourceNo);
    }
    
    /**
     * 根据编号查询资源
     */
    public Optional<Resource> findById(String resourceNo) {
        return Optional.ofNullable(resourceMapper.findById(resourceNo));
    }
    
    /**
     * 根据代码查询资源
     */
    public Optional<Resource> findByCode(String resourceCode) {
        return Optional.ofNullable(resourceMapper.findByCode(resourceCode));
    }
    
    /**
     * 查询所有资源
     */
    public List<Resource> findAll() {
        return resourceMapper.findAll();
    }
    
    /**
     * 根据条件查询资源列表
     */
    public List<Resource> findByCondition(ResourceQueryVO query) {
        return resourceMapper.findByCondition(query);
    }
    
    /**
     * 根据父编号查询子资源列表
     */
    public List<Resource> findByParentNo(String resourceParentNo) {
        return resourceMapper.findByParentNo(resourceParentNo);
    }
    
    /**
     * 查询所有资源 (带类型名称，用于构建树)
     */
    public List<ResourceTreeVO> findAllWithTypeName() {
        return resourceMapper.findAllWithTypeName();
    }
    
    /**
     * 根据条件查询资源详情列表
     */
    public List<ResourceVO> findVOByCondition(ResourceQueryVO query) {
        return resourceMapper.findVOByCondition(query);
    }
    
    /**
     * 检查编号是否存在
     */
    public boolean existsById(String resourceNo) {
        return resourceMapper.existsById(resourceNo);
    }
    
    /**
     * 检查代码是否存在
     */
    public boolean existsByCode(String resourceCode) {
        return resourceMapper.existsByCode(resourceCode);
    }
    
    /**
     * 检查是否有子资源
     */
    public boolean hasChildren(String resourceNo) {
        return resourceMapper.hasChildren(resourceNo);
    }
    
    /**
     * 统计资源总数
     */
    public long count() {
        return resourceMapper.count();
    }
    
    /**
     * 根据状态统计资源数量
     */
    public long countByStatus(Integer status) {
        return resourceMapper.countByStatus(status);
    }
}
