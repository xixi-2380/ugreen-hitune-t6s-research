package io.netty.handler.codec.base64;

import androidx.compose.foundation.text.o;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Base64 {
    private static final byte EQUALS_SIGN = 61;
    private static final byte EQUALS_SIGN_ENC = -1;
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte NEW_LINE = 10;
    private static final byte WHITE_SPACE_ENC = -5;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Decoder implements ByteProcessor {

        /* JADX INFO: renamed from: b4, reason: collision with root package name */
        private final byte[] f32642b4;
        private int b4Posn;
        private byte[] decodabet;
        private ByteBuf dest;
        private int outBuffPosn;
        private byte sbiCrop;
        private byte sbiDecode;

        private Decoder() {
            this.f32642b4 = new byte[4];
        }

        private static int decode4to3(byte[] bArr, ByteBuf byteBuf, int i3, byte[] bArr2) {
            int i10;
            int i11;
            int i12;
            byte b10 = bArr[0];
            byte b11 = bArr[1];
            byte b12 = bArr[2];
            if (b12 == 61) {
                try {
                    byteBuf.setByte(i3, ((bArr2[b10] & 255) << 2) | ((bArr2[b11] & 255) >>> 4));
                    return 1;
                } catch (IndexOutOfBoundsException unused) {
                    throw new IllegalArgumentException("not encoded in Base64");
                }
            }
            byte b13 = bArr[3];
            if (b13 == 61) {
                byte b14 = bArr2[b11];
                try {
                    if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                        i12 = ((b14 & 15) << 4) | ((((bArr2[b10] & Utf8.REPLACEMENT_BYTE) << 2) | ((b14 & Mmi.AU_MMI_START_ROLESWAP) >> 4)) << 8) | ((bArr2[b12] & 252) >>> 2);
                    } else {
                        i12 = ((((b14 & 15) << 4) | ((bArr2[b12] & 252) >>> 2)) << 8) | ((bArr2[b10] & Utf8.REPLACEMENT_BYTE) << 2) | ((b14 & Mmi.AU_MMI_START_ROLESWAP) >> 4);
                    }
                    byteBuf.setShort(i3, i12);
                    return 2;
                } catch (IndexOutOfBoundsException unused2) {
                    throw new IllegalArgumentException("not encoded in Base64");
                }
            }
            try {
                if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                    i10 = ((bArr2[b10] & Utf8.REPLACEMENT_BYTE) << 18) | ((bArr2[b11] & 255) << 12) | ((bArr2[b12] & 255) << 6);
                    i11 = bArr2[b13] & 255;
                } else {
                    byte b15 = bArr2[b11];
                    byte b16 = bArr2[b12];
                    i10 = ((bArr2[b10] & Utf8.REPLACEMENT_BYTE) << 2) | ((b15 & 15) << 12) | ((b15 & Mmi.AU_MMI_START_ROLESWAP) >>> 4) | ((b16 & 3) << 22) | ((b16 & 252) << 6);
                    i11 = (bArr2[b13] & 255) << 16;
                }
                byteBuf.setMedium(i3, i11 | i10);
                return 3;
            } catch (IndexOutOfBoundsException unused3) {
                throw new IllegalArgumentException("not encoded in Base64");
            }
        }

        public ByteBuf decode(ByteBuf byteBuf, int i3, int i10, ByteBufAllocator byteBufAllocator, Base64Dialect base64Dialect) {
            this.dest = byteBufAllocator.buffer(Base64.decodedBufferSize(i10)).order(byteBuf.order());
            this.decodabet = Base64.decodabet(base64Dialect);
            try {
                byteBuf.forEachByte(i3, i10, this);
                return this.dest.slice(0, this.outBuffPosn);
            } catch (Throwable th) {
                this.dest.release();
                PlatformDependent.throwException(th);
                return null;
            }
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b10) throws Exception {
            byte b11 = (byte) (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT);
            this.sbiCrop = b11;
            byte[] bArr = this.decodabet;
            byte b12 = bArr[b11];
            this.sbiDecode = b12;
            if (b12 < -5) {
                throw new IllegalArgumentException(o.p(new StringBuilder("invalid bad Base64 input character: "), (short) (b10 & 255), " (decimal)"));
            }
            if (b12 < -1) {
                return true;
            }
            byte[] bArr2 = this.f32642b4;
            int i3 = this.b4Posn;
            int i10 = i3 + 1;
            this.b4Posn = i10;
            bArr2[i3] = b11;
            if (i10 <= 3) {
                return true;
            }
            int i11 = this.outBuffPosn;
            this.outBuffPosn = i11 + decode4to3(bArr2, this.dest, i11, bArr);
            this.b4Posn = 0;
            return this.sbiCrop != 61;
        }
    }

    private Base64() {
    }

    private static byte[] alphabet(Base64Dialect base64Dialect) {
        if (base64Dialect != null) {
            return base64Dialect.alphabet;
        }
        throw new NullPointerException("dialect");
    }

    private static boolean breakLines(Base64Dialect base64Dialect) {
        if (base64Dialect != null) {
            return base64Dialect.breakLinesByDefault;
        }
        throw new NullPointerException("dialect");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] decodabet(Base64Dialect base64Dialect) {
        if (base64Dialect != null) {
            return base64Dialect.decodabet;
        }
        throw new NullPointerException("dialect");
    }

    public static ByteBuf decode(ByteBuf byteBuf) {
        return decode(byteBuf, Base64Dialect.STANDARD);
    }

    public static int decodedBufferSize(int i3) {
        return i3 - (i3 >>> 2);
    }

    public static ByteBuf encode(ByteBuf byteBuf) {
        return encode(byteBuf, Base64Dialect.STANDARD);
    }

    private static void encode3to4(ByteBuf byteBuf, int i3, int i10, ByteBuf byteBuf2, int i11, byte[] bArr) {
        int intLE = 0;
        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
            if (i10 == 1) {
                intLE = toInt(byteBuf.getByte(i3));
            } else if (i10 == 2) {
                intLE = toIntBE(byteBuf.getShort(i3));
            } else if (i10 > 0) {
                intLE = toIntBE(byteBuf.getMedium(i3));
            }
            encode3to4BigEndian(intLE, i10, byteBuf2, i11, bArr);
            return;
        }
        if (i10 == 1) {
            intLE = toInt(byteBuf.getByte(i3));
        } else if (i10 == 2) {
            intLE = toIntLE(byteBuf.getShort(i3));
        } else if (i10 > 0) {
            intLE = toIntLE(byteBuf.getMedium(i3));
        }
        encode3to4LittleEndian(intLE, i10, byteBuf2, i11, bArr);
    }

    private static void encode3to4BigEndian(int i3, int i10, ByteBuf byteBuf, int i11, byte[] bArr) {
        if (i10 == 1) {
            byteBuf.setInt(i11, (bArr[(i3 >>> 12) & 63] << 16) | (bArr[i3 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | 15677);
        } else if (i10 == 2) {
            byteBuf.setInt(i11, (bArr[(i3 >>> 6) & 63] << 8) | (bArr[i3 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[(i3 >>> 12) & 63] << 16) | 61);
        } else {
            if (i10 != 3) {
                return;
            }
            byteBuf.setInt(i11, bArr[i3 & 63] | (bArr[i3 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[(i3 >>> 12) & 63] << 16) | (bArr[(i3 >>> 6) & 63] << 8));
        }
    }

    private static void encode3to4LittleEndian(int i3, int i10, ByteBuf byteBuf, int i11, byte[] bArr) {
        if (i10 == 1) {
            byteBuf.setInt(i11, (bArr[(i3 >>> 12) & 63] << 8) | bArr[i3 >>> 18] | 1027407872);
        } else if (i10 == 2) {
            byteBuf.setInt(i11, (bArr[(i3 >>> 6) & 63] << 16) | bArr[i3 >>> 18] | (bArr[(i3 >>> 12) & 63] << 8) | 1023410176);
        } else {
            if (i10 != 3) {
                return;
            }
            byteBuf.setInt(i11, (bArr[i3 & 63] << BinaryMemcacheOpcodes.FLUSHQ) | bArr[i3 >>> 18] | (bArr[(i3 >>> 12) & 63] << 8) | (bArr[(i3 >>> 6) & 63] << 16));
        }
    }

    public static int encodedBufferSize(int i3, boolean z10) {
        long j = (((long) i3) << 2) / 3;
        long j2 = (3 + j) & (-4);
        if (z10) {
            j2 += j / 76;
        }
        if (j2 < 2147483647L) {
            return (int) j2;
        }
        return Integer.MAX_VALUE;
    }

    private static int toInt(byte b10) {
        return (b10 & 255) << 16;
    }

    private static int toIntBE(int i3) {
        return i3 & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
    }

    private static int toIntLE(int i3) {
        return ((i3 & 16711680) >>> 16) | ((i3 & 255) << 16) | (65280 & i3);
    }

    public static ByteBuf decode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        if (byteBuf == null) {
            throw new NullPointerException(MapBundleKey.MapObjKey.OBJ_SRC);
        }
        ByteBuf byteBufDecode = decode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), base64Dialect);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return byteBufDecode;
    }

    public static ByteBuf encode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        return encode(byteBuf, breakLines(base64Dialect), base64Dialect);
    }

    private static int toIntBE(short s10) {
        return (s10 & 65535) << 8;
    }

    private static int toIntLE(short s10) {
        return (s10 & 65280) | ((s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE) << 16);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z10) {
        return encode(byteBuf, z10, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z10, Base64Dialect base64Dialect) {
        if (byteBuf != null) {
            ByteBuf byteBufEncode = encode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), z10, base64Dialect);
            byteBuf.readerIndex(byteBuf.writerIndex());
            return byteBufEncode;
        }
        throw new NullPointerException(MapBundleKey.MapObjKey.OBJ_SRC);
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i3, int i10) {
        return decode(byteBuf, i3, i10, Base64Dialect.STANDARD);
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i3, int i10, Base64Dialect base64Dialect) {
        return decode(byteBuf, i3, i10, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i3, int i10, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        if (byteBuf == null) {
            throw new NullPointerException(MapBundleKey.MapObjKey.OBJ_SRC);
        }
        if (base64Dialect != null) {
            return new Decoder().decode(byteBuf, i3, i10, byteBufAllocator, base64Dialect);
        }
        throw new NullPointerException("dialect");
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i3, int i10) {
        return encode(byteBuf, i3, i10, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i3, int i10, Base64Dialect base64Dialect) {
        return encode(byteBuf, i3, i10, breakLines(base64Dialect), base64Dialect);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i3, int i10, boolean z10) {
        return encode(byteBuf, i3, i10, z10, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i3, int i10, boolean z10, Base64Dialect base64Dialect) {
        return encode(byteBuf, i3, i10, z10, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i3, int i10, boolean z10, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        if (byteBuf == null) {
            throw new NullPointerException(MapBundleKey.MapObjKey.OBJ_SRC);
        }
        if (base64Dialect != null) {
            ByteBuf byteBufOrder = byteBufAllocator.buffer(encodedBufferSize(i10, z10)).order(byteBuf.order());
            byte[] bArrAlphabet = alphabet(base64Dialect);
            int i11 = i10 - 2;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i12 < i11) {
                ByteBuf byteBuf2 = byteBuf;
                encode3to4(byteBuf2, i12 + i3, 3, byteBufOrder, i13, bArrAlphabet);
                i14 += 4;
                if (z10 && i14 == 76) {
                    byteBufOrder.setByte(i13 + 4, 10);
                    i13++;
                    i14 = 0;
                }
                i12 += 3;
                i13 += 4;
                byteBuf = byteBuf2;
            }
            ByteBuf byteBuf3 = byteBuf;
            if (i12 < i10) {
                encode3to4(byteBuf3, i12 + i3, i10 - i12, byteBufOrder, i13, bArrAlphabet);
                i13 += 4;
            }
            if (i13 > 1 && byteBufOrder.getByte(i13 - 1) == 10) {
                i13--;
            }
            return byteBufOrder.slice(0, i13);
        }
        throw new NullPointerException("dialect");
    }
}
