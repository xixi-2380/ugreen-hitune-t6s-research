package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class CloseWebSocketFrame extends WebSocketFrame {
    public CloseWebSocketFrame() {
        super(Unpooled.buffer(0));
    }

    private static ByteBuf newBinaryData(int i3, String str) {
        if (str == null) {
            str = "";
        }
        ByteBuf byteBufBuffer = Unpooled.buffer(str.length() + 2);
        byteBufBuffer.writeShort(i3);
        if (!str.isEmpty()) {
            byteBufBuffer.writeCharSequence(str, CharsetUtil.UTF_8);
        }
        byteBufBuffer.readerIndex(0);
        return byteBufBuffer;
    }

    public String reasonText() {
        ByteBuf byteBufContent = content();
        if (byteBufContent == null || byteBufContent.capacity() <= 2) {
            return "";
        }
        byteBufContent.readerIndex(2);
        String string = byteBufContent.toString(CharsetUtil.UTF_8);
        byteBufContent.readerIndex(0);
        return string;
    }

    public int statusCode() {
        ByteBuf byteBufContent = content();
        if (byteBufContent == null || byteBufContent.capacity() == 0) {
            return -1;
        }
        byteBufContent.readerIndex(0);
        short s10 = byteBufContent.readShort();
        byteBufContent.readerIndex(0);
        return s10;
    }

    public CloseWebSocketFrame(int i3, String str) {
        this(true, 0, i3, str);
    }

    public CloseWebSocketFrame(boolean z10, int i3) {
        this(z10, i3, Unpooled.buffer(0));
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame copy() {
        return (CloseWebSocketFrame) super.copy();
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame duplicate() {
        return (CloseWebSocketFrame) super.duplicate();
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame replace(ByteBuf byteBuf) {
        return new CloseWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame retainedDuplicate() {
        return (CloseWebSocketFrame) super.retainedDuplicate();
    }

    public CloseWebSocketFrame(boolean z10, int i3, int i10, String str) {
        super(z10, i3, newBinaryData(i10, str));
    }

    public CloseWebSocketFrame(boolean z10, int i3, ByteBuf byteBuf) {
        super(z10, i3, byteBuf);
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame retain(int i3) {
        super.retain(i3);
        return this;
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
