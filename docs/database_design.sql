-- AI智能招聘系统数据库设计
-- 数据库: recruitment_system
-- 字符集: utf8mb4
-- 排序规则: utf8mb4_unicode_ci

-- ====================================
-- 1. 用户与权限管理
-- ====================================

-- 用户表
CREATE TABLE `sys_user` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码(加密)',
  `real_name` VARCHAR(50) NULL COMMENT '真实姓名',
  `email` VARCHAR(100) NULL COMMENT '邮箱',
  `phone` VARCHAR(20) NULL COMMENT '手机号',
  `avatar` VARCHAR(255) NULL COMMENT '头像URL',
  `user_type` TINYINT(2) NOT NULL DEFAULT 1 COMMENT '用户类型: 1-企业用户 2-求职者 3-管理员',
  `company_id` BIGINT(20) NULL COMMENT '所属企业ID',
  `status` TINYINT(2) NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用 1-启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `last_login_time` DATETIME NULL COMMENT '最后登录时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_company_id` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 角色表
CREATE TABLE `sys_role` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` VARCHAR(50) NOT NULL COMMENT '角色名称',
  `role_code` VARCHAR(50) NOT NULL COMMENT '角色编码',
  `description` VARCHAR(200) NULL COMMENT '描述',
  `status` TINYINT(2) NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用 1-启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- 用户角色关联表
CREATE TABLE `sys_user_role` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
  `role_id` BIGINT(20) NOT NULL COMMENT '角色ID',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户角色关联表';

-- ====================================
-- 2. 企业管理
-- ====================================

-- 企业表
CREATE TABLE `company` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '企业ID',
  `company_name` VARCHAR(100) NOT NULL COMMENT '企业名称',
  `company_code` VARCHAR(50) NULL COMMENT '统一社会信用代码',
  `industry` VARCHAR(50) NULL COMMENT '所属行业',
  `scale` VARCHAR(20) NULL COMMENT '企业规模: 0-20人, 20-99人, 100-499人, 500-999人, 1000人以上',
  `nature` VARCHAR(20) NULL COMMENT '企业性质: 国企, 外企, 民营, 合资等',
  `address` VARCHAR(200) NULL COMMENT '企业地址',
  `province` VARCHAR(50) NULL COMMENT '省份',
  `city` VARCHAR(50) NULL COMMENT '城市',
  `logo` VARCHAR(255) NULL COMMENT '企业Logo',
  `website` VARCHAR(255) NULL COMMENT '官网',
  `description` TEXT NULL COMMENT '企业简介',
  `contact_person` VARCHAR(50) NULL COMMENT '联系人',
  `contact_phone` VARCHAR(20) NULL COMMENT '联系电话',
  `contact_email` VARCHAR(100) NULL COMMENT '联系邮箱',
  `verify_status` TINYINT(2) NOT NULL DEFAULT 0 COMMENT '认证状态: 0-未认证 1-认证中 2-已认证 3-认证失败',
  `verify_time` DATETIME NULL COMMENT '认证时间',
  `verify_remark` VARCHAR(200) NULL COMMENT '认证备注',
  `status` TINYINT(2) NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用 1-启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_company_name` (`company_name`),
  KEY `idx_city` (`city`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业表';

-- ====================================
-- 3. 岗位管理
-- ====================================

-- 岗位表
CREATE TABLE `job_position` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `company_id` BIGINT(20) NOT NULL COMMENT '企业ID',
  `job_title` VARCHAR(100) NOT NULL COMMENT '岗位名称',
  `job_category` VARCHAR(50) NULL COMMENT '岗位类别: 技术, 产品, 运营, 市场等',
  `department` VARCHAR(50) NULL COMMENT '所属部门',
  `work_city` VARCHAR(100) NULL COMMENT '工作城市',
  `work_address` VARCHAR(200) NULL COMMENT '工作地点',
  `salary_min` DECIMAL(10,2) NULL COMMENT '薪资下限(K)',
  `salary_max` DECIMAL(10,2) NULL COMMENT '薪资上限(K)',
  `education_requirement` VARCHAR(20) NULL COMMENT '学历要求: 不限, 大专, 本科, 硕士, 博士',
  `experience_requirement` VARCHAR(20) NULL COMMENT '经验要求: 不限, 1年以下, 1-3年, 3-5年, 5-10年, 10年以上',
  `job_description` TEXT NULL COMMENT '岗位职责',
  `job_requirement` TEXT NULL COMMENT '任职要求',
  `skill_tags` VARCHAR(500) NULL COMMENT '技能标签(JSON数组)',
  `welfare_tags` VARCHAR(500) NULL COMMENT '福利标签(JSON数组)',
  `headcount` INT(5) NOT NULL DEFAULT 1 COMMENT '招聘人数',
  `urgency` TINYINT(2) NOT NULL DEFAULT 0 COMMENT '紧急程度: 0-普通 1-紧急 2-非常紧急',
  `job_status` TINYINT(2) NOT NULL DEFAULT 1 COMMENT '岗位状态: 0-已下线 1-招聘中 2-已暂停 3-已完成',
  `view_count` INT(10) NOT NULL DEFAULT 0 COMMENT '浏览次数',
  `apply_count` INT(10) NOT NULL DEFAULT 0 COMMENT '投递次数',
  `publisher_id` BIGINT(20) NULL COMMENT '发布人ID',
  `publish_time` DATETIME NULL COMMENT '发布时间',
  `expire_time` DATETIME NULL COMMENT '过期时间',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_job_status` (`job_status`),
  KEY `idx_work_city` (`work_city`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='岗位表';

-- ====================================
-- 4. 简历管理
-- ====================================

-- 简历表
CREATE TABLE `resume` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '简历ID',
  `user_id` BIGINT(20) NULL COMMENT '用户ID(求职者)',
  `candidate_name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `gender` TINYINT(2) NULL COMMENT '性别: 0-女 1-男',
  `birth_date` DATE NULL COMMENT '出生日期',
  `phone` VARCHAR(20) NULL COMMENT '手机号',
  `email` VARCHAR(100) NULL COMMENT '邮箱',
  `current_city` VARCHAR(50) NULL COMMENT '当前城市',
  `job_status` VARCHAR(20) NULL COMMENT '求职状态: 离职-随时到岗, 在职-月内到岗, 在职-考虑机会等',
  `education_level` VARCHAR(20) NULL COMMENT '最高学历',
  `work_years` INT(3) NULL COMMENT '工作年限',
  `current_position` VARCHAR(100) NULL COMMENT '当前职位',
  `current_company` VARCHAR(100) NULL COMMENT '当前公司',
  `current_salary` DECIMAL(10,2) NULL COMMENT '当前薪资(K)',
  `expected_salary` DECIMAL(10,2) NULL COMMENT '期望薪资(K)',
  `expected_position` VARCHAR(100) NULL COMMENT '期望职位',
  `expected_city` VARCHAR(100) NULL COMMENT '期望城市',
  `skill_tags` VARCHAR(500) NULL COMMENT '技能标签(JSON数组)',
  `education_experience` TEXT NULL COMMENT '教育经历(JSON)',
  `work_experience` TEXT NULL COMMENT '工作经历(JSON)',
  `project_experience` TEXT NULL COMMENT '项目经历(JSON)',
  `self_evaluation` TEXT NULL COMMENT '自我评价',
  `file_url` VARCHAR(255) NULL COMMENT '简历文件URL',
  `file_type` VARCHAR(20) NULL COMMENT '文件类型: pdf, doc, docx',
  `file_size` BIGINT(20) NULL COMMENT '文件大小(字节)',
  `parse_status` TINYINT(2) NOT NULL DEFAULT 0 COMMENT '解析状态: 0-未解析 1-解析中 2-已解析 3-解析失败',
  `parse_result` TEXT NULL COMMENT '解析结果(JSON)',
  `parse_time` DATETIME NULL COMMENT '解析时间',
  `source_channel` VARCHAR(50) NULL COMMENT '来源渠道',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_candidate_name` (`candidate_name`),
  KEY `idx_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='简历表';

-- ====================================
-- 5. 智能匹配
-- ====================================

-- 匹配记录表
CREATE TABLE `match_record` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '匹配记录ID',
  `job_id` BIGINT(20) NOT NULL COMMENT '岗位ID',
  `resume_id` BIGINT(20) NOT NULL COMMENT '简历ID',
  `match_score` DECIMAL(5,2) NULL COMMENT '总体匹配度分数(0-100)',
  `skill_score` DECIMAL(5,2) NULL COMMENT '技能匹配度',
  `experience_score` DECIMAL(5,2) NULL COMMENT '经验匹配度',
  `education_score` DECIMAL(5,2) NULL COMMENT '学历匹配度',
  `salary_score` DECIMAL(5,2) NULL COMMENT '薪资匹配度',
  `location_score` DECIMAL(5,2) NULL COMMENT '地域匹配度',
  `match_details` TEXT NULL COMMENT '匹配详情(JSON)',
  `match_highlights` VARCHAR(500) NULL COMMENT '匹配亮点',
  `match_gaps` VARCHAR(500) NULL COMMENT '匹配差距',
  `ai_suggestion` TEXT NULL COMMENT 'AI建议',
  `match_status` TINYINT(2) NOT NULL DEFAULT 0 COMMENT '匹配状态: 0-待查看 1-已查看 2-感兴趣 3-不合适',
  `match_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '匹配时间',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_resume_id` (`resume_id`),
  KEY `idx_match_score` (`match_score`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='匹配记录表';

-- ====================================
-- 6. 候选人管理
-- ====================================

-- 候选人表
CREATE TABLE `candidate` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '候选人ID',
  `job_id` BIGINT(20) NOT NULL COMMENT '岗位ID',
  `resume_id` BIGINT(20) NOT NULL COMMENT '简历ID',
  `match_record_id` BIGINT(20) NULL COMMENT '匹配记录ID',
  `candidate_name` VARCHAR(50) NOT NULL COMMENT '候选人姓名',
  `phone` VARCHAR(20) NULL COMMENT '手机号',
  `email` VARCHAR(100) NULL COMMENT '邮箱',
  `apply_type` TINYINT(2) NOT NULL DEFAULT 1 COMMENT '申请类型: 1-主动投递 2-系统推荐 3-HR邀约',
  `apply_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
  `current_stage` VARCHAR(20) NOT NULL DEFAULT 'RESUME_SCREENING' COMMENT '当前阶段: RESUME_SCREENING-简历筛选, FIRST_INTERVIEW-初试, SECOND_INTERVIEW-复试, HR_INTERVIEW-HR面, OFFER-Offer, ENTRY-入职, REJECTED-已拒绝',
  `current_status` VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT '当前状态: PENDING-待处理, PROCESSING-处理中, PASSED-通过, REJECTED-淘汰, WITHDRAWN-撤回',
  `recruiter_id` BIGINT(20) NULL COMMENT '负责招聘官ID',
  `remark` TEXT NULL COMMENT '备注',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_resume_id` (`resume_id`),
  KEY `idx_current_stage` (`current_stage`),
  KEY `idx_current_status` (`current_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='候选人表';

-- 候选人流程记录表
CREATE TABLE `candidate_process` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `candidate_id` BIGINT(20) NOT NULL COMMENT '候选人ID',
  `stage` VARCHAR(20) NOT NULL COMMENT '阶段',
  `status` VARCHAR(20) NOT NULL COMMENT '状态',
  `operator_id` BIGINT(20) NULL COMMENT '操作人ID',
  `operator_name` VARCHAR(50) NULL COMMENT '操作人姓名',
  `remark` TEXT NULL COMMENT '备注',
  `operate_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`),
  KEY `idx_candidate_id` (`candidate_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='候选人流程记录表';

-- ====================================
-- 7. 面试管理
-- ====================================

-- 面试题库表
CREATE TABLE `interview_question` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '题目ID',
  `job_id` BIGINT(20) NULL COMMENT '关联岗位ID',
  `question_type` VARCHAR(20) NOT NULL COMMENT '题目类型: TECHNICAL-技术, BEHAVIOR-行为, SCENARIO-情景, LOGIC-逻辑',
  `question_category` VARCHAR(50) NULL COMMENT '题目分类',
  `difficulty` TINYINT(2) NULL COMMENT '难度: 1-简单 2-中等 3-困难',
  `question_content` TEXT NOT NULL COMMENT '题目内容',
  `answer_reference` TEXT NULL COMMENT '参考答案',
  `scoring_criteria` TEXT NULL COMMENT '评分标准',
  `tags` VARCHAR(200) NULL COMMENT '标签',
  `is_ai_generated` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否AI生成: 0-否 1-是',
  `use_count` INT(10) NOT NULL DEFAULT 0 COMMENT '使用次数',
  `creator_id` BIGINT(20) NULL COMMENT '创建人ID',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_question_type` (`question_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='面试题库表';

-- 面试记录表
CREATE TABLE `interview_record` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '面试记录ID',
  `candidate_id` BIGINT(20) NOT NULL COMMENT '候选人ID',
  `job_id` BIGINT(20) NOT NULL COMMENT '岗位ID',
  `interview_type` VARCHAR(20) NOT NULL COMMENT '面试类型: FIRST-初试, SECOND-复试, HR-HR面, FINAL-终面',
  `interview_method` VARCHAR(20) NULL COMMENT '面试方式: ONLINE-线上, OFFLINE-线下',
  `interviewer_ids` VARCHAR(200) NULL COMMENT '面试官ID列表(JSON)',
  `interviewer_names` VARCHAR(200) NULL COMMENT '面试官姓名列表',
  `scheduled_time` DATETIME NULL COMMENT '计划面试时间',
  `actual_time` DATETIME NULL COMMENT '实际面试时间',
  `duration` INT(5) NULL COMMENT '面试时长(分钟)',
  `interview_address` VARCHAR(200) NULL COMMENT '面试地点/链接',
  `interview_status` VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED' COMMENT '面试状态: SCHEDULED-已安排, COMPLETED-已完成, CANCELLED-已取消, ABSENT-缺席',
  `overall_score` DECIMAL(5,2) NULL COMMENT '综合评分',
  `evaluation` TEXT NULL COMMENT '面试评价',
  `strengths` VARCHAR(500) NULL COMMENT '优点',
  `weaknesses` VARCHAR(500) NULL COMMENT '不足',
  `is_passed` TINYINT(1) NULL COMMENT '是否通过: 0-未通过 1-通过',
  `next_step` VARCHAR(100) NULL COMMENT '下一步安排',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_candidate_id` (`candidate_id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_interview_type` (`interview_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='面试记录表';

-- 面试评价详情表
CREATE TABLE `interview_evaluation_detail` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `interview_record_id` BIGINT(20) NOT NULL COMMENT '面试记录ID',
  `evaluation_dimension` VARCHAR(50) NOT NULL COMMENT '评价维度: 专业能力, 沟通能力, 学习能力, 团队协作等',
  `score` DECIMAL(5,2) NULL COMMENT '得分',
  `comment` TEXT NULL COMMENT '评价内容',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_interview_record_id` (`interview_record_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='面试评价详情表';

-- ====================================
-- 8. Offer管理
-- ====================================

-- Offer表
CREATE TABLE `offer` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'Offer ID',
  `candidate_id` BIGINT(20) NOT NULL COMMENT '候选人ID',
  `job_id` BIGINT(20) NOT NULL COMMENT '岗位ID',
  `offer_no` VARCHAR(50) NOT NULL COMMENT 'Offer编号',
  `position_title` VARCHAR(100) NOT NULL COMMENT '职位名称',
  `department` VARCHAR(50) NULL COMMENT '部门',
  `entry_date` DATE NULL COMMENT '入职日期',
  `trial_period` INT(3) NULL COMMENT '试用期(月)',
  `salary_annual` DECIMAL(12,2) NULL COMMENT '年薪',
  `salary_monthly` DECIMAL(10,2) NULL COMMENT '月薪',
  `salary_structure` TEXT NULL COMMENT '薪资结构(JSON)',
  `welfare_description` TEXT NULL COMMENT '福利说明',
  `work_location` VARCHAR(200) NULL COMMENT '工作地点',
  `offer_status` VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT 'Offer状态: PENDING-待发送, SENT-已发送, ACCEPTED-已接受, REJECTED-已拒绝, EXPIRED-已过期',
  `send_time` DATETIME NULL COMMENT '发送时间',
  `response_deadline` DATETIME NULL COMMENT '回复截止时间',
  `response_time` DATETIME NULL COMMENT '候选人回复时间',
  `rejection_reason` VARCHAR(200) NULL COMMENT '拒绝原因',
  `file_url` VARCHAR(255) NULL COMMENT 'Offer文件URL',
  `remark` TEXT NULL COMMENT '备注',
  `creator_id` BIGINT(20) NULL COMMENT '创建人ID',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_offer_no` (`offer_no`),
  KEY `idx_candidate_id` (`candidate_id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_offer_status` (`offer_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Offer表';

-- ====================================
-- 9. 数据统计
-- ====================================

-- 招聘统计表
CREATE TABLE `recruitment_statistics` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `company_id` BIGINT(20) NOT NULL COMMENT '企业ID',
  `job_id` BIGINT(20) NULL COMMENT '岗位ID',
  `stat_date` DATE NOT NULL COMMENT '统计日期',
  `resume_count` INT(10) NOT NULL DEFAULT 0 COMMENT '简历数量',
  `interview_count` INT(10) NOT NULL DEFAULT 0 COMMENT '面试数量',
  `offer_count` INT(10) NOT NULL DEFAULT 0 COMMENT 'Offer数量',
  `entry_count` INT(10) NOT NULL DEFAULT 0 COMMENT '入职数量',
  `avg_cycle_days` DECIMAL(5,2) NULL COMMENT '平均招聘周期(天)',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_stat_date` (`stat_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='招聘统计表';

-- ====================================
-- 10. 系统配置
-- ====================================

-- 系统配置表
CREATE TABLE `sys_config` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `config_key` VARCHAR(100) NOT NULL COMMENT '配置键',
  `config_value` TEXT NULL COMMENT '配置值',
  `config_type` VARCHAR(20) NULL COMMENT '配置类型',
  `description` VARCHAR(200) NULL COMMENT '描述',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_config_key` (`config_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统配置表';

-- 操作日志表
CREATE TABLE `sys_operation_log` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `user_id` BIGINT(20) NULL COMMENT '用户ID',
  `username` VARCHAR(50) NULL COMMENT '用户名',
  `operation` VARCHAR(100) NULL COMMENT '操作内容',
  `method` VARCHAR(200) NULL COMMENT '请求方法',
  `params` TEXT NULL COMMENT '请求参数',
  `result` TEXT NULL COMMENT '返回结果',
  `ip` VARCHAR(50) NULL COMMENT 'IP地址',
  `execute_time` BIGINT(20) NULL COMMENT '执行时长(ms)',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='操作日志表';

-- ====================================
-- 初始化数据
-- ====================================

-- 插入默认角色
INSERT INTO `sys_role` (`role_name`, `role_code`, `description`) VALUES
('超级管理员', 'SUPER_ADMIN', '系统超级管理员'),
('企业管理员', 'COMPANY_ADMIN', '企业管理员，可管理企业所有招聘事务'),
('招聘专员', 'RECRUITER', '招聘专员，负责日常招聘工作'),
('面试官', 'INTERVIEWER', '面试官，参与面试评价'),
('求职者', 'JOB_SEEKER', '求职者');

-- 插入系统配置
INSERT INTO `sys_config` (`config_key`, `config_value`, `config_type`, `description`) VALUES
('ai.resume_parser.enabled', 'true', 'boolean', '是否启用简历解析'),
('ai.matching.enabled', 'true', 'boolean', '是否启用智能匹配'),
('ai.interview.enabled', 'true', 'boolean', '是否启用AI面试助手'),
('system.file.max_size', '10485760', 'number', '文件上传最大大小(字节)'),
('system.resume.allowed_types', 'pdf,doc,docx', 'string', '允许的简历文件类型');
