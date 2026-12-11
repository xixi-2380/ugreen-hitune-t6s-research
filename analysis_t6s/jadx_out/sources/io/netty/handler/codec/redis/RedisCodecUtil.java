package io.netty.handler.codec.redis;

import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class RedisCodecUtil {
    private RedisCodecUtil() {
    }

    public static byte[] longToAsciiBytes(long j) {
        return Long.toString(j).getBytes(CharsetUtil.US_ASCII);
    }

    public static short makeShort(char c, char c10) {
        return (short) (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? c | (c10 << '\b') : (c << '\b') | c10);
    }

    public static byte[] shortToBytes(short s10) {
        byte[] bArr = new byte[2];
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            bArr[1] = (byte) ((s10 >> 8) & 255);
            bArr[0] = (byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
            return bArr;
        }
        bArr[0] = (byte) ((s10 >> 8) & 255);
        bArr[1] = (byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        return bArr;
    }
}
