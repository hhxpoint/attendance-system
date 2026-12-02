# 职工考勤管理系统

> Spring Boot + MyBatis-Plus + MySQL 的企业考勤管理系统，包含登录、部门/员工管理、上下班打卡、考勤统计、请假审批、公告与操作日志，前端使用原生 HTML/CSS/JS，开箱可运行。

![Java](https://img.shields.io/badge/Java-8-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.18-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-2F6B5F)

---

## 界面预览

![登录页](docs/screenshots/login.png)

---

## 功能清单

- **登录 / 退出**：MD5 密码校验、会话拦截器、角色权限
- **部门管理**：部门增删改查、负责人/联系方式
- **员工管理**：员工列表、新增/编辑、部门归属、角色
- **考勤打卡**：上班打卡、下班打卡、今日状态
- **考勤记录**：个人记录、部门记录、月度统计、部门统计、补卡
- **请假管理**：请假申请、审批、撤销、待审批列表
- **公告管理**：公告发布、编辑、删除、置顶
- **操作日志**：后台操作记录查询
- **仪表盘**：今日出勤、部门人数、待审批等汇总

---

## 技术栈

| 层次 | 技术 |
|---|---|
| 后端 | Java 8、Spring Boot 2.7.18、Spring MVC |
| 持久层 | MyBatis-Plus 3.5.3.1、MySQL 8、Druid 连接池 |
| 工具 | Lombok、FastJSON2、Apache Commons Lang3 |
| 前端 | 原生 HTML5 / CSS3 / JavaScript（无构建步骤） |
| 数据库 | MySQL 8，`sql/init.sql` 一键初始化 |

---

## 系统架构

```mermaid
flowchart LR
  U[浏览器<br/>login.html / index.html] -->|HTTP / JSON| C[Spring MVC Controller]
  C --> I[LoginInterceptor]
  I --> S[Service]
  S --> M[MyBatis-Plus Mapper]
  M --> DB[(MySQL 8)]
  S --> L[操作日志]
```

代码分层：

```text
src/main/java/com/attendance/
├── controller/      # REST 接口
├── service/         # 业务接口与实现
├── dao/             # MyBatis-Plus Mapper
├── model/           # 实体类
├── config/          # MyBatis-Plus、CORS、拦截器
├── filter/          # 登录拦截、跨域
└── util/            # MD5、日期、统一返回
src/main/resources/
├── application.yml
└── static/          # 登录页、后台单页、CSS/JS
sql/init.sql         # 建库、建表、演示数据
```

---

## 快速开始

### 环境要求

- JDK **8+**（Spring Boot 2.7 也兼容 JDK 17）
- Maven **3.6+**
- MySQL **8.0+**

### 1. 初始化数据库

```bash
mysql -u root -p < sql/init.sql
```

脚本会创建 `attendance_system` 数据库、6 张表，并写入匿名化的演示数据（管理员/员工账号密码均为 `123456`）。

### 2. 配置数据库连接

默认配置在 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/attendance_system?...
    username: root
    password: ${DB_PASSWORD:change_me}
```

推荐通过环境变量注入：

```bash
# Windows PowerShell
$env:DB_PASSWORD="你的MySQL密码"
# macOS / Linux
export DB_PASSWORD="你的MySQL密码"
```

### 3. 启动

```bash
mvn spring-boot:run
```

访问：

- 登录页：<http://localhost:8081/attendance/login.html>
- 管理后台：<http://localhost:8081/attendance/index.html>

### 4. 演示账号

| 用户名 | 密码 | 角色 |
|---|---|---|
| `admin` | `123456` | 系统管理员 |
| `zhangwei` | `123456` | 技术总监 |
| `liqiang` | `123456` | 市场经理 |
| `wangfang` | `123456` | 高级开发工程师 |
| `zhaomin` | `123456` | 人事主管 |
| `chenchen` | `123456` | 财务主管 |

> 演示数据中的姓名、手机号、邮箱均为虚构占位；上线前请替换。

---

## 构建与测试

```bash
# 编译
mvn -DskipTests package

# 单元测试（MD5 工具）
mvn test

# 运行 jar
java -jar target/attendance-system-1.0.0.jar
```

已提供 `src/test/java/com/attendance/util/MD5UtilTest.java`，覆盖：

- 空字符串
- `123456` 的 MD5 值
- 密码校验通过/失败

> 本仓库在离线环境整理；若本机没有 Maven，请先安装 Maven 或使用 IDEA 自带 Maven。

### 手工验收清单

- [ ] 登录页可加载，错误密码有提示
- [ ] 管理员登录后仪表盘数据正常
- [ ] 部门新增/编辑/删除
- [ ] 员工新增/编辑/按部门筛选
- [ ] 上班打卡、下班打卡、今日状态
- [ ] 考勤列表、月度统计、部门统计
- [ ] 请假申请、审批、撤销
- [ ] 公告发布/置顶/删除
- [ ] 操作日志可查询

---

## 数据库表

| 表 | 说明 |
|---|---|
| `department` | 部门 |
| `user` | 用户/员工 |
| `attendance` | 每日考勤记录 |
| `leave_apply` | 请假申请 |
| `announcement` | 公告 |
| `sys_log` | 操作日志 |

完整字段与索引见 [`sql/init.sql`](sql/init.sql)。

---

## 安全说明

- 演示数据已匿名化；不要直接用于生产。
- 数据库密码通过 `DB_PASSWORD` 环境变量注入；仓库不包含真实密码。
- 生产环境请改用 BCrypt 等强哈希，不要继续使用 MD5。
- 建议限制 CORS 来源、开启 HTTPS、增加登录失败限流。

---

<!-- project-chart:start -->

## Project Composition

<a href="assets/project-composition.svg"><img src="assets/project-composition.svg" alt="File type composition of hhxpoint/attendance-system" width="100%"></a>

<sub>52 files by type · snapshot 2026-12-02</sub>
<!-- project-chart:end -->

## License

MIT License，详见 [LICENSE](LICENSE)。

