package io.netty.handler.codec.http;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.AppendableCharSequence;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class HttpObjectDecoder extends ByteToMessageDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String EMPTY_VALUE = "";
    private long chunkSize;
    private final boolean chunkedSupported;
    private long contentLength;
    private State currentState;
    private final HeaderParser headerParser;
    private final LineParser lineParser;
    private final int maxChunkSize;
    private HttpMessage message;
    private CharSequence name;
    private volatile boolean resetRequested;
    private LastHttpContent trailer;
    protected final boolean validateHeaders;
    private CharSequence value;

    /* JADX INFO: renamed from: io.netty.handler.codec.http.HttpObjectDecoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State = iArr;
            try {
                iArr[State.SKIP_CONTROL_CHARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNK_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_INITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_HEADER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_VARIABLE_LENGTH_CONTENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_FIXED_LENGTH_CONTENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNKED_CONTENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNK_DELIMITER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.READ_CHUNK_FOOTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.BAD_MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[State.UPGRADED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class HeaderParser implements ByteProcessor {
        private final int maxLength;
        private final AppendableCharSequence seq;
        private int size;

        public HeaderParser(AppendableCharSequence appendableCharSequence, int i3) {
            this.seq = appendableCharSequence;
            this.maxLength = i3;
        }

        public TooLongFrameException newException(int i3) {
            return new TooLongFrameException(d1.m(i3, "HTTP header is larger than ", " bytes."));
        }

        public AppendableCharSequence parse(ByteBuf byteBuf) {
            int i3 = this.size;
            this.seq.reset();
            int iForEachByte = byteBuf.forEachByte(this);
            if (iForEachByte == -1) {
                this.size = i3;
                return null;
            }
            byteBuf.readerIndex(iForEachByte + 1);
            return this.seq;
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b10) throws Exception {
            char c = (char) (b10 & 255);
            if (c == '\r') {
                return true;
            }
            if (c == '\n') {
                return false;
            }
            int i3 = this.size + 1;
            this.size = i3;
            int i10 = this.maxLength;
            if (i3 > i10) {
                throw newException(i10);
            }
            this.seq.append(c);
            return true;
        }

        public void reset() {
            this.size = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class LineParser extends HeaderParser {
        public LineParser(AppendableCharSequence appendableCharSequence, int i3) {
            super(appendableCharSequence, i3);
        }

        @Override // io.netty.handler.codec.http.HttpObjectDecoder.HeaderParser
        public TooLongFrameException newException(int i3) {
            return new TooLongFrameException(d1.m(i3, "An HTTP line is larger than ", " bytes."));
        }

        @Override // io.netty.handler.codec.http.HttpObjectDecoder.HeaderParser
        public AppendableCharSequence parse(ByteBuf byteBuf) {
            reset();
            return super.parse(byteBuf);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        SKIP_CONTROL_CHARS,
        READ_INITIAL,
        READ_HEADER,
        READ_VARIABLE_LENGTH_CONTENT,
        READ_FIXED_LENGTH_CONTENT,
        READ_CHUNK_SIZE,
        READ_CHUNKED_CONTENT,
        READ_CHUNK_DELIMITER,
        READ_CHUNK_FOOTER,
        BAD_MESSAGE,
        UPGRADED
    }

    public HttpObjectDecoder() {
        this(4096, 8192, 8192, true);
    }

    private long contentLength() {
        if (this.contentLength == Long.MIN_VALUE) {
            this.contentLength = HttpUtil.getContentLength(this.message, -1L);
        }
        return this.contentLength;
    }

    private static int findEndOfString(AppendableCharSequence appendableCharSequence) {
        for (int length = appendableCharSequence.length() - 1; length > 0; length--) {
            if (!Character.isWhitespace(appendableCharSequence.charAtUnsafe(length))) {
                return length + 1;
            }
        }
        return 0;
    }

    private static int findNonWhitespace(AppendableCharSequence appendableCharSequence, int i3) {
        while (i3 < appendableCharSequence.length()) {
            if (!Character.isWhitespace(appendableCharSequence.charAtUnsafe(i3))) {
                return i3;
            }
            i3++;
        }
        return appendableCharSequence.length();
    }

    private static int findWhitespace(AppendableCharSequence appendableCharSequence, int i3) {
        while (i3 < appendableCharSequence.length()) {
            if (Character.isWhitespace(appendableCharSequence.charAtUnsafe(i3))) {
                return i3;
            }
            i3++;
        }
        return appendableCharSequence.length();
    }

    private static int getChunkSize(String str) {
        String strTrim = str.trim();
        for (int i3 = 0; i3 < strTrim.length(); i3++) {
            char cCharAt = strTrim.charAt(i3);
            if (cCharAt == ';' || Character.isWhitespace(cCharAt) || Character.isISOControl(cCharAt)) {
                strTrim = strTrim.substring(0, i3);
                break;
            }
        }
        return Integer.parseInt(strTrim, 16);
    }

    private HttpContent invalidChunk(ByteBuf byteBuf, Exception exc) {
        this.currentState = State.BAD_MESSAGE;
        byteBuf.skipBytes(byteBuf.readableBytes());
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER);
        defaultLastHttpContent.setDecoderResult(DecoderResult.failure(exc));
        this.message = null;
        this.trailer = null;
        return defaultLastHttpContent;
    }

    private HttpMessage invalidMessage(ByteBuf byteBuf, Exception exc) {
        this.currentState = State.BAD_MESSAGE;
        byteBuf.skipBytes(byteBuf.readableBytes());
        HttpMessage httpMessage = this.message;
        if (httpMessage != null) {
            httpMessage.setDecoderResult(DecoderResult.failure(exc));
        } else {
            HttpMessage httpMessageCreateInvalidMessage = createInvalidMessage();
            this.message = httpMessageCreateInvalidMessage;
            httpMessageCreateInvalidMessage.setDecoderResult(DecoderResult.failure(exc));
        }
        HttpMessage httpMessage2 = this.message;
        this.message = null;
        return httpMessage2;
    }

    private State readHeaders(ByteBuf byteBuf) {
        HttpMessage httpMessage = this.message;
        HttpHeaders httpHeadersHeaders = httpMessage.headers();
        AppendableCharSequence appendableCharSequence = this.headerParser.parse(byteBuf);
        if (appendableCharSequence == null) {
            return null;
        }
        if (appendableCharSequence.length() > 0) {
            do {
                char cCharAt = appendableCharSequence.charAt(0);
                CharSequence charSequence = this.name;
                if (charSequence == null || !(cCharAt == ' ' || cCharAt == '\t')) {
                    if (charSequence != null) {
                        httpHeadersHeaders.add(charSequence, this.value);
                    }
                    splitHeader(appendableCharSequence);
                } else {
                    this.value = o.g(' ', String.valueOf(this.value), appendableCharSequence.toString().trim());
                }
                appendableCharSequence = this.headerParser.parse(byteBuf);
                if (appendableCharSequence == null) {
                    return null;
                }
            } while (appendableCharSequence.length() > 0);
        }
        CharSequence charSequence2 = this.name;
        if (charSequence2 != null) {
            httpHeadersHeaders.add(charSequence2, this.value);
        }
        this.name = null;
        this.value = null;
        if (isContentAlwaysEmpty(httpMessage)) {
            HttpUtil.setTransferEncodingChunked(httpMessage, false);
            return State.SKIP_CONTROL_CHARS;
        }
        if (HttpUtil.isTransferEncodingChunked(httpMessage)) {
            return State.READ_CHUNK_SIZE;
        }
        return contentLength() >= 0 ? State.READ_FIXED_LENGTH_CONTENT : State.READ_VARIABLE_LENGTH_CONTENT;
    }

    private LastHttpContent readTrailingHeaders(ByteBuf byteBuf) {
        AppendableCharSequence appendableCharSequence = this.headerParser.parse(byteBuf);
        if (appendableCharSequence == null) {
            return null;
        }
        if (appendableCharSequence.length() <= 0) {
            return LastHttpContent.EMPTY_LAST_CONTENT;
        }
        LastHttpContent defaultLastHttpContent = this.trailer;
        if (defaultLastHttpContent == null) {
            defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER, this.validateHeaders);
            this.trailer = defaultLastHttpContent;
        }
        CharSequence charSequence = null;
        do {
            char cCharAt = appendableCharSequence.charAt(0);
            if (charSequence == null || !(cCharAt == ' ' || cCharAt == '\t')) {
                splitHeader(appendableCharSequence);
                CharSequence charSequence2 = this.name;
                if (!HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(charSequence2) && !HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(charSequence2) && !HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(charSequence2)) {
                    defaultLastHttpContent.trailingHeaders().add(charSequence2, this.value);
                }
                charSequence = this.name;
                this.name = null;
                this.value = null;
            } else {
                List<String> all = defaultLastHttpContent.trailingHeaders().getAll(charSequence);
                if (!all.isEmpty()) {
                    int size = all.size() - 1;
                    String strTrim = appendableCharSequence.toString().trim();
                    all.set(size, all.get(size) + strTrim);
                }
            }
            appendableCharSequence = this.headerParser.parse(byteBuf);
            if (appendableCharSequence == null) {
                return null;
            }
        } while (appendableCharSequence.length() > 0);
        this.trailer = null;
        return defaultLastHttpContent;
    }

    private void resetNow() {
        HttpResponse httpResponse;
        HttpMessage httpMessage = this.message;
        this.message = null;
        this.name = null;
        this.value = null;
        this.contentLength = Long.MIN_VALUE;
        this.lineParser.reset();
        this.headerParser.reset();
        this.trailer = null;
        if (!isDecodingRequest() && (httpResponse = (HttpResponse) httpMessage) != null && isSwitchingToNonHttp1Protocol(httpResponse)) {
            this.currentState = State.UPGRADED;
        } else {
            this.resetRequested = false;
            this.currentState = State.SKIP_CONTROL_CHARS;
        }
    }

    private static boolean skipControlCharacters(ByteBuf byteBuf) {
        boolean z10;
        int iWriterIndex = byteBuf.writerIndex();
        int i3 = byteBuf.readerIndex();
        while (iWriterIndex > i3) {
            int i10 = i3 + 1;
            short unsignedByte = byteBuf.getUnsignedByte(i3);
            if (!Character.isISOControl(unsignedByte) && !Character.isWhitespace(unsignedByte)) {
                z10 = true;
                byteBuf.readerIndex(i3);
                return z10;
            }
            i3 = i10;
        }
        z10 = false;
        byteBuf.readerIndex(i3);
        return z10;
    }

    private void splitHeader(AppendableCharSequence appendableCharSequence) {
        char cCharAt;
        int length = appendableCharSequence.length();
        int iFindNonWhitespace = findNonWhitespace(appendableCharSequence, 0);
        int i3 = iFindNonWhitespace;
        while (i3 < length && (cCharAt = appendableCharSequence.charAt(i3)) != ':' && !Character.isWhitespace(cCharAt)) {
            i3++;
        }
        int i10 = i3;
        while (i10 < length) {
            if (appendableCharSequence.charAt(i10) == ':') {
                i10++;
                break;
            }
            i10++;
        }
        this.name = appendableCharSequence.subStringUnsafe(iFindNonWhitespace, i3);
        int iFindNonWhitespace2 = findNonWhitespace(appendableCharSequence, i10);
        if (iFindNonWhitespace2 == length) {
            this.value = "";
        } else {
            this.value = appendableCharSequence.subStringUnsafe(iFindNonWhitespace2, findEndOfString(appendableCharSequence));
        }
    }

    private static String[] splitInitialLine(AppendableCharSequence appendableCharSequence) {
        int iFindNonWhitespace = findNonWhitespace(appendableCharSequence, 0);
        int iFindWhitespace = findWhitespace(appendableCharSequence, iFindNonWhitespace);
        int iFindNonWhitespace2 = findNonWhitespace(appendableCharSequence, iFindWhitespace);
        int iFindWhitespace2 = findWhitespace(appendableCharSequence, iFindNonWhitespace2);
        int iFindNonWhitespace3 = findNonWhitespace(appendableCharSequence, iFindWhitespace2);
        int iFindEndOfString = findEndOfString(appendableCharSequence);
        return new String[]{appendableCharSequence.subStringUnsafe(iFindNonWhitespace, iFindWhitespace), appendableCharSequence.subStringUnsafe(iFindNonWhitespace2, iFindWhitespace2), iFindNonWhitespace3 < iFindEndOfString ? appendableCharSequence.subStringUnsafe(iFindNonWhitespace3, iFindEndOfString) : ""};
    }

    public abstract HttpMessage createInvalidMessage();

    public abstract HttpMessage createMessage(String[] strArr) throws Exception;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x018b A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:79:0x0145, B:82:0x014c, B:86:0x015a, B:90:0x0168, B:95:0x0171, B:97:0x017a, B:99:0x017d, B:101:0x018b, B:103:0x018f, B:105:0x0195, B:106:0x019c, B:107:0x019d), top: B:113:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x018f A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:79:0x0145, B:82:0x014c, B:86:0x015a, B:90:0x0168, B:95:0x0171, B:97:0x017a, B:99:0x017d, B:101:0x018b, B:103:0x018f, B:105:0x0195, B:106:0x019c, B:107:0x019d), top: B:113:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0195 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:79:0x0145, B:82:0x014c, B:86:0x015a, B:90:0x0168, B:95:0x0171, B:97:0x017a, B:99:0x017d, B:101:0x018b, B:103:0x018f, B:105:0x0195, B:106:0x019c, B:107:0x019d), top: B:113:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x019d A[Catch: Exception -> 0x016f, TRY_LEAVE, TryCatch #0 {Exception -> 0x016f, blocks: (B:79:0x0145, B:82:0x014c, B:86:0x015a, B:90:0x0168, B:95:0x0171, B:97:0x017a, B:99:0x017d, B:101:0x018b, B:103:0x018f, B:105:0x0195, B:106:0x019c, B:107:0x019d), top: B:113:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109 A[LOOP:0: B:56:0x00f7->B:60:0x0109, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x012a  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b A[Catch: Exception -> 0x0138, TryCatch #2 {Exception -> 0x0138, blocks: (B:69:0x0122, B:72:0x012b, B:74:0x0133, B:78:0x013b), top: B:116:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0133 A[Catch: Exception -> 0x0138, TryCatch #2 {Exception -> 0x0138, blocks: (B:69:0x0122, B:72:0x012b, B:74:0x0133, B:78:0x013b), top: B:116:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x013b A[Catch: Exception -> 0x0138, TRY_LEAVE, TryCatch #2 {Exception -> 0x0138, blocks: (B:69:0x0122, B:72:0x012b, B:74:0x0133, B:78:0x013b), top: B:116:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x014b  */
    /* JADX WARN: Code duplicated, block: B:82:0x014c A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:79:0x0145, B:82:0x014c, B:86:0x015a, B:90:0x0168, B:95:0x0171, B:97:0x017a, B:99:0x017d, B:101:0x018b, B:103:0x018f, B:105:0x0195, B:106:0x019c, B:107:0x019d), top: B:113:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0157  */
    /* JADX WARN: Code duplicated, block: B:86:0x015a A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:79:0x0145, B:82:0x014c, B:86:0x015a, B:90:0x0168, B:95:0x0171, B:97:0x017a, B:99:0x017d, B:101:0x018b, B:103:0x018f, B:105:0x0195, B:106:0x019c, B:107:0x019d), top: B:113:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX WARN: Code duplicated, block: B:97:0x017a A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:79:0x0145, B:82:0x014c, B:86:0x015a, B:90:0x0168, B:95:0x0171, B:97:0x017a, B:99:0x017d, B:101:0x018b, B:103:0x018f, B:105:0x0195, B:106:0x019c, B:107:0x019d), top: B:113:0x0145 }] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        AppendableCharSequence appendableCharSequence;
        String[] strArrSplitInitialLine;
        State headers;
        int i3;
        long jContentLength;
        int iWriterIndex;
        int i10;
        int i11;
        int iMin;
        if (this.resetRequested) {
            resetNow();
        }
        int[] iArr = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State;
        switch (iArr[this.currentState.ordinal()]) {
            case 1:
                if (skipControlCharacters(byteBuf)) {
                    this.currentState = State.READ_INITIAL;
                    try {
                        appendableCharSequence = this.lineParser.parse(byteBuf);
                        if (appendableCharSequence == null) {
                            return;
                        }
                        strArrSplitInitialLine = splitInitialLine(appendableCharSequence);
                        if (strArrSplitInitialLine.length < 3) {
                            this.currentState = State.SKIP_CONTROL_CHARS;
                            return;
                        }
                        this.message = createMessage(strArrSplitInitialLine);
                        this.currentState = State.READ_HEADER;
                        try {
                            headers = readHeaders(byteBuf);
                            if (headers == null) {
                                return;
                            }
                            this.currentState = headers;
                            i3 = iArr[headers.ordinal()];
                            if (i3 == 1) {
                                list.add(this.message);
                                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                                resetNow();
                                return;
                            }
                            if (i3 == 2) {
                                if (!this.chunkedSupported) {
                                    throw new IllegalArgumentException("Chunked messages not supported");
                                }
                                list.add(this.message);
                                return;
                            }
                            jContentLength = contentLength();
                            if (jContentLength != 0 && (jContentLength != -1 || !isDecodingRequest())) {
                                list.add(this.message);
                                if (headers == State.READ_FIXED_LENGTH_CONTENT) {
                                    this.chunkSize = jContentLength;
                                    return;
                                }
                                return;
                            }
                            list.add(this.message);
                            list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                            resetNow();
                            return;
                        } catch (Exception e10) {
                            list.add(invalidMessage(byteBuf, e10));
                            return;
                        }
                    } catch (Exception e11) {
                        list.add(invalidMessage(byteBuf, e11));
                        return;
                    }
                }
                return;
            case 2:
                try {
                    AppendableCharSequence appendableCharSequence2 = this.lineParser.parse(byteBuf);
                    if (appendableCharSequence2 == null) {
                        return;
                    }
                    int chunkSize = getChunkSize(appendableCharSequence2.toString());
                    this.chunkSize = chunkSize;
                    if (chunkSize == 0) {
                        this.currentState = State.READ_CHUNK_FOOTER;
                        return;
                    }
                    this.currentState = State.READ_CHUNKED_CONTENT;
                    iMin = Math.min(Math.min((int) this.chunkSize, this.maxChunkSize), byteBuf.readableBytes());
                    if (iMin == 0) {
                        return;
                    }
                    DefaultHttpContent defaultHttpContent = new DefaultHttpContent(byteBuf.readRetainedSlice(iMin));
                    this.chunkSize -= (long) iMin;
                    list.add(defaultHttpContent);
                    if (this.chunkSize != 0) {
                        return;
                    }
                    this.currentState = State.READ_CHUNK_DELIMITER;
                    iWriterIndex = byteBuf.writerIndex();
                    i10 = byteBuf.readerIndex();
                    while (iWriterIndex > i10) {
                        i11 = i10 + 1;
                        if (byteBuf.getByte(i10) == 10) {
                            this.currentState = State.READ_CHUNK_SIZE;
                            i10 = i11;
                            byteBuf.readerIndex(i10);
                            return;
                        }
                        i10 = i11;
                    }
                    byteBuf.readerIndex(i10);
                    return;
                } catch (Exception e12) {
                    list.add(invalidChunk(byteBuf, e12));
                    return;
                }
            case 3:
                appendableCharSequence = this.lineParser.parse(byteBuf);
                if (appendableCharSequence == null) {
                    return;
                }
                strArrSplitInitialLine = splitInitialLine(appendableCharSequence);
                if (strArrSplitInitialLine.length < 3) {
                    this.currentState = State.SKIP_CONTROL_CHARS;
                    return;
                }
                this.message = createMessage(strArrSplitInitialLine);
                this.currentState = State.READ_HEADER;
                headers = readHeaders(byteBuf);
                if (headers == null) {
                    return;
                }
                this.currentState = headers;
                i3 = iArr[headers.ordinal()];
                if (i3 == 1) {
                    list.add(this.message);
                    list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                    resetNow();
                    return;
                }
                if (i3 == 2) {
                    if (!this.chunkedSupported) {
                        throw new IllegalArgumentException("Chunked messages not supported");
                    }
                    list.add(this.message);
                    return;
                }
                jContentLength = contentLength();
                if (jContentLength != 0) {
                    list.add(this.message);
                    if (headers == State.READ_FIXED_LENGTH_CONTENT) {
                        this.chunkSize = jContentLength;
                        return;
                    }
                    return;
                }
                list.add(this.message);
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                resetNow();
                return;
            case 4:
                headers = readHeaders(byteBuf);
                if (headers == null) {
                    return;
                }
                this.currentState = headers;
                i3 = iArr[headers.ordinal()];
                if (i3 == 1) {
                    list.add(this.message);
                    list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                    resetNow();
                    return;
                }
                if (i3 == 2) {
                    if (!this.chunkedSupported) {
                        throw new IllegalArgumentException("Chunked messages not supported");
                    }
                    list.add(this.message);
                    return;
                }
                jContentLength = contentLength();
                if (jContentLength != 0) {
                    list.add(this.message);
                    if (headers == State.READ_FIXED_LENGTH_CONTENT) {
                        this.chunkSize = jContentLength;
                        return;
                    }
                    return;
                }
                list.add(this.message);
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                resetNow();
                return;
            case 5:
                int iMin2 = Math.min(byteBuf.readableBytes(), this.maxChunkSize);
                if (iMin2 > 0) {
                    list.add(new DefaultHttpContent(byteBuf.readRetainedSlice(iMin2)));
                    return;
                }
                return;
            case 6:
                int i12 = byteBuf.readableBytes();
                if (i12 == 0) {
                    return;
                }
                int iMin3 = Math.min(i12, this.maxChunkSize);
                long j = iMin3;
                long j2 = this.chunkSize;
                if (j > j2) {
                    iMin3 = (int) j2;
                }
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(iMin3);
                long j3 = this.chunkSize - ((long) iMin3);
                this.chunkSize = j3;
                if (j3 != 0) {
                    list.add(new DefaultHttpContent(retainedSlice));
                    return;
                } else {
                    list.add(new DefaultLastHttpContent(retainedSlice, this.validateHeaders));
                    resetNow();
                    return;
                }
            case 7:
                iMin = Math.min(Math.min((int) this.chunkSize, this.maxChunkSize), byteBuf.readableBytes());
                if (iMin == 0) {
                    return;
                }
                DefaultHttpContent defaultHttpContent2 = new DefaultHttpContent(byteBuf.readRetainedSlice(iMin));
                this.chunkSize -= (long) iMin;
                list.add(defaultHttpContent2);
                if (this.chunkSize != 0) {
                    return;
                }
                this.currentState = State.READ_CHUNK_DELIMITER;
                iWriterIndex = byteBuf.writerIndex();
                i10 = byteBuf.readerIndex();
                while (iWriterIndex > i10) {
                    i11 = i10 + 1;
                    if (byteBuf.getByte(i10) == 10) {
                        this.currentState = State.READ_CHUNK_SIZE;
                        i10 = i11;
                        byteBuf.readerIndex(i10);
                        return;
                    }
                    i10 = i11;
                }
                byteBuf.readerIndex(i10);
                return;
            case 8:
                iWriterIndex = byteBuf.writerIndex();
                i10 = byteBuf.readerIndex();
                while (iWriterIndex > i10) {
                    i11 = i10 + 1;
                    if (byteBuf.getByte(i10) == 10) {
                        this.currentState = State.READ_CHUNK_SIZE;
                        i10 = i11;
                        byteBuf.readerIndex(i10);
                        return;
                    }
                    i10 = i11;
                }
                byteBuf.readerIndex(i10);
                return;
            case 9:
                try {
                    LastHttpContent trailingHeaders = readTrailingHeaders(byteBuf);
                    if (trailingHeaders == null) {
                        return;
                    }
                    list.add(trailingHeaders);
                    resetNow();
                    return;
                } catch (Exception e13) {
                    list.add(invalidChunk(byteBuf, e13));
                    return;
                }
            case 10:
                byteBuf.skipBytes(byteBuf.readableBytes());
                return;
            case 11:
                int i13 = byteBuf.readableBytes();
                if (i13 > 0) {
                    list.add(byteBuf.readBytes(i13));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        super.decodeLast(channelHandlerContext, byteBuf, list);
        if (this.resetRequested) {
            resetNow();
        }
        HttpMessage httpMessage = this.message;
        if (httpMessage != null) {
            boolean zIsTransferEncodingChunked = HttpUtil.isTransferEncodingChunked(httpMessage);
            if (this.currentState == State.READ_VARIABLE_LENGTH_CONTENT && !byteBuf.isReadable() && !zIsTransferEncodingChunked) {
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                resetNow();
            } else {
                if (this.currentState == State.READ_HEADER) {
                    list.add(invalidMessage(Unpooled.EMPTY_BUFFER, new PrematureChannelClosureException("Connection closed before received headers")));
                    resetNow();
                    return;
                }
                if (!isDecodingRequest() && !zIsTransferEncodingChunked && contentLength() <= 0) {
                    list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                }
                resetNow();
            }
        }
    }

    public boolean isContentAlwaysEmpty(HttpMessage httpMessage) {
        if (httpMessage instanceof HttpResponse) {
            HttpResponse httpResponse = (HttpResponse) httpMessage;
            int iCode = httpResponse.status().code();
            if (iCode >= 100 && iCode < 200) {
                return (iCode == 101 && !httpResponse.headers().contains(HttpHeaderNames.SEC_WEBSOCKET_ACCEPT) && httpResponse.headers().contains((CharSequence) HttpHeaderNames.UPGRADE, (CharSequence) HttpHeaderValues.WEBSOCKET, true)) ? false : true;
            }
            if (iCode == 204 || iCode == 304) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean isDecodingRequest();

    public boolean isSwitchingToNonHttp1Protocol(HttpResponse httpResponse) {
        if (httpResponse.status().code() != HttpResponseStatus.SWITCHING_PROTOCOLS.code()) {
            return false;
        }
        String str = httpResponse.headers().get(HttpHeaderNames.UPGRADE);
        if (str != null) {
            return (str.contains(HttpVersion.HTTP_1_0.text()) || str.contains(HttpVersion.HTTP_1_1.text())) ? false : true;
        }
        return true;
    }

    public void reset() {
        this.resetRequested = true;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        int i3;
        if ((obj instanceof HttpExpectationFailedEvent) && ((i3 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[this.currentState.ordinal()]) == 2 || i3 == 5 || i3 == 6)) {
            reset();
        }
        super.userEventTriggered(channelHandlerContext, obj);
    }

    public HttpObjectDecoder(int i3, int i10, int i11, boolean z10) {
        this(i3, i10, i11, z10, true);
    }

    public HttpObjectDecoder(int i3, int i10, int i11, boolean z10, boolean z11) {
        this(i3, i10, i11, z10, z11, 128);
    }

    public HttpObjectDecoder(int i3, int i10, int i11, boolean z10, boolean z11, int i12) {
        this.contentLength = Long.MIN_VALUE;
        this.currentState = State.SKIP_CONTROL_CHARS;
        if (i3 <= 0) {
            throw new IllegalArgumentException(B.b(i3, "maxInitialLineLength must be a positive integer: "));
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException(B.b(i10, "maxHeaderSize must be a positive integer: "));
        }
        if (i11 > 0) {
            AppendableCharSequence appendableCharSequence = new AppendableCharSequence(i12);
            this.lineParser = new LineParser(appendableCharSequence, i3);
            this.headerParser = new HeaderParser(appendableCharSequence, i10);
            this.maxChunkSize = i11;
            this.chunkedSupported = z10;
            this.validateHeaders = z11;
            return;
        }
        throw new IllegalArgumentException(B.b(i11, "maxChunkSize must be a positive integer: "));
    }
}
