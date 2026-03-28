package com.astock.report.renderer

import com.astock.report.model.StockReport
import com.github.jknack.handlebars.Handlebars
import com.github.jknack.handlebars.io.ClassPathTemplateLoader
import java.io.File

class ReportRenderer {
  private val loader = new ClassPathTemplateLoader("templates")
  private val handlebars = new Handlebars(loader)

  // 渲染HTML报告
  def render(report: StockReport, outputPath: String): Unit = {
    // 加载模板
    val template = handlebars.compile("report")
    
    // 渲染模板
    val html = template.apply(report)
    
    // 写入文件
    val file = new File(outputPath)
    val parentDir = file.getParentFile
    if (!parentDir.exists()) {
      parentDir.mkdirs()
    }
    scala.io.Source.fromString(html).getLines().mkString("\n")
    new java.io.PrintWriter(file) {
      write(html)
      close()
    }
    println(s"Report generated at: $outputPath")
  }
}
