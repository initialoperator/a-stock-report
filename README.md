# A股市场报告生成系统

## 项目简介

本项目是一个基于Scala的A股市场报告生成系统，每小时自动抓取A股市场数据，并生成美观的HTML报告。系统使用Docker容器化运行，确保环境一致性和部署简便性。

## 功能特点

- **定时抓取**：每小时自动执行数据抓取任务
- **数据来源**：使用新浪财经API获取市场数据
- **报告内容**：包含市场概览、涨幅榜、跌幅榜和成交额榜
- **美观界面**：使用Bootstrap CSS框架，生成美观的HTML报告
- **容器化运行**：使用Docker构建和运行，环境一致性好

## 技术栈

- **后端语言**：Scala 2.13.10
- **构建工具**：sbt
- **HTTP客户端**：sttp
- **JSON处理**：play-json
- **模板引擎**：Handlebars
- **定时任务**：cron4s + cats-effect
- **日志**：logback + scala-logging
- **容器化**：Docker

## 项目结构

```
a-stock-report/
├── src/
│   ├── main/
│   │   ├── scala/com/astock/report/
│   │   │   ├── crawler/      # 数据抓取模块
│   │   │   ├── processor/    # 数据处理模块
│   │   │   ├── renderer/     # 报告生成模块
│   │   │   ├── scheduler/    # 定时任务模块
│   │   │   └── model/        # 数据模型
│   │   └── resources/
│   │       └── templates/    # HTML模板
├── build.sbt                 # sbt构建配置
├── Dockerfile                # Docker构建文件
├── docker-compose.yml        # Docker Compose配置
└── README.md                 # 项目说明文档
```

## 安装和运行

### 前提条件

- 安装Docker
- 安装Docker Compose（可选）

### 方法一：使用Docker Compose运行

1. 进入项目目录
   ```bash
   cd a-stock-report
   ```

2. 构建并运行容器
   ```bash
   docker-compose up --build -d
   ```

### 方法二：使用Docker命令运行

1. 进入项目目录
   ```bash
   cd a-stock-report
   ```

2. 构建镜像
   ```bash
   docker build -t a-stock-report .
   ```

3. 运行容器
   ```bash
   docker run -d -v ./reports:/app/reports --name a-stock-report a-stock-report
   ```

## 查看报告

- 报告将生成在 `a-stock-report/reports/` 目录下
- 文件名格式：`stock_report_${timestamp}.html`
- 使用浏览器打开报告文件即可查看

## 报告内容

1. **市场概览**：上证指数、深证成指、创业板指的指数、涨跌额、涨跌幅、成交量和成交额
2. **涨幅榜**：涨幅前10的个股
3. **跌幅榜**：跌幅前10的个股
4. **成交额榜**：成交额前10的个股

## 注意事项

- 系统使用新浪财经的公开API获取数据，可能会受到API限制
- 首次运行时，需要等待一段时间下载依赖和构建项目
- 报告生成目录会自动创建，无需手动创建
- 系统默认每小时整点执行数据抓取任务

## 技术实现细节

### 数据抓取

- 使用新浪财经API获取市场概览数据
- 使用新浪财经API获取个股涨跌幅和成交额数据

### 数据处理

- 解析API返回的数据
- 计算相关指标
- 生成结构化的报告数据

### 报告生成

- 使用Handlebars模板引擎渲染HTML报告
- 使用Bootstrap CSS框架美化报告界面

### 定时任务

- 使用cron4s库实现每小时整点执行任务
- 使用cats-effect管理异步操作

## 扩展和定制

### 添加新的数据源

1. 在 `crawler` 包中添加新的爬虫类
2. 在 `processor` 包中修改数据处理逻辑
3. 在 `model` 包中添加或修改数据模型

### 定制报告模板

1. 修改 `resources/templates/report.hbs` 文件
2. 调整HTML结构和CSS样式

### 修改定时任务执行时间

1. 修改 `scheduler/StockScheduler.scala` 文件中的cron表达式

## 故障排查

### 容器运行失败

1. 检查Docker是否正常运行
2. 查看容器日志：`docker logs a-stock-report`

### 报告生成失败

1. 检查网络连接是否正常
2. 查看容器日志：`docker logs a-stock-report`
3. 确认新浪财经API是否可访问

## 许可证

本项目采用MIT许可证。
