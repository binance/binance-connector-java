

# PartialBookDepthStreamsRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique WebSocket request ID. |  [optional] |
|**symbol** | **String** | The symbol parameter |  [optional] |
|**levels** | **Levels** |  |  [optional] |
|**updateSpeed** | [**UpdateSpeedEnum**](#UpdateSpeedEnum) | WebSocket stream update speed |  [optional] |



## Enum: UpdateSpeedEnum

| Name | Value |
|---- | -----|
| UPDATE_SPEED_100ms | &quot;100ms&quot; |
| UPDATE_SPEED_500ms | &quot;500ms&quot; |



