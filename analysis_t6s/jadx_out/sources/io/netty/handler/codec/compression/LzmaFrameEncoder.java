package io.netty.handler.codec.compression;

import androidx.appcompat.widget.d1;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import lzma.sdk.ICodeProgress;
import lzma.sdk.lzma.Encoder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class LzmaFrameEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int DEFAULT_LC = 3;
    private static final int DEFAULT_LP = 0;
    private static final int DEFAULT_MATCH_FINDER = 1;
    private static final int DEFAULT_PB = 2;
    private static final int MAX_FAST_BYTES = 273;
    private static final int MEDIUM_DICTIONARY_SIZE = 65536;
    private static final int MEDIUM_FAST_BYTES = 32;
    private static final int MIN_FAST_BYTES = 5;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) LzmaFrameEncoder.class);
    private static boolean warningLogged;
    private final Encoder encoder;
    private final int littleEndianDictionarySize;
    private final byte properties;

    public LzmaFrameEncoder() {
        this(65536);
    }

    private static int maxOutputBufferLength(int i3) {
        double d10;
        if (i3 < 200) {
            d10 = 1.5d;
        } else if (i3 < 500) {
            d10 = 1.2d;
        } else if (i3 < 1000) {
            d10 = 1.1d;
        } else {
            d10 = i3 < 10000 ? 1.05d : 1.02d;
        }
        return ((int) (((double) i3) * d10)) + 13;
    }

    public LzmaFrameEncoder(int i3, int i10, int i11) {
        this(i3, i10, i11, 65536);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean z10) throws Exception {
        return channelHandlerContext.alloc().ioBuffer(maxOutputBufferLength(byteBuf.readableBytes()));
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        Throwable th;
        ByteBufOutputStream byteBufOutputStream;
        int i3 = byteBuf.readableBytes();
        ByteBufInputStream byteBufInputStream = null;
        try {
            ByteBufInputStream byteBufInputStream2 = new ByteBufInputStream(byteBuf);
            try {
                byteBufOutputStream = new ByteBufOutputStream(byteBuf2);
                try {
                    byteBufOutputStream.writeByte(this.properties);
                    byteBufOutputStream.writeInt(this.littleEndianDictionarySize);
                    byteBufOutputStream.writeLong(Long.reverseBytes(i3));
                    this.encoder.code(byteBufInputStream2, byteBufOutputStream, -1L, -1L, (ICodeProgress) null);
                    byteBufInputStream2.close();
                    byteBufOutputStream.close();
                } catch (Throwable th2) {
                    th = th2;
                    byteBufInputStream = byteBufInputStream2;
                    if (byteBufInputStream != null) {
                        byteBufInputStream.close();
                    }
                    if (byteBufOutputStream == null) {
                        throw th;
                    }
                    byteBufOutputStream.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                byteBufOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            byteBufOutputStream = null;
        }
    }

    public LzmaFrameEncoder(int i3) {
        this(3, 0, 2, i3);
    }

    public LzmaFrameEncoder(int i3, int i10, int i11, int i12) {
        this(i3, i10, i11, i12, false, 32);
    }

    public LzmaFrameEncoder(int i3, int i10, int i11, int i12, boolean z10, int i13) {
        if (i3 < 0 || i3 > 8) {
            throw new IllegalArgumentException(d1.m(i3, "lc: ", " (expected: 0-8)"));
        }
        if (i10 < 0 || i10 > 4) {
            throw new IllegalArgumentException(d1.m(i10, "lp: ", " (expected: 0-4)"));
        }
        if (i11 >= 0 && i11 <= 4) {
            if (i3 + i10 > 4 && !warningLogged) {
                logger.warn("The latest versions of LZMA libraries (for example, XZ Utils) has an additional requirement: lc + lp <= 4. Data which don't follow this requirement cannot be decompressed with this libraries.");
                warningLogged = true;
            }
            if (i12 < 0) {
                throw new IllegalArgumentException(d1.m(i12, "dictionarySize: ", " (expected: 0+)"));
            }
            if (i13 >= 5 && i13 <= 273) {
                Encoder encoder = new Encoder();
                this.encoder = encoder;
                encoder.setDictionarySize(i12);
                encoder.setEndMarkerMode(z10);
                encoder.setMatchFinder(1);
                encoder.setNumFastBytes(i13);
                encoder.setLcLpPb(i3, i10, i11);
                this.properties = (byte) ((((i11 * 5) + i10) * 9) + i3);
                this.littleEndianDictionarySize = Integer.reverseBytes(i12);
                return;
            }
            throw new IllegalArgumentException(String.format("numFastBytes: %d (expected: %d-%d)", Integer.valueOf(i13), 5, 273));
        }
        throw new IllegalArgumentException(d1.m(i11, "pb: ", " (expected: 0-4)"));
    }
}
