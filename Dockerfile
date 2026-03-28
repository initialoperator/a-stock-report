# FROM openjdk:11-slim
FROM openjdk:27-ea-oraclelinux10

WORKDIR /app

# 安装sbt
RUN dnf update -y && dnf install -y curl gnupg2 && \
    curl -L https://repo.scala-sbt.org/scalasbt/rpm/sbt-1.9.7.rpm -o sbt.rpm && \
    dnf install -y ./sbt.rpm && \
    rm -f sbt.rpm

# 拷贝项目文件
COPY . /app

# 构建项目
RUN sbt compile

# 创建报告输出目录
RUN mkdir -p reports

# 启动应用
CMD ["sbt", "run"]
