package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultSpdyGoAwayFrame implements SpdyGoAwayFrame {
    private int lastGoodStreamId;
    private SpdySessionStatus status;

    public DefaultSpdyGoAwayFrame(int i3) {
        this(i3, 0);
    }

    @Override // io.netty.handler.codec.spdy.SpdyGoAwayFrame
    public int lastGoodStreamId() {
        return this.lastGoodStreamId;
    }

    @Override // io.netty.handler.codec.spdy.SpdyGoAwayFrame
    public SpdyGoAwayFrame setLastGoodStreamId(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "Last-good-stream-ID cannot be negative: "));
        }
        this.lastGoodStreamId = i3;
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdyGoAwayFrame
    public SpdyGoAwayFrame setStatus(SpdySessionStatus spdySessionStatus) {
        this.status = spdySessionStatus;
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdyGoAwayFrame
    public SpdySessionStatus status() {
        return this.status;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName(this));
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append("--> Last-good-stream-ID = ");
        sb2.append(lastGoodStreamId());
        sb2.append(str);
        sb2.append("--> Status: ");
        sb2.append(status());
        return sb2.toString();
    }

    public DefaultSpdyGoAwayFrame(int i3, int i10) {
        this(i3, SpdySessionStatus.valueOf(i10));
    }

    public DefaultSpdyGoAwayFrame(int i3, SpdySessionStatus spdySessionStatus) {
        setLastGoodStreamId(i3);
        setStatus(spdySessionStatus);
    }
}
