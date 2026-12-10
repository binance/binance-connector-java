

# NewAlgoOrderRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Id. |  [optional] |
|**algoType** | **AlgoType** |  |  |
|**symbol** | **String** | Symbol. |  |
|**side** | **Side** |  |  |
|**positionSide** | **PositionSide** |  |  [optional] |
|**type** | **OrderType** |  |  |
|**timeInForce** | **TimeInForce** |  |  [optional] |
|**quantity** | **Double** | quantity measured by contract number, Cannot be sent with &#x60;closePosition&#x60;&#x3D;&#x60;true&#x60;(Close-All) |  [optional] |
|**price** | **Double** | Price. |  [optional] |
|**triggerPrice** | **Double** | Trigger Price. |  [optional] |
|**workingType** | **WorkingType** |  |  [optional] |
|**priceMatch** | **PriceMatch** |  |  [optional] |
|**closePosition** | **ClosePosition** |  |  [optional] |
|**priceProtect** | **PriceProtect** |  |  [optional] |
|**reduceOnly** | **ReduceOnly** |  |  [optional] |
|**activatePrice** | **Double** | Used with TRAILING_STOP_MARKET orders, default as the latest price(supporting different workingType) |  [optional] |
|**callbackRate** | **Double** | Used with TRAILING_STOP_MARKET orders |  [optional] |
|**clientAlgoId** | **String** | A unique id among open orders. Automatically generated if not sent. Can only be string following the rule: &#x60;^[\\.A-Z\\:/a-z0-9_-]{1,36}$&#x60; |  [optional] |
|**newOrderRespType** | **NewOrderRespType** |  |  [optional] |
|**selfTradePreventionMode** | **SelfTradePreventionMode** |  |  [optional] |
|**recvWindow** | **Long** | Recv Window. |  [optional] |



