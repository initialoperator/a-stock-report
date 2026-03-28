package com.astock.report.scheduler

import com.astock.report.crawler.StockCrawler
import com.astock.report.processor.StockProcessor
import com.astock.report.renderer.ReportRenderer
import cats.effect.{IO, IOApp, ExitCode}
import cron4s.Cron
import cron4s.libcats.effect.syntax._
import scala.concurrent.ExecutionContext

class StockScheduler(
  crawler: StockCrawler,
  processor: StockProcessor,
  renderer: ReportRenderer
)(implicit ec: ExecutionContext) {

  // 每小时执行一次数据抓取和报告生成
  def start(): IO[Unit] = {
    val cronExpr = Cron.unsafeParse("0 0 * * * ?") // 每小时整点执行
    
    cronExpr.scheduleF[IO] {
      IO {
        println("开始执行数据抓取任务...")
        val report = processor.generateReport
        val outputPath = s"reports/stock_report_${System.currentTimeMillis()}.html"
        renderer.render(report, outputPath)
        println("数据抓取任务执行完成")
      }
    }
  }
}

object StockSchedulerApp extends IOApp {
  implicit val ec: ExecutionContext = ExecutionContext.global

  override def run(args: List[String]): IO[ExitCode] = {
    val crawler = new StockCrawler()
    val processor = new StockProcessor(crawler)
    val renderer = new ReportRenderer()
    val scheduler = new StockScheduler(crawler, processor, renderer)

    for {
      _ <- IO(println("启动A股市场报告生成系统..."))
      _ <- scheduler.start()
      _ <- IO.never // 保持应用运行
    } yield ExitCode.Success
  }
}
