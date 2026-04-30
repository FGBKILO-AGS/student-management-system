# 学生信息管理系统

一个基于 Spring Boot 3.x + Thymeleaf + MyBatis 的学生信息管理系统，支持管理员、教师、学生三种角色，功能完整，代码规范，适合作为 Java Web 学习项目或课程设计。

---

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 3.4.13 |
| 模板引擎 | Thymeleaf |
| ORM 框架 | MyBatis 3.0.4 |
| 数据库连接池 | Druid 1.2.24 |
| 数据库 | MySQL 8.x |
| 前端框架 | Bootstrap 5 + jQuery |
| 构建工具 | Maven 3.13.0 |
| JDK 版本 | Java 17 |

---

## 功能模块

### 管理员
- 班级管理（增删改查）
- 学生管理（增删改查、重置密码）
- 教师管理（增删改查）
- 课程管理（增删改查）
- 选课信息查看

### 教师
- 查看授课课程信息
- 成绩录入（支持多次录入、自动计算总分）
- 个人信息修改
- 密码修改（需验证旧密码）

### 学生
- 在线选课 / 退课
- 查看成绩
- 个人信息修改
- 密码修改（需验证旧密码）
- 退出登录

---

## 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/FGBKILO-AGS/student-management-system.git
cd student-management-system
```

### 2. 创建数据库

```bash
mysql -u root -p
```

```sql
CREATE DATABASE student_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE student_management;
SOURCE schema.sql;
```

### 3. 配置数据库连接

编辑 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_management?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&useSSL=false
    username: root
    password: your_password
```

### 4. 编译运行

```bash
mvn clean compile
mvn spring-boot:run
```

### 5. 访问系统

打开浏览器访问：`http://localhost:8080/studentmanage`

---

## 默认账号

| 角色 | 账号 | 密码 |
|------|------|------|
| 管理员 | admin | admin123 |
| 教师 | t001 | zutt001 |
| 教师 | t002 | zutt002 |
| 学生 | s001 | zuts001 |
| 学生 | s002 | zuts002 |
| 学生 | s003 | zuts003 |

---

## 项目结构

```
student-management/
├── src/main/java/com/zby/demo/
│   ├── StudentApplication.java          # 启动类
│   ├── config/                          # 配置类
│   ├── controller/
│   │   ├── LoginController.java         # 登录/注册/退出
│   │   ├── back/                        # 管理员后台控制器
│   │   │   ├── BackController.java
│   │   │   ├── ClassController.java
│   │   │   ├── StudentController.java
│   │   │   ├── TeacherController.java
│   │   │   └── CourseController.java
│   │   └── front/                       # 教师/学生前端控制器
│   │       ├── FrontController.java
│   │       ├── TeaController.java
│   │       └── StuController.java
│   ├── dao/                             # 数据访问层
│   ├── entity/                          # 实体类
│   └── filter/                          # 登录过滤器
├── src/main/resources/
│   ├── application.yml                  # 应用配置
│   ├── mapper/                          # MyBatis XML 映射文件
│   ├── templates/                       # Thymeleaf 页面模板
│   │   ├── login.html                   # 登录页
│   │   ├── index.html                   # 首页
│   │   ├── admin-login.html             # 管理员登录
│   │   ├── register.html                # 注册页
│   │   ├── back/                        # 后台管理页面
│   │   └── front/                       # 教师/学生页面
│   │       ├── teacher/                 # 教师端页面
│   │       └── student/                 # 学生端页面
│   └── static/                          # 静态资源
│       ├── css/
│       └── js/
├── pom.xml                              # Maven 配置
└── schema.sql                           # 数据库脚本
```

---

## 核心特性

- **权限控制**：基于 Session + Filter 的登录认证，支持角色隔离
- **数据安全**：Thymeleaf 自动转义，防止 XSS 攻击；参数化查询防止 SQL 注入
- **输入校验**：前端 + 后端双重校验，空值、格式错误均有友好提示
- **密码安全**：修改密码需验证旧密码，防止未授权修改
- **主题统一**：基于 Bootstrap 5 的响应式布局，各模块 UI 风格一致
- **成绩计算**：自动计算总分，支持多次录入更新

---

## 版本历史

| 版本 | 日期 | 说明 |
|------|------|------|
| v2.0 | 2026-04 | 升级至 Spring Boot 3.4.13 + JDK 17，修复教师页面 SQL 错误 |
| v1.0 | 2024-09 | 初始版本，基于 Spring Boot 2.4.1 + JDK 1.8 |

---

## 许可证

MIT License

---

## 致谢

本项目适合 Java Web 初学者学习 Spring Boot + MyBatis + Thymeleaf 技术栈，也可作为高校课程设计或毕业设计参考。
