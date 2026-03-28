package com.example.manageadmin.model.vo;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分页响应 DTO
 */
@Data
@Schema(description = "分页响应")
public class PageDTO<T, E> {

    @Schema(description = "当前页码（从0开始）", example = "0")
    private int page;

    @Schema(description = "每页大小", example = "10")
    private int pageSize;

    @Schema(description = "总记录数", example = "100")
    private long total;

    @Schema(description = "总页数", example = "10")
    private int totalPages;

    @Schema(description = "是否第一页")
    private boolean first;

    @Schema(description = "是否最后一页")
    private boolean last;

    @Schema(description = "是否有下一页")
    private boolean hasNext;

    @Schema(description = "是否有上一页")
    private boolean hasPrevious;
    
    @Schema(description = "参数数据")
    private E dataParam;
    
    @Schema(description = "数据列表")
    private List<T> dataList;
    
    public static <T, E> PageDTO<T, E> of(List<T> dataList, E dataParam, int page, int pageSize, long total) {
        PageDTO<T, E> pageDTO = new PageDTO<>();
        pageDTO.result(dataList, dataParam, page, pageSize, total);
        return pageDTO;
    }
    
    /**
     * 获取OFFSET值（用于分页查询）
     */
    public int getOffset() {
        return page * pageSize;
    }
    
    /**
     * 验证分页参数是否有效
     */
    public boolean isValidPagination() {
        return page >= 0 && pageSize > 0 && pageSize <= 100;
    }

	public void result(List<T> dataList, E queryParamDTO, int page, int pageSize, long total) {
		this.setDataList(dataList);
		this.setDataParam(queryParamDTO);
		this.setPage(page);
		this.setPageSize(pageSize);
		this.setTotal(total);
		
        int totalPages = pageSize > 0 ? (int) Math.ceil((double) total / pageSize) : 0;
        this.setTotalPages(totalPages);
        
        this.setFirst(page == 0);
        this.setLast(page >= totalPages - 1 || totalPages == 0);
        this.setHasNext(page < totalPages - 1);
        this.setHasPrevious(page > 0);
	}
}