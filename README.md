
# 学生成绩分析系统

一个简洁的学生成绩分析系统，采用前后端分离架构。

## 技术栈

**后端**
- Spring Boot 3.2.0
- MyBatis-Plus 3.5.5
- MySQL 8.0
- Java 17

**前端**
- Vue 3
- Vite 5
- Element Plus
- ECharts 5

## 项目结构

```
GradeAnalysisSystem/
├── backend/           # Spring Boot后端
│   ├── src/
│   │   └── main/
│   │       ├── java/com/grade/
│   │       │   ├── common/     # 通用类
│   │       │   ├── controller/  # 控制器
│   │       │   ├── dto/         # 数据传输对象
│   │       │   ├── entity/     # 实体类
│   │       │   ├── mapper/      # Mapper接口
│   │       │   └── service/     # 服务层
│   │       └── resources/
│   │           └── application.yml
│   └── pom.xml
│
├── grade-vue/        # Vue3前端
│   ├── src/
│   │   ├── api/      # API接口
│   │   ├── router/    # 路由配置
│   │   ├── utils/     # 工具类
│   │   └── views/     # 页面组件
│   ├── package.json
│   └── vite.config.js
│
└── doc/
    ├── grade_analysis_system.sql  # 数据库脚本
    └── 项目设计报告.md
```

## 运行效果图展示

![输入图片说明](doc/image0.png)

![输入图片说明](doc/image.png)



![输入图片说明](doc/image1.png)


![输入图片说明](doc/image2.png)

![输入图片说明](doc/image3.png)

## 快速启动


### 1. 数据库部署

```bash
mysql -u root -p < doc/grade_analysis_system.sql
```

### 2. 后端启动

```bash
cd backend
mvn clean package
java -jar target/grade-analysis-system-1.0.0.jar
```

或使用IDE直接运行 `GradeApplication.java`

### 3. 前端启动

```bash
cd grade-vue
npm install
npm run dev
```

访问 http://localhost:5173

## 默认账号

| 用户名 | 密码 | 角色 |
|--------|------|------|
| admin | 123456 | 管理员 |
| teacher1 | 123456 | 教师 |
| student1 | 123456 | 学生 |
| parent1 | 123456 | 家长 |

## 功能模块

- **登录注册**：简洁的用户名密码登录
- **学生管理**：学生信息的增删改查
- **教师管理**：教师信息的增删改查
- **成绩管理**：成绩录入、查询、修改
- **成绩分析**：个人分析、班级分析、数据大屏
- **家长绑定**：家长申请绑定学生，管理员审核
- **公告管理**：发布、查看公告

## 注意事项

- 首次使用请先执行数据库脚本
- 后端端口默认8080，前端端口默认5173
- 前端已配置API代理到后端，无需跨域配置
