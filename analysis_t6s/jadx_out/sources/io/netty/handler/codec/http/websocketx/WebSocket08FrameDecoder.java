package io.netty.handler.codec.http.websocketx;

import D0.c;
import androidx.compose.foundation.text.o;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteOrder;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class WebSocket08FrameDecoder extends ByteToMessageDecoder implements WebSocketFrameDecoder {
    private static final byte OPCODE_BINARY = 2;
    private static final byte OPCODE_CLOSE = 8;
    private static final byte OPCODE_CONT = 0;
    private static final byte OPCODE_PING = 9;
    private static final byte OPCODE_PONG = 10;
    private static final byte OPCODE_TEXT = 1;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) WebSocket08FrameDecoder.class);
    private final boolean allowExtensions;
    private final boolean allowMaskMismatch;
    private final boolean expectMaskedFrames;
    private int fragmentedFramesCount;
    private boolean frameFinalFlag;
    private boolean frameMasked;
    private int frameOpcode;
    private int framePayloadLen1;
    private long framePayloadLength;
    private int frameRsv;
    private byte[] maskingKey;
    private final long maxFramePayloadLength;
    private boolean receivedClosingHandshake;
    private State state;

    /* JADX INFO: renamed from: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State = iArr;
            try {
                iArr[State.READING_FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.READING_SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.READING_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.MASKING_KEY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.PAYLOAD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.CORRUPT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        READING_FIRST,
        READING_SECOND,
        READING_SIZE,
        MASKING_KEY,
        PAYLOAD,
        CORRUPT
    }

    public WebSocket08FrameDecoder(boolean z10, boolean z11, int i3) {
        this(z10, z11, i3, false);
    }

    private void protocolViolation(ChannelHandlerContext channelHandlerContext, String str) {
        protocolViolation(channelHandlerContext, new CorruptedFrameException(str));
    }

    private static int toFrameLength(long j) {
        if (j <= 2147483647L) {
            return (int) j;
        }
        throw new TooLongFrameException(o.i(j, "Length:"));
    }

    private void unmask(ByteBuf byteBuf) {
        int i3 = byteBuf.readerIndex();
        int iWriterIndex = byteBuf.writerIndex();
        ByteOrder byteOrderOrder = byteBuf.order();
        byte[] bArr = this.maskingKey;
        int iReverseBytes = (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        if (byteOrderOrder == ByteOrder.LITTLE_ENDIAN) {
            iReverseBytes = Integer.reverseBytes(iReverseBytes);
        }
        while (i3 + 3 < iWriterIndex) {
            byteBuf.setInt(i3, byteBuf.getInt(i3) ^ iReverseBytes);
            i3 += 4;
        }
        while (i3 < iWriterIndex) {
            byteBuf.setByte(i3, byteBuf.getByte(i3) ^ this.maskingKey[i3 % 4]);
            i3++;
        }
    }

    public void checkCloseFrameBody(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
        if (byteBuf == null || !byteBuf.isReadable()) {
            return;
        }
        if (byteBuf.readableBytes() == 1) {
            protocolViolation(channelHandlerContext, "Invalid close frame body");
        }
        int i3 = byteBuf.readerIndex();
        byteBuf.readerIndex(0);
        short s10 = byteBuf.readShort();
        if ((s10 >= 0 && s10 <= 999) || ((s10 >= 1004 && s10 <= 1006) || (s10 >= 1012 && s10 <= 2999))) {
            protocolViolation(channelHandlerContext, B.b(s10, "Invalid close frame getStatus code: "));
        }
        if (byteBuf.isReadable()) {
            try {
                new Utf8Validator().check(byteBuf);
            } catch (CorruptedFrameException e10) {
                protocolViolation(channelHandlerContext, e10);
            }
        }
        byteBuf.readerIndex(i3);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i3;
        if (this.receivedClosingHandshake) {
            byteBuf.skipBytes(actualReadableBytes());
            return;
        }
        switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[this.state.ordinal()]) {
            case 1:
                if (byteBuf.isReadable()) {
                    this.framePayloadLength = 0L;
                    byte b10 = byteBuf.readByte();
                    this.frameFinalFlag = (b10 & 128) != 0;
                    this.frameRsv = (b10 & 112) >> 4;
                    this.frameOpcode = b10 & 15;
                    InternalLogger internalLogger = logger;
                    if (internalLogger.isDebugEnabled()) {
                        internalLogger.debug("Decoding WebSocket Frame opCode={}", Integer.valueOf(this.frameOpcode));
                    }
                    this.state = State.READING_SECOND;
                    break;
                } else {
                    return;
                }
            case 2:
                if (byteBuf.isReadable()) {
                    byte b11 = byteBuf.readByte();
                    boolean z10 = (b11 & 128) != 0;
                    this.frameMasked = z10;
                    int i10 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                    this.framePayloadLen1 = i10;
                    if (this.frameRsv != 0 && !this.allowExtensions) {
                        protocolViolation(channelHandlerContext, "RSV != 0 and no extension negotiated, RSV:" + this.frameRsv);
                        return;
                    }
                    if (!this.allowMaskMismatch && this.expectMaskedFrames != z10) {
                        protocolViolation(channelHandlerContext, "received a frame that is not masked as expected");
                        return;
                    }
                    int i11 = this.frameOpcode;
                    if (i11 > 7) {
                        if (!this.frameFinalFlag) {
                            protocolViolation(channelHandlerContext, "fragmented control frame");
                            return;
                        }
                        if (i10 > 125) {
                            protocolViolation(channelHandlerContext, "control frame with payload length > 125 octets");
                            return;
                        }
                        if (i11 != 8 && i11 != 9 && i11 != 10) {
                            protocolViolation(channelHandlerContext, "control frame using reserved opcode " + this.frameOpcode);
                            return;
                        } else if (i11 == 8 && i10 == 1) {
                            protocolViolation(channelHandlerContext, "received close control frame with payload len 1");
                            return;
                        }
                    } else {
                        if (i11 != 0 && i11 != 1 && i11 != 2) {
                            protocolViolation(channelHandlerContext, "data frame using reserved opcode " + this.frameOpcode);
                            return;
                        }
                        int i12 = this.fragmentedFramesCount;
                        if (i12 == 0 && i11 == 0) {
                            protocolViolation(channelHandlerContext, "received continuation data frame outside fragmented message");
                            return;
                        } else if (i12 != 0 && i11 != 0 && i11 != 9) {
                            protocolViolation(channelHandlerContext, "received non-continuation data frame while inside fragmented message");
                            return;
                        }
                    }
                    this.state = State.READING_SIZE;
                    break;
                } else {
                    return;
                }
            case 3:
                int i13 = this.framePayloadLen1;
                if (i13 == 126) {
                    if (byteBuf.readableBytes() < 2) {
                        return;
                    }
                    long unsignedShort = byteBuf.readUnsignedShort();
                    this.framePayloadLength = unsignedShort;
                    if (unsignedShort < 126) {
                        protocolViolation(channelHandlerContext, "invalid data frame length (not using minimal length encoding)");
                        return;
                    }
                } else if (i13 != 127) {
                    this.framePayloadLength = i13;
                } else {
                    if (byteBuf.readableBytes() < 8) {
                        return;
                    }
                    long j = byteBuf.readLong();
                    this.framePayloadLength = j;
                    if (j < 65536) {
                        protocolViolation(channelHandlerContext, "invalid data frame length (not using minimal length encoding)");
                        return;
                    }
                }
                if (this.framePayloadLength <= this.maxFramePayloadLength) {
                    InternalLogger internalLogger2 = logger;
                    if (internalLogger2.isDebugEnabled()) {
                        internalLogger2.debug("Decoding WebSocket Frame length={}", Long.valueOf(this.framePayloadLength));
                    }
                    this.state = State.MASKING_KEY;
                    break;
                } else {
                    protocolViolation(channelHandlerContext, c.n(new StringBuilder("Max frame length of "), " has been exceeded.", this.maxFramePayloadLength));
                    return;
                }
            case 4:
                if (this.frameMasked) {
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    if (this.maskingKey == null) {
                        this.maskingKey = new byte[4];
                    }
                    byteBuf.readBytes(this.maskingKey);
                }
                this.state = State.PAYLOAD;
            case 5:
                if (byteBuf.readableBytes() < this.framePayloadLength) {
                    return;
                }
                ReferenceCounted referenceCounted = null;
                try {
                    ByteBuf bytes = ByteBufUtil.readBytes(channelHandlerContext.alloc(), byteBuf, toFrameLength(this.framePayloadLength));
                    this.state = State.READING_FIRST;
                    if (this.frameMasked) {
                        unmask(bytes);
                    }
                    int i14 = this.frameOpcode;
                    if (i14 == 9) {
                        list.add(new PingWebSocketFrame(this.frameFinalFlag, this.frameRsv, bytes));
                        return;
                    }
                    if (i14 == 10) {
                        list.add(new PongWebSocketFrame(this.frameFinalFlag, this.frameRsv, bytes));
                        return;
                    }
                    if (i14 == 8) {
                        this.receivedClosingHandshake = true;
                        checkCloseFrameBody(channelHandlerContext, bytes);
                        list.add(new CloseWebSocketFrame(this.frameFinalFlag, this.frameRsv, bytes));
                        return;
                    }
                    boolean z11 = this.frameFinalFlag;
                    if (z11) {
                        if (i14 != 9) {
                            this.fragmentedFramesCount = 0;
                        }
                        i3 = 1;
                    } else {
                        i3 = 1;
                        this.fragmentedFramesCount++;
                    }
                    if (i14 == i3) {
                        list.add(new TextWebSocketFrame(z11, this.frameRsv, bytes));
                        return;
                    }
                    if (i14 == 2) {
                        list.add(new BinaryWebSocketFrame(z11, this.frameRsv, bytes));
                        return;
                    } else if (i14 == 0) {
                        list.add(new ContinuationWebSocketFrame(z11, this.frameRsv, bytes));
                        return;
                    } else {
                        throw new UnsupportedOperationException("Cannot decode web socket frame with opcode: " + this.frameOpcode);
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        referenceCounted.release();
                    }
                    throw th;
                }
            case 6:
                if (byteBuf.isReadable()) {
                    byteBuf.readByte();
                    return;
                }
                return;
            default:
                throw new Error("Shouldn't reach here.");
        }
    }

    public WebSocket08FrameDecoder(boolean z10, boolean z11, int i3, boolean z12) {
        this.state = State.READING_FIRST;
        this.expectMaskedFrames = z10;
        this.allowMaskMismatch = z12;
        this.allowExtensions = z11;
        this.maxFramePayloadLength = i3;
    }

    private void protocolViolation(ChannelHandlerContext channelHandlerContext, CorruptedFrameException corruptedFrameException) {
        this.state = State.CORRUPT;
        if (!channelHandlerContext.channel().isActive()) {
            throw corruptedFrameException;
        }
        channelHandlerContext.writeAndFlush(this.receivedClosingHandshake ? Unpooled.EMPTY_BUFFER : new CloseWebSocketFrame(1002, (String) null)).addListener((GenericFutureListener<? extends Future<? super Void>>) ChannelFutureListener.CLOSE);
        throw corruptedFrameException;
    }
}
