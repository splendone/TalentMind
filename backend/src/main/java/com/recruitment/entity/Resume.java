package com.recruitment.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 简历实体
 *
 * @author AI Recruitment Team
 */
@Data
@TableName("resume")
public class Resume implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 用户ID(求职者)
     */
    private Long userId;
    
    /**
     * 姓名
     */
    private String candidateName;
    
    /**
     * 性别: 0-女 1-男
     */
    private Integer gender;
    
    /**
     * 出生日期
     */
    private LocalDate birthDate;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 当前城市
     */
    private String currentCity;
    
    /**
     * 求职状态
     */
    private String jobStatus;
    
    /**
     * 最高学历
     */
    private String educationLevel;
    
    /**
     * 工作年限
     */
    private Integer workYears;
    
    /**
     * 当前职位
     */
    private String currentPosition;
    
    /**
     * 当前公司
     */
    private String currentCompany;
    
    /**
     * 当前薪资(K)
     */
    private BigDecimal currentSalary;
    
    /**
     * 期望薪资(K)
     */
    private BigDecimal expectedSalary;
    
    /**
     * 期望职位
     */
    private String expectedPosition;
    
    /**
     * 期望城市
     */
    private String expectedCity;
    
    /**
     * 技能标签(JSON数组)
     */
    private String skillTags;
    
    /**
     * 教育经历(JSON)
     */
    private String educationExperience;
    
    /**
     * 工作经历(JSON)
     */
    private String workExperience;
    
    /**
     * 项目经历(JSON)
     */
    private String projectExperience;
    
    /**
     * 自我评价
     */
    private String selfEvaluation;
    
    /**
     * 简历文件URL
     */
    private String fileUrl;
    
    /**
     * 文件类型
     */
    private String fileType;
    
    /**
     * 文件大小(字节)
     */
    private Long fileSize;
    
    /**
     * 解析状态: 0-未解析 1-解析中 2-已解析 3-解析失败
     */
    private Integer parseStatus;
    
    /**
     * 解析结果(JSON)
     */
    private String parseResult;
    
    /**
     * 解析时间
     */
    private LocalDateTime parseTime;
    
    /**
     * 来源渠道
     */
    private String sourceChannel;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
