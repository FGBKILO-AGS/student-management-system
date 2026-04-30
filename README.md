# 基于 Spring Boot 的学生信息管理系统

## 项目介绍

基于 Spring Boot 3.x + Thymeleaf + MyBatis 的学生信息管理系统，采用 MVC 三层架构，支持 **管理员**、**教师**、**学生** 三种角色，系统功能齐全，代码简洁易懂。

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 3.4.13 |
| 持久层 | MyBatis 3.0.4 |
| 模板引擎 | Thymeleaf |
| 数据库 | MySQL 8.x |
| 连接池 | Druid 1.2.24 |
| 前端 | Bootstrap 5 + jQuery + Thymeleaf |
| 构建工具 | Maven |
| 开发语言 | Java 17 |

## 项目结构

```
student-management/
├── pom.xml                          # Maven 配置
├── schema.sql                       # 数据库初始化脚本
└── src/main/
    ├── java/com/zby/demo/
    │   ├── StudentApplication.java  # 启动类
    │   ├── config/                  # 配置类（过滤器注册）
    │   ├── controller/
    │   │   ├── LoginController.java # 登录/注册控制器
    │   │   ├── back/                # 后台管理控制器
    │   │   │   ├── BackController.java
    │   │   │   ├── ClassController.java
    │   │   │   ├── CourseController.java
    │   │   │   ├── StudentController.java
    │   │   │   └── TeacherController.java
    │   │   └── front/               # 前台用户控制器
    │   │       ├── FrontController.java
    │   │       ├── StuController.java
    │   │       └── TeaController.java
    │   ├── dao/                     # 数据访问层（MyBatis Mapper 接口）
    │   ├── entity/                  # 实体类
    │   └── filter/                  # 登录过滤器
    └── resources/
        ├── application.yml          # 应用配置
        ├── mapper/                  # MyBatis XML 映射文件
        ├── static/                  # 静态资源（CSS/JS/图片）
        └── templates/               # Thymeleaf 模板页面
            ├── back/                # 后台管理页面
            └── front/               # 前台用户页面
```

## 功能模块

### 管理员端

| 模块 | 功能说明 |
|------|----------|
| 公告管理 | 发布、编辑、删除系统公告 |
| 课程管理 | 课程的增删改查，查看选课详情，导入课程（Excel） |
| 学生管理 | 学生的增删改查，查看选课详情，导入学生（Excel） |
| 教师管理 | 教师的增删改查，分配授课课程，导入教师（Excel） |
| 班级管理 | 班级的增删改查 |
| 帮助文档 | 课程/学生/教师 Excel 导入说明 |

### 教师端

| 模块 | 功能说明 |
|------|----------|
| 课程信息 | 查看个人授课课程列表 |
| 成绩录入 | 录入/修改学生成绩（平时成绩、考试成绩，自动计算总评） |
| 个人信息 | 查看和修改个人资料 |

### 学生端

| 模块 | 功能说明 |
|------|----------|
| 在线选课 | 浏览可选课程并进行选课/退课 |
| 成绩查询 | 查看已选课程的成绩信息 |
| 个人信息 | 查看和修改个人资料 |

## 快速开始

### 环境要求

- JDK 17+
- MySQL 8.x
- Maven 3.6+

### 1. 创建数据库

```bash
mysql -u root -p -e "CREATE DATABASE student_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
```

### 2. 导入数据表和测试数据

```bash
mysql -u root -p student_management < schema.sql
```

### 3. 修改数据库配置

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_management?useUnicode=true&characterEncoding=UTF-8&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: "root"
    password: "123456"
```

### 4. 编译并运行

```bash
mvn clean install -DskipTests
mvn spring-boot:run
```

### 5. 访问系统

浏览器打开：http://localhost:8080/studentmanage

## 测试账号

| 角色 | 账号 | 密码 |
|------|------|------|
| 管理员 | admin | admin123 |
| 教师 | t001 | zutt001 |
| 教师 | t002 | zutt002 |
| 学生 | s001 | zuts001 |
| 学生 | s002 | zuts002 |
| 学生 | s003 | zuts003 |

## 功能截图

### 登录页面
![登录](image/01.%20登录.jpg)

### 管理员端
| | |
|---|---|
| ![公告列表](image/03.%20管理员-公告列表.jpg) | ![课程列表](image/04.%20管理员-课程管理-课程列表.jpg) |
| ![学生列表](image/06.%20管理员-学生管理-学生列表.jpg) | ![教师管理](image/08.%20管理员-教师管理.jpg) |
| ![班级管理](image/09.%20管理员-班级管理.jpg) | ![选课详情](image/05.%20管理员-课程管理-课程选报详情.jpg) |

### 学生端
| | |
|---|---|
| ![学生首页](image/13.%20学生-首页.jpg) | ![在线选课](image/14.%20学生-选课.jpg) |
| ![成绩查询](image/15.%20学生-成绩信息.jpg) | ![个人信息](image/16.%20学生-个人信息.jpg) |

### 教师端
| | |
|---|---|
| ![课程信息](image/17.%20教师-课程信息.jpg) | ![成绩录入](image/18.%20教师-成绩录入.jpg) |
