# Industrial-Development-Learning

> 我的长期软件工程、人工智能与游戏开发学习记录。
>
> 从 Java 基础和真实 MES 项目出发，逐步建立能够跨行业迁移的软件工程能力，最终具备独立解决问题与开发完整产品的能力。

**当前阶段：JavaSE 常用 API 与综合练习 + AI 理论入门**  
**最后更新：2026-12-02**

## 📌 关于仓库

这里记录个人学习代码、技术笔记、真实工作项目复盘与阶段性能力评估。Java 后端仍是软件工程主线，人工智能目前同步进行轻量的理论学习；游戏开发为长期副线，Rust / Web3 为后期可选方向。

不是以课程数量、提交次数或代码量衡量能力，而是逐步做到：

**看懂 → 会改 → 能模仿 → 独立实现 → 能验证和维护。**

## 🚀 当前学习进度

### JavaSE（主线）

目前已有 day1～day9 共 9 个 Maven 学习目录、137 个 Java 源文件及对应学习笔记。文件数量仅表示练习覆盖范围，不代表独立开发熟练度。

| 阶段 | 学习内容 | 对应笔记 |
| --- | --- | --- |
| day1 | 程序结构、变量、运算符、Scanner、分支、循环、Random、猜数字、IDEA 与 Maven 基础 | [学习记录](./JAVA/day1/record.md) |
| day2 | 数组、引用与对象、堆栈概念、null 与数组遍历 | [学习记录](./JAVA/day2/record.md) |
| day3 | 方法、重载、参数与返回值、值传递、Debug、类与对象、封装、构造方法、this | [学习记录](./JAVA/day3/record.md) |
| day4 | String、StringBuilder、字符串比较、登录重试、字符串转换 | [学习记录](./JAVA/day4/record.md) |
| day5 | ArrayList、对象集合、static、学生管理系统、removeIf 与方法引用初识 | [学习记录](./JAVA/day5/record.md) |
| day6 | 继承、super、成员访问、父子类构造方法、方法重写、package/import | [学习记录](./JAVA/day6/record.md) |
| day7 | 多态、成员访问、向上/向下转型、instanceof、抽象类与综合练习 | [学习记录](./JAVA/day7/record.md) |
| day8 | 接口、抽象类与接口的区别、类与接口的关系、引用类型形参和返回值、成员/局部/匿名内部类 | [学习记录](./JAVA/day8/record.md) |
| day9 | Math、System、Object、Arrays、Integer、类型转换、字符串数字排序、链式调用；Spring 基础概念预习 | [学习记录](./JAVA/day9/record.md) |

### 代表性练习

| 案例 | 实际练习内容 | 源码入口 |
| --- | --- | --- |
| 猜数字 | 循环、条件判断、随机数与输入 | [源码](./JAVA/day1/src/main/java/hl/caishuzi.java) |
| 评分计算 | 数组、循环与方法拆分 | [源码](./JAVA/day3/src/main/java/hw/dafen.java) |
| 控制台学生管理系统 | ArrayList、对象、菜单、添加/删除/查询/修改 | [源码](./JAVA/day5/src/main/java/StudentManage/) |
| 教师与学生 | 继承、构造方法及公共属性 | [源码](./JAVA/day6/src/main/java/TeacherAndStudent/) |
| 动物多态与抽象类 | 父类引用、重写、类型转换 | [源码](./JAVA/day7/src/main/java/) |
| 运动员与教练 | 抽象父类、多级继承、接口、构造方法与多态的组合 | [源码](./JAVA/day8/src/main/java/运动员和教练/) |
| 匿名内部类 | 将接口的匿名实现对象作为方法参数 | [源码](./JAVA/day8/src/main/java/匿名内部类的作用/) |
| 字符串数字排序 | split、Integer.parseInt、Arrays.sort、StringBuilder.append 与 toString | [源码](./JAVA/day9/src/main/java/基本类型包装类/字符串中数据排序.java) |

### 最近学习更新（2026-12-01）

day9 的最新代码与笔记重点：

- 使用 Integer.valueOf()、intValue()、Integer.parseInt()、String.valueOf() 进行包装类与字符串转换。
- 完成固定格式字符串中数字的提取、数值排序与重新拼接练习。
- 理解 append() 返回对象与链式调用的关系，仍需脱离示例复写验证。
- 已阅读并讨论 Spring Bean、构造方法注入和 @Transactional 的基本概念；目前属于预习，尚未进行独立 Spring Boot 项目或事务实验。
- 计划继续完善学生管理系统的输入校验、重复 ID 检查、异常处理与分层设计。当前版本仍有这些不足，不能视为已完成改进。

下一阶段用熟悉的学生管理系统连接 JavaSE 与后端开发，逐步练习集合、异常、SQL、JDBC、HTTP/JSON、Spring Boot 和 MyBatis。IO、多线程、Lambda/Stream 等基础内容仍保留在 JavaSE 学习路线中，按实际进度补充。

### 人工智能（理论入门）

新增 [Artificial-Intelligence/](./Artificial-Intelligence/) 学习目录。

