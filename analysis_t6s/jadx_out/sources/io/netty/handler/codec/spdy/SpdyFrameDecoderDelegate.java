package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface SpdyFrameDecoderDelegate {
    void readDataFrame(int i3, boolean z10, ByteBuf byteBuf);

    void readFrameError(String str);

    void readGoAwayFrame(int i3, int i10);

    void readHeaderBlock(ByteBuf byteBuf);

    void readHeaderBlockEnd();

    void readHeadersFrame(int i3, boolean z10);

    void readPingFrame(int i3);

    void readRstStreamFrame(int i3, int i10);

    void readSetting(int i3, int i10, boolean z10, boolean z11);

    void readSettingsEnd();

    void readSettingsFrame(boolean z10);

    void readSynReplyFrame(int i3, boolean z10);

    void readSynStreamFrame(int i3, int i10, byte b10, boolean z10, boolean z11);

    void readWindowUpdateFrame(int i3, int i10);
}
