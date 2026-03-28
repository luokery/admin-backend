package com.example.manageadmin.service;

import com.example.manageadmin.model.dto.resource.ResourceCreateDTO;
import com.example.manageadmin.model.dto.resource.ResourceUpdateDTO;
import com.example.manageadmin.model.po.Resource;
import com.example.manageadmin.model.vo.resource.ResourceQueryVO;
import com.example.manageadmin.model.vo.resource.ResourceTreeVO;
import com.example.manageadmin.model.vo.resource.ResourceVO;
import com.example.manageadmin.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 资源 Service
 * 提供树形资源管理功能
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ResourceService {
    
    private final ResourceRepository resourceRepository;
    
    /**
     * 创建资源
     */
    @Transactional
    public ResourceVO create(ResourceCreateDTO dto, String currentUser) {
        log.debug("创建资源: {}", dto.getResourceName());
        
        // 检查编号是否已存在
        if (resourceRepository.existsById(dto.getResourceNo())) {
            throw new RuntimeException("资源编号已存在: " + dto.getResourceNo());
        }
        
        // 检查代码是否已存在
        if (resourceRepository.existsByCode(dto.getResourceCode())) {
            throw new RuntimeException("资源代码已存在: " + dto.getResourceCode());
        }
        
        // 检查父资源是否存在
        String parentNo = dto.getResourceParentNo();
        if (parentNo != null && !parentNo.isEmpty() && !"0".equals(parentNo)) {
            if (!resourceRepository.existsById(parentNo)) {
                throw new RuntimeException("父资源不存在: " + parentNo);
            }
        } else {
            parentNo = "0"; // 根节点
        }
        
        Resource resource = new Resource();
        resource.setResourceNo(dto.getResourceNo());
        resource.setResourceTypeNo(dto.getResourceTypeNo());
        resource.setResourceName(dto.getResourceName());
        resource.setResourceCode(dto.getResourceCode());
        resource.setResourceParentNo(parentNo);
        resource.setResourcePath(dto.getResourcePath());
        resource.setIcon(dto.getIcon());
        resource.setSort(dto.getSort() != null ? dto.getSort() : 0);
        resource.setPerms(dto.getPerms());
        resource.setVisible(dto.getVisible() != null ? dto.getVisible() : true);
        resource.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        resource.setCrtUser(currentUser);
        
        resourceRepository.save(resource);
        
        return findById(dto.getResourceNo());
    }
    
    /**
     * 更新资源
     */
    @Transactional
    public ResourceVO update(ResourceUpdateDTO dto) {
        log.debug("更新资源: {}", dto.getResourceNo());
        
        Resource resource = resourceRepository.findById(dto.getResourceNo())
                .orElseThrow(() -> new RuntimeException("资源不存在: " + dto.getResourceNo()));
        
        // 如果修改了代码，检查新代码是否已存在
        if (dto.getResourceCode() != null && 
            !dto.getResourceCode().equals(resource.getResourceCode())) {
            if (resourceRepository.existsByCode(dto.getResourceCode())) {
                throw new RuntimeException("资源代码已存在: " + dto.getResourceCode());
            }
            resource.setResourceCode(dto.getResourceCode());
        }
        
        // 如果修改了父资源，检查父资源是否存在且不能是自己或自己的子资源
        if (dto.getResourceParentNo() != null && 
            !dto.getResourceParentNo().equals(resource.getResourceParentNo())) {
            String newParentNo = dto.getResourceParentNo();
            if (!"0".equals(newParentNo)) {
                if (newParentNo.equals(resource.getResourceNo())) {
                    throw new RuntimeException("父资源不能是自己");
                }
                if (!resourceRepository.existsById(newParentNo)) {
                    throw new RuntimeException("父资源不存在: " + newParentNo);
                }
                // 检查是否形成环路
                if (isDescendant(newParentNo, resource.getResourceNo())) {
                    throw new RuntimeException("不能将资源移动到自己的子资源下");
                }
            }
            resource.setResourceParentNo(newParentNo);
        }
        
        // 更新其他字段
        if (dto.getResourceTypeNo() != null) {
            resource.setResourceTypeNo(dto.getResourceTypeNo());
        }
        if (dto.getResourceName() != null) {
            resource.setResourceName(dto.getResourceName());
        }
        if (dto.getResourcePath() != null) {
            resource.setResourcePath(dto.getResourcePath());
        }
        if (dto.getIcon() != null) {
            resource.setIcon(dto.getIcon());
        }
        if (dto.getSort() != null) {
            resource.setSort(dto.getSort());
        }
        if (dto.getPerms() != null) {
            resource.setPerms(dto.getPerms());
        }
        if (dto.getVisible() != null) {
            resource.setVisible(dto.getVisible());
        }
        if (dto.getStatus() != null) {
            resource.setStatus(dto.getStatus());
        }
        
        resourceRepository.update(resource);
        
        return findById(dto.getResourceNo());
    }
    
    /**
     * 删除资源 (级联删除子资源)
     */
    @Transactional
    public void delete(String resourceNo) {
        log.debug("删除资源: {}", resourceNo);
        
        Resource resource = resourceRepository.findById(resourceNo)
                .orElseThrow(() -> new RuntimeException("资源不存在: " + resourceNo));
        
        // 递归删除子资源
        deleteChildren(resourceNo);
        
        // 删除当前资源
        resourceRepository.deleteById(resourceNo);
    }
    
    /**
     * 递归删除子资源
     */
    private void deleteChildren(String parentNo) {
        List<Resource> children = resourceRepository.findByParentNo(parentNo);
        for (Resource child : children) {
            deleteChildren(child.getResourceNo());
            resourceRepository.deleteById(child.getResourceNo());
        }
    }
    
    /**
     * 检查 target 是否是 ancestor 的后代
     */
    private boolean isDescendant(String target, String ancestor) {
        Resource targetResource = resourceRepository.findById(target).orElse(null);
        if (targetResource == null) {
            return false;
        }
        
        String parentNo = targetResource.getResourceParentNo();
        while (parentNo != null && !"0".equals(parentNo)) {
            if (parentNo.equals(ancestor)) {
                return true;
            }
            Resource parent = resourceRepository.findById(parentNo).orElse(null);
            if (parent == null) {
                break;
            }
            parentNo = parent.getResourceParentNo();
        }
        return false;
    }
    
    /**
     * 根据编号查询资源详情
     */
    public ResourceVO findById(String resourceNo) {
        ResourceQueryVO query = new ResourceQueryVO();
        List<ResourceVO> list = resourceRepository.findVOByCondition(query);
        return list.stream()
                .filter(r -> r.getResourceNo().equals(resourceNo))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * 根据条件查询资源列表
     */
    public List<ResourceVO> findByCondition(ResourceQueryVO query) {
        return resourceRepository.findVOByCondition(query);
    }
    
    /**
     * 获取资源树
     * 构建完整的树形结构
     */
    public List<ResourceTreeVO> getResourceTree() {
        log.debug("获取资源树");
        
        // 获取所有资源
        List<ResourceTreeVO> allResources = resourceRepository.findAllWithTypeName();
        
        // 构建树形结构
        return buildTree(allResources, "0", 0);
    }
    
    /**
     * 获取指定资源的子树
     */
    public ResourceTreeVO getSubTree(String resourceNo) {
        log.debug("获取子树: {}", resourceNo);
        
        Resource resource = resourceRepository.findById(resourceNo)
                .orElseThrow(() -> new RuntimeException("资源不存在: " + resourceNo));
        
        List<ResourceTreeVO> allResources = resourceRepository.findAllWithTypeName();
        
        // 构建以该资源为根的子树
        ResourceTreeVO root = findInList(allResources, resourceNo);
        if (root != null) {
            buildTreeRecursive(root, allResources, 0);
        }
        
        return root;
    }
    
    /**
     * 获取指定资源的直接子资源
     */
    public List<ResourceTreeVO> getChildren(String resourceNo) {
        log.debug("获取子资源列表: {}", resourceNo);
        
        List<ResourceTreeVO> allResources = resourceRepository.findAllWithTypeName();
        
        return allResources.stream()
                .filter(r -> resourceNo.equals(r.getResourceParentNo()))
                .peek(r -> {
                    r.setIsLeaf(!hasChildren(r.getResourceNo(), allResources));
                    r.setLevel(0);
                })
                .collect(Collectors.toList());
    }
    
    /**
     * 构建树形结构
     */
    private List<ResourceTreeVO> buildTree(List<ResourceTreeVO> allResources, String parentNo, int level) {
        List<ResourceTreeVO> tree = new ArrayList<>();
        log.debug("buildTree called with parentNo={}, level={}, totalResources={}", parentNo, level, allResources.size());
        
        for (ResourceTreeVO resource : allResources) {
            log.debug("Checking resource: no={}, name={}, parentNo={}", 
                resource.getResourceNo(), resource.getResourceName(), resource.getResourceParentNo());
            if (parentNo.equals(resource.getResourceParentNo())) {
                resource.setLevel(level);
                resource.setChildren(buildTree(allResources, resource.getResourceNo(), level + 1));
                resource.setIsLeaf(resource.getChildren().isEmpty());
                log.debug("Added to tree: no={}, childrenCount={}", 
                    resource.getResourceNo(), resource.getChildren().size());
                tree.add(resource);
            }
        }
        
        // 按排序字段排序
        tree.sort((a, b) -> {
            int sortA = a.getSort() != null ? a.getSort() : 0;
            int sortB = b.getSort() != null ? b.getSort() : 0;
            return sortA - sortB;
        });
        
        log.debug("buildTree returning {} items for parentNo={}", tree.size(), parentNo);
        return tree;
    }
    
    /**
     * 递归构建子树
     */
    private void buildTreeRecursive(ResourceTreeVO parent, List<ResourceTreeVO> allResources, int level) {
        parent.setLevel(level);
        
        List<ResourceTreeVO> children = allResources.stream()
                .filter(r -> parent.getResourceNo().equals(r.getResourceParentNo()))
                .collect(Collectors.toList());
        
        for (ResourceTreeVO child : children) {
            buildTreeRecursive(child, allResources, level + 1);
        }
        
        parent.setChildren(children);
        parent.setIsLeaf(children.isEmpty());
    }
    
    /**
     * 在列表中查找资源
     */
    private ResourceTreeVO findInList(List<ResourceTreeVO> list, String resourceNo) {
        return list.stream()
                .filter(r -> r.getResourceNo().equals(resourceNo))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * 检查是否有子资源
     */
    private boolean hasChildren(String resourceNo, List<ResourceTreeVO> allResources) {
        return allResources.stream()
                .anyMatch(r -> resourceNo.equals(r.getResourceParentNo()));
    }
    
    /**
     * 移动资源到新的父节点下
     */
    @Transactional
    public void move(String resourceNo, String newParentNo) {
        log.debug("移动资源: {} -> {}", resourceNo, newParentNo);
        
        Resource resource = resourceRepository.findById(resourceNo)
                .orElseThrow(() -> new RuntimeException("资源不存在: " + resourceNo));
        
        // 检查是否形成环路
        if (!"0".equals(newParentNo)) {
            if (newParentNo.equals(resourceNo)) {
                throw new RuntimeException("不能移动到自己下面");
            }
            if (!resourceRepository.existsById(newParentNo)) {
                throw new RuntimeException("目标资源不存在: " + newParentNo);
            }
            if (isDescendant(newParentNo, resourceNo)) {
                throw new RuntimeException("不能移动到自己的子资源下");
            }
        }
        
        resource.setResourceParentNo(newParentNo);
        resourceRepository.update(resource);
    }
    
    /**
     * 获取资源路径 (面包屑)
     */
    public List<ResourceTreeVO> getResourcePath(String resourceNo) {
        log.debug("获取资源路径: {}", resourceNo);
        
        List<ResourceTreeVO> path = new ArrayList<>();
        List<ResourceTreeVO> allResources = resourceRepository.findAllWithTypeName();
        
        ResourceTreeVO current = findInList(allResources, resourceNo);
        while (current != null) {
            path.add(0, current);
            
            if ("0".equals(current.getResourceParentNo())) {
                break;
            }
            
            current = findInList(allResources, current.getResourceParentNo());
        }
        
        return path;
    }
    
    /**
     * 统计资源数量
     */
    public long count() {
        return resourceRepository.count();
    }
    
    /**
     * 统计指定状态的资源数量
     */
    public long countByStatus(Integer status) {
        return resourceRepository.countByStatus(status);
    }
}
