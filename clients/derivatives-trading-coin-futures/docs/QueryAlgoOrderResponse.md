

# QueryAlgoOrderResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**algoId** | **Long** |  |  [optional] |
|**clientAlgoId** | **String** |  |  [optional] |
|**algoType** | **String** |  |  [optional] |
|**orderType** | **String** |  |  [optional] |
|**symbol** | **String** |  |  [optional] |
|**side** | **String** |  |  [optional] |
|**positionSide** | **String** |  |  [optional] |
|**timeInForce** | **String** |  |  [optional] |
|**quantity** | **String** |  |  [optional] |
|**algoStatus** | **String** |  |  [optional] |
|**actualOrderId** | **String** | Empty string if not triggered; orderId if triggered. |  [optional] |
|**actualPrice** | **String** | 0 if not triggered; average price if filled/partially filled. |  [optional] |
|**actualType** | **String** | Optional field, only present when triggered. |  [optional] |
|**actualQty** | **String** | Optional field, only present when filled/partially filled. |  [optional] |
|**triggerPrice** | **String** |  |  [optional] |
|**price** | **String** |  |  [optional] |
|**icebergQuantity** | **String** | Reserved field, ignore. |  [optional] |
|**tpOrderType** | **String** |  |  [optional] |
|**selfTradePreventionMode** | **String** |  |  [optional] |
|**workingType** | **String** |  |  [optional] |
|**priceMatch** | **String** |  |  [optional] |
|**closePosition** | **Boolean** |  |  [optional] |
|**priceProtect** | **Boolean** |  |  [optional] |
|**reduceOnly** | **Boolean** |  |  [optional] |
|**createTime** | **Long** |  |  [optional] |
|**updateTime** | **Long** |  |  [optional] |
|**triggerTime** | **Long** |  |  [optional] |
|**goodTillDate** | **Long** |  |  [optional] |



