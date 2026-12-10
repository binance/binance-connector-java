package com.binance.connector.client.margin_trading.rest.userdatastream;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.configuration.ClientConfiguration;
import com.binance.connector.client.common.configuration.SignatureConfiguration;
import com.binance.connector.client.margin_trading.rest.MarginTradingRestApiUtil;
import com.binance.connector.client.margin_trading.rest.api.MarginTradingRestApi;
import java.io.IOException;

/** API examples for UserDataStreamApi */
public class CloseUserDataStreamV2Example {
    private MarginTradingRestApi api;

    public MarginTradingRestApi getApi() {
        if (api == null) {
            ClientConfiguration clientConfiguration =
                    MarginTradingRestApiUtil.getClientConfiguration();
            SignatureConfiguration signatureConfiguration = new SignatureConfiguration();
            signatureConfiguration.setApiKey("apiKey");
            signatureConfiguration.setPrivateKey("path/to/private.key");
            clientConfiguration.setSignatureConfiguration(signatureConfiguration);
            api = new MarginTradingRestApi(clientConfiguration);
        }
        return api;
    }

    /**
     * Close User Data Stream V2 (USER_STREAM)
     *
     * <p>Close out a user data stream. **Note:** After this request, you will receive another
     * WebSocket message: &#x60;&#x60;&#x60;json { \&quot;e\&quot;:
     * \&quot;eventStreamTerminated\&quot;, \&quot;E\&quot;: 1793646860552 } &#x60;&#x60;&#x60; -
     * &#x60;e&#x60; (string): event type. Example: &#x60;eventStreamTerminated&#x60; -
     * &#x60;E&#x60; (integer): current timestamp. Example: &#x60;1793646860552&#x60; Weight(IP): 1
     * Security Type: USER_STREAM
     *
     * @throws ApiException if the Api call fails
     */
    public void closeUserDataStreamV2Example() throws ApiException, IOException {
        getApi().closeUserDataStreamV2();
    }
}
