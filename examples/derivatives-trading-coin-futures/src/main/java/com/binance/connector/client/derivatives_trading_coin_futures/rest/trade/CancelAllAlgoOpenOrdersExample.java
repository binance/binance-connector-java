package com.binance.connector.client.derivatives_trading_coin_futures.rest.trade;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.DerivativesTradingCoinFuturesRestApiUtil;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.api.DerivativesTradingCoinFuturesRestApi;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.model.CancelAllAlgoOpenOrdersResponse;
import java.io.IOException;

/** API examples for TradeApi */
public class CancelAllAlgoOpenOrdersExample {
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
     * Cancel All Algo Open Orders (TRADE)
     *
     * <p>Cancel all open algo (conditional) orders on a symbol, including TP/SL (Take Profit / Stop
     * Loss) and trailing stop orders on COIN-M Futures. Weight(IP): 1 Security Type: TRADE
     *
     * @throws ApiException if the Api call fails
     */
    public void cancelAllAlgoOpenOrdersExample() throws ApiException, IOException {
        String symbol = "BTCUSD_PERP";
        Long recvWindow = 5000L;
        ApiResponse<CancelAllAlgoOpenOrdersResponse> response =
                getApi().cancelAllAlgoOpenOrders(symbol, recvWindow);
        System.out.println(response.getData());
    }
}
