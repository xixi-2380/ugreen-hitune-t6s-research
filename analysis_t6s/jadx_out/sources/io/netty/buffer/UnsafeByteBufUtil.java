package io.netty.buffer;

import com.baidu.platform.comapi.map.MapBundleKey;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class UnsafeByteBufUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean UNALIGNED = PlatformDependent.isUnaligned();
    private static final byte ZERO = 0;

    private UnsafeByteBufUtil() {
    }

    public static ByteBuf copy(AbstractByteBuf abstractByteBuf, long j, int i3, int i10) {
        abstractByteBuf.checkIndex(i3, i10);
        ByteBuf byteBufDirectBuffer = abstractByteBuf.alloc().directBuffer(i10, abstractByteBuf.maxCapacity());
        if (i10 != 0) {
            if (byteBufDirectBuffer.hasMemoryAddress()) {
                PlatformDependent.copyMemory(j, byteBufDirectBuffer.memoryAddress(), i10);
                byteBufDirectBuffer.setIndex(0, i10);
                return byteBufDirectBuffer;
            }
            byteBufDirectBuffer.writeBytes(abstractByteBuf, i3, i10);
        }
        return byteBufDirectBuffer;
    }

    public static byte getByte(long j) {
        return PlatformDependent.getByte(j);
    }

    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i3, ByteBuf byteBuf, int i10, int i11) {
        abstractByteBuf.checkIndex(i3, i11);
        ObjectUtil.checkNotNull(byteBuf, "dst");
        if (MathUtil.isOutOfBounds(i10, i11, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException(B.b(i10, "dstIndex: "));
        }
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(j, byteBuf.memoryAddress() + ((long) i10), i11);
        } else if (byteBuf.hasArray()) {
            PlatformDependent.copyMemory(j, byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
        } else {
            byteBuf.setBytes(i10, abstractByteBuf, i3, i11);
        }
    }

    public static int getInt(long j) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j + 3) & 255) | (PlatformDependent.getByte(j) << BinaryMemcacheOpcodes.FLUSHQ) | ((PlatformDependent.getByte(1 + j) & 255) << 16) | ((PlatformDependent.getByte(2 + j) & 255) << 8);
        }
        int i3 = PlatformDependent.getInt(j);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? i3 : Integer.reverseBytes(i3);
    }

    public static int getIntLE(long j) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j + 3) << BinaryMemcacheOpcodes.FLUSHQ) | (PlatformDependent.getByte(j) & 255) | ((PlatformDependent.getByte(1 + j) & 255) << 8) | ((PlatformDependent.getByte(2 + j) & 255) << 16);
        }
        int i3 = PlatformDependent.getInt(j);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Integer.reverseBytes(i3) : i3;
    }

    public static long getLong(long j) {
        if (!UNALIGNED) {
            return (((long) PlatformDependent.getByte(j + 7)) & 255) | (((long) PlatformDependent.getByte(j)) << 56) | ((((long) PlatformDependent.getByte(1 + j)) & 255) << 48) | ((((long) PlatformDependent.getByte(2 + j)) & 255) << 40) | ((((long) PlatformDependent.getByte(3 + j)) & 255) << 32) | ((((long) PlatformDependent.getByte(4 + j)) & 255) << 24) | ((((long) PlatformDependent.getByte(5 + j)) & 255) << 16) | ((((long) PlatformDependent.getByte(6 + j)) & 255) << 8);
        }
        long j2 = PlatformDependent.getLong(j);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? j2 : Long.reverseBytes(j2);
    }

    public static long getLongLE(long j) {
        if (!UNALIGNED) {
            return (((long) PlatformDependent.getByte(j + 7)) << 56) | (((long) PlatformDependent.getByte(j)) & 255) | ((((long) PlatformDependent.getByte(1 + j)) & 255) << 8) | ((((long) PlatformDependent.getByte(2 + j)) & 255) << 16) | ((((long) PlatformDependent.getByte(3 + j)) & 255) << 24) | ((((long) PlatformDependent.getByte(4 + j)) & 255) << 32) | ((((long) PlatformDependent.getByte(5 + j)) & 255) << 40) | ((255 & ((long) PlatformDependent.getByte(6 + j))) << 48);
        }
        long j2 = PlatformDependent.getLong(j);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Long.reverseBytes(j2) : j2;
    }

    public static short getShort(long j) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(j + 1) & 255) | (PlatformDependent.getByte(j) << 8));
        }
        short s10 = PlatformDependent.getShort(j);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? s10 : Short.reverseBytes(s10);
    }

    public static short getShortLE(long j) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(j + 1) << 8) | (PlatformDependent.getByte(j) & 255));
        }
        short s10 = PlatformDependent.getShort(j);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(s10) : s10;
    }

    public static int getUnsignedMedium(long j) {
        int i3;
        int i10;
        if (UNALIGNED) {
            i3 = (PlatformDependent.getByte(j) & 255) << 16;
            i10 = (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? PlatformDependent.getShort(j + 1) : Short.reverseBytes(PlatformDependent.getShort(j + 1))) & 65535;
        } else {
            i3 = ((PlatformDependent.getByte(j) & 255) << 16) | ((PlatformDependent.getByte(1 + j) & 255) << 8);
            i10 = PlatformDependent.getByte(j + 2) & 255;
        }
        return i10 | i3;
    }

    public static int getUnsignedMediumLE(long j) {
        int i3;
        int iReverseBytes;
        if (UNALIGNED) {
            i3 = PlatformDependent.getByte(j) & 255;
            iReverseBytes = ((PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(PlatformDependent.getShort(j + 1)) : PlatformDependent.getShort(j + 1)) & 65535) << 8;
        } else {
            i3 = (PlatformDependent.getByte(j) & 255) | ((PlatformDependent.getByte(1 + j) & 255) << 8);
            iReverseBytes = (PlatformDependent.getByte(j + 2) & 255) << 16;
        }
        return iReverseBytes | i3;
    }

    public static UnpooledUnsafeDirectByteBuf newUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, int i3, int i10) {
        return PlatformDependent.useDirectBufferNoCleaner() ? new UnpooledUnsafeNoCleanerDirectByteBuf(byteBufAllocator, i3, i10) : new UnpooledUnsafeDirectByteBuf(byteBufAllocator, i3, i10);
    }

    public static void setByte(long j, int i3) {
        PlatformDependent.putByte(j, (byte) i3);
    }

    public static int setBytes(AbstractByteBuf abstractByteBuf, long j, int i3, InputStream inputStream, int i10) throws IOException {
        abstractByteBuf.checkIndex(i3, i10);
        ByteBuf byteBufHeapBuffer = abstractByteBuf.alloc().heapBuffer(i10);
        try {
            byte[] bArrArray = byteBufHeapBuffer.array();
            int iArrayOffset = byteBufHeapBuffer.arrayOffset();
            int i11 = inputStream.read(bArrArray, iArrayOffset, i10);
            if (i11 > 0) {
                PlatformDependent.copyMemory(bArrArray, iArrayOffset, j, i11);
            }
            return i11;
        } finally {
            byteBufHeapBuffer.release();
        }
    }

    public static void setInt(long j, int i3) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i3 = Integer.reverseBytes(i3);
            }
            PlatformDependent.putInt(j, i3);
        } else {
            PlatformDependent.putByte(j, (byte) (i3 >>> 24));
            PlatformDependent.putByte(1 + j, (byte) (i3 >>> 16));
            PlatformDependent.putByte(2 + j, (byte) (i3 >>> 8));
            PlatformDependent.putByte(j + 3, (byte) i3);
        }
    }

    public static void setIntLE(long j, int i3) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i3 = Integer.reverseBytes(i3);
            }
            PlatformDependent.putInt(j, i3);
        } else {
            PlatformDependent.putByte(j, (byte) i3);
            PlatformDependent.putByte(1 + j, (byte) (i3 >>> 8));
            PlatformDependent.putByte(2 + j, (byte) (i3 >>> 16));
            PlatformDependent.putByte(j + 3, (byte) (i3 >>> 24));
        }
    }

    public static void setLong(long j, long j2) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j2 = Long.reverseBytes(j2);
            }
            PlatformDependent.putLong(j, j2);
            return;
        }
        PlatformDependent.putByte(j, (byte) (j2 >>> 56));
        PlatformDependent.putByte(1 + j, (byte) (j2 >>> 48));
        PlatformDependent.putByte(2 + j, (byte) (j2 >>> 40));
        PlatformDependent.putByte(3 + j, (byte) (j2 >>> 32));
        PlatformDependent.putByte(4 + j, (byte) (j2 >>> 24));
        PlatformDependent.putByte(5 + j, (byte) (j2 >>> 16));
        PlatformDependent.putByte(6 + j, (byte) (j2 >>> 8));
        PlatformDependent.putByte(j + 7, (byte) j2);
    }

    public static void setLongLE(long j, long j2) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j2 = Long.reverseBytes(j2);
            }
            PlatformDependent.putLong(j, j2);
            return;
        }
        PlatformDependent.putByte(j, (byte) j2);
        PlatformDependent.putByte(1 + j, (byte) (j2 >>> 8));
        PlatformDependent.putByte(2 + j, (byte) (j2 >>> 16));
        PlatformDependent.putByte(3 + j, (byte) (j2 >>> 24));
        PlatformDependent.putByte(4 + j, (byte) (j2 >>> 32));
        PlatformDependent.putByte(5 + j, (byte) (j2 >>> 40));
        PlatformDependent.putByte(6 + j, (byte) (j2 >>> 48));
        PlatformDependent.putByte(j + 7, (byte) (j2 >>> 56));
    }

    public static void setMedium(long j, int i3) {
        PlatformDependent.putByte(j, (byte) (i3 >>> 16));
        if (!UNALIGNED) {
            PlatformDependent.putByte(1 + j, (byte) (i3 >>> 8));
            PlatformDependent.putByte(j + 2, (byte) i3);
            return;
        }
        long j2 = j + 1;
        short sReverseBytes = (short) i3;
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        PlatformDependent.putShort(j2, sReverseBytes);
    }

    public static void setMediumLE(long j, int i3) {
        PlatformDependent.putByte(j, (byte) i3);
        if (!UNALIGNED) {
            PlatformDependent.putByte(1 + j, (byte) (i3 >>> 8));
            PlatformDependent.putByte(j + 2, (byte) (i3 >>> 16));
            return;
        }
        long j2 = j + 1;
        short sReverseBytes = (short) (i3 >>> 8);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        PlatformDependent.putShort(j2, sReverseBytes);
    }

    public static void setShort(long j, int i3) {
        if (!UNALIGNED) {
            PlatformDependent.putByte(j, (byte) (i3 >>> 8));
            PlatformDependent.putByte(j + 1, (byte) i3);
        } else {
            short sReverseBytes = (short) i3;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            PlatformDependent.putShort(j, sReverseBytes);
        }
    }

    public static void setShortLE(long j, int i3) {
        if (UNALIGNED) {
            PlatformDependent.putShort(j, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) i3) : (short) i3);
        } else {
            PlatformDependent.putByte(j, (byte) i3);
            PlatformDependent.putByte(j + 1, (byte) (i3 >>> 8));
        }
    }

    private static void setSingleBytes(AbstractByteBuf abstractByteBuf, long j, int i3, ByteBuffer byteBuffer, int i10) {
        abstractByteBuf.checkIndex(i3, i10);
        int iLimit = byteBuffer.limit();
        for (int iPosition = byteBuffer.position(); iPosition < iLimit; iPosition++) {
            PlatformDependent.putByte(j, byteBuffer.get(iPosition));
            j++;
        }
        byteBuffer.position(iLimit);
    }

    public static void setZero(byte[] bArr, int i3, int i10) {
        if (i10 == 0) {
            return;
        }
        PlatformDependent.setMemory(bArr, i3, i10, (byte) 0);
    }

    public static byte getByte(byte[] bArr, int i3) {
        return PlatformDependent.getByte(bArr, i3);
    }

    public static void setByte(byte[] bArr, int i3, int i10) {
        PlatformDependent.putByte(bArr, i3, (byte) i10);
    }

    public static void setZero(long j, int i3) {
        if (i3 == 0) {
            return;
        }
        PlatformDependent.setMemory(j, i3, (byte) 0);
    }

    public static short getShort(byte[] bArr, int i3) {
        if (UNALIGNED) {
            short s10 = PlatformDependent.getShort(bArr, i3);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? s10 : Short.reverseBytes(s10);
        }
        return (short) ((PlatformDependent.getByte(bArr, i3 + 1) & 255) | (PlatformDependent.getByte(bArr, i3) << 8));
    }

    public static short getShortLE(byte[] bArr, int i3) {
        if (UNALIGNED) {
            short s10 = PlatformDependent.getShort(bArr, i3);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(s10) : s10;
        }
        return (short) ((PlatformDependent.getByte(bArr, i3 + 1) << 8) | (PlatformDependent.getByte(bArr, i3) & 255));
    }

    public static void setMediumLE(byte[] bArr, int i3, int i10) {
        PlatformDependent.putByte(bArr, i3, (byte) i10);
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i3 + 1, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) (i10 >>> 8)) : (short) (i10 >>> 8));
        } else {
            PlatformDependent.putByte(bArr, i3 + 1, (byte) (i10 >>> 8));
            PlatformDependent.putByte(bArr, i3 + 2, (byte) (i10 >>> 16));
        }
    }

    public static void setInt(byte[] bArr, int i3, int i10) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i10 = Integer.reverseBytes(i10);
            }
            PlatformDependent.putInt(bArr, i3, i10);
        } else {
            PlatformDependent.putByte(bArr, i3, (byte) (i10 >>> 24));
            PlatformDependent.putByte(bArr, i3 + 1, (byte) (i10 >>> 16));
            PlatformDependent.putByte(bArr, i3 + 2, (byte) (i10 >>> 8));
            PlatformDependent.putByte(bArr, i3 + 3, (byte) i10);
        }
    }

    public static void setIntLE(byte[] bArr, int i3, int i10) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i10 = Integer.reverseBytes(i10);
            }
            PlatformDependent.putInt(bArr, i3, i10);
        } else {
            PlatformDependent.putByte(bArr, i3, (byte) i10);
            PlatformDependent.putByte(bArr, i3 + 1, (byte) (i10 >>> 8));
            PlatformDependent.putByte(bArr, i3 + 2, (byte) (i10 >>> 16));
            PlatformDependent.putByte(bArr, i3 + 3, (byte) (i10 >>> 24));
        }
    }

    public static void setShort(byte[] bArr, int i3, int i10) {
        if (UNALIGNED) {
            short sReverseBytes = (short) i10;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            PlatformDependent.putShort(bArr, i3, sReverseBytes);
            return;
        }
        PlatformDependent.putByte(bArr, i3, (byte) (i10 >>> 8));
        PlatformDependent.putByte(bArr, i3 + 1, (byte) i10);
    }

    public static void setShortLE(byte[] bArr, int i3, int i10) {
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i3, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) i10) : (short) i10);
        } else {
            PlatformDependent.putByte(bArr, i3, (byte) i10);
            PlatformDependent.putByte(bArr, i3 + 1, (byte) (i10 >>> 8));
        }
    }

    public static int getInt(byte[] bArr, int i3) {
        if (UNALIGNED) {
            int i10 = PlatformDependent.getInt(bArr, i3);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? i10 : Integer.reverseBytes(i10);
        }
        return (PlatformDependent.getByte(bArr, i3 + 3) & 255) | (PlatformDependent.getByte(bArr, i3) << BinaryMemcacheOpcodes.FLUSHQ) | ((PlatformDependent.getByte(bArr, i3 + 1) & 255) << 16) | ((PlatformDependent.getByte(bArr, i3 + 2) & 255) << 8);
    }

    public static int getIntLE(byte[] bArr, int i3) {
        if (UNALIGNED) {
            int i10 = PlatformDependent.getInt(bArr, i3);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Integer.reverseBytes(i10) : i10;
        }
        return (PlatformDependent.getByte(bArr, i3 + 3) << BinaryMemcacheOpcodes.FLUSHQ) | (PlatformDependent.getByte(bArr, i3) & 255) | ((PlatformDependent.getByte(bArr, i3 + 1) & 255) << 8) | ((PlatformDependent.getByte(bArr, i3 + 2) & 255) << 16);
    }

    public static int getUnsignedMedium(byte[] bArr, int i3) {
        int i10;
        int i11;
        short sReverseBytes;
        if (UNALIGNED) {
            i10 = (PlatformDependent.getByte(bArr, i3) & 255) << 16;
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = PlatformDependent.getShort(bArr, i3 + 1);
            } else {
                sReverseBytes = Short.reverseBytes(PlatformDependent.getShort(bArr, i3 + 1));
            }
            i11 = sReverseBytes & 65535;
        } else {
            i10 = ((PlatformDependent.getByte(bArr, i3) & 255) << 16) | ((PlatformDependent.getByte(bArr, i3 + 1) & 255) << 8);
            i11 = PlatformDependent.getByte(bArr, i3 + 2) & 255;
        }
        return i11 | i10;
    }

    public static int getUnsignedMediumLE(byte[] bArr, int i3) {
        int i10;
        int i11;
        short sReverseBytes;
        if (UNALIGNED) {
            i10 = PlatformDependent.getByte(bArr, i3) & 255;
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(PlatformDependent.getShort(bArr, i3 + 1));
            } else {
                sReverseBytes = PlatformDependent.getShort(bArr, i3 + 1);
            }
            i11 = (sReverseBytes & 65535) << 8;
        } else {
            i10 = (PlatformDependent.getByte(bArr, i3) & 255) | ((PlatformDependent.getByte(bArr, i3 + 1) & 255) << 8);
            i11 = (PlatformDependent.getByte(bArr, i3 + 2) & 255) << 16;
        }
        return i11 | i10;
    }

    public static void setMedium(byte[] bArr, int i3, int i10) {
        PlatformDependent.putByte(bArr, i3, (byte) (i10 >>> 16));
        if (UNALIGNED) {
            int i11 = i3 + 1;
            short sReverseBytes = (short) i10;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            PlatformDependent.putShort(bArr, i11, sReverseBytes);
            return;
        }
        PlatformDependent.putByte(bArr, i3 + 1, (byte) (i10 >>> 8));
        PlatformDependent.putByte(bArr, i3 + 2, (byte) i10);
    }

    public static void setBytes(AbstractByteBuf abstractByteBuf, long j, int i3, ByteBuf byteBuf, int i10, int i11) {
        abstractByteBuf.checkIndex(i3, i11);
        ObjectUtil.checkNotNull(byteBuf, MapBundleKey.MapObjKey.OBJ_SRC);
        if (MathUtil.isOutOfBounds(i10, i11, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException(B.b(i10, "srcIndex: "));
        }
        if (i11 != 0) {
            if (byteBuf.hasMemoryAddress()) {
                PlatformDependent.copyMemory(byteBuf.memoryAddress() + ((long) i10), j, i11);
            } else if (byteBuf.hasArray()) {
                PlatformDependent.copyMemory(byteBuf.array(), byteBuf.arrayOffset() + i10, j, i11);
            } else {
                byteBuf.getBytes(i10, abstractByteBuf, i3, i11);
            }
        }
    }

    public static void setLong(byte[] bArr, int i3, long j) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j = Long.reverseBytes(j);
            }
            PlatformDependent.putLong(bArr, i3, j);
            return;
        }
        PlatformDependent.putByte(bArr, i3, (byte) (j >>> 56));
        PlatformDependent.putByte(bArr, i3 + 1, (byte) (j >>> 48));
        PlatformDependent.putByte(bArr, i3 + 2, (byte) (j >>> 40));
        PlatformDependent.putByte(bArr, i3 + 3, (byte) (j >>> 32));
        PlatformDependent.putByte(bArr, i3 + 4, (byte) (j >>> 24));
        PlatformDependent.putByte(bArr, i3 + 5, (byte) (j >>> 16));
        PlatformDependent.putByte(bArr, i3 + 6, (byte) (j >>> 8));
        PlatformDependent.putByte(bArr, i3 + 7, (byte) j);
    }

    public static void setLongLE(byte[] bArr, int i3, long j) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j = Long.reverseBytes(j);
            }
            PlatformDependent.putLong(bArr, i3, j);
            return;
        }
        PlatformDependent.putByte(bArr, i3, (byte) j);
        PlatformDependent.putByte(bArr, i3 + 1, (byte) (j >>> 8));
        PlatformDependent.putByte(bArr, i3 + 2, (byte) (j >>> 16));
        PlatformDependent.putByte(bArr, i3 + 3, (byte) (j >>> 24));
        PlatformDependent.putByte(bArr, i3 + 4, (byte) (j >>> 32));
        PlatformDependent.putByte(bArr, i3 + 5, (byte) (j >>> 40));
        PlatformDependent.putByte(bArr, i3 + 6, (byte) (j >>> 48));
        PlatformDependent.putByte(bArr, i3 + 7, (byte) (j >>> 56));
    }

    public static long getLong(byte[] bArr, int i3) {
        if (UNALIGNED) {
            long j = PlatformDependent.getLong(bArr, i3);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? j : Long.reverseBytes(j);
        }
        return (((long) PlatformDependent.getByte(bArr, i3 + 7)) & 255) | (((long) PlatformDependent.getByte(bArr, i3)) << 56) | ((((long) PlatformDependent.getByte(bArr, i3 + 1)) & 255) << 48) | ((((long) PlatformDependent.getByte(bArr, i3 + 2)) & 255) << 40) | ((((long) PlatformDependent.getByte(bArr, i3 + 3)) & 255) << 32) | ((((long) PlatformDependent.getByte(bArr, i3 + 4)) & 255) << 24) | ((((long) PlatformDependent.getByte(bArr, i3 + 5)) & 255) << 16) | ((((long) PlatformDependent.getByte(bArr, i3 + 6)) & 255) << 8);
    }

    public static long getLongLE(byte[] bArr, int i3) {
        if (UNALIGNED) {
            long j = PlatformDependent.getLong(bArr, i3);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Long.reverseBytes(j) : j;
        }
        return (((long) PlatformDependent.getByte(bArr, i3 + 7)) << 56) | (((long) PlatformDependent.getByte(bArr, i3)) & 255) | ((((long) PlatformDependent.getByte(bArr, i3 + 1)) & 255) << 8) | ((((long) PlatformDependent.getByte(bArr, i3 + 2)) & 255) << 16) | ((((long) PlatformDependent.getByte(bArr, i3 + 3)) & 255) << 24) | ((((long) PlatformDependent.getByte(bArr, i3 + 4)) & 255) << 32) | ((((long) PlatformDependent.getByte(bArr, i3 + 5)) & 255) << 40) | ((255 & ((long) PlatformDependent.getByte(bArr, i3 + 6))) << 48);
    }

    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i3, byte[] bArr, int i10, int i11) {
        abstractByteBuf.checkIndex(i3, i11);
        ObjectUtil.checkNotNull(bArr, "dst");
        if (MathUtil.isOutOfBounds(i10, i11, bArr.length)) {
            throw new IndexOutOfBoundsException(B.b(i10, "dstIndex: "));
        }
        if (i11 != 0) {
            PlatformDependent.copyMemory(j, bArr, i10, i11);
        }
    }

    public static void setBytes(AbstractByteBuf abstractByteBuf, long j, int i3, byte[] bArr, int i10, int i11) {
        abstractByteBuf.checkIndex(i3, i11);
        if (i11 != 0) {
            PlatformDependent.copyMemory(bArr, i10, j, i11);
        }
    }

    public static void setBytes(AbstractByteBuf abstractByteBuf, long j, int i3, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            abstractByteBuf.checkIndex(i3, iRemaining);
            PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + ((long) byteBuffer.position()), j, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            if (!byteBuffer.hasArray()) {
                if (iRemaining < 8) {
                    setSingleBytes(abstractByteBuf, j, i3, byteBuffer, iRemaining);
                    return;
                } else {
                    abstractByteBuf.internalNioBuffer(i3, iRemaining).put(byteBuffer);
                    return;
                }
            }
            abstractByteBuf.checkIndex(i3, iRemaining);
            PlatformDependent.copyMemory(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), j, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i3, ByteBuffer byteBuffer) {
        abstractByteBuf.checkIndex(i3, byteBuffer.remaining());
        if (byteBuffer.remaining() == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            if (!byteBuffer.isReadOnly()) {
                PlatformDependent.copyMemory(j, PlatformDependent.directBufferAddress(byteBuffer) + ((long) byteBuffer.position()), byteBuffer.remaining());
                byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
                return;
            }
            throw new ReadOnlyBufferException();
        }
        if (byteBuffer.hasArray()) {
            PlatformDependent.copyMemory(j, byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
            return;
        }
        byteBuffer.put(abstractByteBuf.nioBuffer());
    }

    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i3, OutputStream outputStream, int i10) throws IOException {
        abstractByteBuf.checkIndex(i3, i10);
        if (i10 != 0) {
            int iMin = Math.min(i10, 8192);
            if (abstractByteBuf.alloc().isDirectBufferPooled()) {
                ByteBuf byteBufHeapBuffer = abstractByteBuf.alloc().heapBuffer(iMin);
                try {
                    getBytes(j, byteBufHeapBuffer.array(), byteBufHeapBuffer.arrayOffset(), iMin, outputStream, i10);
                    return;
                } finally {
                    byteBufHeapBuffer.release();
                }
            }
            getBytes(j, new byte[iMin], 0, iMin, outputStream, i10);
        }
    }

    private static void getBytes(long j, byte[] bArr, int i3, int i10, OutputStream outputStream, int i11) throws IOException {
        long j2 = j;
        while (true) {
            int iMin = Math.min(i10, i11);
            long j3 = iMin;
            byte[] bArr2 = bArr;
            int i12 = i3;
            PlatformDependent.copyMemory(j2, bArr2, i12, j3);
            outputStream.write(bArr2, i12, iMin);
            i11 -= iMin;
            j2 += j3;
            if (i11 <= 0) {
                return;
            }
            bArr = bArr2;
            i3 = i12;
        }
    }
}
