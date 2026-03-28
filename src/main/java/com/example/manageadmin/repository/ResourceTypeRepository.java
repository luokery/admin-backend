package com.example.manageadmin.repository;

import com.example.manageadmin.mapper.mybatis.ResourceTypeMapper;
import com.example.manageadmin.model.po.ResourceType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 资源类型 Repository
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class ResourceTypeRepository {
    
    private final ResourceTypeMapper resourceTypeMapper;
    
    /**
     * 保存资源类型
     */
    public int save(ResourceType resourceType) {
        return resourceTypeMapper.insert(resourceType);
    }
    
    /**
     * 更新资源类型
     */
    public int update(ResourceType resourceType) {
        return resourceTypeMapper.update(resourceType);
    }
    
    /**
     * 根据编号删除资源类型
     */
    public int deleteById(String resourceTypeNo) {
        return resourceTypeMapper.deleteById(resourceTypeNo);
    }
    
    /**
     * 根据编号查询资源类型
     */
    public Optional<ResourceType> findById(String resourceTypeNo) {
        return Optional.ofNullable(resourceTypeMapper.findById(resourceTypeNo));
    }
    
    /**
     * 根据代码查询资源类型
     */
    public Optional<ResourceType> findByCode(String resourceTypeCode) {
        return Optional.ofNullable(resourceTypeMapper.findByCode(resourceTypeCode));
    }
    
    /**
     * 查询所有资源类型
     */
    public List<ResourceType> findAll() {
        return resourceTypeMapper.findAll();
    }
    
    /**
     * 检查编号是否存在
     */
    public boolean existsById(String resourceTypeNo) {
        return resourceTypeMapper.existsById(resourceTypeNo);
    }
    
    /**
     * 检查代码是否存在
     */
    public boolean existsByCode(String resourceTypeCode) {
        return resourceTypeMapper.existsByCode(resourceTypeCode);
    }
}
