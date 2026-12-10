package com.binance.connector.client.derivatives_trading_coin_futures.rest.account;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.DerivativesTradingCoinFuturesRestApiUtil;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.api.DerivativesTradingCoinFuturesRestApi;
import com.binance.connector.client.derivatives_trading_coin_futures.rest.model.GetDownloadIdForFuturesTransactionHistoryResponse;
import java.io.IOException;

/** API examples for AccountApi */
public class GetDownloadIdForFuturesTransactionHistoryExample {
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
     * Get Download Id For Futures Transaction History (USER_DATA)
     *
     * <p>Get download id for futures transaction history Weight(IP): 1000 Security Type: USER_DATA
     * Notes: - The request limit is 100 times per month, shared across the front end download page
     * and rest api, as well as between USDⓈ-M and COIN-M contracts. - This endpoint uses the IP
     * rate limit bucket and costs 1000 weight per call. The maximum is 2 calls per minute; the 3rd
     * call within the same minute will trigger a ban. - The time between &#x60;startTime&#x60; and
     * &#x60;endTime&#x60; can not be longer than 1 year
     *
     * @throws ApiException if the Api call fails
     */
    public void getDownloadIdForFuturesTransactionHistoryExample()
            throws ApiException, IOException {
        Long startTime = 1623319461670L;
        Long endTime = 1641782889000L;
        Long recvWindow = 5000L;
        ApiResponse<GetDownloadIdForFuturesTransactionHistoryResponse> response =
                getApi().getDownloadIdForFuturesTransactionHistory(startTime, endTime, recvWindow);
        System.out.println(response.getData());
    }
}
