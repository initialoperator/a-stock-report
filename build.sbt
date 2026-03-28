name := "a-stock-report"

version := "1.0"

scalaVersion := "2.13.10"

libraryDependencies ++= Seq(
  // HTTP客户端
  "com.softwaremill.sttp.client3" %% "core" % "3.9.5",
  "com.softwaremill.sttp.client3" %% "okhttp-backend" % "3.9.5",
  // JSON处理
  "com.typesafe.play" %% "play-json" % "2.10.4",
  // 模板引擎
  "com.github.jknack" % "handlebars" % "4.3.1",
  // 定时任务
  "com.github.alonsodomin.cron4s" %% "cron4s-core" % "0.7.0",
  "com.github.alonsodomin.cron4s" %% "cron4s-cats-effect" % "0.7.0",
  "org.typelevel" %% "cats-effect" % "3.5.1",
  // 日志
  "ch.qos.logback" % "logback-classic" % "1.4.11",
  "com.typesafe.scala-logging" %% "scala-logging" % "3.9.5"
)
