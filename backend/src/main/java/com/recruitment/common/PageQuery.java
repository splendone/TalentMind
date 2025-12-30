package com.recruitment.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分页查询参数
 *
 * @author AI Recruitment Team
 */
@Data
@Schema(description = "分页查询参数")
public class PageQuery {
    
    @Schema(description = "当前页码", example = "1")
    private Integer pageNum = 1;
    
    @Schema(description = "每页数量", example = "10")
    private Integer pageSize = 10;
    
    @Schema(description = "排序字段")
    private String orderBy;
    
    @Schema(description = "排序方式: asc升序, desc降序", example = "desc")
    private String order = "desc";
    
    /**
     * 获取起始位置
     */
    public Integer getOffset() {
        return (pageNum - 1) * pageSize;
    }
}
