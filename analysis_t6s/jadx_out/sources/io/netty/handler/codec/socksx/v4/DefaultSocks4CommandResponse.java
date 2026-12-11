package io.netty.handler.codec.socksx.v4;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import io.netty.handler.codec.DecoderResult;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultSocks4CommandResponse extends AbstractSocks4Message implements Socks4CommandResponse {
    private final String dstAddr;
    private final int dstPort;
    private final Socks4CommandStatus status;

    public DefaultSocks4CommandResponse(Socks4CommandStatus socks4CommandStatus) {
        this(socks4CommandStatus, null, 0);
    }

    @Override // io.netty.handler.codec.socksx.v4.Socks4CommandResponse
    public String dstAddr() {
        return this.dstAddr;
    }

    @Override // io.netty.handler.codec.socksx.v4.Socks4CommandResponse
    public int dstPort() {
        return this.dstPort;
    }

    @Override // io.netty.handler.codec.socksx.v4.Socks4CommandResponse
    public Socks4CommandStatus status() {
        return this.status;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(96);
        sb2.append(StringUtil.simpleClassName(this));
        DecoderResult decoderResult = decoderResult();
        if (decoderResult.isSuccess()) {
            sb2.append("(dstAddr: ");
        } else {
            sb2.append("(decoderResult: ");
            sb2.append(decoderResult);
            sb2.append(", dstAddr: ");
        }
        sb2.append(dstAddr());
        sb2.append(", dstPort: ");
        sb2.append(dstPort());
        sb2.append(')');
        return sb2.toString();
    }

    public DefaultSocks4CommandResponse(Socks4CommandStatus socks4CommandStatus, String str, int i3) {
        if (socks4CommandStatus == null) {
            throw new NullPointerException("cmdStatus");
        }
        if (str != null && !NetUtil.isValidIpV4Address(str)) {
            throw new IllegalArgumentException(o.C("dstAddr: ", str, " (expected: a valid IPv4 address)"));
        }
        if (i3 < 0 || i3 > 65535) {
            throw new IllegalArgumentException(d1.m(i3, "dstPort: ", " (expected: 0~65535)"));
        }
        this.status = socks4CommandStatus;
        this.dstAddr = str;
        this.dstPort = i3;
    }
}
