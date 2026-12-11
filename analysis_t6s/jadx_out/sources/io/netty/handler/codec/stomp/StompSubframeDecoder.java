package io.netty.handler.codec.stomp;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.AsciiString;
import io.netty.util.internal.AppendableCharSequence;
import java.util.List;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class StompSubframeDecoder extends ReplayingDecoder<State> {
    private static final int DEFAULT_CHUNK_SIZE = 8132;
    private static final int DEFAULT_MAX_LINE_LENGTH = 1024;
    private int alreadyReadChunkSize;
    private long contentLength;
    private LastStompContentSubframe lastContent;
    private final int maxChunkSize;
    private final int maxLineLength;
    private final boolean validateHeaders;

    /* JADX INFO: renamed from: io.netty.handler.codec.stomp.StompSubframeDecoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State = iArr;
            try {
                iArr[State.SKIP_CONTROL_CHARACTERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.READ_HEADERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.BAD_FRAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.READ_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[State.FINALIZE_FRAME_READ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        SKIP_CONTROL_CHARACTERS,
        READ_HEADERS,
        READ_CONTENT,
        FINALIZE_FRAME_READ,
        BAD_FRAME,
        INVALID_CHUNK
    }

    public StompSubframeDecoder() {
        this(1024, DEFAULT_CHUNK_SIZE);
    }

    private static long getContentLength(StompHeaders stompHeaders, long j) {
        AsciiString asciiString = StompHeaders.CONTENT_LENGTH;
        long j2 = stompHeaders.getLong(asciiString, j);
        if (j2 >= 0) {
            return j2;
        }
        throw new DecoderException(((Object) asciiString) + " must be non-negative");
    }

    private void invalidHeader(String str, String str2) {
        if (str != null) {
            str2 = o.o(str, ":", str2);
        }
        throw new IllegalArgumentException(c.k("a header value or name contains a prohibited character ':', ", str2));
    }

    private void invalidLineLength() {
        throw new TooLongFrameException(o.p(new StringBuilder("An STOMP line is larger than "), this.maxLineLength, " bytes."));
    }

    private StompCommand readCommand(ByteBuf byteBuf) {
        StompCommand stompCommandValueOf;
        String line = readLine(byteBuf, 16);
        try {
            stompCommandValueOf = StompCommand.valueOf(line);
        } catch (IllegalArgumentException unused) {
            stompCommandValueOf = null;
        }
        if (stompCommandValueOf == null) {
            try {
                stompCommandValueOf = StompCommand.valueOf(line.toUpperCase(Locale.US));
            } catch (IllegalArgumentException unused2) {
            }
        }
        if (stompCommandValueOf != null) {
            return stompCommandValueOf;
        }
        throw new DecoderException("failed to read command from channel");
    }

    private boolean readHeader(StompHeaders stompHeaders, AppendableCharSequence appendableCharSequence, ByteBuf byteBuf) {
        appendableCharSequence.reset();
        String string = null;
        int i3 = 0;
        boolean z10 = false;
        while (true) {
            byte b10 = byteBuf.readByte();
            if (b10 == 58 && string == null) {
                string = appendableCharSequence.toString();
                appendableCharSequence.reset();
                z10 = true;
            } else if (b10 == 13) {
                continue;
            } else {
                if (b10 == 10) {
                    break;
                }
                if (i3 >= this.maxLineLength) {
                    invalidLineLength();
                }
                if (b10 == 58 && string != null) {
                    z10 = false;
                }
                i3++;
                appendableCharSequence.append((char) b10);
            }
        }
        if (string == null && i3 == 0) {
            return false;
        }
        if (z10) {
            stompHeaders.add(string, appendableCharSequence.toString());
        } else if (this.validateHeaders) {
            invalidHeader(string, appendableCharSequence.toString());
        }
        return true;
    }

    private State readHeaders(ByteBuf byteBuf, StompHeaders stompHeaders) {
        while (readHeader(stompHeaders, new AppendableCharSequence(128), byteBuf)) {
        }
        if (stompHeaders.contains(StompHeaders.CONTENT_LENGTH)) {
            long contentLength = getContentLength(stompHeaders, 0L);
            this.contentLength = contentLength;
            if (contentLength == 0) {
                return State.FINALIZE_FRAME_READ;
            }
        }
        return State.READ_CONTENT;
    }

    private String readLine(ByteBuf byteBuf, int i3) {
        AppendableCharSequence appendableCharSequence = new AppendableCharSequence(i3);
        int i10 = 0;
        while (true) {
            byte b10 = byteBuf.readByte();
            if (b10 != 13) {
                if (b10 == 10) {
                    return appendableCharSequence.toString();
                }
                if (i10 >= this.maxLineLength) {
                    invalidLineLength();
                }
                i10++;
                appendableCharSequence.append((char) b10);
            }
        }
    }

    private void resetDecoder() {
        checkpoint(State.SKIP_CONTROL_CHARACTERS);
        this.contentLength = -1L;
        this.alreadyReadChunkSize = 0;
        this.lastContent = null;
    }

    private static void skipControlCharacters(ByteBuf byteBuf) {
        while (true) {
            byte b10 = byteBuf.readByte();
            if (b10 != 13 && b10 != 10) {
                byteBuf.readerIndex(byteBuf.readerIndex() - 1);
                return;
            }
        }
    }

    private static void skipNullCharacter(ByteBuf byteBuf) {
        byte b10 = byteBuf.readByte();
        if (b10 != 0) {
            throw new IllegalStateException(d1.m(b10, "unexpected byte in buffer ", " while expecting NULL byte"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005c A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009d A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7 A[Catch: Exception -> 0x0092, TRY_LEAVE, TryCatch #2 {Exception -> 0x0092, blocks: (B:15:0x0042, B:47:0x00e3, B:49:0x00ea, B:50:0x00ee, B:20:0x0055, B:23:0x005c, B:26:0x0061, B:28:0x0069, B:31:0x0071, B:33:0x0085, B:36:0x0094, B:38:0x009d, B:40:0x00b0, B:42:0x00b8, B:44:0x00c8, B:46:0x00d7, B:52:0x00f7, B:43:0x00bf), top: B:67:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        StompCommand command;
        DefaultStompHeadersSubframe defaultStompHeadersSubframe;
        DefaultStompHeadersSubframe defaultStompHeadersSubframe2;
        int i3;
        int i10;
        int i11;
        long j;
        int iIndexOf;
        int iWriterIndex;
        ByteBuf bytes;
        int i12;
        ByteBuf bytes2;
        int i13;
        int[] iArr = AnonymousClass1.$SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State;
        int i14 = iArr[state().ordinal()];
        try {
            try {
                try {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            if (i14 == 3) {
                                byteBuf.skipBytes(actualReadableBytes());
                                return;
                            }
                        }
                        i3 = iArr[state().ordinal()];
                        if (i3 != 4) {
                            i10 = byteBuf.readableBytes();
                            if (i10 == 0) {
                                return;
                            }
                            i11 = this.maxChunkSize;
                            if (i10 > i11) {
                                i10 = i11;
                            }
                            j = this.contentLength;
                            if (j >= 0) {
                                i12 = (int) (j - ((long) this.alreadyReadChunkSize));
                                if (i10 > i12) {
                                    i10 = i12;
                                }
                                bytes2 = ByteBufUtil.readBytes(channelHandlerContext.alloc(), byteBuf, i10);
                                i13 = this.alreadyReadChunkSize + i10;
                                this.alreadyReadChunkSize = i13;
                                if (i13 >= this.contentLength) {
                                    list.add(new DefaultStompContentSubframe(bytes2));
                                    return;
                                } else {
                                    this.lastContent = new DefaultLastStompContentSubframe(bytes2);
                                    checkpoint(State.FINALIZE_FRAME_READ);
                                }
                            } else {
                                iIndexOf = ByteBufUtil.indexOf(byteBuf, byteBuf.readerIndex(), byteBuf.writerIndex(), (byte) 0);
                                if (iIndexOf == byteBuf.readerIndex()) {
                                    checkpoint(State.FINALIZE_FRAME_READ);
                                } else {
                                    if (iIndexOf > 0) {
                                        iWriterIndex = iIndexOf - byteBuf.readerIndex();
                                    } else {
                                        iWriterIndex = byteBuf.writerIndex() - byteBuf.readerIndex();
                                    }
                                    bytes = ByteBufUtil.readBytes(channelHandlerContext.alloc(), byteBuf, iWriterIndex);
                                    this.alreadyReadChunkSize += iWriterIndex;
                                    if (iIndexOf > 0) {
                                        list.add(new DefaultStompContentSubframe(bytes));
                                        return;
                                    } else {
                                        this.lastContent = new DefaultLastStompContentSubframe(bytes);
                                        checkpoint(State.FINALIZE_FRAME_READ);
                                    }
                                }
                            }
                        } else if (i3 != 5) {
                            return;
                        }
                        skipNullCharacter(byteBuf);
                        if (this.lastContent == null) {
                            this.lastContent = LastStompContentSubframe.EMPTY_LAST_CONTENT;
                        }
                        list.add(this.lastContent);
                        resetDecoder();
                        return;
                    }
                    skipControlCharacters(byteBuf);
                    checkpoint(State.READ_HEADERS);
                    i3 = iArr[state().ordinal()];
                    if (i3 != 4) {
                        i10 = byteBuf.readableBytes();
                        if (i10 == 0) {
                            return;
                        }
                        i11 = this.maxChunkSize;
                        if (i10 > i11) {
                            i10 = i11;
                        }
                        j = this.contentLength;
                        if (j >= 0) {
                            i12 = (int) (j - ((long) this.alreadyReadChunkSize));
                            if (i10 > i12) {
                                i10 = i12;
                            }
                            bytes2 = ByteBufUtil.readBytes(channelHandlerContext.alloc(), byteBuf, i10);
                            i13 = this.alreadyReadChunkSize + i10;
                            this.alreadyReadChunkSize = i13;
                            if (i13 >= this.contentLength) {
                                list.add(new DefaultStompContentSubframe(bytes2));
                                return;
                            } else {
                                this.lastContent = new DefaultLastStompContentSubframe(bytes2);
                                checkpoint(State.FINALIZE_FRAME_READ);
                            }
                        } else {
                            iIndexOf = ByteBufUtil.indexOf(byteBuf, byteBuf.readerIndex(), byteBuf.writerIndex(), (byte) 0);
                            if (iIndexOf == byteBuf.readerIndex()) {
                                checkpoint(State.FINALIZE_FRAME_READ);
                            } else {
                                if (iIndexOf > 0) {
                                    iWriterIndex = iIndexOf - byteBuf.readerIndex();
                                } else {
                                    iWriterIndex = byteBuf.writerIndex() - byteBuf.readerIndex();
                                }
                                bytes = ByteBufUtil.readBytes(channelHandlerContext.alloc(), byteBuf, iWriterIndex);
                                this.alreadyReadChunkSize += iWriterIndex;
                                if (iIndexOf > 0) {
                                    list.add(new DefaultStompContentSubframe(bytes));
                                    return;
                                } else {
                                    this.lastContent = new DefaultLastStompContentSubframe(bytes);
                                    checkpoint(State.FINALIZE_FRAME_READ);
                                }
                            }
                        }
                    } else if (i3 != 5) {
                        return;
                    }
                    skipNullCharacter(byteBuf);
                    if (this.lastContent == null) {
                        this.lastContent = LastStompContentSubframe.EMPTY_LAST_CONTENT;
                    }
                    list.add(this.lastContent);
                    resetDecoder();
                    return;
                } catch (Exception e10) {
                    DefaultLastStompContentSubframe defaultLastStompContentSubframe = new DefaultLastStompContentSubframe(Unpooled.EMPTY_BUFFER);
                    defaultLastStompContentSubframe.setDecoderResult(DecoderResult.failure(e10));
                    list.add(defaultLastStompContentSubframe);
                    checkpoint(State.BAD_FRAME);
                    return;
                }
                checkpoint(readHeaders(byteBuf, defaultStompHeadersSubframe2.headers()));
                list.add(defaultStompHeadersSubframe2);
            } catch (Exception e11) {
                e = e11;
                defaultStompHeadersSubframe = defaultStompHeadersSubframe2;
                if (defaultStompHeadersSubframe == null) {
                    defaultStompHeadersSubframe = new DefaultStompHeadersSubframe(command);
                }
                defaultStompHeadersSubframe.setDecoderResult(DecoderResult.failure(e));
                list.add(defaultStompHeadersSubframe);
                checkpoint(State.BAD_FRAME);
                return;
            }
            command = readCommand(byteBuf);
            defaultStompHeadersSubframe2 = new DefaultStompHeadersSubframe(command);
        } catch (Exception e12) {
            e = e12;
        }
        command = StompCommand.UNKNOWN;
        defaultStompHeadersSubframe = null;
    }

    public StompSubframeDecoder(boolean z10) {
        this(1024, DEFAULT_CHUNK_SIZE, z10);
    }

    public StompSubframeDecoder(int i3, int i10) {
        this(i3, i10, false);
    }

    public StompSubframeDecoder(int i3, int i10, boolean z10) {
        super(State.SKIP_CONTROL_CHARACTERS);
        this.contentLength = -1L;
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "maxLineLength must be a positive integer: "));
        }
        if (i10 > 0) {
            this.maxChunkSize = i10;
            this.maxLineLength = i3;
            this.validateHeaders = z10;
            return;
        }
        throw new IllegalArgumentException(B.b(i10, "maxChunkSize must be a positive integer: "));
    }
}
