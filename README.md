## 无人机信息管理（Spring Boot 2.2 + MyBatis + Shiro + Thymeleaf）

### 技术栈
- Spring Boot 2.2.x / Spring Framework 5.2.x
- Java 8
- MyBatis 3.5.x（通过 `mybatis-spring-boot-starter`）
- Apache Shiro 1.7
- Druid 1.2.x
- Thymeleaf 3.0.x + Bootstrap 3.3.7（CDN）
- 支持 SQLite / MySQL，默认 SQLite

### 运行方式（SQLite，默认）
1. 进入项目根目录（本项目）。
2. 执行：

```bash
mvn spring-boot:run
```

3. 打开浏览器访问：`http://localhost:8081/login`（登录页；根路径 `/` 会跳转到无人机列表）
4. 登录账号：
   - `admin / 123456`
   - `user / 123456`

SQLite 数据库文件默认在 `./data/uav.db`（首次启动自动创建 `data/` 目录）。

### 切换到 MySQL
1. 创建数据库：
   - 库名：`uav_manager`
2. 修改 `src/main/resources/application-mysql.yml` 中的连接信息（地址/账号/密码）。
3. 启动时指定 profile：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

### 功能说明
- **无人机信息管理**：新增 / 查询（搜索）/ 修改 / 删除
- **AI 自动生成属性（模拟）**：新增或编辑时，如果 `model/brand/status` 为空，会在服务层自动随机生成默认值
- **列表倒序**：按 `created_at` 倒序，最新在前
- **复制按钮**：列表每行“复制”会把该行数据写入浏览器 `localStorage`，并跳转到新增页自动回填（纯前端实现，不走后端）
- **请求拦截器**：在 `com.cursor.uavmanager.interceptor` 下，打印请求 URL/方法/参数

