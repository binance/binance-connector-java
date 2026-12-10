package com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.api;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.SystemUtil;
import com.binance.connector.client.common.websocket.adapter.ConnectionInterface;
import com.binance.connector.client.common.websocket.adapter.ConnectionWrapper;
import com.binance.connector.client.common.websocket.adapter.PoolConnectionWrapper;
import com.binance.connector.client.common.websocket.configuration.WebSocketClientConfiguration;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.JSON;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.AccountInformationRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.AccountInformationResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.CancelAlgoOrderRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.CancelAlgoOrderResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.CancelOrderRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.CancelOrderResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.CloseUserDataStreamRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.CloseUserDataStreamResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.FuturesAccountBalanceRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.FuturesAccountBalanceResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.KeepaliveUserDataStreamRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.KeepaliveUserDataStreamResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.ModifyOrderRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.ModifyOrderResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.NewAlgoOrderRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.NewAlgoOrderResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.NewOrderRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.NewOrderResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.PositionInformationRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.PositionInformationResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.QueryOrderRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.QueryOrderResponse;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.StartUserDataStreamRequest;
import com.binance.connector.client.derivatives_trading_coin_futures.websocket.api.model.StartUserDataStreamResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class DerivativesTradingCoinFuturesWebSocketApi {
    private static final String USER_AGENT =
            String.format(
                    "binance-derivatives-trading-coin-futures/10.0.0 (Java/%s; %s; %s)",
                    SystemUtil.getJavaVersion(), SystemUtil.getOs(), SystemUtil.getArch());

    private final ConnectionInterface connection;

    private AccountApi accountApi;
    private TradeApi tradeApi;
    private UserDataStreamsApi userDataStreamsApi;

    public DerivativesTradingCoinFuturesWebSocketApi(WebSocketClientConfiguration configuration) {
        this(
                configuration.getUsePool()
                        ? new PoolConnectionWrapper(configuration, JSON.getGson())
                        : new ConnectionWrapper(configuration, JSON.getGson()));
    }

    public DerivativesTradingCoinFuturesWebSocketApi(ConnectionInterface connection) {
        connection.setUserAgent(USER_AGENT);
        List<String> logonMethods = new ArrayList<>();
        List<String> logoutMethods = new ArrayList<>();

        connection.setLogonMethods(logonMethods);
        connection.setLogoutMethods(logoutMethods);
        if (!connection.isConnected()) {
            connection.connect();
        }

        this.accountApi = new AccountApi(connection);
        this.tradeApi = new TradeApi(connection);
        this.userDataStreamsApi = new UserDataStreamsApi(connection);

        this.connection = connection;
    }

    public void stop() throws Exception {
        if (connection != null && connection.isConnected()) {
            connection.stop();
        }
    }

    public CompletableFuture<AccountInformationResponse> accountInformation() throws ApiException {
        return accountApi.accountInformation(new AccountInformationRequest());
    }

    public CompletableFuture<AccountInformationResponse> accountInformation(
            AccountInformationRequest accountInformationRequest) throws ApiException {
        return accountApi.accountInformation(accountInformationRequest);
    }

    public CompletableFuture<FuturesAccountBalanceResponse> futuresAccountBalance()
            throws ApiException {
        return accountApi.futuresAccountBalance(new FuturesAccountBalanceRequest());
    }

    public CompletableFuture<FuturesAccountBalanceResponse> futuresAccountBalance(
            FuturesAccountBalanceRequest futuresAccountBalanceRequest) throws ApiException {
        return accountApi.futuresAccountBalance(futuresAccountBalanceRequest);
    }

    public CompletableFuture<CancelAlgoOrderResponse> cancelAlgoOrder() throws ApiException {
        return tradeApi.cancelAlgoOrder(new CancelAlgoOrderRequest());
    }

    public CompletableFuture<CancelAlgoOrderResponse> cancelAlgoOrder(
            CancelAlgoOrderRequest cancelAlgoOrderRequest) throws ApiException {
        return tradeApi.cancelAlgoOrder(cancelAlgoOrderRequest);
    }

    public CompletableFuture<CancelOrderResponse> cancelOrder(CancelOrderRequest cancelOrderRequest)
            throws ApiException {
        return tradeApi.cancelOrder(cancelOrderRequest);
    }

    public CompletableFuture<ModifyOrderResponse> modifyOrder(ModifyOrderRequest modifyOrderRequest)
            throws ApiException {
        return tradeApi.modifyOrder(modifyOrderRequest);
    }

    public CompletableFuture<NewAlgoOrderResponse> newAlgoOrder(
            NewAlgoOrderRequest newAlgoOrderRequest) throws ApiException {
        return tradeApi.newAlgoOrder(newAlgoOrderRequest);
    }

    public CompletableFuture<NewOrderResponse> newOrder(NewOrderRequest newOrderRequest)
            throws ApiException {
        return tradeApi.newOrder(newOrderRequest);
    }

    public CompletableFuture<PositionInformationResponse> positionInformation()
            throws ApiException {
        return tradeApi.positionInformation(new PositionInformationRequest());
    }

    public CompletableFuture<PositionInformationResponse> positionInformation(
            PositionInformationRequest positionInformationRequest) throws ApiException {
        return tradeApi.positionInformation(positionInformationRequest);
    }

    public CompletableFuture<QueryOrderResponse> queryOrder(QueryOrderRequest queryOrderRequest)
            throws ApiException {
        return tradeApi.queryOrder(queryOrderRequest);
    }

    public CompletableFuture<CloseUserDataStreamResponse> closeUserDataStream()
            throws ApiException {
        return userDataStreamsApi.closeUserDataStream(new CloseUserDataStreamRequest());
    }

    public CompletableFuture<CloseUserDataStreamResponse> closeUserDataStream(
            CloseUserDataStreamRequest closeUserDataStreamRequest) throws ApiException {
        return userDataStreamsApi.closeUserDataStream(closeUserDataStreamRequest);
    }

    public CompletableFuture<KeepaliveUserDataStreamResponse> keepaliveUserDataStream()
            throws ApiException {
        return userDataStreamsApi.keepaliveUserDataStream(new KeepaliveUserDataStreamRequest());
    }

    public CompletableFuture<KeepaliveUserDataStreamResponse> keepaliveUserDataStream(
            KeepaliveUserDataStreamRequest keepaliveUserDataStreamRequest) throws ApiException {
        return userDataStreamsApi.keepaliveUserDataStream(keepaliveUserDataStreamRequest);
    }

    public CompletableFuture<StartUserDataStreamResponse> startUserDataStream()
            throws ApiException {
        return userDataStreamsApi.startUserDataStream(new StartUserDataStreamRequest());
    }

    public CompletableFuture<StartUserDataStreamResponse> startUserDataStream(
            StartUserDataStreamRequest startUserDataStreamRequest) throws ApiException {
        return userDataStreamsApi.startUserDataStream(startUserDataStreamRequest);
    }
}
