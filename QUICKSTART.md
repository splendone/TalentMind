# 快速开始指南

欢迎使用AI智能招聘系统！本指南将帮助您在5分钟内快速运行项目。

## 前置条件检查

请确保您的开发环境已安装以下软件：

- ✅ JDK 11 或更高版本
- ✅ Node.js 16 或更高版本
- ✅ MySQL 8.0 或更高版本
- ✅ Redis 6.0 或更高版本
- ✅ Maven 3.6 或更高版本

### 版本检查命令

```bash
java -version
node -v
mysql --version
redis-server --version
mvn -v
```

## 快速启动（5分钟）

### 第一步: 克隆项目

```bash
git clone https://github.com/splendone/TalentMind.git
cd TalentMind
```

### 第二步: 初始化数据库

1. 启动MySQL服务
2. 创建数据库：

```bash
mysql -u root -p
```

```sql
CREATE DATABASE recruitment_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
exit;
```

3. 导入表结构：

```bash
mysql -u root -p recruitment_system < docs/database_design.sql
```

### 第三步: 配置后端

编辑 `backend/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/recruitment_system
    username: root        # 改为你的MySQL用户名
    password: your_password  # 改为你的MySQL密码
  redis:
    host: localhost
    port: 6379
    password:            # 如果Redis有密码，填写这里
```

### 第四步: 启动Redis

```bash
# Linux/Mac
redis-server

# Windows
# 双击 redis-server.exe 或使用服务管理启动
```

### 第五步: 启动后端服务

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

等待启动完成，看到以下信息：

```
====================================
AI智能招聘系统启动成功！
API文档地址: http://localhost:8080/doc.html
====================================
```

### 第六步: 启动前端服务

打开新的终端窗口：

```bash
cd frontend
npm install
npm run dev
```

看到以下信息表示启动成功：

```
VITE v5.0.11  ready in 1234 ms

➜  Local:   http://localhost:5173/
➜  Network: use --host to expose
```

## 访问系统

### 前端界面
打开浏览器访问: **http://localhost:5173**

您将看到系统Dashboard，包括：
- 📊 数据统计卡片
- 🚀 快捷操作按钮
- 📝 最新岗位和简历列表

### API文档
访问: **http://localhost:8080/api/doc.html**

这是完整的API接口文档，可以直接在线测试接口。

### 数据库监控
访问: **http://localhost:8080/api/druid/**

- 用户名: `admin`
- 密码: `admin123`

## 核心功能演示

### 1. 智能匹配功能

1. 点击左侧菜单 **"智能匹配"**
2. 选择匹配模式：
   - **为岗位匹配简历**: 选择一个岗位，系统自动推荐合适的候选人
   - **为简历推荐岗位**: 选择一个简历，系统自动推荐合适的岗位
3. 设置参数：
   - 返回结果数: 默认20条
   - 最低匹配分数: 拖动滑块设置（0-100）
4. 点击 **"开始匹配"** 按钮
5. 查看匹配结果：
   - 总体匹配度（进度条显示）
   - 五维度分数（技能、经验、学历、薪资、地域）
   - 匹配亮点
   - AI建议

### 2. Dashboard工作台

访问 **http://localhost:5173/dashboard** 查看：
- 在招岗位统计
- 简历总数
- 候选人数量
- 待面试数量
- 最新岗位列表
- 最新简历列表

## 常见问题排查

### Q1: 后端启动失败，提示数据库连接错误

**解决方案:**
1. 检查MySQL是否已启动
2. 确认数据库名称、用户名、密码是否正确
3. 检查MySQL端口是否为3306

```bash
# 检查MySQL状态
sudo systemctl status mysql

# 测试数据库连接
mysql -u root -p -e "SELECT 1"
```

### Q2: 前端无法访问后端API

**解决方案:**
1. 确认后端已启动（访问 http://localhost:8080/api/doc.html）
2. 检查浏览器控制台错误信息
3. 确认Vite代理配置正确（frontend/vite.config.js）

### Q3: Redis连接失败

**解决方案:**
1. 检查Redis是否已启动
   ```bash
   redis-cli ping
   # 应该返回 PONG
   ```
2. 确认Redis配置（host、port、password）正确

### Q4: npm install 失败或速度慢

**解决方案:**
使用淘宝镜像：
```bash
npm install --registry=https://registry.npmmirror.com
```

或配置永久镜像：
```bash
npm config set registry https://registry.npmmirror.com
```

### Q5: Maven下载依赖慢

**解决方案:**
配置阿里云Maven镜像，编辑 `~/.m2/settings.xml`:

```xml
<mirrors>
  <mirror>
    <id>aliyun</id>
    <mirrorOf>central</mirrorOf>
    <name>Aliyun Maven</name>
    <url>https://maven.aliyun.com/repository/public</url>
  </mirror>
</mirrors>
```

## 开发调试技巧

### 后端调试

1. **查看日志**:
   ```bash
   tail -f logs/recruitment-system.log
   ```

2. **使用IDE调试**:
   - IntelliJ IDEA: 右键 `RecruitmentApplication.java` → Debug
   - 设置断点调试

3. **使用API文档测试**:
   - 访问 http://localhost:8080/api/doc.html
   - 在线测试API接口

### 前端调试

1. **浏览器开发者工具**:
   - F12 打开开发者工具
   - Network标签查看API请求
   - Console标签查看日志

2. **Vue Devtools**:
   - 安装Chrome插件: Vue.js devtools
   - 查看组件状态和数据

## 下一步

现在您已经成功运行了系统，可以：

1. 📖 阅读 [README.md](README.md) 了解完整功能
2. 📚 查看 [docs/PROJECT_SUMMARY.md](docs/PROJECT_SUMMARY.md) 了解项目详情
3. 🚀 查看 [docs/DEPLOYMENT.md](docs/DEPLOYMENT.md) 学习生产环境部署
4. 💻 开始开发新功能或优化现有代码

## 获取帮助

- 📧 Email: contact@ai-recruitment.com
- 🐛 问题反馈: [GitHub Issues](https://github.com/splendone/TalentMind/issues)
- 📖 项目文档: [GitHub Wiki](https://github.com/splendone/TalentMind/wiki)

---

祝您使用愉快！🎉
