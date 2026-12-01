

# PriceStreamResponseRatesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**sLowerCase** | **String** | Symbol (UPPERCASE ticker), e.g. &#x60;\&quot;AAPL\&quot;&#x60;. |  [optional] |
|**ac** | **String** | Internal asset code, &#x60;EQ_{symbol}&#x60;. Reference only; do not use as a trading identifier. |  [optional] |
|**pLowerCase** | **String** | Latest price, trailing-zero stripped. |  [optional] |
|**tLowerCase** | **Long** | Price time (epoch milliseconds UTC); may be null. |  [optional] |
|**pc** | **String** | Previous trading day&#39;s close price; absent when unknown. |  [optional] |
|**tc** | **String** | Today&#39;s close price; absent before After-Hours. |  [optional] |
|**lrc** | **String** | Final close price of the most recent completed RTH trading day. Rolls forward only once the next trading day enters Post-Market and the 1-minute kline for the minute before that day&#39;s RTH close is available; while unavailable, the previous &#x60;lrc&#x60;/&#x60;prc&#x60; pair is retained. |  [optional] |
|**prc** | **String** | Final close price of the trading day before the &#x60;lrc&#x60; trading day. &#x60;null&#x60; when the symbol has only one completed RTH trading day (e.g. a new IPO). |  [optional] |
|**mp** | **String** | Per-symbol market phase: &#x60;C&#x60; Closed, &#x60;ON&#x60; Overnight, &#x60;PRE&#x60; Pre-Market, &#x60;O&#x60; Market Open, &#x60;POST&#x60; Post-Market. |  [optional] |



