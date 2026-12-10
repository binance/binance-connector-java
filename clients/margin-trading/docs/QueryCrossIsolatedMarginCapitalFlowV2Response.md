

# QueryCrossIsolatedMarginCapitalFlowV2Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**rows** | [**List&lt;QueryCrossIsolatedMarginCapitalFlowV2ResponseRowsInner&gt;**](QueryCrossIsolatedMarginCapitalFlowV2ResponseRowsInner.md) |  |  [optional] |
|**nextFromId** | **Long** | The &#x60;id&#x60; to pass as &#x60;fromId&#x60; to fetch the next page.  It is returned when the number of rows in this page equals &#x60;limit&#x60;, i.e. the page is full. It is not returned when the page has fewer rows than &#x60;limit&#x60;.  - **Not returned**: there is no more data. Stop paging. - **Returned**: there may be more data. Request the next page with &#x60;fromId&#x60; set to this value. If the page happened to be the last one and was exactly full, the next request returns an empty &#x60;rows&#x60; array; treat that as the end. |  [optional] |



