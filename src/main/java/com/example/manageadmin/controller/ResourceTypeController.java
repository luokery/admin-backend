package com.example.manageadmin.controller;

import com.example.manageadmin.model.dto.resource.ResourceTypeCreateDTO;
import com.example.manageadmin.model.dto.resource.ResourceTypeUpdateDTO;
import com.example.manageadmin.model.vo.ResponseVO;
import com.example.manageadmin.model.vo.Result;
import com.example.manageadmin.model.vo.resource.ResourceTypeVO;
import com.example.manageadmin.service.ResourceTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 资源类型 Controller
 */
@Slf4j
@Tag(name = "资源类型管理", description = "资源类型的增删改查接口")
@RestController
@RequestMapping("/api/resource-types")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ResourceTypeController {
    
    private final ResourceTypeService resourceTypeService;
    
    @Operation(summary = "创建资源类型", description = "创建新的资源类型")
    @PostMapping
    public ResponseVO<ResourceTypeVO> create(@Valid @RequestBody ResourceTypeCreateDTO dto) {
        ResourceTypeVO vo = resourceTypeService.create(dto);
        return Result.success(vo);
    }
    
    @Operation(summary = "更新资源类型", description = "根据编号更新资源类型")
    @PutMapping
    public ResponseVO<ResourceTypeVO> update(@Valid @RequestBody ResourceTypeUpdateDTO dto) {
        ResourceTypeVO vo = resourceTypeService.update(dto);
        return Result.success(vo);
    }
    
    @Operation(summary = "删除资源类型", description = "根据编号删除资源类型")
    @DeleteMapping("/{resourceTypeNo}")
    public ResponseVO<Void> delete(
            @Parameter(description = "资源类型编号") @PathVariable String resourceTypeNo) {
        resourceTypeService.delete(resourceTypeNo);
        return Result.success();
    }
    
    @Operation(summary = "查询资源类型", description = "根据编号查询资源类型详情")
    @GetMapping("/{resourceTypeNo}")
    public ResponseVO<ResourceTypeVO> findById(
            @Parameter(description = "资源类型编号") @PathVariable String resourceTypeNo) {
        ResourceTypeVO vo = resourceTypeService.findById(resourceTypeNo);
        if (vo == null) {
            return Result.build(404, "资源类型不存在");
        }
        return Result.success(vo);
    }
    
    @Operation(summary = "根据代码查询", description = "根据代码查询资源类型")
    @GetMapping("/code/{resourceTypeCode}")
    public ResponseVO<ResourceTypeVO> findByCode(
            @Parameter(description = "资源类型代码") @PathVariable String resourceTypeCode) {
        ResourceTypeVO vo = resourceTypeService.findByCode(resourceTypeCode);
        if (vo == null) {
            return Result.build(404, "资源类型不存在");
        }
        return Result.success(vo);
    }
    
    @Operation(summary = "查询所有资源类型", description = "获取所有资源类型列表")
    @GetMapping
    public ResponseVO<List<ResourceTypeVO>> findAll() {
        List<ResourceTypeVO> list = resourceTypeService.findAll();
        return Result.success(list);
    }
}
