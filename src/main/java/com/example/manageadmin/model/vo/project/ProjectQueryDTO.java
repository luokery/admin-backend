package com.example.manageadmin.model.vo.project;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;

/**
 * 项目查询参数 DTO
 */
@Data
@ParameterObject
@Schema(description = "项目查询参数")
public class ProjectQueryDTO {
    
    @Schema(description = "项目编号（模糊匹配）", example = "PRJ-2024")
    private String projectCode;

    @Schema(description = "项目名称（模糊匹配）", example = "智慧")
    private String projectName;

    @Schema(description = "项目状态：0-已暂停，1-进行中，2-已完成", example = "1", allowableValues = {"0", "1", "2"})
    private Integer status;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "开始日期（起始范围）", example = "2024-01-01 00:00:00")
    private LocalDateTime startDateFrom;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "开始日期（结束范围）", example = "2024-12-31 23:59:59")
    private LocalDateTime startDateTo;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "结束日期（起始范围）", example = "2024-01-01 00:00:00")
    private LocalDateTime endDateFrom;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "结束日期（结束范围）", example = "2024-12-31 23:59:59")
    private LocalDateTime endDateTo;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间（起始范围）", example = "2024-01-01 00:00:00")
    private LocalDateTime createdAtFrom;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间（结束范围）", example = "2024-12-31 23:59:59")
    private LocalDateTime createdAtTo;

    @Schema(description = "关键词（同时匹配编号和名称）", example = "智慧城市")
    private String keyword;
    
    @Schema(description = "排序字段", example = "createdAt", allowableValues = {"id", "projectCode", "projectName", "status", "startDate", "endDate", "createdAt", "updatedAt"})
    private String sortBy = "createdAt";

    @Schema(description = "排序方向", example = "DESC", allowableValues = {"ASC", "DESC"}, defaultValue = "DESC")
    private String sortDirection = "DESC";

    /**
     * 获取排序方向（默认 DESC）
     */
    public String getSortDirection() {
        if ("ASC".equalsIgnoreCase(sortDirection)) {
            return "ASC";
        }
        return "DESC";
    }

    /**
     * 获取排序字段（转换为数据库字段名）
     */
    public String getSortBy() {
        if (sortBy == null || sortBy.isEmpty()) {
            return "created_at";
        }
        // 转换 camelCase 到 snake_case
        return sortBy.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }
    /**
     * 验证日期范围是否有效
     */
    @JsonIgnore
    public boolean isValidDateRange() {
        // 验证开始日期范围
        if (startDateFrom != null && startDateTo != null && startDateFrom.isAfter(startDateTo)) {
            return false;
        }
        // 验证结束日期范围
        if (endDateFrom != null && endDateTo != null && endDateFrom.isAfter(endDateTo)) {
            return false;
        }
        // 验证创建时间范围
        if (createdAtFrom != null && createdAtTo != null && createdAtFrom.isAfter(createdAtTo)) {
            return false;
        }
        return true;
    }
}
