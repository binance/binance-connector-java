

# CorporateActionRecordsResponseItemsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Long** | Unique record ID. |  [optional] |
|**userId** | **Long** | User ID. |  [optional] |
|**assetCode** | **String** | Asset code, the unique identifier of the stock in the system, for example &#x60;EQ_AAPL&#x60;. Currently all asset codes carry the &#x60;EQ_&#x60; prefix. |  [optional] |
|**eventType** | **String** | Corporate action event type. Values include &#x60;CASH_DIVIDEND&#x60;, &#x60;STOCK_DIVIDEND&#x60;, &#x60;FORWARD_SPLIT&#x60;, &#x60;REVERSE_SPLIT&#x60;, &#x60;SPIN_OFF&#x60;, &#x60;CASH_MERGER&#x60;, &#x60;STOCK_MERGER&#x60;, &#x60;STOCK_AND_CASH_MERGER&#x60;, &#x60;WORTHLESS_REMOVAL&#x60;, &#x60;NAME_CHANGE&#x60; and &#x60;RIGHTS_DISTRIBUTION&#x60;. |  [optional] |
|**amount** | **String** | Signed change of the asset quantity, including free and frozen balances. |  [optional] |
|**dbModifyTime** | **Long** | Last modification time (ms epoch). |  [optional] |



