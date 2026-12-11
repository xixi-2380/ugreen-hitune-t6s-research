package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.FileRegion;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class HttpObjectEncoder<H extends HttpMessage> extends MessageToMessageEncoder<Object> {
    private static final ByteBuf CRLF_BUF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(2).writeByte(13).writeByte(10));
    static final int CRLF_SHORT = 3338;
    private static final float HEADERS_WEIGHT_HISTORICAL = 0.8f;
    private static final float HEADERS_WEIGHT_NEW = 0.2f;
    private static final int ST_CONTENT_ALWAYS_EMPTY = 3;
    private static final int ST_CONTENT_CHUNK = 2;
    private static final int ST_CONTENT_NON_CHUNK = 1;
    private static final int ST_INIT = 0;
    private static final float TRAILERS_WEIGHT_HISTORICAL = 0.8f;
    private static final float TRAILERS_WEIGHT_NEW = 0.2f;
    private static final byte[] ZERO_CRLF_CRLF;
    private static final ByteBuf ZERO_CRLF_CRLF_BUF;
    private static final int ZERO_CRLF_MEDIUM = 3149066;
    private int state = 0;
    private float headersEncodedSizeAccumulator = 256.0f;
    private float trailersEncodedSizeAccumulator = 256.0f;

    static {
        byte[] bArr = {48, 13, 10, 13, 10};
        ZERO_CRLF_CRLF = bArr;
        ZERO_CRLF_CRLF_BUF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(bArr.length).writeBytes(bArr));
    }

    private static long contentLength(Object obj) {
        if (obj instanceof HttpContent) {
            return ((HttpContent) obj).content().readableBytes();
        }
        if (obj instanceof ByteBuf) {
            return ((ByteBuf) obj).readableBytes();
        }
        if (obj instanceof FileRegion) {
            return ((FileRegion) obj).count();
        }
        throw new IllegalStateException("unexpected message type: " + StringUtil.simpleClassName(obj));
    }

    private static Object encodeAndRetain(Object obj) {
        if (obj instanceof ByteBuf) {
            return ((ByteBuf) obj).retain();
        }
        if (obj instanceof HttpContent) {
            return ((HttpContent) obj).content().retain();
        }
        if (obj instanceof FileRegion) {
            return ((FileRegion) obj).retain();
        }
        throw new IllegalStateException("unexpected message type: " + StringUtil.simpleClassName(obj));
    }

    @Deprecated
    public static void encodeAscii(String str, ByteBuf byteBuf) {
        byteBuf.writeCharSequence(str, CharsetUtil.US_ASCII);
    }

    private void encodeChunkedContent(ChannelHandlerContext channelHandlerContext, Object obj, long j, List<Object> list) {
        if (j > 0) {
            String hexString = Long.toHexString(j);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(hexString.length() + 2);
            byteBufBuffer.writeCharSequence(hexString, CharsetUtil.US_ASCII);
            ByteBufUtil.writeShortBE(byteBufBuffer, CRLF_SHORT);
            list.add(byteBufBuffer);
            list.add(encodeAndRetain(obj));
            list.add(CRLF_BUF.duplicate());
        }
        if (!(obj instanceof LastHttpContent)) {
            if (j == 0) {
                list.add(encodeAndRetain(obj));
                return;
            }
            return;
        }
        HttpHeaders httpHeadersTrailingHeaders = ((LastHttpContent) obj).trailingHeaders();
        if (httpHeadersTrailingHeaders.isEmpty()) {
            list.add(ZERO_CRLF_CRLF_BUF.duplicate());
            return;
        }
        ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer((int) this.trailersEncodedSizeAccumulator);
        ByteBufUtil.writeMediumBE(byteBufBuffer2, ZERO_CRLF_MEDIUM);
        encodeHeaders(httpHeadersTrailingHeaders, byteBufBuffer2);
        ByteBufUtil.writeShortBE(byteBufBuffer2, CRLF_SHORT);
        this.trailersEncodedSizeAccumulator = (this.trailersEncodedSizeAccumulator * 0.8f) + (padSizeForAccumulation(byteBufBuffer2.readableBytes()) * 0.2f);
        list.add(byteBufBuffer2);
    }

    private static int padSizeForAccumulation(int i3) {
        return (i3 << 2) / 3;
    }

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return (obj instanceof HttpObject) || (obj instanceof ByteBuf) || (obj instanceof FileRegion);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:63:0x0104  */
    @Override // io.netty.handler.codec.MessageToMessageEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, Object obj, List<Object> list) throws Exception {
        ByteBuf byteBufBuffer;
        HttpObjectEncoder<H> httpObjectEncoder;
        Object obj2;
        List<Object> list2;
        int i3;
        if (!(obj instanceof HttpMessage)) {
            byteBufBuffer = null;
        } else {
            if (this.state != 0) {
                throw new IllegalStateException("unexpected message type: " + StringUtil.simpleClassName(obj));
            }
            HttpMessage httpMessage = (HttpMessage) obj;
            byteBufBuffer = channelHandlerContext.alloc().buffer((int) this.headersEncodedSizeAccumulator);
            encodeInitialLine(byteBufBuffer, httpMessage);
            if (isContentAlwaysEmpty(httpMessage)) {
                i3 = 3;
            } else {
                i3 = HttpUtil.isTransferEncodingChunked(httpMessage) ? 2 : 1;
            }
            this.state = i3;
            sanitizeHeadersBeforeEncode(httpMessage, i3 == 3);
            encodeHeaders(httpMessage.headers(), byteBufBuffer);
            ByteBufUtil.writeShortBE(byteBufBuffer, CRLF_SHORT);
            this.headersEncodedSizeAccumulator = (this.headersEncodedSizeAccumulator * 0.8f) + (padSizeForAccumulation(byteBufBuffer.readableBytes()) * 0.2f);
        }
        boolean z10 = obj instanceof ByteBuf;
        if (z10) {
            ByteBuf byteBuf = (ByteBuf) obj;
            if (!byteBuf.isReadable()) {
                list.add(byteBuf.retain());
                return;
            }
        }
        boolean z11 = obj instanceof HttpContent;
        if (!z11 && !z10 && !(obj instanceof FileRegion)) {
            if (byteBufBuffer != null) {
                list.add(byteBufBuffer);
                return;
            }
            return;
        }
        int i10 = this.state;
        if (i10 == 0) {
            throw new IllegalStateException("unexpected message type: " + StringUtil.simpleClassName(obj));
        }
        if (i10 == 1) {
            httpObjectEncoder = this;
            obj2 = obj;
            list2 = list;
            long jContentLength = contentLength(obj2);
            if (jContentLength > 0) {
                if (byteBufBuffer == null || byteBufBuffer.writableBytes() < jContentLength || !z11) {
                    if (byteBufBuffer != null) {
                        list2.add(byteBufBuffer);
                    }
                    list2.add(encodeAndRetain(obj2));
                } else {
                    byteBufBuffer.writeBytes(((HttpContent) obj2).content());
                    list2.add(byteBufBuffer);
                }
                if (obj2 instanceof LastHttpContent) {
                    httpObjectEncoder.state = 0;
                }
            } else if (byteBufBuffer != null) {
                list2.add(byteBufBuffer);
            } else {
                list2.add(Unpooled.EMPTY_BUFFER);
            }
        } else if (i10 == 2) {
            if (byteBufBuffer != null) {
                list.add(byteBufBuffer);
            }
            httpObjectEncoder = this;
            httpObjectEncoder.encodeChunkedContent(channelHandlerContext, obj, contentLength(obj), list);
            obj2 = obj;
        } else {
            if (i10 != 3) {
                throw new Error();
            }
            httpObjectEncoder = this;
            obj2 = obj;
            list2 = list;
            if (byteBufBuffer != null) {
                list2.add(byteBufBuffer);
            } else {
                list2.add(Unpooled.EMPTY_BUFFER);
            }
        }
        if (obj2 instanceof LastHttpContent) {
            httpObjectEncoder.state = 0;
        }
    }

    public void encodeHeaders(HttpHeaders httpHeaders, ByteBuf byteBuf) {
        Iterator<Map.Entry<CharSequence, CharSequence>> itIteratorCharSequence = httpHeaders.iteratorCharSequence();
        while (itIteratorCharSequence.hasNext()) {
            Map.Entry<CharSequence, CharSequence> next = itIteratorCharSequence.next();
            HttpHeadersEncoder.encoderHeader(next.getKey(), next.getValue(), byteBuf);
        }
    }

    public abstract void encodeInitialLine(ByteBuf byteBuf, H h10) throws Exception;

    public boolean isContentAlwaysEmpty(H h10) {
        return false;
    }

    public void sanitizeHeadersBeforeEncode(H h10, boolean z10) {
    }
}
