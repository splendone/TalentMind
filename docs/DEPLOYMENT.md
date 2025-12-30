# AI智能招聘系统部署指南

## 环境准备

### 系统要求
- 操作系统: Linux/Windows/MacOS
- JDK: 11+
- Node.js: 16+
- MySQL: 8.0+
- Redis: 6.0+
- Maven: 3.6+

## 数据库初始化

### 1. 创建数据库

```sql
CREATE DATABASE recruitment_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 执行SQL脚本

```bash
mysql -u root -p recruitment_system < docs/database_design.sql
```

### 3. 验证数据库

```sql
USE recruitment_system;
SHOW TABLES;
```

应该看到所有表已创建成功。

## 后端部署

### 1. 配置文件修改

编辑 `backend/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/recruitment_system
    username: your_mysql_username
    password: your_mysql_password
  redis:
    host: localhost
    port: 6379
    password: your_redis_password  # 如果有密码

ai:
  resume-parser:
    api-key: your-resume-parser-api-key
  chatgpt:
    api-key: your-openai-api-key
```

### 2. 编译打包

```bash
cd backend
mvn clean package -DskipTests
```

### 3. 运行应用

#### 开发环境
```bash
mvn spring-boot:run
```

#### 生产环境
```bash
java -jar target/ai-recruitment-backend-1.0.0.jar
```

#### 后台运行（Linux）
```bash
nohup java -jar target/ai-recruitment-backend-1.0.0.jar > app.log 2>&1 &
```

### 4. 验证后端服务

访问: http://localhost:8080/api/doc.html

查看API文档，确认服务正常运行。

## 前端部署

### 1. 安装依赖

```bash
cd frontend
npm install
```

如果遇到网络问题，可以使用淘宝镜像:

```bash
npm install --registry=https://registry.npmmirror.com
```

### 2. 开发环境运行

```bash
npm run dev
```

访问: http://localhost:5173

### 3. 生产环境构建

```bash
npm run build
```

构建产物在 `frontend/dist` 目录。

### 4. 使用Nginx部署前端

#### 安装Nginx

Ubuntu/Debian:
```bash
sudo apt-get update
sudo apt-get install nginx
```

CentOS/RHEL:
```bash
sudo yum install nginx
```

#### 配置Nginx

创建配置文件 `/etc/nginx/conf.d/recruitment.conf`:

```nginx
server {
    listen 80;
    server_name your-domain.com;  # 替换为你的域名

    # 前端静态文件
    location / {
        root /var/www/recruitment/frontend/dist;
        try_files $uri $uri/ /index.html;
    }

    # 后端API代理
    location /api/ {
        proxy_pass http://localhost:8080/api/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }

    # 文件上传大小限制
    client_max_body_size 20M;
}
```

#### 复制前端文件

```bash
sudo mkdir -p /var/www/recruitment/frontend
sudo cp -r frontend/dist /var/www/recruitment/frontend/
```

#### 重启Nginx

```bash
sudo nginx -t  # 测试配置
sudo systemctl restart nginx
```

## Docker部署（可选）

### 1. 后端Dockerfile

创建 `backend/Dockerfile`:

```dockerfile
FROM openjdk:11-jre-slim
WORKDIR /app
COPY target/ai-recruitment-backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### 2. 前端Dockerfile

创建 `frontend/Dockerfile`:

```dockerfile
FROM node:16-alpine as build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=build /app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

### 3. Docker Compose

创建 `docker-compose.yml`:

```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: root123
      MYSQL_DATABASE: recruitment_system
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql
      - ./docs/database_design.sql:/docker-entrypoint-initdb.d/init.sql

  redis:
    image: redis:6.0-alpine
    ports:
      - "6379:6379"

  backend:
    build: ./backend
    ports:
      - "8080:8080"
    depends_on:
      - mysql
      - redis
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/recruitment_system
      SPRING_REDIS_HOST: redis

  frontend:
    build: ./frontend
    ports:
      - "80:80"
    depends_on:
      - backend

volumes:
  mysql_data:
```

### 4. 启动服务

```bash
docker-compose up -d
```

## 系统监控

### 1. 查看后端日志

```bash
tail -f logs/recruitment-system.log
```

### 2. 查看Druid监控

访问: http://localhost:8080/api/druid/

用户名: admin
密码: admin123

### 3. 性能监控

可以集成Spring Boot Actuator进行系统监控。

## 常见问题

### 1. 数据库连接失败
- 检查MySQL服务是否启动
- 确认数据库连接信息正确
- 检查防火墙设置

### 2. Redis连接失败
- 检查Redis服务是否启动
- 确认Redis配置正确

### 3. 前端无法访问后端API
- 检查后端服务是否正常运行
- 确认跨域配置正确
- 检查Nginx代理配置

### 4. 文件上传失败
- 检查上传目录权限
- 确认文件大小限制配置

## 安全建议

1. **修改默认密码**: 修改数据库、Redis等默认密码
2. **使用HTTPS**: 生产环境建议配置SSL证书
3. **API密钥保护**: 不要将AI API密钥提交到版本控制
4. **定期备份**: 定期备份数据库数据
5. **日志管理**: 设置日志轮转，避免磁盘占满

## 性能优化

1. **数据库索引**: 确保关键字段已建立索引
2. **Redis缓存**: 合理使用缓存减少数据库查询
3. **静态资源CDN**: 前端静态资源使用CDN加速
4. **数据库连接池**: 调整数据库连接池参数
5. **JVM参数**: 根据服务器配置调整JVM参数

## 维护建议

1. 定期更新依赖包
2. 监控系统性能
3. 定期清理日志文件
4. 数据库定期优化
5. 定期安全扫描

## 联系支持

如有问题，请联系技术支持:
- Email: contact@ai-recruitment.com
- GitHub: https://github.com/yourusername/ai-recruitment-system
