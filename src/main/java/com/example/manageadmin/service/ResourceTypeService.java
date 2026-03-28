package com.example.manageadmin.service;

import com.example.manageadmin.mapper.mybatis.ResourceTypeMapper;
import com.example.manageadmin.model.dto.resource.ResourceTypeCreateDTO;
import com.example.manageadmin.model.dto.resource.ResourceTypeUpdateDTO;
import com.example.manageadmin.model.po.ResourceType;
import com.example.manageadmin.model.vo.resource.ResourceTypeVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 资源类型 Service
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ResourceTypeService {
    
    private final ResourceTypeMapper resourceTypeMapper;
    
    /**
     * 创建资源类型
     */
    @Transactional
    public ResourceTypeVO create(ResourceTypeCreateDTO dto) {
        log.debug("创建资源类型: {}", dto.getResourceTypeName());
        
        // 检查编号是否已存在
        if (resourceTypeMapper.existsById(dto.getResourceTypeNo())) {
            throw new RuntimeException("资源类型编号已存在: " + dto.getResourceTypeNo());
        }
        
        // 检查代码是否已存在
        if (resourceTypeMapper.existsByCode(dto.getResourceTypeCode())) {
            throw new RuntimeException("资源类型代码已存在: " + dto.getResourceTypeCode());
        }
        
        ResourceType resourceType = new ResourceType();
        resourceType.setResourceTypeNo(dto.getResourceTypeNo());
        resourceType.setResourceTypeName(dto.getResourceTypeName());
        resourceType.setResourceTypeCode(dto.getResourceTypeCode());
        resourceType.setSort(dto.getSort() != null ? dto.getSort() : 0);
        
        resourceTypeMapper.insert(resourceType);
        
        return toVO(resourceType);
    }
    
    /**
     * 更新资源类型
     */
    @Transactional
    public ResourceTypeVO update(ResourceTypeUpdateDTO dto) {
        log.debug("更新资源类型: {}", dto.getResourceTypeNo());
        
        ResourceType resourceType = resourceTypeMapper.findById(dto.getResourceTypeNo());
        if (resourceType == null) {
            throw new RuntimeException("资源类型不存在: " + dto.getResourceTypeNo());
        }
        
        // 如果修改了代码，检查新代码是否已存在
        if (dto.getResourceTypeCode() != null && 
            !dto.getResourceTypeCode().equals(resourceType.getResourceTypeCode())) {
            if (resourceTypeMapper.existsByCode(dto.getResourceTypeCode())) {
                throw new RuntimeException("资源类型代码已存在: " + dto.getResourceTypeCode());
            }
            resourceType.setResourceTypeCode(dto.getResourceTypeCode());
        }
        
        if (dto.getResourceTypeName() != null) {
            resourceType.setResourceTypeName(dto.getResourceTypeName());
        }
        if (dto.getSort() != null) {
            resourceType.setSort(dto.getSort());
        }
        
        resourceTypeMapper.update(resourceType);
        
        return toVO(resourceType);
    }
    
    /**
     * 删除资源类型
     */
    @Transactional
    public void delete(String resourceTypeNo) {
        log.debug("删除资源类型: {}", resourceTypeNo);
        
        ResourceType resourceType = resourceTypeMapper.findById(resourceTypeNo);
        if (resourceType == null) {
            throw new RuntimeException("资源类型不存在: " + resourceTypeNo);
        }
        
        resourceTypeMapper.deleteById(resourceTypeNo);
    }
    
    /**
     * 根据编号查询资源类型
     */
    public ResourceTypeVO findById(String resourceTypeNo) {
        ResourceType resourceType = resourceTypeMapper.findById(resourceTypeNo);
        if (resourceType == null) {
            return null;
        }
        return toVO(resourceType);
    }
    
    /**
     * 根据代码查询资源类型
     */
    public ResourceTypeVO findByCode(String resourceTypeCode) {
        ResourceType resourceType = resourceTypeMapper.findByCode(resourceTypeCode);
        if (resourceType == null) {
            return null;
        }
        return toVO(resourceType);
    }
    
    /**
     * 查询所有资源类型
     */
    public List<ResourceTypeVO> findAll() {
        return resourceTypeMapper.findAll().stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }
    
    /**
     * 转换为 VO
     */
    private ResourceTypeVO toVO(ResourceType resourceType) {
        ResourceTypeVO vo = new ResourceTypeVO();
        vo.setResourceTypeNo(resourceType.getResourceTypeNo());
        vo.setResourceTypeName(resourceType.getResourceTypeName());
        vo.setResourceTypeCode(resourceType.getResourceTypeCode());
        vo.setSort(resourceType.getSort());
        vo.setCrtTime(resourceType.getCrtTime());
        vo.setLstUpdTime(resourceType.getLstUpdTime());
        return vo;
    }
}
