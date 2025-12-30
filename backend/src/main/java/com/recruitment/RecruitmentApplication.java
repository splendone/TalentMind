package com.recruitment;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * AI智能招聘系统启动类
 * 
 * @author AI Recruitment Team
 * @since 2024-12-30
 */
@SpringBootApplication
@MapperScan("com.recruitment.mapper")
public class RecruitmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecruitmentApplication.class, args);
        System.out.println("====================================");
        System.out.println("AI智能招聘系统启动成功！");
        System.out.println("API文档地址: http://localhost:8080/doc.html");
        System.out.println("====================================");
    }

}
