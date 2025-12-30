package com.recruitment.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 匹配记录实体
 *
 * @author AI Recruitment Team
 */
@Data
@TableName("match_record")
public class MatchRecord implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 岗位ID
     */
    private Long jobId;
    
    /**
     * 简历ID
     */
    private Long resumeId;
    
    /**
     * 总体匹配度分数(0-100)
     */
    private BigDecimal matchScore;
    
    /**
     * 技能匹配度
     */
    private BigDecimal skillScore;
    
    /**
     * 经验匹配度
     */
    private BigDecimal experienceScore;
    
    /**
     * 学历匹配度
     */
    private BigDecimal educationScore;
    
    /**
     * 薪资匹配度
     */
    private BigDecimal salaryScore;
    
    /**
     * 地域匹配度
     */
    private BigDecimal locationScore;
    
    /**
     * 匹配详情(JSON)
     */
    private String matchDetails;
    
    /**
     * 匹配亮点
     */
    private String matchHighlights;
    
    /**
     * 匹配差距
     */
    private String matchGaps;
    
    /**
     * AI建议
     */
    private String aiSuggestion;
    
    /**
     * 匹配状态: 0-待查看 1-已查看 2-感兴趣 3-不合适
     */
    private Integer matchStatus;
    
    /**
     * 匹配时间
     */
    private LocalDateTime matchTime;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
