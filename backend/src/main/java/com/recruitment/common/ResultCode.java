package com.recruitment.common;

import lombok.Getter;

/**
 * 响应状态码枚举
 *
 * @author AI Recruitment Team
 */
@Getter
public enum ResultCode {
    
    // 通用状态码
    SUCCESS(200, "操作成功"),
    ERROR(500, "操作失败"),
    PARAM_ERROR(400, "参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),
    
    // 用户相关
    USER_NOT_EXIST(1001, "用户不存在"),
    USER_ALREADY_EXIST(1002, "用户已存在"),
    USERNAME_OR_PASSWORD_ERROR(1003, "用户名或密码错误"),
    USER_DISABLED(1004, "用户已被禁用"),
    TOKEN_INVALID(1005, "Token无效"),
    TOKEN_EXPIRED(1006, "Token已过期"),
    
    // 企业相关
    COMPANY_NOT_EXIST(2001, "企业不存在"),
    COMPANY_NOT_VERIFIED(2002, "企业未认证"),
    COMPANY_VERIFY_FAILED(2003, "企业认证失败"),
    
    // 岗位相关
    JOB_NOT_EXIST(3001, "岗位不存在"),
    JOB_OFFLINE(3002, "岗位已下线"),
    JOB_EXPIRED(3003, "岗位已过期"),
    
    // 简历相关
    RESUME_NOT_EXIST(4001, "简历不存在"),
    RESUME_PARSE_FAILED(4002, "简历解析失败"),
    FILE_UPLOAD_FAILED(4003, "文件上传失败"),
    FILE_TYPE_NOT_ALLOWED(4004, "文件类型不支持"),
    FILE_SIZE_EXCEEDED(4005, "文件大小超出限制"),
    
    // 匹配相关
    MATCH_FAILED(5001, "匹配失败"),
    AI_SERVICE_ERROR(5002, "AI服务异常"),
    
    // 面试相关
    INTERVIEW_NOT_EXIST(6001, "面试记录不存在"),
    INTERVIEW_QUESTION_GENERATE_FAILED(6002, "面试题生成失败"),
    
    // 候选人相关
    CANDIDATE_NOT_EXIST(7001, "候选人不存在"),
    CANDIDATE_STATUS_ERROR(7002, "候选人状态错误"),
    
    // Offer相关
    OFFER_NOT_EXIST(8001, "Offer不存在"),
    OFFER_ALREADY_SENT(8002, "Offer已发送"),
    OFFER_EXPIRED(8003, "Offer已过期");
    
    private final Integer code;
    private final String message;
    
    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
