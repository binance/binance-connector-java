

# TokenizedRedeemResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**issuerRequestId** | **String** | Server-assigned convert request id. Use it to poll &#x60;/tokenized/convert-status&#x60;. |  [optional] |
|**status** | **String** | Convert status code: &#x60;P&#x60; &#x3D; processing, &#x60;S&#x60; &#x3D; success, &#x60;F&#x60; &#x3D; failed. |  [optional] |
|**tokenizedAssetSettleWalletType** | **String** | The wallet the tokenized asset is settled in: &#x60;MAIN&#x60; &#x3D; Spot wallet, &#x60;CARD&#x60; &#x3D; Funding wallet. |  [optional] |



