package com.recruitment.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 岗位实体
 *
 * @author AI Recruitment Team
 */
@Data
@TableName("job_position")
public class JobPosition implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 企业ID
     */
    private Long companyId;
    
    /**
     * 岗位名称
     */
    private String jobTitle;
    
    /**
     * 岗位类别
     */
    private String jobCategory;
    
    /**
     * 所属部门
     */
    private String department;
    
    /**
     * 工作城市
     */
    private String workCity;
    
    /**
     * 工作地点
     */
    private String workAddress;
    
    /**
     * 薪资下限(K)
     */
    private BigDecimal salaryMin;
    
    /**
     * 薪资上限(K)
     */
    private BigDecimal salaryMax;
    
    /**
     * 学历要求
     */
    private String educationRequirement;
    
    /**
     * 经验要求
     */
    private String experienceRequirement;
    
    /**
     * 岗位职责
     */
    private String jobDescription;
    
    /**
     * 任职要求
     */
    private String jobRequirement;
    
    /**
     * 技能标签(JSON数组)
     */
    private String skillTags;
    
    /**
     * 福利标签(JSON数组)
     */
    private String welfareTags;
    
    /**
     * 招聘人数
     */
    private Integer headcount;
    
    /**
     * 紧急程度: 0-普通 1-紧急 2-非常紧急
     */
    private Integer urgency;
    
    /**
     * 岗位状态: 0-已下线 1-招聘中 2-已暂停 3-已完成
     */
    private Integer jobStatus;
    
    /**
     * 浏览次数
     */
    private Integer viewCount;
    
    /**
     * 投递次数
     */
    private Integer applyCount;
    
    /**
     * 发布人ID
     */
    private Long publisherId;
    
    /**
     * 发布时间
     */
    private LocalDateTime publishTime;
    
    /**
     * 过期时间
     */
    private LocalDateTime expireTime;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
