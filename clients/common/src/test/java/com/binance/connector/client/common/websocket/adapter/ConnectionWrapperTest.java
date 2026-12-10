package com.binance.connector.client.common.websocket.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.binance.connector.client.common.ApiException;
import com.binance.connector.client.common.websocket.configuration.WebSocketClientConfiguration;
import com.binance.connector.client.common.websocket.dtos.RequestWrapperDTO;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import org.eclipse.jetty.websocket.api.RemoteEndpoint;
import org.eclipse.jetty.websocket.api.Session;
import org.eclipse.jetty.websocket.api.WriteCallback;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** How {@link ConnectionWrapper#send(RequestWrapperDTO, Session)} tracks a request's response. */
public class ConnectionWrapperTest {

    private ConnectionWrapper connection;

    @BeforeEach
    public void setUp() {
        connection = new ConnectionWrapper(new WebSocketClientConfiguration());
    }

    @AfterEach
    public void tearDown() throws Exception {
        connection.stop();
    }

    @Test
    public void responseReadBeforeWriteSuccess_completesTheRequest() throws Exception {
        RequestWrapperDTO<Object, JsonObject> request = request("r-1");
        Session session =
                sessionWhoseWrite(
                        callback -> {
                            connection.onWebSocketText(
                                    "{\"id\":\"r-1\",\"status\":200,\"result\":{}}");
                            callback.writeSuccess();
                        });

        connection.send(request, session);

        assertTrue(request.getResponseCallback().isDone());
        assertEquals(200, request.getResponseCallback().get().get("status").getAsInt());
        assertTrue(connection.getPendingRequest().isEmpty());
    }

    @Test
    public void responseReadAfterWriteSuccess_completesTheRequest() throws Exception {
        RequestWrapperDTO<Object, JsonObject> request = request("r-2");

        connection.send(request, sessionWhoseWrite(WriteCallback::writeSuccess));

        assertSame(request, connection.getPendingRequest().get("r-2"));
        connection.onWebSocketText("{\"id\":\"r-2\",\"status\":200,\"result\":{}}");
        assertEquals(200, request.getResponseCallback().get().get("status").getAsInt());
        assertTrue(connection.getPendingRequest().isEmpty());
    }

    @Test
    public void failedWrite_throws_completesTheRequestExceptionally_andLeavesNothingPending() {
        RequestWrapperDTO<Object, JsonObject> request = request("r-3");
        Session session =
                sessionWhoseWrite(callback -> callback.writeFailed(new IOException("closed")));

        assertThrows(ApiException.class, () -> connection.send(request, session));

        assertTrue(request.getResponseCallback().isCompletedExceptionally());
        ExecutionException failure =
                assertThrows(ExecutionException.class, () -> request.getResponseCallback().get());
        assertTrue(failure.getCause() instanceof ApiException);
        assertTrue(connection.getPendingRequest().isEmpty());
    }

    @Test
    public void writeThatThrows_completesTheRequestExceptionally_andLeavesNothingPending() {
        RequestWrapperDTO<Object, JsonObject> request = request("r-4");
        Session session =
                sessionWhoseWrite(
                        callback -> {
                            throw new IllegalStateException("closed");
                        });

        assertThrows(IllegalStateException.class, () -> connection.send(request, session));

        assertTrue(request.getResponseCallback().isCompletedExceptionally());
        assertTrue(connection.getPendingRequest().isEmpty());
    }

    @Test
    public void requestWithoutId_isSentAndNotPending() {
        RequestWrapperDTO<Object, JsonObject> request = request(null);

        connection.send(request, sessionWhoseWrite(WriteCallback::writeSuccess));

        assertFalse(request.getResponseCallback().isDone());
        assertTrue(connection.getPendingRequest().isEmpty());
    }

    private static RequestWrapperDTO<Object, JsonObject> request(String id) {
        RequestWrapperDTO<Object, JsonObject> request = new RequestWrapperDTO<>(id, null, "ping");
        request.setResponseType(JsonObject.class);
        return request;
    }

    /** A session whose write of a frame runs {@code write} with the write's callback. */
    private static Session sessionWhoseWrite(Consumer<WriteCallback> write) {
        RemoteEndpoint remote = mock(RemoteEndpoint.class);
        doAnswer(
                        invocation -> {
                            write.accept(invocation.getArgument(1));
                            return null;
                        })
                .when(remote)
                .sendString(anyString(), any(WriteCallback.class));
        Session session = mock(Session.class);
        when(session.getRemote()).thenReturn(remote);
        return session;
    }
}
