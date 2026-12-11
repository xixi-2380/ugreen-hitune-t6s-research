package io.netty.handler.codec.haproxy;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.ProtocolDetectionResult;
import io.netty.util.CharsetUtil;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class HAProxyMessageDecoder extends ByteToMessageDecoder {
    private static final byte[] BINARY_PREFIX;
    private static final int BINARY_PREFIX_LENGTH;
    private static final int DELIMITER_LENGTH = 2;
    private static final ProtocolDetectionResult<HAProxyProtocolVersion> DETECTION_RESULT_V1;
    private static final ProtocolDetectionResult<HAProxyProtocolVersion> DETECTION_RESULT_V2;
    private static final byte[] TEXT_PREFIX;
    private static final int V1_MAX_LENGTH = 108;
    private static final int V2_MAX_LENGTH = 65551;
    private static final int V2_MAX_TLV = 65319;
    private static final int V2_MIN_LENGTH = 232;
    private int discardedBytes;
    private boolean discarding;
    private boolean finished;
    private final int v2MaxHeaderSize;
    private int version;

    static {
        byte[] bArr = {13, 10, 13, 10, 0, 13, 10, 81, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 73, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, 10};
        BINARY_PREFIX = bArr;
        TEXT_PREFIX = new byte[]{Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 82, 79, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK};
        BINARY_PREFIX_LENGTH = bArr.length;
        DETECTION_RESULT_V1 = ProtocolDetectionResult.detected(HAProxyProtocolVersion.V1);
        DETECTION_RESULT_V2 = ProtocolDetectionResult.detected(HAProxyProtocolVersion.V2);
    }

    public HAProxyMessageDecoder() {
        this.version = -1;
        this.v2MaxHeaderSize = V2_MAX_LENGTH;
    }

    private ByteBuf decodeLine(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        int iFindEndOfLine = findEndOfLine(byteBuf);
        if (this.discarding) {
            if (iFindEndOfLine >= 0) {
                byteBuf.readerIndex(iFindEndOfLine + (byteBuf.getByte(iFindEndOfLine) == 13 ? 2 : 1));
                this.discardedBytes = 0;
                this.discarding = false;
            } else {
                int i3 = byteBuf.readableBytes();
                this.discardedBytes = i3;
                byteBuf.skipBytes(i3);
            }
            return null;
        }
        if (iFindEndOfLine >= 0) {
            int i10 = iFindEndOfLine - byteBuf.readerIndex();
            if (i10 > 108) {
                byteBuf.readerIndex(iFindEndOfLine + 2);
                failOverLimit(channelHandlerContext, i10);
                return null;
            }
            ByteBuf slice = byteBuf.readSlice(i10);
            byteBuf.skipBytes(2);
            return slice;
        }
        int i11 = byteBuf.readableBytes();
        if (i11 > 108) {
            this.discardedBytes = i11;
            byteBuf.skipBytes(i11);
            this.discarding = true;
            failOverLimit(channelHandlerContext, "over " + this.discardedBytes);
        }
        return null;
    }

    private ByteBuf decodeStruct(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        int iFindEndOfHeader = findEndOfHeader(byteBuf);
        if (this.discarding) {
            if (iFindEndOfHeader >= 0) {
                byteBuf.readerIndex(iFindEndOfHeader);
                this.discardedBytes = 0;
                this.discarding = false;
            } else {
                int i3 = byteBuf.readableBytes();
                this.discardedBytes = i3;
                byteBuf.skipBytes(i3);
            }
            return null;
        }
        if (iFindEndOfHeader >= 0) {
            int i10 = iFindEndOfHeader - byteBuf.readerIndex();
            if (i10 <= this.v2MaxHeaderSize) {
                return byteBuf.readSlice(i10);
            }
            byteBuf.readerIndex(iFindEndOfHeader);
            failOverLimit(channelHandlerContext, i10);
            return null;
        }
        int i11 = byteBuf.readableBytes();
        if (i11 > this.v2MaxHeaderSize) {
            this.discardedBytes = i11;
            byteBuf.skipBytes(i11);
            this.discarding = true;
            failOverLimit(channelHandlerContext, "over " + this.discardedBytes);
        }
        return null;
    }

    public static ProtocolDetectionResult<HAProxyProtocolVersion> detectProtocol(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < 12) {
            return ProtocolDetectionResult.needsMoreData();
        }
        int i3 = byteBuf.readerIndex();
        if (match(BINARY_PREFIX, byteBuf, i3)) {
            return DETECTION_RESULT_V2;
        }
        return match(TEXT_PREFIX, byteBuf, i3) ? DETECTION_RESULT_V1 : ProtocolDetectionResult.invalid();
    }

    private void fail(ChannelHandlerContext channelHandlerContext, String str, Exception exc) {
        this.finished = true;
        channelHandlerContext.close();
        if (str != null && exc != null) {
            throw new HAProxyProtocolException(str, exc);
        }
        if (str != null) {
            throw new HAProxyProtocolException(str);
        }
        if (exc == null) {
        }
    }

    private void failOverLimit(ChannelHandlerContext channelHandlerContext, int i3) {
        failOverLimit(channelHandlerContext, String.valueOf(i3));
    }

    private static int findEndOfHeader(ByteBuf byteBuf) {
        int unsignedShort;
        int i3 = byteBuf.readableBytes();
        if (i3 >= 16 && i3 >= (unsignedShort = byteBuf.getUnsignedShort(byteBuf.readerIndex() + 14) + 16)) {
            return unsignedShort;
        }
        return -1;
    }

    private static int findEndOfLine(ByteBuf byteBuf) {
        int iWriterIndex = byteBuf.writerIndex();
        for (int i3 = byteBuf.readerIndex(); i3 < iWriterIndex; i3++) {
            if (byteBuf.getByte(i3) == 13 && i3 < iWriterIndex - 1 && byteBuf.getByte(i3 + 1) == 10) {
                return i3;
            }
        }
        return -1;
    }

    private static int findVersion(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < 13) {
            return -1;
        }
        int i3 = byteBuf.readerIndex();
        if (match(BINARY_PREFIX, byteBuf, i3)) {
            return byteBuf.getByte(i3 + BINARY_PREFIX_LENGTH);
        }
        return 1;
    }

    private static boolean match(byte[] bArr, ByteBuf byteBuf, int i3) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (byteBuf.getByte(i3 + i10) != bArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        super.channelRead(channelHandlerContext, obj);
        if (this.finished) {
            channelHandlerContext.pipeline().remove(this);
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (this.version == -1) {
            int iFindVersion = findVersion(byteBuf);
            this.version = iFindVersion;
            if (iFindVersion == -1) {
                return;
            }
        }
        ByteBuf byteBufDecodeLine = this.version == 1 ? decodeLine(channelHandlerContext, byteBuf) : decodeStruct(channelHandlerContext, byteBuf);
        if (byteBufDecodeLine != null) {
            this.finished = true;
            try {
                if (this.version == 1) {
                    list.add(HAProxyMessage.decodeHeader(byteBufDecodeLine.toString(CharsetUtil.US_ASCII)));
                } else {
                    list.add(HAProxyMessage.decodeHeader(byteBufDecodeLine));
                }
            } catch (HAProxyProtocolException e10) {
                fail(channelHandlerContext, null, e10);
            }
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public boolean isSingleDecode() {
        return true;
    }

    private void failOverLimit(ChannelHandlerContext channelHandlerContext, String str) {
        fail(channelHandlerContext, "header length (" + str + ") exceeds the allowed maximum (" + (this.version == 1 ? 108 : this.v2MaxHeaderSize) + ')', null);
    }

    public HAProxyMessageDecoder(int i3) {
        this.version = -1;
        if (i3 < 1) {
            this.v2MaxHeaderSize = 232;
            return;
        }
        if (i3 > V2_MAX_TLV) {
            this.v2MaxHeaderSize = V2_MAX_LENGTH;
            return;
        }
        int i10 = i3 + 232;
        if (i10 > V2_MAX_LENGTH) {
            this.v2MaxHeaderSize = V2_MAX_LENGTH;
        } else {
            this.v2MaxHeaderSize = i10;
        }
    }
}