| 阶段 | 内容 | 状态 |
| --- | --- | --- |
| 人工智能导论 Day01 | 吴恩达 AI for Everyone；初步认识 AI、生成式 AI 与监督学习 | [已开始记录](./Artificial-Intelligence/01-AI-Introduction/Day01.md) |
| 后续章节 | 目前只有占位内容 | 尚未形成有效学习记录 |

目前以理解概念为主，不急于进入模型训练和 Python 工程实践。AI 导论笔记尚未完成，不将机器学习、深度学习、LLM 或 Agent 标为已掌握。

## 🧭 当前能力状态

| 能力 | 当前状态 | 说明 |
| --- | --- | --- |
| Java 基础语法 | 已练习，待巩固 | 能结合数组、分支、循环和方法完成小练习 |
| 面向对象 | 已练习，待巩固 | 继承、多态、抽象类、接口、内部类已有案例；安全转型仍需复习 |
| 常用 API | 当前学习重点 | Math、System、Object、Arrays、包装类、字符串处理 |
| 集合与泛型 | 初步实践 | ArrayList 已用于学生管理；List/Map 等体系仍需系统学习 |
| 异常、IO、Lambda/Stream | 待系统学习 | 优先结合已有项目增加错误处理与数据处理练习 |
| Git / GitHub / IDEA / Maven | 基础实践 | 日常版本管理、项目创建、代码定位和调试 |
| SQL / PostgreSQL | 工作中接触 | 有查询、联表及 SQL 修改经验；独立编写和事务知识仍待巩固 |
| HTTP / JavaWeb | 工作中接触 | 已通过前后端联调理解请求与响应，尚待系统学习 |
| Spring Boot / MyBatis | 工作中接触、概念预习 | 认识 Controller、Service、Mapper/XML、Bean、依赖注入与事务；尚未独立实现完整后端 |
| Vue / JavaScript | AI 辅助维护入门 | 页面定位、样式修改、数据接入、本地过滤与展示控制 |
| MES 接口排查 | 现场协助实践 | 能根据流程梳理接口方向并记录问题，复杂故障仍需相关人员协助 |
| Linux / Redis / Docker | 后续补强 | 按工作需要积累基础操作；尚未系统掌握 |
| 人工智能 | 理论入门 | 已开始 AI for Everyone 学习记录 |
| 游戏开发 / Rust / Web3 | 长期方向 | 尚无对应的系统学习成果记录 |

当前能力定位：**JavaSE 入门并开始综合运用，已有真实业务维护和现场协助经验，正在向独立后端开发过渡。**

## 🏭 真实工作项目记录（9 项）

全部复盘见 [RECORDS/](./RECORDS/)。工作项目采用脱敏记录，不以 AI 辅助实现的成果冒充个人独立开发能力。

| 编号 | 项目 | 技术实践与阶段收获 |
| --- | --- | --- |
| 01 | [屏幕 UI 修改与后端数据接入](./RECORDS/项目记录1-屏幕UI修改后端数据接入.md) | 定位 Vue 页面、数据映射、浏览器 Network、前后端联调 |
| 02 | [完整数据链路实现](./RECORDS/项目记录2-完整链路实现.md) | Mapper/SQL、Service 数据处理、Controller 与前端请求 |
| 03 | [前端颜色修改与 IDEA 搜索技巧](./RECORDS/项目记录3-前端颜色修改与IDEA搜索技巧.md) | 全局搜索、页面反查、定位样式与修改验证 |
| 04 | [数据查询处理与页面自动刷新](./RECORDS/项目记录4-数据查询处理与页面自动刷新.md) | 数据来源追踪、SQL 修改、定时轮询 |
| 05 | [生产系统新增业务实体与完整链路实践](./RECORDS/项目记录5-生产系统新增业务实体与完整链路实践.md) | 分层职责、接口与实现类、Mapper XML、BigDecimal |
| 06 | [前端页面布局优化与 AI 辅助迭代](./RECORDS/项目记录6-前端页面布局优化与AI辅助迭代.md) | 视觉需求表达、AI 辅助修改、人工验收；未确认具体布局实现 |
| 07 | [业务默认单位与页面查询功能优化](./RECORDS/项目记录7-业务默认单位与页面查询功能优化.md) | 默认值、样式调整、多条件模糊查询、前端本地过滤 |
| 08 | [业务字段扩展与页面权限控制](./RECORDS/项目记录8-业务字段扩展与页面权限控制.md) | 字段写入链路、页面权限、前端展示控制与后端授权的区别 |
| 09 | [产线接口流程排查与 MES 异常定位学习](./RECORDS/项目记录9-产线接口流程排查与MES异常定位学习.md) | 现场问题接收、业务流程与接口方向梳理、协助定位和记录；具体异常由责任人员处理 |

这 9 项实践形成了从页面维护、完整数据链路、业务功能与权限，到现场接口排查的经验积累。

已经能够在辅助下理解以下常见结构：

```text
Vue 页面 → JavaScript API → HTTP 请求
                             ↓
                         Controller
                             ↓
                    Service / ServiceImpl
                             ↓
                     Mapper / Mapper.xml
                             ↓
                          数据库
```

