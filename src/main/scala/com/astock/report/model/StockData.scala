package com.astock.report.model

case class StockData(
  code: String,       // 股票代码
  name: String,       // 股票名称
  price: Double,      // 当前价格
  change: Double,     // 涨跌额
  changePercent: Double, // 涨跌幅
  open: Double,       // 开盘价
  high: Double,       // 最高价
  low: Double,        // 最低价
  volume: Long,       // 成交量
  amount: Double      // 成交额
)

case class MarketSummary(
  name: String,        // 市场名称
  index: Double,       // 指数
  change: Double,      // 涨跌额
  changePercent: Double, // 涨跌幅
  volume: Long,        // 成交量
  amount: Double       // 成交额
)

case class StockReport(
  timestamp: String,        // 报告生成时间
  marketSummaries: List[MarketSummary], // 市场概览
  topGainers: List[StockData],          // 涨幅榜
  topLosers: List[StockData],           // 跌幅榜
  mostActive: List[StockData]           // 成交额榜
)
