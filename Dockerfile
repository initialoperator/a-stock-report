FROM openjdk:11-slim

WORKDIR /app

# 安装sbt
RUN apt-get update && apt-get install -y curl gnupg2 && \  \
    echo "deb https://repo.scala-sbt.org/scalasbt/debian all main" > /etc/apt/sources.list.d/sbt.list && \  \
    echo "deb https://repo.scala-sbt.org/scalasbt/debian /" > /etc/apt/sources.list.d/sbt_old.list && \  \
    curl -sL "https://keyserver.ubuntu.com/pks/lookup?op=get&search=0x2EE0EA64E40A89B84B2DF73499E82A75642AC823" | apt-key add && \  \
    apt-get update && apt-get install -y sbt

# 拷贝项目文件
COPY . /app

# 构建项目
RUN sbt compile

# 创建报告输出目录
RUN mkdir -p reports

# 启动应用
CMD ["sbt", "run"]
