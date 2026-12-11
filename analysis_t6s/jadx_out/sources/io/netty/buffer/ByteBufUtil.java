package io.netty.buffer;

import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.Recycler;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ByteBufUtil {
    private static final FastThreadLocal<CharBuffer> CHAR_BUFFERS;
    static final ByteBufAllocator DEFAULT_ALLOCATOR;
    private static final ByteProcessor FIND_NON_ASCII;
    private static final int MAX_BYTES_PER_CHAR_UTF8;
    private static final int MAX_CHAR_BUFFER_SIZE;
    private static final int THREAD_LOCAL_BUFFER_SIZE;
    static final int WRITE_CHUNK_SIZE = 8192;
    private static final byte WRITE_UTF_UNKNOWN = 63;
    private static final InternalLogger logger;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ThreadLocalDirectByteBuf extends UnpooledDirectByteBuf {
        private static final Recycler<ThreadLocalDirectByteBuf> RECYCLER = new Recycler<ThreadLocalDirectByteBuf>() { // from class: io.netty.buffer.ByteBufUtil.ThreadLocalDirectByteBuf.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.Recycler
            public ThreadLocalDirectByteBuf newObject(Recycler.Handle<ThreadLocalDirectByteBuf> handle) {
                return new ThreadLocalDirectByteBuf(handle);
            }
        };
        private final Recycler.Handle<ThreadLocalDirectByteBuf> handle;

        public static ThreadLocalDirectByteBuf newInstance() {
            ThreadLocalDirectByteBuf threadLocalDirectByteBuf = RECYCLER.get();
            threadLocalDirectByteBuf.setRefCnt(1);
            return threadLocalDirectByteBuf;
        }

        @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractReferenceCountedByteBuf
        public void deallocate() {
            if (capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
                super.deallocate();
            } else {
                clear();
                this.handle.recycle(this);
            }
        }

        private ThreadLocalDirectByteBuf(Recycler.Handle<ThreadLocalDirectByteBuf> handle) {
            super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
            this.handle = handle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ThreadLocalUnsafeDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
        private static final Recycler<ThreadLocalUnsafeDirectByteBuf> RECYCLER = new Recycler<ThreadLocalUnsafeDirectByteBuf>() { // from class: io.netty.buffer.ByteBufUtil.ThreadLocalUnsafeDirectByteBuf.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.Recycler
            public ThreadLocalUnsafeDirectByteBuf newObject(Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> handle) {
                return new ThreadLocalUnsafeDirectByteBuf(handle);
            }
        };
        private final Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> handle;

        public static ThreadLocalUnsafeDirectByteBuf newInstance() {
            ThreadLocalUnsafeDirectByteBuf threadLocalUnsafeDirectByteBuf = RECYCLER.get();
            threadLocalUnsafeDirectByteBuf.setRefCnt(1);
            return threadLocalUnsafeDirectByteBuf;
        }

        @Override // io.netty.buffer.UnpooledUnsafeDirectByteBuf, io.netty.buffer.AbstractReferenceCountedByteBuf
        public void deallocate() {
            if (capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
                super.deallocate();
            } else {
                clear();
                this.handle.recycle(this);
            }
        }

        private ThreadLocalUnsafeDirectByteBuf(Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> handle) {
            super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
            this.handle = handle;
        }
    }

    static {
        ByteBufAllocator byteBufAllocator;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) ByteBufUtil.class);
        logger = internalLoggerFactory;
        CHAR_BUFFERS = new FastThreadLocal<CharBuffer>() { // from class: io.netty.buffer.ByteBufUtil.1
            @Override // io.netty.util.concurrent.FastThreadLocal
            public CharBuffer initialValue() throws Exception {
                return CharBuffer.allocate(1024);
            }
        };
        MAX_BYTES_PER_CHAR_UTF8 = (int) CharsetUtil.encoder(CharsetUtil.UTF_8).maxBytesPerChar();
        String strTrim = SystemPropertyUtil.get("io.netty.allocator.type", PlatformDependent.isAndroid() ? "unpooled" : "pooled").toLowerCase(Locale.US).trim();
        if ("unpooled".equals(strTrim)) {
            byteBufAllocator = UnpooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: {}", strTrim);
        } else if ("pooled".equals(strTrim)) {
            byteBufAllocator = PooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: {}", strTrim);
        } else {
            byteBufAllocator = PooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: pooled (unknown: {})", strTrim);
        }
        DEFAULT_ALLOCATOR = byteBufAllocator;
        int i3 = SystemPropertyUtil.getInt("io.netty.threadLocalDirectBufferSize", 0);
        THREAD_LOCAL_BUFFER_SIZE = i3;
        internalLoggerFactory.debug("-Dio.netty.threadLocalDirectBufferSize: {}", Integer.valueOf(i3));
        int i10 = SystemPropertyUtil.getInt("io.netty.maxThreadLocalCharBufferSize", 16384);
        MAX_CHAR_BUFFER_SIZE = i10;
        internalLoggerFactory.debug("-Dio.netty.maxThreadLocalCharBufferSize: {}", Integer.valueOf(i10));
        FIND_NON_ASCII = new ByteProcessor() { // from class: io.netty.buffer.ByteBufUtil.2
            @Override // io.netty.util.ByteProcessor
            public boolean process(byte b10) {
                return b10 >= 0;
            }
        };
    }

    private ByteBufUtil() {
    }

    public static void appendPrettyHexDump(StringBuilder sb2, ByteBuf byteBuf) {
        appendPrettyHexDump(sb2, byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static int compare(ByteBuf byteBuf, ByteBuf byteBuf2) {
        long jCompareUintBigEndianA;
        int i3 = byteBuf.readableBytes();
        int i10 = byteBuf2.readableBytes();
        int iMin = Math.min(i3, i10);
        int i11 = iMin >>> 2;
        int i12 = iMin & 3;
        int i13 = byteBuf.readerIndex();
        int i14 = byteBuf2.readerIndex();
        if (i11 > 0) {
            boolean z10 = byteBuf.order() == ByteOrder.BIG_ENDIAN;
            int i15 = i11 << 2;
            if (byteBuf.order() == byteBuf2.order()) {
                jCompareUintBigEndianA = z10 ? compareUintBigEndian(byteBuf, byteBuf2, i13, i14, i15) : compareUintLittleEndian(byteBuf, byteBuf2, i13, i14, i15);
            } else {
                jCompareUintBigEndianA = z10 ? compareUintBigEndianA(byteBuf, byteBuf2, i13, i14, i15) : compareUintBigEndianB(byteBuf, byteBuf2, i13, i14, i15);
            }
            if (jCompareUintBigEndianA != 0) {
                return (int) Math.min(2147483647L, Math.max(-2147483648L, jCompareUintBigEndianA));
            }
            i13 += i15;
            i14 += i15;
        }
        int i16 = i12 + i13;
        while (i13 < i16) {
            int unsignedByte = byteBuf.getUnsignedByte(i13) - byteBuf2.getUnsignedByte(i14);
            if (unsignedByte != 0) {
                return unsignedByte;
            }
            i13++;
            i14++;
        }
        return i3 - i10;
    }

    private static long compareUintBigEndian(ByteBuf byteBuf, ByteBuf byteBuf2, int i3, int i10, int i11) {
        int i12 = i11 + i3;
        while (i3 < i12) {
            long unsignedInt = byteBuf.getUnsignedInt(i3) - byteBuf2.getUnsignedInt(i10);
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i3 += 4;
            i10 += 4;
        }
        return 0L;
    }

    private static long compareUintBigEndianA(ByteBuf byteBuf, ByteBuf byteBuf2, int i3, int i10, int i11) {
        int i12 = i11 + i3;
        while (i3 < i12) {
            long unsignedInt = byteBuf.getUnsignedInt(i3) - byteBuf2.getUnsignedIntLE(i10);
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i3 += 4;
            i10 += 4;
        }
        return 0L;
    }

    private static long compareUintBigEndianB(ByteBuf byteBuf, ByteBuf byteBuf2, int i3, int i10, int i11) {
        int i12 = i11 + i3;
        while (i3 < i12) {
            long unsignedIntLE = byteBuf.getUnsignedIntLE(i3) - byteBuf2.getUnsignedInt(i10);
            if (unsignedIntLE != 0) {
                return unsignedIntLE;
            }
            i3 += 4;
            i10 += 4;
        }
        return 0L;
    }

    private static long compareUintLittleEndian(ByteBuf byteBuf, ByteBuf byteBuf2, int i3, int i10, int i11) {
        int i12 = i11 + i3;
        while (i3 < i12) {
            long unsignedIntLE = byteBuf.getUnsignedIntLE(i3) - byteBuf2.getUnsignedIntLE(i10);
            if (unsignedIntLE != 0) {
                return unsignedIntLE;
            }
            i3 += 4;
            i10 += 4;
        }
        return 0L;
    }

    public static void copy(AsciiString asciiString, ByteBuf byteBuf) {
        copy(asciiString, 0, byteBuf, asciiString.length());
    }

    public static byte decodeHexByte(CharSequence charSequence, int i3) {
        return StringUtil.decodeHexByte(charSequence, i3);
    }

    public static byte[] decodeHexDump(CharSequence charSequence) {
        return StringUtil.decodeHexDump(charSequence, 0, charSequence.length());
    }

    public static String decodeString(ByteBuf byteBuf, int i3, int i10, Charset charset) {
        if (i10 == 0) {
            return "";
        }
        CharsetDecoder charsetDecoderDecoder = CharsetUtil.decoder(charset);
        int iMaxCharsPerByte = (int) (((double) i10) * ((double) charsetDecoderDecoder.maxCharsPerByte()));
        FastThreadLocal<CharBuffer> fastThreadLocal = CHAR_BUFFERS;
        CharBuffer charBufferAllocate = fastThreadLocal.get();
        if (charBufferAllocate.length() < iMaxCharsPerByte) {
            charBufferAllocate = CharBuffer.allocate(iMaxCharsPerByte);
            if (iMaxCharsPerByte <= MAX_CHAR_BUFFER_SIZE) {
                fastThreadLocal.set(charBufferAllocate);
            }
        } else {
            charBufferAllocate.clear();
        }
        if (byteBuf.nioBufferCount() == 1) {
            decodeString(charsetDecoderDecoder, byteBuf.nioBuffer(i3, i10), charBufferAllocate);
        } else {
            ByteBuf byteBufHeapBuffer = byteBuf.alloc().heapBuffer(i10);
            try {
                byteBufHeapBuffer.writeBytes(byteBuf, i3, i10);
                decodeString(charsetDecoderDecoder, byteBufHeapBuffer.internalNioBuffer(byteBufHeapBuffer.readerIndex(), i10), charBufferAllocate);
            } finally {
                byteBufHeapBuffer.release();
            }
        }
        return charBufferAllocate.flip().toString();
    }

    public static ByteBuf encodeString(ByteBufAllocator byteBufAllocator, CharBuffer charBuffer, Charset charset) {
        return encodeString0(byteBufAllocator, false, charBuffer, charset, 0);
    }

    public static ByteBuf encodeString0(ByteBufAllocator byteBufAllocator, boolean z10, CharBuffer charBuffer, Charset charset, int i3) {
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        int iRemaining = ((int) (((double) charBuffer.remaining()) * ((double) charsetEncoderEncoder.maxBytesPerChar()))) + i3;
        ByteBuf byteBufHeapBuffer = z10 ? byteBufAllocator.heapBuffer(iRemaining) : byteBufAllocator.buffer(iRemaining);
        try {
            try {
                ByteBuffer byteBufferInternalNioBuffer = byteBufHeapBuffer.internalNioBuffer(byteBufHeapBuffer.readerIndex(), iRemaining);
                int iPosition = byteBufferInternalNioBuffer.position();
                CoderResult coderResultEncode = charsetEncoderEncoder.encode(charBuffer, byteBufferInternalNioBuffer, true);
                if (!coderResultEncode.isUnderflow()) {
                    coderResultEncode.throwException();
                }
                CoderResult coderResultFlush = charsetEncoderEncoder.flush(byteBufferInternalNioBuffer);
                if (!coderResultFlush.isUnderflow()) {
                    coderResultFlush.throwException();
                }
                byteBufHeapBuffer.writerIndex((byteBufHeapBuffer.writerIndex() + byteBufferInternalNioBuffer.position()) - iPosition);
                return byteBufHeapBuffer;
            } catch (CharacterCodingException e10) {
                throw new IllegalStateException(e10);
            }
        } catch (Throwable th) {
            byteBufHeapBuffer.release();
            throw th;
        }
    }

    public static boolean ensureWritableSuccess(int i3) {
        return i3 == 0 || i3 == 2;
    }

    public static boolean equals(ByteBuf byteBuf, int i3, ByteBuf byteBuf2, int i10, int i11) {
        if (i3 < 0 || i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("All indexes and lengths must be non-negative");
        }
        if (byteBuf.writerIndex() - i11 < i3 || byteBuf2.writerIndex() - i11 < i10) {
            return false;
        }
        int i12 = i11 >>> 3;
        if (byteBuf.order() == byteBuf2.order()) {
            while (i12 > 0) {
                if (byteBuf.getLong(i3) != byteBuf2.getLong(i10)) {
                    return false;
                }
                i3 += 8;
                i10 += 8;
                i12--;
            }
        } else {
            while (i12 > 0) {
                if (byteBuf.getLong(i3) != swapLong(byteBuf2.getLong(i10))) {
                    return false;
                }
                i3 += 8;
                i10 += 8;
                i12--;
            }
        }
        for (int i13 = i11 & 7; i13 > 0; i13--) {
            if (byteBuf.getByte(i3) != byteBuf2.getByte(i10)) {
                return false;
            }
            i3++;
            i10++;
        }
        return true;
    }

    private static int firstIndexOf(ByteBuf byteBuf, int i3, int i10, byte b10) {
        int iMax = Math.max(i3, 0);
        if (iMax >= i10 || byteBuf.capacity() == 0) {
            return -1;
        }
        return byteBuf.forEachByte(iMax, i10 - iMax, new ByteProcessor.IndexOfProcessor(b10));
    }

    public static byte[] getBytes(ByteBuf byteBuf) {
        return getBytes(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static int hashCode(ByteBuf byteBuf) {
        int iSwapInt;
        int i3 = byteBuf.readableBytes();
        int i10 = i3 >>> 2;
        int i11 = i3 & 3;
        int i12 = byteBuf.readerIndex();
        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
            iSwapInt = 1;
            while (i10 > 0) {
                iSwapInt = (iSwapInt * 31) + byteBuf.getInt(i12);
                i12 += 4;
                i10--;
            }
        } else {
            iSwapInt = 1;
            while (i10 > 0) {
                iSwapInt = (iSwapInt * 31) + swapInt(byteBuf.getInt(i12));
                i12 += 4;
                i10--;
            }
        }
        while (i11 > 0) {
            iSwapInt = (iSwapInt * 31) + byteBuf.getByte(i12);
            i11--;
            i12++;
        }
        if (iSwapInt == 0) {
            return 1;
        }
        return iSwapInt;
    }

    public static String hexDump(ByteBuf byteBuf) {
        return hexDump(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static int indexOf(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i3 = (byteBuf2.readableBytes() - byteBuf.readableBytes()) + 1;
        for (int i10 = 0; i10 < i3; i10++) {
            if (equals(byteBuf, byteBuf.readerIndex(), byteBuf2, byteBuf2.readerIndex() + i10, byteBuf.readableBytes())) {
                return byteBuf2.readerIndex() + i10;
            }
        }
        return -1;
    }

    private static boolean isAscii(ByteBuf byteBuf, int i3, int i10) {
        return byteBuf.forEachByte(i3, i10, FIND_NON_ASCII) == -1;
    }

    public static boolean isText(ByteBuf byteBuf, Charset charset) {
        return isText(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), charset);
    }

    private static boolean isUtf8(ByteBuf byteBuf, int i3, int i10) {
        int i11;
        int i12;
        int i13 = i10 + i3;
        while (i3 < i13) {
            int i14 = i3 + 1;
            byte b10 = byteBuf.getByte(i3);
            if ((b10 & 128) == 0) {
                i3 = i14;
            } else if ((b10 & 224) == 192) {
                if (i14 >= i13) {
                    return false;
                }
                i3 += 2;
                if ((byteBuf.getByte(i14) & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128 || (b10 & 255) < 194) {
                    return false;
                }
            } else if ((b10 & Mmi.AU_MMI_START_ROLESWAP) == 224) {
                if (i14 > i13 - 2) {
                    return false;
                }
                int i15 = i3 + 2;
                byte b11 = byteBuf.getByte(i14);
                i3 += 3;
                byte b12 = byteBuf.getByte(i15);
                if ((b11 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128 || (b12 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128 || ((i11 = b10 & 15) == 0 && (b11 & 255) < 160)) {
                    return false;
                }
                if (i11 == 13 && (b11 & 255) > 159) {
                    return false;
                }
            } else {
                if ((b10 & Mmi.AU_MMI_AV_PAUSE) != 240 || i14 > i13 - 3) {
                    return false;
                }
                byte b13 = byteBuf.getByte(i14);
                int i16 = i3 + 3;
                byte b14 = byteBuf.getByte(i3 + 2);
                i3 += 4;
                byte b15 = byteBuf.getByte(i16);
                if ((b13 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128 || (b14 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128 || (b15 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128 || (i12 = b10 & 255) > 244 || ((i12 == 240 && (b13 & 255) < 144) || (i12 == 244 && (b13 & 255) > 143))) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int lastIndexOf(ByteBuf byteBuf, int i3, int i10, byte b10) {
        int iMin = Math.min(i3, byteBuf.capacity());
        if (iMin < 0 || byteBuf.capacity() == 0) {
            return -1;
        }
        return byteBuf.forEachByteDesc(i10, iMin - i10, new ByteProcessor.IndexOfProcessor(b10));
    }

    public static String prettyHexDump(ByteBuf byteBuf) {
        return prettyHexDump(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static ByteBuf readBytes(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, int i3) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(i3);
        try {
            byteBuf.readBytes(byteBufBuffer);
            return byteBufBuffer;
        } catch (Throwable th) {
            byteBufBuffer.release();
            throw th;
        }
    }

    public static int reserveAndWriteUtf8(ByteBuf byteBuf, CharSequence charSequence, int i3) {
        while (!(byteBuf instanceof AbstractByteBuf)) {
            if (!(byteBuf instanceof WrappedByteBuf)) {
                byte[] bytes = charSequence.toString().getBytes(CharsetUtil.UTF_8);
                byteBuf.writeBytes(bytes);
                return bytes.length;
            }
            byteBuf = byteBuf.unwrap();
        }
        AbstractByteBuf abstractByteBuf = (AbstractByteBuf) byteBuf;
        abstractByteBuf.ensureWritable0(i3);
        int iWriteUtf8 = writeUtf8(abstractByteBuf, abstractByteBuf.writerIndex, charSequence, charSequence.length());
        abstractByteBuf.writerIndex += iWriteUtf8;
        return iWriteUtf8;
    }

    public static ByteBuf setShortBE(ByteBuf byteBuf, int i3, int i10) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.setShort(i3, i10) : byteBuf.setShortLE(i3, i10);
    }

    public static int swapInt(int i3) {
        return Integer.reverseBytes(i3);
    }

    public static long swapLong(long j) {
        return Long.reverseBytes(j);
    }

    public static int swapMedium(int i3) {
        int i10 = ((i3 >>> 16) & 255) | ((i3 << 16) & 16711680) | (65280 & i3);
        return (8388608 & i10) != 0 ? i10 | (-16777216) : i10;
    }

    public static short swapShort(short s10) {
        return Short.reverseBytes(s10);
    }

    public static ByteBuf threadLocalDirectBuffer() {
        if (THREAD_LOCAL_BUFFER_SIZE <= 0) {
            return null;
        }
        return PlatformDependent.hasUnsafe() ? ThreadLocalUnsafeDirectByteBuf.newInstance() : ThreadLocalDirectByteBuf.newInstance();
    }

    public static int utf8Bytes(CharSequence charSequence) {
        if (charSequence instanceof AsciiString) {
            return charSequence.length();
        }
        int length = charSequence.length();
        int i3 = 0;
        while (i3 < length && charSequence.charAt(i3) < 128) {
            i3++;
        }
        return i3 < length ? i3 + utf8Bytes(charSequence, i3, length) : i3;
    }

    public static int utf8MaxBytes(int i3) {
        return i3 * MAX_BYTES_PER_CHAR_UTF8;
    }

    public static ByteBuf writeAscii(ByteBufAllocator byteBufAllocator, CharSequence charSequence) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(charSequence.length());
        writeAscii(byteBufBuffer, charSequence);
        return byteBufBuffer;
    }

    public static ByteBuf writeMediumBE(ByteBuf byteBuf, int i3) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.writeMedium(i3) : byteBuf.writeMediumLE(i3);
    }

    public static ByteBuf writeShortBE(ByteBuf byteBuf, int i3) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.writeShort(i3) : byteBuf.writeShortLE(i3);
    }

    public static ByteBuf writeUtf8(ByteBufAllocator byteBufAllocator, CharSequence charSequence) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(utf8MaxBytes(charSequence));
        writeUtf8(byteBufBuffer, charSequence);
        return byteBufBuffer;
    }

    public static void appendPrettyHexDump(StringBuilder sb2, ByteBuf byteBuf, int i3, int i10) {
        HexUtil.appendPrettyHexDump(sb2, byteBuf, i3, i10);
    }

    public static void copy(AsciiString asciiString, int i3, ByteBuf byteBuf, int i10, int i11) {
        if (!MathUtil.isOutOfBounds(i3, i11, asciiString.length())) {
            ((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "dst")).setBytes(i10, asciiString.array(), asciiString.arrayOffset() + i3, i11);
            return;
        }
        StringBuilder sbL = d.l(i3, i11, "expected: 0 <= srcIdx(", ") <= srcIdx + length(", ") <= srcLen(");
        sbL.append(asciiString.length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static byte[] decodeHexDump(CharSequence charSequence, int i3, int i10) {
        return StringUtil.decodeHexDump(charSequence, i3, i10);
    }

    public static ByteBuf encodeString(ByteBufAllocator byteBufAllocator, CharBuffer charBuffer, Charset charset, int i3) {
        return encodeString0(byteBufAllocator, false, charBuffer, charset, i3);
    }

    public static byte[] getBytes(ByteBuf byteBuf, int i3, int i10) {
        return getBytes(byteBuf, i3, i10, true);
    }

    public static String hexDump(ByteBuf byteBuf, int i3, int i10) {
        return HexUtil.hexDump(byteBuf, i3, i10);
    }

    public static boolean isText(ByteBuf byteBuf, int i3, int i10, Charset charset) {
        ObjectUtil.checkNotNull(byteBuf, "buf");
        ObjectUtil.checkNotNull(charset, "charset");
        int i11 = byteBuf.readableBytes() + byteBuf.readerIndex();
        if (i3 < 0 || i10 < 0 || i3 > i11 - i10) {
            throw new IndexOutOfBoundsException(d1.k(i3, i10, "index: ", " length: "));
        }
        if (charset.equals(CharsetUtil.UTF_8)) {
            return isUtf8(byteBuf, i3, i10);
        }
        if (charset.equals(CharsetUtil.US_ASCII)) {
            return isAscii(byteBuf, i3, i10);
        }
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        CharsetDecoder charsetDecoderDecoder = CharsetUtil.decoder(charset, codingErrorAction, codingErrorAction);
        try {
            if (byteBuf.nioBufferCount() == 1) {
                charsetDecoderDecoder.decode(byteBuf.nioBuffer(i3, i10));
            } else {
                ByteBuf byteBufHeapBuffer = byteBuf.alloc().heapBuffer(i10);
                try {
                    byteBufHeapBuffer.writeBytes(byteBuf, i3, i10);
                    charsetDecoderDecoder.decode(byteBufHeapBuffer.internalNioBuffer(byteBufHeapBuffer.readerIndex(), i10));
                } finally {
                    byteBufHeapBuffer.release();
                }
            }
            return true;
        } catch (CharacterCodingException unused) {
            return false;
        }
    }

    public static String prettyHexDump(ByteBuf byteBuf, int i3, int i10) {
        return HexUtil.prettyHexDump(byteBuf, i3, i10);
    }

    public static int utf8MaxBytes(CharSequence charSequence) {
        return utf8MaxBytes(charSequence.length());
    }

    public static byte[] getBytes(ByteBuf byteBuf, int i3, int i10, boolean z10) {
        if (!MathUtil.isOutOfBounds(i3, i10, byteBuf.capacity())) {
            if (byteBuf.hasArray()) {
                if (!z10 && i3 == 0 && i10 == byteBuf.capacity()) {
                    return byteBuf.array();
                }
                int iArrayOffset = byteBuf.arrayOffset() + i3;
                return Arrays.copyOfRange(byteBuf.array(), iArrayOffset, i10 + iArrayOffset);
            }
            byte[] bArr = new byte[i10];
            byteBuf.getBytes(i3, bArr);
            return bArr;
        }
        StringBuilder sbL = d.l(i3, i10, "expected: 0 <= start(", ") <= start + length(", ") <= buf.capacity(");
        sbL.append(byteBuf.capacity());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static String hexDump(byte[] bArr) {
        return hexDump(bArr, 0, bArr.length);
    }

    public static int writeAscii(ByteBuf byteBuf, CharSequence charSequence) {
        int length = charSequence.length();
        if (charSequence instanceof AsciiString) {
            AsciiString asciiString = (AsciiString) charSequence;
            byteBuf.writeBytes(asciiString.array(), asciiString.arrayOffset(), length);
            return length;
        }
        while (!(byteBuf instanceof AbstractByteBuf)) {
            if (byteBuf instanceof WrappedByteBuf) {
                byteBuf = byteBuf.unwrap();
            } else {
                byte[] bytes = charSequence.toString().getBytes(CharsetUtil.US_ASCII);
                byteBuf.writeBytes(bytes);
                return bytes.length;
            }
        }
        AbstractByteBuf abstractByteBuf = (AbstractByteBuf) byteBuf;
        abstractByteBuf.ensureWritable0(length);
        int iWriteAscii = writeAscii(abstractByteBuf, abstractByteBuf.writerIndex, charSequence, length);
        abstractByteBuf.writerIndex += iWriteAscii;
        return iWriteAscii;
    }

    public static int writeUtf8(ByteBuf byteBuf, CharSequence charSequence) {
        return reserveAndWriteUtf8(byteBuf, charSequence, utf8MaxBytes(charSequence));
    }

    public static String hexDump(byte[] bArr, int i3, int i10) {
        return HexUtil.hexDump(bArr, i3, i10);
    }

    public static int writeUtf8(AbstractByteBuf abstractByteBuf, int i3, CharSequence charSequence, int i10) {
        int i11 = 0;
        int i12 = i3;
        while (i11 < i10) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 128) {
                abstractByteBuf._setByte(i12, (byte) cCharAt);
                i12++;
            } else if (cCharAt < 2048) {
                int i13 = i12 + 1;
                abstractByteBuf._setByte(i12, (byte) ((cCharAt >> 6) | 192));
                i12 += 2;
                abstractByteBuf._setByte(i13, (byte) ((cCharAt & '?') | 128));
            } else {
                if (StringUtil.isSurrogate(cCharAt)) {
                    if (!Character.isHighSurrogate(cCharAt)) {
                        abstractByteBuf._setByte(i12, 63);
                        i12++;
                    } else {
                        i11++;
                        try {
                            char cCharAt2 = charSequence.charAt(i11);
                            if (!Character.isLowSurrogate(cCharAt2)) {
                                int i14 = i12 + 1;
                                abstractByteBuf._setByte(i12, 63);
                                i12 += 2;
                                abstractByteBuf._setByte(i14, Character.isHighSurrogate(cCharAt2) ? '?' : cCharAt2);
                            } else {
                                int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                                abstractByteBuf._setByte(i12, (byte) ((codePoint >> 18) | 240));
                                abstractByteBuf._setByte(i12 + 1, (byte) (((codePoint >> 12) & 63) | 128));
                                int i15 = i12 + 3;
                                abstractByteBuf._setByte(i12 + 2, (byte) (((codePoint >> 6) & 63) | 128));
                                i12 += 4;
                                abstractByteBuf._setByte(i15, (byte) ((codePoint & 63) | 128));
                            }
                        } catch (IndexOutOfBoundsException unused) {
                            abstractByteBuf._setByte(i12, 63);
                            i12++;
                        }
                    }
                } else {
                    abstractByteBuf._setByte(i12, (byte) ((cCharAt >> '\f') | 224));
                    int i16 = i12 + 2;
                    abstractByteBuf._setByte(i12 + 1, (byte) ((63 & (cCharAt >> 6)) | 128));
                    i12 += 3;
                    abstractByteBuf._setByte(i16, (byte) ((cCharAt & '?') | 128));
                }
            }
            i11++;
        }
        return i12 - i3;
    }

    public static void readBytes(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i3, int i10, OutputStream outputStream) throws IOException {
        if (byteBuffer.hasArray()) {
            outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + i3, i10);
            return;
        }
        int iMin = Math.min(i10, 8192);
        byteBuffer.clear().position(i3);
        if (byteBufAllocator.isDirectBufferPooled()) {
            ByteBuf byteBufHeapBuffer = byteBufAllocator.heapBuffer(iMin);
            try {
                getBytes(byteBuffer, byteBufHeapBuffer.array(), byteBufHeapBuffer.arrayOffset(), iMin, outputStream, i10);
                return;
            } finally {
                byteBufHeapBuffer.release();
            }
        }
        getBytes(byteBuffer, new byte[iMin], 0, iMin, outputStream, i10);
    }

    private static int utf8Bytes(CharSequence charSequence, int i3, int i10) {
        int i11 = 0;
        while (i3 < i10) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt < 2048) {
                i11 = ((127 - cCharAt) >>> 31) + 1 + i11;
            } else if (!StringUtil.isSurrogate(cCharAt)) {
                i11 += 3;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i3++;
                try {
                    i11 = !Character.isLowSurrogate(charSequence.charAt(i3)) ? i11 + 2 : i11 + 4;
                } catch (IndexOutOfBoundsException unused) {
                    return i11 + 1;
                }
            } else {
                i11++;
            }
            i3++;
        }
        return i11;
    }

    public static boolean equals(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i3 = byteBuf.readableBytes();
        if (i3 != byteBuf2.readableBytes()) {
            return false;
        }
        return equals(byteBuf, byteBuf.readerIndex(), byteBuf2, byteBuf2.readerIndex(), i3);
    }

    public static int indexOf(ByteBuf byteBuf, int i3, int i10, byte b10) {
        if (i3 <= i10) {
            return firstIndexOf(byteBuf, i3, i10, b10);
        }
        return lastIndexOf(byteBuf, i3, i10, b10);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class HexUtil {
        private static final char[] BYTE2CHAR = new char[256];
        private static final char[] HEXDUMP_TABLE = new char[1024];
        private static final String[] HEXPADDING = new String[16];
        private static final String[] HEXDUMP_ROWPREFIXES = new String[4096];
        private static final String[] BYTE2HEX = new String[256];
        private static final String[] BYTEPADDING = new String[16];

        static {
            char[] charArray = "0123456789abcdef".toCharArray();
            int i3 = 0;
            for (int i10 = 0; i10 < 256; i10++) {
                char[] cArr = HEXDUMP_TABLE;
                int i11 = i10 << 1;
                cArr[i11] = charArray[(i10 >>> 4) & 15];
                cArr[i11 + 1] = charArray[i10 & 15];
            }
            int i12 = 0;
            while (true) {
                String[] strArr = HEXPADDING;
                if (i12 >= strArr.length) {
                    break;
                }
                int length = strArr.length - i12;
                StringBuilder sb2 = new StringBuilder(length * 3);
                for (int i13 = 0; i13 < length; i13++) {
                    sb2.append("   ");
                }
                HEXPADDING[i12] = sb2.toString();
                i12++;
            }
            int i14 = 0;
            while (true) {
                String[] strArr2 = HEXDUMP_ROWPREFIXES;
                if (i14 >= strArr2.length) {
                    break;
                }
                StringBuilder sb3 = new StringBuilder(12);
                sb3.append(StringUtil.NEWLINE);
                sb3.append(Long.toHexString((((long) (i14 << 4)) & 4294967295L) | 4294967296L));
                sb3.setCharAt(sb3.length() - 9, '|');
                sb3.append('|');
                strArr2[i14] = sb3.toString();
                i14++;
            }
            int i15 = 0;
            while (true) {
                String[] strArr3 = BYTE2HEX;
                if (i15 >= strArr3.length) {
                    break;
                }
                strArr3[i15] = " " + StringUtil.byteToHexStringPadded(i15);
                i15++;
            }
            int i16 = 0;
            while (true) {
                String[] strArr4 = BYTEPADDING;
                if (i16 >= strArr4.length) {
                    break;
                }
                int length2 = strArr4.length - i16;
                StringBuilder sb4 = new StringBuilder(length2);
                for (int i17 = 0; i17 < length2; i17++) {
                    sb4.append(' ');
                }
                BYTEPADDING[i16] = sb4.toString();
                i16++;
            }
            while (true) {
                char[] cArr2 = BYTE2CHAR;
                if (i3 >= cArr2.length) {
                    return;
                }
                if (i3 <= 31 || i3 >= 127) {
                    cArr2[i3] = '.';
                } else {
                    cArr2[i3] = (char) i3;
                }
                i3++;
            }
        }

        private HexUtil() {
        }

        private static void appendHexDumpRowPrefix(StringBuilder sb2, int i3, int i10) {
            String[] strArr = HEXDUMP_ROWPREFIXES;
            if (i3 < strArr.length) {
                sb2.append(strArr[i3]);
                return;
            }
            sb2.append(StringUtil.NEWLINE);
            sb2.append(Long.toHexString((((long) i10) & 4294967295L) | 4294967296L));
            sb2.setCharAt(sb2.length() - 9, '|');
            sb2.append('|');
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void appendPrettyHexDump(StringBuilder sb2, ByteBuf byteBuf, int i3, int i10) {
            if (MathUtil.isOutOfBounds(i3, i10, byteBuf.capacity())) {
                StringBuilder sbL = d.l(i3, i10, "expected: 0 <= offset(", ") <= offset + length(", ") <= buf.capacity(");
                sbL.append(byteBuf.capacity());
                sbL.append(')');
                throw new IndexOutOfBoundsException(sbL.toString());
            }
            if (i10 == 0) {
                return;
            }
            StringBuilder sb3 = new StringBuilder("         +-------------------------------------------------+");
            String str = StringUtil.NEWLINE;
            sb2.append(d.k(sb3, str, "         |  0  1  2  3  4  5  6  7  8  9  a  b  c  d  e  f |", str, "+--------+-------------------------------------------------+----------------+"));
            int i11 = i10 >>> 4;
            int i12 = i10 & 15;
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = (i13 << 4) + i3;
                appendHexDumpRowPrefix(sb2, i13, i14);
                int i15 = i14 + 16;
                for (int i16 = i14; i16 < i15; i16++) {
                    sb2.append(BYTE2HEX[byteBuf.getUnsignedByte(i16)]);
                }
                sb2.append(" |");
                while (i14 < i15) {
                    sb2.append(BYTE2CHAR[byteBuf.getUnsignedByte(i14)]);
                    i14++;
                }
                sb2.append('|');
            }
            if (i12 != 0) {
                int i17 = (i11 << 4) + i3;
                appendHexDumpRowPrefix(sb2, i11, i17);
                int i18 = i17 + i12;
                for (int i19 = i17; i19 < i18; i19++) {
                    sb2.append(BYTE2HEX[byteBuf.getUnsignedByte(i19)]);
                }
                sb2.append(HEXPADDING[i12]);
                sb2.append(" |");
                while (i17 < i18) {
                    sb2.append(BYTE2CHAR[byteBuf.getUnsignedByte(i17)]);
                    i17++;
                }
                sb2.append(BYTEPADDING[i12]);
                sb2.append('|');
            }
            sb2.append(StringUtil.NEWLINE + "+--------+-------------------------------------------------+----------------+");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String hexDump(ByteBuf byteBuf, int i3, int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException(B.b(i10, "length: "));
            }
            if (i10 == 0) {
                return "";
            }
            int i11 = i3 + i10;
            char[] cArr = new char[i10 << 1];
            int i12 = 0;
            while (i3 < i11) {
                System.arraycopy(HEXDUMP_TABLE, byteBuf.getUnsignedByte(i3) << 1, cArr, i12, 2);
                i3++;
                i12 += 2;
            }
            return new String(cArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String prettyHexDump(ByteBuf byteBuf, int i3, int i10) {
            if (i10 == 0) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder(((i10 / 16) + (i10 % 15 == 0 ? 0 : 1) + 4) * 80);
            appendPrettyHexDump(sb2, byteBuf, i3, i10);
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String hexDump(byte[] bArr, int i3, int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException(B.b(i10, "length: "));
            }
            if (i10 == 0) {
                return "";
            }
            int i11 = i3 + i10;
            char[] cArr = new char[i10 << 1];
            int i12 = 0;
            while (i3 < i11) {
                System.arraycopy(HEXDUMP_TABLE, (bArr[i3] & 255) << 1, cArr, i12, 2);
                i3++;
                i12 += 2;
            }
            return new String(cArr);
        }
    }

    public static void copy(AsciiString asciiString, int i3, ByteBuf byteBuf, int i10) {
        if (!MathUtil.isOutOfBounds(i3, i10, asciiString.length())) {
            ((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "dst")).writeBytes(asciiString.array(), asciiString.arrayOffset() + i3, i10);
            return;
        }
        StringBuilder sbL = d.l(i3, i10, "expected: 0 <= srcIdx(", ") <= srcIdx + length(", ") <= srcLen(");
        sbL.append(asciiString.length());
        sbL.append(')');
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static int writeAscii(AbstractByteBuf abstractByteBuf, int i3, CharSequence charSequence, int i10) {
        int i11 = 0;
        while (i11 < i10) {
            abstractByteBuf._setByte(i3, AsciiString.c2b(charSequence.charAt(i11)));
            i11++;
            i3++;
        }
        return i10;
    }

    private static void decodeString(CharsetDecoder charsetDecoder, ByteBuffer byteBuffer, CharBuffer charBuffer) {
        try {
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, true);
            if (!coderResultDecode.isUnderflow()) {
                coderResultDecode.throwException();
            }
            CoderResult coderResultFlush = charsetDecoder.flush(charBuffer);
            if (coderResultFlush.isUnderflow()) {
                return;
            }
            coderResultFlush.throwException();
        } catch (CharacterCodingException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private static void getBytes(ByteBuffer byteBuffer, byte[] bArr, int i3, int i10, OutputStream outputStream, int i11) throws IOException {
        do {
            int iMin = Math.min(i10, i11);
            byteBuffer.get(bArr, i3, iMin);
            outputStream.write(bArr, i3, iMin);
            i11 -= iMin;
        } while (i11 > 0);
    }
}