后续重点是逐步减少对整段 AI 生成代码的依赖，能够独立编写、测试与排查这条链路，而不只是知道各层的名字。

## 🎯 下一阶段任务

以当前 JavaSE 进度为起点，不因接触新框架而跳过基础。

- [ ] 巩固包装类、字符串转换、方法返回类型与链式调用。
- [ ] 继续集合与泛型、异常处理、IO、Lambda/Stream 和多线程基础。
- [ ] 完善学生管理系统：输入校验、重复 ID、查询反馈、代码分层。
- [ ] 系统学习 SQL / PostgreSQL，独立完成 CRUD、条件查询、联表、事务；通过基础 JDBC 理解连接数据库的过程。
- [ ] 学习 HTTP、JSON、JavaWeb 与 Maven 依赖管理。
- [ ] 通过 Spring Boot 与 MyBatis 将学生管理练习扩展为后端接口，并验证数据库读写与事务。
- [ ] 按实际需求逐步补充 Redis、Linux、Docker、前端与部署知识。

阶段验收：能够借助文档、IDE 和 AI 评审，自己完成简单的查询与保存接口，说明请求如何进入后端、对象如何协作、SQL 如何执行、错误如何反馈或回滚。

以上均为学习目标，不代表已经完成或承诺固定完成日期。

## 🛣️ 长期学习路线（保留原有方向）

### 1. 软件工程主线

```text
JavaSE
  → SQL / PostgreSQL
  → HTTP / JavaWeb 基础
  → Spring Boot / Spring MVC
  → MyBatis
  → 独立后端业务功能
  → Redis / Linux / Docker / 前端及部署补强
  → 独立开发完整产品
```

Git、Maven、IDEA、日志与调试贯穿整个过程。学习以独立完成企业业务系统为第一阶段目标，不提前堆叠复杂微服务与架构技术。

### 2. Python 与 AI 基础

当前可同步轻量学习 AI 理论，正式编程实践仍在软件工程基础稳定后逐步深入。

```text
AI 导论 → Python → NumPy / Pandas
  → 数据分析与 SQL
  → Machine Learning / Scikit-Learn
  → 时间序列与异常检测
  → PyTorch / Deep Learning
```

重点逐步覆盖数据预处理、特征工程、分类、回归、聚类、模型评估，以及 Token、Embedding、Transformer、Attention 等现代 AI 基础概念。

### 3. LLM 与 AI 应用工程

```text
LLM → Embedding → 向量数据库 → RAG
  → Tool Calling → Agent → MCP
```

目标是将 AI 与真实业务、数据库、权限及软件系统结合，而不仅是调用模型 API。

### 4. 游戏开发副线

后续在 Godot（独立游戏、快速原型）与 Unity（商业游戏开发、C#）之间择一学习，不同时开启两个引擎。长期探索 AI 与游戏的结合，例如游戏智能体、强化学习、AI NPC 或动态剧情；目前不作为已完成项目。

### 5. Rust / Web3（长期可选）

在软件工程与 AI 基础稳定之后，再根据实际兴趣和机会评估 Rust、系统编程、高性能服务、Web3 等方向，不影响当前主线。

## 📂 当前仓库结构

```text
Industrial-Development-Learning/
├── JAVA/
│   ├── day1/ ... day9/
│   │   ├── pom.xml
│   │   ├── record.md
│   │   └── src/main/java/
├── Artificial-Intelligence/
│   ├── 01-AI-Introduction/
│   │   └── Day01.md
│   └── 02-/
│       └── 1.md
├── RECORDS/
│   └── 项目记录1～9（Markdown）
├── .gitignore
└── README.md
```

目录以实际提交为准；02- 目前是占位目录，day1 内的 PostgreSQL 练习文件目前为空，不作为 SQL 学习完成的证据。未来 SQL、JavaWeb、Spring Boot、Python 等正式学习时再创建对应目录，不提前堆空项目。

## 🤖 AI 协作与学习方法

使用 Codex 等工具辅助理解项目、定位代码、解释报错、实现功能与审查修改。AI 可以提高效率，但生成代码可运行并不等于设计合理、质量可靠或本人已经掌握。

```text
学习：听懂 → 跟写 → 独立复写 → 调试 → 小练习 → 复盘
工作：理解需求 → 梳理链路 → AI 辅助 → 检查 Diff
      → 业务验证 → Code Review → 记录真实收获与不足
```

复盘时明确本人实际完成的内容、AI/同事的协助、验证结果和仍需补强的能力。不为了追求代码数量而跳过理解，不因热门技术频繁改换方向。

## 🔐 仓库说明

本仓库仅用于个人学习、技术验证和脱敏后的项目复盘。不得公开公司生产源码、真实业务数据、内部网络地址、具体接口地址、账号密码、API Key、服务器凭据或敏感业务规则。

---

> **先看懂，再会改；先会改，再模仿；先模仿，再独立。**
>
> 技术路线会变化，但持续学习、真实实践和独立解决问题的目标不会变。
