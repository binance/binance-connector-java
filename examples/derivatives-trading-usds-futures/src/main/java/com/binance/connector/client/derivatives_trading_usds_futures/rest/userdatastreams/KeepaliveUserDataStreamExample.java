package com.binance.connector.client.derivatives_trading_usds_futures.rest.userdatastreams;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.ApiResponse;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.derivatives_trading_usds_futures.rest.DerivativesTradingUsdsFuturesRestApiUtil;
import com.binance.connector.client.derivatives_trading_usds_futures.rest.api.DerivativesTradingUsdsFuturesRestApi;
import com.binance.connector.client.derivatives_trading_usds_futures.rest.model.KeepaliveUserDataStreamResponse;
import java.io.IOException;

/** API examples for UserDataStreamsApi */
public class KeepaliveUserDataStreamExample {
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
     * Keepalive User Data Stream (USER_STREAM)
     *
     * <p>Keepalive a user data stream to prevent a time out. User data streams will close after 60
     * minutes. It&#39;s recommended to send a ping about every 60 minutes. See User Data Streams
     * for connection details and event payloads. Weight(IP): 1 Security Type: USER_STREAM
     *
     * @throws ApiException if the Api call fails
     */
    public void keepaliveUserDataStreamExample() throws ApiException, IOException {
        ApiResponse<KeepaliveUserDataStreamResponse> response = getApi().keepaliveUserDataStream();
        System.out.println(response.getData());
    }
}
