package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultSpdyWindowUpdateFrame implements SpdyWindowUpdateFrame {
    private int deltaWindowSize;
    private int streamId;

    public DefaultSpdyWindowUpdateFrame(int i3, int i10) {
        setStreamId(i3);
        setDeltaWindowSize(i10);
    }

    @Override // io.netty.handler.codec.spdy.SpdyWindowUpdateFrame
    public int deltaWindowSize() {
        return this.deltaWindowSize;
    }

    @Override // io.netty.handler.codec.spdy.SpdyWindowUpdateFrame
    public SpdyWindowUpdateFrame setDeltaWindowSize(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "Delta-Window-Size must be positive: "));
        }
        this.deltaWindowSize = i3;
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdyWindowUpdateFrame
    public SpdyWindowUpdateFrame setStreamId(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "Stream-ID cannot be negative: "));
        }
        this.streamId = i3;
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdyWindowUpdateFrame
    public int streamId() {
        return this.streamId;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName(this));
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append("--> Stream-ID = ");
        sb2.append(streamId());
        sb2.append(str);
        sb2.append("--> Delta-Window-Size = ");
        sb2.append(deltaWindowSize());
        return sb2.toString();
    }
}
