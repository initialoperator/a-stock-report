package com.astock.report.processor

import com.astock.report.crawler.StockCrawler
import com.astock.report.model.StockReport
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class StockProcessor(crawler: StockCrawler) {
  private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

  // 生成股票报告
  def generateReport: StockReport = {
    // 获取市场概览
    val marketSummaries = crawler.getMarketSummaries
    
    // 获取涨幅榜
    val topGainers = crawler.getTopGainers
    
    // 获取跌幅榜
    val topLosers = crawler.getTopLosers
    
    // 获取成交额榜
    val mostActive = crawler.getMostActive
    
    // 生成报告
    StockReport(
      timestamp = LocalDateTime.now().format(formatter),
      marketSummaries = marketSummaries,
      topGainers = topGainers,
      topLosers = topLosers,
      mostActive = mostActive
    )
  }
}
