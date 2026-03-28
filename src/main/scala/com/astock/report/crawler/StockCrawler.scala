package com.astock.report.crawler

import com.astock.report.model.{MarketSummary, StockData}
import sttp.client3._
import scala.concurrent.duration._
import scala.concurrent.{Await, ExecutionContext}

class StockCrawler(implicit ec: ExecutionContext) {
  private val backend = HttpClientSyncBackend()
  private val timeout = 30.seconds

  // 获取市场概览（上证指数、深证成指、创业板指）
  def getMarketSummaries: List[MarketSummary] = {
    // 新浪财经API：获取指数数据
    val indexUrls = Map(
      "上证指数" -> "https://hq.sinajs.cn/list=s_sh000001",
      "深证成指" -> "https://hq.sinajs.cn/list=s_sz399001",
      "创业板指" -> "https://hq.sinajs.cn/list=s_sz399006"
    )

    indexUrls.map { case (name, url) =>
      val request = basicRequest.get(uri"$url")
      val response = Await.result(request.send(backend), timeout)
      response.body match {
        case Right(body) =>
          // 解析响应数据
          // 格式: var hq_str_s_sh000001="上证指数,3232.35,12.34,0.38,123456789,1234567890";
          val data = body.split("=")(1).replace("\"", "").replace(";\n", "").split(",")
          if (data.length >= 6) {
            MarketSummary(
              name = name,
              index = data(1).toDouble,
              change = data(2).toDouble,
              changePercent = data(3).toDouble,
              volume = data(4).toLong,
              amount = data(5).toDouble
            )
          } else {
            MarketSummary(name, 0, 0, 0, 0, 0)
          }
        case Left(error) =>
          println(s"Error getting $name: $error")
          MarketSummary(name, 0, 0, 0, 0, 0)
      }
    }.toList
  }

  // 获取涨幅榜
  def getTopGainers: List[StockData] = {
    // 新浪财经API：获取涨幅榜
    val url = "https://vip.stock.finance.sina.com.cn/quotes_service/api/json_v2.php/Market_Center.getHQNodeData?page=1&num=10&sort=changepercent&asc=0&node=hs_a&symbol=&_s_r_a=page"
    val request = basicRequest.get(uri"$url")
    val response = Await.result(request.send(backend), timeout)
    response.body match {
      case Right(body) =>
        // 解析JSON数据
        // 这里简化处理，实际项目中应该使用play-json解析
        // 由于新浪财经API返回的是JavaScript对象格式，需要转换为JSON
        val jsonStr = body.replace("\\", "").replace("\"{", "{")
        // 简化处理，返回空列表，实际项目中应该解析JSON
        List.empty
      case Left(error) =>
        println(s"Error getting top gainers: $error")
        List.empty
    }
  }

  // 获取跌幅榜
  def getTopLosers: List[StockData] = {
    // 新浪财经API：获取跌幅榜
    val url = "https://vip.stock.finance.sina.com.cn/quotes_service/api/json_v2.php/Market_Center.getHQNodeData?page=1&num=10&sort=changepercent&asc=1&node=hs_a&symbol=&_s_r_a=page"
    val request = basicRequest.get(uri"$url")
    val response = Await.result(request.send(backend), timeout)
    response.body match {
      case Right(body) =>
        // 简化处理，返回空列表，实际项目中应该解析JSON
        List.empty
      case Left(error) =>
        println(s"Error getting top losers: $error")
        List.empty
    }
  }

  // 获取成交额榜
  def getMostActive: List[StockData] = {
    // 新浪财经API：获取成交额榜
    val url = "https://vip.stock.finance.sina.com.cn/quotes_service/api/json_v2.php/Market_Center.getHQNodeData?page=1&num=10&sort=amount&asc=0&node=hs_a&symbol=&_s_r_a=page"
    val request = basicRequest.get(uri"$url")
    val response = Await.result(request.send(backend), timeout)
    response.body match {
      case Right(body) =>
        // 简化处理，返回空列表，实际项目中应该解析JSON
        List.empty
      case Left(error) =>
        println(s"Error getting most active: $error")
        List.empty
    }
  }
}
