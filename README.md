# Java Full-Stack Intern Demo

这是一个专门按你给的 JD 缩小出来的教学项目：它不是复杂业务系统，而是一个最小可运行的 `Spring Boot + JavaScript` 示例，帮助你把岗位里提到的技术词汇和真实代码一一对应起来。

## 这个项目做了什么

项目模拟了一个“问题跟踪板”：

- 前端页面可以录入一个问题
- 页面会调用后端 REST API 保存数据
- 后端用 Java 写控制器、业务逻辑和数据模型
- 你可以把问题状态从 `OPEN` 改成 `FIXED`
- 测试会验证接口是否正常

## 它如何对应 JD 里的技术技能

### 1. Java

这些文件就是 Java 代码：

- `src/main/java/com/example/internskilldemo/model/Issue.java`
- `src/main/java/com/example/internskilldemo/service/IssueService.java`
- `src/main/java/com/example/internskilldemo/controller/IssueController.java`

你会看到：

- 类（class）怎么定义
- 字段、方法、枚举怎么写
- 业务逻辑怎么从 Controller 拆到 Service

### 2. Spring Boot

入口文件是：

- `src/main/java/com/example/internskilldemo/InternSkillDemoApplication.java`

Spring Boot 帮你做了三件关键事：

- 自动启动 Web 服务器
- 自动把 HTTP 请求映射到 Java 方法
- 自动把 Java 对象转成 JSON 返回给前端

### 3. RESTful APIs

REST 接口在这里：

- `GET /api/issues`
- `POST /api/issues`
- `PATCH /api/issues/{id}/status`
- `GET /api/skills`

对应文件：

- `src/main/java/com/example/internskilldemo/controller/IssueController.java`

这就是 JD 里说的 “Java, Spring Boot, RESTful APIs” 的核心组合。

### 4. JavaScript 前端

前端文件在：

- `src/main/resources/static/index.html`
- `src/main/resources/static/app.js`
- `src/main/resources/static/styles.css`

这里你会看到：

- 表单提交
- `fetch()` 调后端 API
- 把接口返回的 JSON 渲染到页面
- 点击按钮后更新页面状态

这部分就是 JD 里提到的前端技术基础。这里我先故意不用 React，让你先理解“浏览器 JS 如何和 Java 后端通信”。等你看懂这个，再学 React 会快很多。

### 5. Testing

测试文件：

- `src/test/java/com/example/internskilldemo/IssueControllerTest.java`

它演示了：

- 如何测试接口创建数据
- 如何测试接口更新状态
- 如何测试接口返回固定配置数据

这对应 JD 里的：

- `Testing designed software`
- `Debugging and fixing code`

### 6. DevOps / Git / Jenkins / Docker

示例文件：

- `Dockerfile`
- `Jenkinsfile`

这些文件让你知道：

- Docker 是如何把应用打成镜像的
- Jenkins 通常如何执行测试、打包和构建镜像

它们不是项目核心逻辑，但能帮助你理解 JD 里的 DevOps 关键词。

## 项目结构

```text
src
├─ main
│  ├─ java/com/example/internskilldemo
│  │  ├─ controller
│  │  ├─ dto
│  │  ├─ model
│  │  └─ service
│  └─ resources
│     └─ static
└─ test
   └─ java/com/example/internskilldemo
```

## 本地运行方式

你本机需要先安装：

- JDK 17
- Maven 3.9+

然后在项目根目录运行：

```bash
mvn spring-boot:run
```

启动后打开：

```text
http://localhost:8080
```

## 你可以重点看什么

如果你是第一次接触 Java Web，建议按这个顺序读：

1. `InternSkillDemoApplication.java`
2. `IssueController.java`
3. `IssueService.java`
4. `Issue.java` 和 `IssueStatus.java`
5. `index.html`
6. `app.js`
7. `IssueControllerTest.java`

## 目前这个环境的限制

我已经把项目代码搭好了，但当前这个终端环境里 `java` 和 `mvn` 都不在 PATH 里，所以我不能在这里直接替你跑起来验证。

如果你装好 JDK 和 Maven，再执行下面两个命令就能验证：

```bash
mvn test
mvn spring-boot:run
```

## 下一步怎么学最有效

建议你按这个顺序扩展：

1. 给 `Issue` 增加 `priority` 字段
2. 增加删除接口 `DELETE /api/issues/{id}`
3. 把内存存储改成 MySQL
4. 再把前端换成 React

这样就会非常接近这类 Java 实习岗位真正会让你做的事情。

