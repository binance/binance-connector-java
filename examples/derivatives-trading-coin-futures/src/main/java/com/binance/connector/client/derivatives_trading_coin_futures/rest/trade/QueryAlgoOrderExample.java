package com.binance.connector.client.derivatives_trading_coin_futures.rest.trade;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.DerivativesTradingCoinFuturesRestApiUtil;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.api.DerivativesTradingCoinFuturesRestApi;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.model.QueryAlgoOrderResponse;
import java.io.IOException;

/** API examples for TradeApi */
public class QueryAlgoOrderExample {
    private DerivativesTradingCoinFuturesRestApi api;

    public DerivativesTradingCoinFuturesRestApi getApi() {
        if (api == null) {
            ClientConfiguration clientConfiguration =
                    DerivativesTradingCoinFuturesRestApiUtil.getClientConfiguration();
            SignatureConfiguration signatureConfiguration = new SignatureConfiguration();
            signatureConfiguration.setApiKey("apiKey");
            signatureConfiguration.setPrivateKey("path/to/private.key");
            clientConfiguration.setSignatureConfiguration(signatureConfiguration);
            api = new DerivativesTradingCoinFuturesRestApi(clientConfiguration);
        }
        return api;
    }

    /**
     * Query Algo Order (USER_DATA)
     *
     * <p>Check the status of an algo (conditional) order, such as TP/SL (Take Profit / Stop Loss)
     * or trailing stop orders on COIN-M Futures. * These orders will not be found: * order status
     * is &#x60;CANCELED&#x60; or &#x60;EXPIRED&#x60; **AND** order has NO filled trade **AND**
     * created time + 3 days &lt; current time * order create time + 90 days &lt; current time
     * Weight(IP): 1 Security Type: USER_DATA Notes: - Either &#x60;algoId&#x60; or
     * &#x60;clientAlgoId&#x60; must be sent. - &#x60;algoId&#x60; is self-increment for each
     * specific &#x60;symbol&#x60;
     *
     * @throws ApiException if the Api call fails
     */
    public void queryAlgoOrderExample() throws ApiException, IOException {
        Long algoId = 1L;
        String clientAlgoId = "1";
        Long recvWindow = 5000L;
        ApiResponse<QueryAlgoOrderResponse> response =
                getApi().queryAlgoOrder(algoId, clientAlgoId, recvWindow);
        System.out.println(response.getData());
    }
}
