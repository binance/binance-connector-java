package com.binance.connector.client.spot.rest.market;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.spot.rest.SpotRestApiUtil;
import com.binance.connector.client.spot.rest.api.SpotRestApi;
import com.binance.connector.client.spot.rest.model.DepthResponse;
import com.binance.connector.client.spot.rest.model.SymbolStatus;
import java.io.IOException;

/** API examples for MarketApi */
public class DepthExample {
    private SpotRestApi api;

    public SpotRestApi getApi() {
        if (api == null) {
            ClientConfiguration clientConfiguration = SpotRestApiUtil.getClientConfiguration();
            SignatureConfiguration signatureConfiguration = new SignatureConfiguration();
            signatureConfiguration.setApiKey("apiKey");
            signatureConfiguration.setPrivateKey("path/to/private.key");
            clientConfiguration.setSignatureConfiguration(signatureConfiguration);
            api = new SpotRestApi(clientConfiguration);
        }
        return api;
    }

    /**
     * Order book
     *
     * <p>Order book Weight: Adjusted based on the limit: |Limit|Request Weight ------|-------
     * 1-100| 5 101-500| 25 501-1000| 50 1001-5000| 250 5001-7500| 500 Security Type: NONE Notes:
     * **Data Source:** Memory
     *
     * @throws ApiException if the Api call fails
     */
    public void depthExample() throws ApiException, IOException {
        String symbol = "BNBUSDT";
        Integer limit = 1;
        SymbolStatus symbolStatus = SymbolStatus.TRADING;
        ApiResponse<DepthResponse> response = getApi().depth(symbol, limit, symbolStatus);
        System.out.println(response.getData());
    }
}
