

# AccountFundingFlowResponseInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Long** | id |  [optional] |
|**asset** | **String** | Asset type |  [optional] |
|**amount** | **String** | Amount (positive numbers represent inflow, negative numbers represent outflow) |  [optional] |
|**symbol** | **String** | Option symbol the record relates to. Returned only for contract-related types (e.g. &#x60;CONTRACT&#x60;, &#x60;FEE&#x60;, &#x60;EXERCISE_PNL&#x60;, &#x60;EXERCISE_FEE&#x60;); omitted for other types such as &#x60;TRANSFER&#x60;. Older records may not include this field. |  [optional] |
|**type** | **String** | type (fees) |  [optional] |
|**createDate** | **Long** | Time |  [optional] |



