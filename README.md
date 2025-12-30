# AI智能招聘系统 (AI-Powered Recruitment System)

## 项目简介

这是一个基于AI技术的智能招聘管理系统，采用前后端分离架构，为企业提供智能化的招聘解决方案。

## 技术栈

### 后端
- **框架**: Spring Boot 2.7.x
- **ORM**: MyBatis-Plus 3.5.x
- **缓存**: Redis
- **数据库**: MySQL 8.0
- **安全**: Spring Security + JWT
- **文档**: Knife4j (Swagger)
- **工具**: Lombok, Hutool

### 前端
- **框架**: Vue 3.3.x
- **UI组件**: Element-Plus
- **状态管理**: Pinia
- **路由**: Vue Router 4.x
- **HTTP客户端**: Axios
- **构建工具**: Vite

### AI集成
- **简历解析**: 第三方简历解析API
- **智能匹配**: 自定义匹配算法 + AI评分
- **面试助手**: ChatGPT/文心一言API

## 核心功能

### 1. 企业管理模块
- 企业注册与认证
- 企业信息管理
- 岗位发布与管理
- 招聘数据统计

### 2. 简历管理模块
- 支持PDF/Word简历上传
- 智能简历解析（提取关键信息）
- 简历库搜索与筛选
- 简历标签管理

### 3. 智能匹配模块
- 基于岗位JD与简历的AI匹配
- 多维度匹配度评分（技能、经验、教育背景等）
- 匹配结果排序与推荐
- 匹配记录追踪

### 4. AI面试助手
- 根据岗位要求生成面试题库
- 结构化面试题目分类（技术、行为、情景等）
- 面试评价模板
- 面试反馈记录

### 5. 候选人管理
- 面试流程跟踪（简历筛选 → 初试 → 复试 → Offer）
- 候选人评价记录
- Offer管理与发放
- 入职流程管理

### 6. 数据分析模块
- 招聘漏斗分析
- 匹配效果可视化
- 渠道来源分析
- 招聘周期统计

## 系统架构

```
┌─────────────────────────────────────────────┐
│            前端 (Vue 3 + Element-Plus)       │
├─────────────────────────────────────────────┤
│               Nginx 反向代理                 │
├─────────────────────────────────────────────┤
│         后端 API (Spring Boot)               │
│  ┌──────────┬──────────┬──────────────┐    │
│  │ 企业管理  │ 简历管理  │ 候选人管理    │    │
│  ├──────────┼──────────┼──────────────┤    │
│  │ 智能匹配  │AI面试助手 │ 数据分析      │    │
│  └──────────┴──────────┴──────────────┘    │
├─────────────────────────────────────────────┤
│         缓存层 (Redis)                       │
├─────────────────────────────────────────────┤
│         数据层 (MySQL)                       │
└─────────────────────────────────────────────┘
```

## 数据库设计

### 核心表结构
- `sys_user` - 用户表
- `sys_role` - 角色表
- `company` - 企业表
- `job_position` - 岗位表
- `resume` - 简历表
- `match_record` - 匹配记录表
- `candidate` - 候选人表
- `interview_record` - 面试记录表
- `interview_question` - 面试题库表
- `offer` - Offer表

详细设计见: `docs/database_design.sql`

## 快速开始

### 环境要求
- JDK 11+
- Node.js 16+
- MySQL 8.0+
- Redis 6.0+

### 后端启动

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端API地址: http://localhost:8080
API文档地址: http://localhost:8080/doc.html

### 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端访问地址: http://localhost:5173

## 项目结构

```
ai-recruitment-system/
├── backend/                 # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── recruitment/
│   │   │   │           ├── controller/    # 控制器
│   │   │   │           ├── service/       # 业务层
│   │   │   │           ├── mapper/        # 数据访问层
│   │   │   │           ├── entity/        # 实体类
│   │   │   │           ├── dto/           # 数据传输对象
│   │   │   │           ├── vo/            # 视图对象
│   │   │   │           ├── config/        # 配置类
│   │   │   │           ├── common/        # 通用组件
│   │   │   │           └── utils/         # 工具类
│   │   │   └── resources/
│   │   │       ├── mapper/               # MyBatis XML
│   │   │       └── application.yml       # 配置文件
│   │   └── test/
│   └── pom.xml
├── frontend/                # 前端项目
│   ├── src/
│   │   ├── api/            # API接口
│   │   ├── assets/         # 静态资源
│   │   ├── components/     # 公共组件
│   │   ├── views/          # 页面视图
│   │   ├── router/         # 路由配置
│   │   ├── store/          # 状态管理
│   │   ├── utils/          # 工具函数
│   │   ├── App.vue
│   │   └── main.js
│   ├── package.json
│   └── vite.config.js
├── docs/                    # 文档
│   ├── database_design.sql # 数据库设计
│   └── api_design.md       # API设计文档
└── README.md
```

## API接口概览

### 企业管理
- `POST /api/company/register` - 企业注册
- `PUT /api/company/update` - 更新企业信息
- `GET /api/company/{id}` - 获取企业详情

### 岗位管理
- `POST /api/job/publish` - 发布岗位
- `GET /api/job/list` - 岗位列表
- `PUT /api/job/{id}` - 更新岗位
- `DELETE /api/job/{id}` - 删除岗位

### 简历管理
- `POST /api/resume/upload` - 上传简历
- `POST /api/resume/parse` - 解析简历
- `GET /api/resume/list` - 简历列表
- `GET /api/resume/{id}` - 简历详情

### 智能匹配
- `POST /api/match/analyze` - 执行匹配分析
- `GET /api/match/result/{jobId}` - 获取匹配结果
- `GET /api/match/record` - 匹配记录

### AI面试助手
- `POST /api/interview/generate-questions` - 生成面试题
- `GET /api/interview/questions/{jobId}` - 获取面试题库
- `POST /api/interview/record` - 记录面试反馈

### 候选人管理
- `POST /api/candidate/create` - 创建候选人
- `PUT /api/candidate/status` - 更新候选人状态
- `GET /api/candidate/pipeline` - 招聘流程看板

### 数据分析
- `GET /api/analytics/funnel` - 招聘漏斗数据
- `GET /api/analytics/match-stats` - 匹配统计
- `GET /api/analytics/recruitment-cycle` - 招聘周期分析

## 配置说明

### 后端配置 (application.yml)

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/recruitment_system
    username: root
    password: your_password
  redis:
    host: localhost
    port: 6379

ai:
  resume-parser:
    api-key: your_api_key
  chatgpt:
    api-key: your_api_key
    model: gpt-3.5-turbo
```

### 前端配置 (.env)

```
VITE_API_BASE_URL=http://localhost:8080
VITE_APP_TITLE=AI智能招聘系统
```

## 开发指南

### 代码规范
- 遵循阿里巴巴Java开发手册
- 使用ESLint进行前端代码检查
- 统一使用UTF-8编码

### 提交规范
- `feat`: 新功能
- `fix`: 修复Bug
- `docs`: 文档更新
- `style`: 代码格式
- `refactor`: 重构
- `test`: 测试
- `chore`: 构建/工具变动

## 许可证

MIT License

## 联系方式

- 作者: AI Recruitment Team
- 邮箱: contact@ai-recruitment.com
- 项目地址: https://github.com/yourusername/ai-recruitment-system
