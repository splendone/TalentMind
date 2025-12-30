package com.recruitment.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 企业实体
 *
 * @author AI Recruitment Team
 */
@Data
@TableName("company")
public class Company implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 企业名称
     */
    private String companyName;
    
    /**
     * 统一社会信用代码
     */
    private String companyCode;
    
    /**
     * 所属行业
     */
    private String industry;
    
    /**
     * 企业规模
     */
    private String scale;
    
    /**
     * 企业性质
     */
    private String nature;
    
    /**
     * 企业地址
     */
    private String address;
    
    /**
     * 省份
     */
    private String province;
    
    /**
     * 城市
     */
    private String city;
    
    /**
     * 企业Logo
     */
    private String logo;
    
    /**
     * 官网
     */
    private String website;
    
    /**
     * 企业简介
     */
    private String description;
    
    /**
     * 联系人
     */
    private String contactPerson;
    
    /**
     * 联系电话
     */
    private String contactPhone;
    
    /**
     * 联系邮箱
     */
    private String contactEmail;
    
    /**
     * 认证状态: 0-未认证 1-认证中 2-已认证 3-认证失败
     */
    private Integer verifyStatus;
    
    /**
     * 认证时间
     */
    private LocalDateTime verifyTime;
    
    /**
     * 认证备注
     */
    private String verifyRemark;
    
    /**
     * 状态: 0-禁用 1-启用
     */
    private Integer status;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
