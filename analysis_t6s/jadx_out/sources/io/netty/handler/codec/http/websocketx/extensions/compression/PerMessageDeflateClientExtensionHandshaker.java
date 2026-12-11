package io.netty.handler.codec.http.websocketx.extensions.compression;

import androidx.appcompat.widget.d1;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class PerMessageDeflateClientExtensionHandshaker implements WebSocketClientExtensionHandshaker {
    private final boolean allowClientNoContext;
    private final boolean allowClientWindowSize;
    private final int compressionLevel;
    private final boolean requestedServerNoContext;
    private final int requestedServerWindowSize;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class PermessageDeflateExtension implements WebSocketClientExtension {
        private final boolean clientNoContext;
        private final int clientWindowSize;
        private final boolean serverNoContext;
        private final int serverWindowSize;

        public PermessageDeflateExtension(boolean z10, int i3, boolean z11, int i10) {
            this.serverNoContext = z10;
            this.serverWindowSize = i3;
            this.clientNoContext = z11;
            this.clientWindowSize = i10;
        }

        @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
        public WebSocketExtensionDecoder newExtensionDecoder() {
            return new PerMessageDeflateDecoder(this.clientNoContext);
        }

        @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
        public WebSocketExtensionEncoder newExtensionEncoder() {
            return new PerMessageDeflateEncoder(PerMessageDeflateClientExtensionHandshaker.this.compressionLevel, this.serverWindowSize, this.serverNoContext);
        }

        @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
        public int rsv() {
            return 4;
        }
    }

    public PerMessageDeflateClientExtensionHandshaker() {
        this(6, ZlibCodecFactory.isSupportingWindowSizeAndMemLevel(), 15, false, false);
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker
    public WebSocketClientExtension handshakeExtension(WebSocketExtensionData webSocketExtensionData) {
        if (!"permessage-deflate".equals(webSocketExtensionData.name())) {
            return null;
        }
        Iterator<Map.Entry<String, String>> it = webSocketExtensionData.parameters().entrySet().iterator();
        boolean z10 = false;
        int i3 = 15;
        int i10 = 15;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = false;
        while (z11 && it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if ("client_max_window_bits".equalsIgnoreCase(next.getKey())) {
                if (this.allowClientWindowSize) {
                    i10 = Integer.parseInt(next.getValue());
                } else {
                    z11 = false;
                }
            } else if ("server_max_window_bits".equalsIgnoreCase(next.getKey())) {
                i3 = Integer.parseInt(next.getValue());
                if (i10 > 15 || i10 < 8) {
                    z11 = false;
                }
            } else if ("client_no_context_takeover".equalsIgnoreCase(next.getKey())) {
                if (this.allowClientNoContext) {
                    z13 = true;
                } else {
                    z11 = false;
                }
            } else if ("server_no_context_takeover".equalsIgnoreCase(next.getKey()) && this.requestedServerNoContext) {
                z12 = true;
            } else {
                z11 = false;
            }
        }
        if ((!this.requestedServerNoContext || z12) && this.requestedServerWindowSize == i3) {
            z10 = z11;
        }
        if (z10) {
            return new PermessageDeflateExtension(z12, i3, z13, i10);
        }
        return null;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker
    public WebSocketExtensionData newRequestData() {
        HashMap map = new HashMap(4);
        if (this.requestedServerWindowSize != 15) {
            map.put("server_no_context_takeover", null);
        }
        if (this.allowClientNoContext) {
            map.put("client_no_context_takeover", null);
        }
        int i3 = this.requestedServerWindowSize;
        if (i3 != 15) {
            map.put("server_max_window_bits", Integer.toString(i3));
        }
        if (this.allowClientWindowSize) {
            map.put("client_max_window_bits", null);
        }
        return new WebSocketExtensionData("permessage-deflate", map);
    }

    public PerMessageDeflateClientExtensionHandshaker(int i3, boolean z10, int i10, boolean z11, boolean z12) {
        if (i10 > 15 || i10 < 8) {
            throw new IllegalArgumentException(d1.m(i10, "requestedServerWindowSize: ", " (expected: 8-15)"));
        }
        if (i3 < 0 || i3 > 9) {
            throw new IllegalArgumentException(d1.m(i3, "compressionLevel: ", " (expected: 0-9)"));
        }
        this.compressionLevel = i3;
        this.allowClientWindowSize = z10;
        this.requestedServerWindowSize = i10;
        this.allowClientNoContext = z11;
        this.requestedServerNoContext = z12;
    }
}
