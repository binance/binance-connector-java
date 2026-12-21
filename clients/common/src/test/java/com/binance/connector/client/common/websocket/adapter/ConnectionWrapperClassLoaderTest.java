package com.binance.connector.client.common.websocket.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.binance.connector.client.common.websocket.configuration.WebSocketClientConfiguration;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.Collections;
import java.util.Enumeration;
import java.util.concurrent.CompletableFuture;
import org.eclipse.jetty.websocket.api.Session;
import org.eclipse.jetty.websocket.api.WebSocketListener;
import org.eclipse.jetty.websocket.client.ClientUpgradeRequest;
import org.eclipse.jetty.websocket.client.WebSocketClient;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class ConnectionWrapperClassLoaderTest {

    @Test
    void connectParsesExtensionsWithSdkClassLoader() throws Exception {
        WebSocketClientConfiguration configuration = new WebSocketClientConfiguration();
        WebSocketClient client = mock(WebSocketClient.class);
        when(client.isStarted()).thenReturn(true);
        Session session = mock(Session.class);
        when(client.connect(
                        any(WebSocketListener.class),
                        any(URI.class),
                        any(ClientUpgradeRequest.class)))
                .thenReturn(CompletableFuture.completedFuture(session));

        ConnectionWrapper connection = new ConnectionWrapper(configuration, client);
        ClassLoader original = Thread.currentThread().getContextClassLoader();
        Thread.currentThread().setContextClassLoader(new ServiceHidingClassLoader(original));
        try {
            connection.connect();
        } finally {
            Thread.currentThread().setContextClassLoader(original);
            connection.stop();
        }

        ArgumentCaptor<ClientUpgradeRequest> request =
                ArgumentCaptor.forClass(ClientUpgradeRequest.class);
        verify(client).connect(any(WebSocketListener.class), any(URI.class), request.capture());
        assertEquals(
                "permessage-deflate", request.getValue().getExtensions().get(0).getName());
    }

    private static final class ServiceHidingClassLoader extends ClassLoader {
        private ServiceHidingClassLoader(ClassLoader parent) {
            super(parent);
        }

        @Override
        public Enumeration<URL> getResources(String name) throws IOException {
            if (name.startsWith("META-INF/services/")) {
                return Collections.emptyEnumeration();
            }
            return super.getResources(name);
        }

        @Override
        public URL getResource(String name) {
            if (name.startsWith("META-INF/services/")) {
                return null;
            }
            return super.getResource(name);
        }
    }
}
