package com.binance.connector.client.spot.websocket.stream;

import com.binance.connector.client.common.websocket.configuration.WebSocketClientConfiguration;

public class SpotWebSocketStreamsUtil {
    private static final String BASE_URL = "wss://stream.binance.com:9443";
    private static final boolean HAS_TIME_UNIT = true;

    public static WebSocketClientConfiguration getClientConfiguration() {
        return getClientConfiguration("");
    }

    public static WebSocketClientConfiguration getClientConfiguration(String path) {
        WebSocketClientConfiguration clientConfiguration = new WebSocketClientConfiguration();
        if (!HAS_TIME_UNIT) {
            clientConfiguration.setTimeUnit(null);
        }
        clientConfiguration.setUrl(getBaseUrl(path));
        clientConfiguration.setAutoLogon(false);
        return clientConfiguration;
    }

    protected static String getBaseUrl(String path) {
        return BASE_URL + path + "/stream";
    }
}
