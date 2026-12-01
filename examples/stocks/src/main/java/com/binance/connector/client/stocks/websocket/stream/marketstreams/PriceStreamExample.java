package com.binance.connector.client.stocks.websocket.stream.marketstreams;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.websocket.configuration.WebSocketClientConfiguration;
import com.binance.connector.client.common.websocket.service.StreamBlockingQueueWrapper;
import com.binance.connector.client.stocks.websocket.stream.StocksWebSocketStreamsUtil;
import com.binance.connector.client.stocks.websocket.stream.api.StocksWebSocketStreams;
import com.binance.connector.client.stocks.websocket.stream.model.PriceStreamRequest;
import com.binance.connector.client.stocks.websocket.stream.model.PriceStreamResponse;

/** API examples for MarketStreamsApi */
public class PriceStreamExample {
    private StocksWebSocketStreams api;

    public StocksWebSocketStreams getApi() {
        if (api == null) {
            WebSocketClientConfiguration clientConfiguration =
                    StocksWebSocketStreamsUtil.getClientConfiguration();
            api = new StocksWebSocketStreams(clientConfiguration);
        }
        return api;
    }

    /**
     * Price Stream
     *
     * <p>Push-all price snapshot, polled every 3 seconds. One message carries the latest price for
     * every active US-equity symbol. Also reachable via the SUBSCRIBE/UNSUBSCRIBE RPC — see
     * Subscribing via RPC.
     *
     * @throws ApiException if the Api call fails
     */
    public void priceStreamExample() throws ApiException, InterruptedException {
        PriceStreamRequest priceStreamRequest = new PriceStreamRequest();
        StreamBlockingQueueWrapper<PriceStreamResponse> response =
                getApi().priceStream(priceStreamRequest);
        while (true) {
            System.out.println(response.take());
        }
    }
}
