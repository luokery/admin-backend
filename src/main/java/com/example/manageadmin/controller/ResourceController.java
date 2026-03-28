package com.example.manageadmin.controller;

import com.example.manageadmin.model.dto.resource.ResourceCreateDTO;
import com.example.manageadmin.model.dto.resource.ResourceUpdateDTO;
import com.example.manageadmin.model.vo.ResponseVO;
import com.example.manageadmin.model.vo.Result;
import com.example.manageadmin.model.vo.resource.ResourceQueryVO;
import com.example.manageadmin.model.vo.resource.ResourceTreeVO;
import com.example.manageadmin.model.vo.resource.ResourceVO;
import com.example.manageadmin.service.ResourceService;
import com.example.manageadmin.shiro.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 资源 Controller
 * 提供树形资源管理接口
 */
@Slf4j
@Tag(name = "资源管理", description = "树形资源的增删改查接口")
@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ResourceController {
    
    private final ResourceService resourceService;
    private final JwtUtil jwtUtil;
    
    @Operation(summary = "创建资源", description = "创建新的资源节点")
    @PostMapping
    public ResponseVO<ResourceVO> create(@Valid @RequestBody ResourceCreateDTO dto) {
        String currentUser = getCurrentUser();
        ResourceVO vo = resourceService.create(dto, currentUser);
        return Result.success(vo);
    }
    
    @Operation(summary = "更新资源", description = "根据编号更新资源")
    @PutMapping
    public ResponseVO<ResourceVO> update(@Valid @RequestBody ResourceUpdateDTO dto) {
        ResourceVO vo = resourceService.update(dto);
        return Result.success(vo);
    }
    
    @Operation(summary = "删除资源", description = "根据编号删除资源（级联删除子资源）")
    @DeleteMapping("/{resourceNo}")
    public ResponseVO<Void> delete(
            @Parameter(description = "资源编号") @PathVariable String resourceNo) {
        resourceService.delete(resourceNo);
        return Result.success();
    }
    
    @Operation(summary = "查询资源详情", description = "根据编号查询资源详情")
    @GetMapping("/{resourceNo}")
    public ResponseVO<ResourceVO> findById(
            @Parameter(description = "资源编号") @PathVariable String resourceNo) {
        ResourceVO vo = resourceService.findById(resourceNo);
        if (vo == null) {
            return Result.build(404, "资源不存在");
        }
        return Result.success(vo);
    }
    
    @Operation(summary = "查询资源列表", description = "根据条件查询资源列表")
    @GetMapping("/list")
    public ResponseVO<List<ResourceVO>> findByCondition(ResourceQueryVO query) {
        List<ResourceVO> list = resourceService.findByCondition(query);
        return Result.success(list);
    }
    
    @Operation(summary = "获取资源树", description = "获取完整的树形资源结构")
    @GetMapping("/tree")
    public ResponseVO<List<ResourceTreeVO>> getResourceTree() {
        List<ResourceTreeVO> tree = resourceService.getResourceTree();
        return Result.success(tree);
    }
    
    @Operation(summary = "获取子树", description = "获取指定资源的子树")
    @GetMapping("/{resourceNo}/subtree")
    public ResponseVO<ResourceTreeVO> getSubTree(
            @Parameter(description = "资源编号") @PathVariable String resourceNo) {
        ResourceTreeVO tree = resourceService.getSubTree(resourceNo);
        if (tree == null) {
            return Result.build(404, "资源不存在");
        }
        return Result.success(tree);
    }
    
    @Operation(summary = "获取直接子资源", description = "获取指定资源的直接子资源列表")
    @GetMapping("/{resourceNo}/children")
    public ResponseVO<List<ResourceTreeVO>> getChildren(
            @Parameter(description = "资源编号") @PathVariable String resourceNo) {
        List<ResourceTreeVO> children = resourceService.getChildren(resourceNo);
        return Result.success(children);
    }
    
    @Operation(summary = "移动资源", description = "将资源移动到新的父节点下")
    @PutMapping("/{resourceNo}/move")
    public ResponseVO<Void> move(
            @Parameter(description = "资源编号") @PathVariable String resourceNo,
            @Parameter(description = "新父节点编号") @RequestParam String newParentNo) {
        resourceService.move(resourceNo, newParentNo);
        return Result.success();
    }
    
    @Operation(summary = "获取资源路径", description = "获取从根到指定资源的路径（面包屑）")
    @GetMapping("/{resourceNo}/path")
    public ResponseVO<List<ResourceTreeVO>> getResourcePath(
            @Parameter(description = "资源编号") @PathVariable String resourceNo) {
        List<ResourceTreeVO> path = resourceService.getResourcePath(resourceNo);
        return Result.success(path);
    }
    
    @Operation(summary = "资源统计", description = "获取资源统计信息")
    @GetMapping("/statistics")
    public ResponseVO<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", resourceService.count());
        stats.put("active", resourceService.countByStatus(1));
        stats.put("disabled", resourceService.countByStatus(0));
        return Result.success(stats);
    }
    
    /**
     * 获取当前用户
     */
    private String getCurrentUser() {
        try {
            Object principal = SecurityUtils.getSubject().getPrincipal();
            if (principal != null) {
                // principal 是 JWT token，需要从中提取用户名
                String token = principal.toString();
                String username = jwtUtil.getUsernameFromToken(token);
                return username != null ? username : "system";
            }
            return "system";
        } catch (Exception e) {
            return "system";
        }
    }
}
