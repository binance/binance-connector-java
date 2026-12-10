

# UserDataStreamSubscribeSignatureRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Client-generated request identifier. |  [optional] |
|**recvWindow** | **Double** | Supports up to three decimal places of precision (e.g., 6000.346) so that microseconds may be specified. |  [optional] |
|**filter** | **Object** | Optional event filter. See User Data Stream Subscription Filters. When included, &#x60;filter&#x60; must be in the signed string with sorted keys and no whitespace between JSON elements. |  [optional] |



