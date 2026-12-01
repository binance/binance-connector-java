package com.binance.connector.client.stocks.rest.tokenized;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.stocks.rest.StocksRestApiUtil;
import com.binance.connector.client.stocks.rest.api.StocksRestApi;
import com.binance.connector.client.stocks.rest.model.BstocksCorporateActionRecordsResponse;
import java.io.IOException;

/** API examples for TokenizedApi */
public class BstocksCorporateActionRecordsExample {
    private StocksRestApi api;

    public StocksRestApi getApi() {
        if (api == null) {
            ClientConfiguration clientConfiguration = StocksRestApiUtil.getClientConfiguration();
            SignatureConfiguration signatureConfiguration = new SignatureConfiguration();
            signatureConfiguration.setApiKey("apiKey");
            signatureConfiguration.setPrivateKey("path/to/private.key");
            clientConfiguration.setSignatureConfiguration(signatureConfiguration);
            api = new StocksRestApi(clientConfiguration);
        }
        return api;
    }

    /**
     * Bstocks Corporate Action Records (USER_DATA)
     *
     * <p>Query the asset balance changes caused by corporate actions (for example stock splits and
     * cash dividends) on the caller&#39;s account. Cursor-style pagination — supply the
     * &#x60;nextTime&#x60; and &#x60;nextId&#x60; from the previous page&#39;s response as
     * &#x60;lastTime&#x60; and &#x60;lastId&#x60; to fetch the next page. Records are returned in
     * descending order of modification time. This endpoint is equivalent to
     * &#x60;/sapi/v1/equity/corp-action/history&#x60;. Weight: 1 Security Type: USER_DATA
     *
     * @throws ApiException if the Api call fails
     */
    public void bstocksCorporateActionRecordsExample() throws ApiException, IOException {
        Integer limit = 20;
        Long lastTime = 1795593600000L;
        Long lastId = 123456L;
        Long recvWindow = 5000L;
        ApiResponse<BstocksCorporateActionRecordsResponse> response =
                getApi().bstocksCorporateActionRecords(limit, lastTime, lastId, recvWindow);
        System.out.println(response.getData());
    }
}
