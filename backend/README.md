# 学习推荐书籍平台 — 后端服务

> Java 17 + Spring Boot 3.2 + MyBatis-Plus + MySQL 8 + Redis + Elasticsearch

## 快速开始

### 方式一：Docker Compose（推荐）

```bash
cd backend
docker-compose up -d
```

服务启动后：
- API: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui.html

### 方式二：本地开发

**前置条件:**
- JDK 17+
- Maven 3.8+
- MySQL 8.0
- Redis 7（可选）
- Elasticsearch 8（可选）

```bash
# 1. 初始化数据库
mysql -u root -p < sql/init.sql

# 2. 修改配置
# 编辑 src/main/resources/application-dev.yml 中的数据库连接信息

# 3. 编译运行
mvn clean package -DskipTests
java -jar target/learning-recommend-1.0.0-SNAPSHOT.jar
```

## 项目结构

```
src/main/java/com/learning/recommend/
├── config/         # 配置类（Security, Redis, CORS, Swagger, MyBatisPlus）
├── controller/     # REST 控制器
├── service/        # 业务服务
├── mapper/         # MyBatis-Plus Mapper
├── entity/         # 数据库实体
├── dto/            # 数据传输对象
│   ├── request/    # 请求 DTO
│   └── response/   # 响应 DTO
├── enums/          # 枚举
├── exception/      # 全局异常处理
└── util/           # 工具类（JWT, PDF导出, Word导出）
```

## API 接口

| 模块 | Method | Path | 说明 |
|------|--------|------|------|
| 认证 | POST | `/api/v1/auth/register` | 用户注册 |
| 认证 | POST | `/api/v1/auth/login` | 用户登录 |
| 推荐 | POST | `/api/v1/recommend` | 获取推荐资源 |
| 推荐 | GET | `/api/v1/recommend/path/{id}` | 学习路线详情 |
| 资源 | GET | `/api/v1/resource/{type}/{id}` | 资源详情 |
| 搜索 | GET | `/api/v1/search` | 全文搜索 |
| 收藏 | POST | `/api/v1/favorite` | 添加收藏 |
| 收藏 | DELETE | `/api/v1/favorite/{id}` | 取消收藏 |
| 收藏 | GET | `/api/v1/favorite/list` | 收藏列表 |
| 导出 | POST | `/api/v1/export/pdf` | 导出 PDF |
| 导出 | POST | `/api/v1/export/word` | 导出 Word |

## 技术栈

- **Spring Boot 3.2** — Web 框架
- **Spring Security + JWT** — 认证授权
- **MyBatis-Plus** — ORM
- **MySQL 8.0** — 关系型数据库
- **Redis 7** — 缓存
- **Elasticsearch 8** — 全文搜索
- **Apache POI** — Word 导出
- **iText** — PDF 导出
- **SpringDoc OpenAPI** — API 文档
