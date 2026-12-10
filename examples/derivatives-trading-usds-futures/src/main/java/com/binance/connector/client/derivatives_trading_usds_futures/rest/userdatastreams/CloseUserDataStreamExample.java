package com.binance.connector.client.derivatives_trading_usds_futures.rest.userdatastreams;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.derivatives_trading_usds_futures.rest.DerivativesTradingUsdsFuturesRestApiUtil;
import com.binance.connector.client.derivatives_trading_usds_futures.rest.api.DerivativesTradingUsdsFuturesRestApi;
import java.io.IOException;

/** API examples for UserDataStreamsApi */
public class CloseUserDataStreamExample {
    private DerivativesTradingUsdsFuturesRestApi api;

    public DerivativesTradingUsdsFuturesRestApi getApi() {
        if (api == null) {
            ClientConfiguration clientConfiguration =
                    DerivativesTradingUsdsFuturesRestApiUtil.getClientConfiguration();
            SignatureConfiguration signatureConfiguration = new SignatureConfiguration();
            signatureConfiguration.setApiKey("apiKey");
            signatureConfiguration.setPrivateKey("path/to/private.key");
            clientConfiguration.setSignatureConfiguration(signatureConfiguration);
            api = new DerivativesTradingUsdsFuturesRestApi(clientConfiguration);
        }
        return api;
    }

    /**
     * Close User Data Stream (USER_STREAM)
     *
     * <p>Close out a user data stream. See User Data Streams for connection details and event
     * payloads. Weight(IP): 1 Security Type: USER_STREAM
     *
     * @throws ApiException if the Api call fails
     */
    public void closeUserDataStreamExample() throws ApiException, IOException {
        getApi().closeUserDataStream();
    }
}
