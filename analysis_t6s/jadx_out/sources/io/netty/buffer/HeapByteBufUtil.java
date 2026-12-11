package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class HeapByteBufUtil {
    private HeapByteBufUtil() {
    }

    public static byte getByte(byte[] bArr, int i3) {
        return bArr[i3];
    }

    public static int getInt(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    public static int getIntLE(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static long getLong(byte[] bArr, int i3) {
        return (((long) bArr[i3 + 7]) & 255) | ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
    }

    public static long getLongLE(byte[] bArr, int i3) {
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public static short getShort(byte[] bArr, int i3) {
        return (short) ((bArr[i3 + 1] & 255) | (bArr[i3] << 8));
    }

    public static short getShortLE(byte[] bArr, int i3) {
        return (short) ((bArr[i3 + 1] << 8) | (bArr[i3] & 255));
    }

    public static int getUnsignedMedium(byte[] bArr, int i3) {
        return (bArr[i3 + 2] & 255) | ((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8);
    }

    public static int getUnsignedMediumLE(byte[] bArr, int i3) {
        return ((bArr[i3 + 2] & 255) << 16) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8);
    }

    public static void setByte(byte[] bArr, int i3, int i10) {
        bArr[i3] = (byte) i10;
    }

    public static void setInt(byte[] bArr, int i3, int i10) {
        bArr[i3] = (byte) (i10 >>> 24);
        bArr[i3 + 1] = (byte) (i10 >>> 16);
        bArr[i3 + 2] = (byte) (i10 >>> 8);
        bArr[i3 + 3] = (byte) i10;
    }

    public static void setIntLE(byte[] bArr, int i3, int i10) {
        bArr[i3] = (byte) i10;
        bArr[i3 + 1] = (byte) (i10 >>> 8);
        bArr[i3 + 2] = (byte) (i10 >>> 16);
        bArr[i3 + 3] = (byte) (i10 >>> 24);
    }

    public static void setLong(byte[] bArr, int i3, long j) {
        bArr[i3] = (byte) (j >>> 56);
        bArr[i3 + 1] = (byte) (j >>> 48);
        bArr[i3 + 2] = (byte) (j >>> 40);
        bArr[i3 + 3] = (byte) (j >>> 32);
        bArr[i3 + 4] = (byte) (j >>> 24);
        bArr[i3 + 5] = (byte) (j >>> 16);
        bArr[i3 + 6] = (byte) (j >>> 8);
        bArr[i3 + 7] = (byte) j;
    }

    public static void setLongLE(byte[] bArr, int i3, long j) {
        bArr[i3] = (byte) j;
        bArr[i3 + 1] = (byte) (j >>> 8);
        bArr[i3 + 2] = (byte) (j >>> 16);
        bArr[i3 + 3] = (byte) (j >>> 24);
        bArr[i3 + 4] = (byte) (j >>> 32);
        bArr[i3 + 5] = (byte) (j >>> 40);
        bArr[i3 + 6] = (byte) (j >>> 48);
        bArr[i3 + 7] = (byte) (j >>> 56);
    }

    public static void setMedium(byte[] bArr, int i3, int i10) {
        bArr[i3] = (byte) (i10 >>> 16);
        bArr[i3 + 1] = (byte) (i10 >>> 8);
        bArr[i3 + 2] = (byte) i10;
    }

    public static void setMediumLE(byte[] bArr, int i3, int i10) {
        bArr[i3] = (byte) i10;
        bArr[i3 + 1] = (byte) (i10 >>> 8);
        bArr[i3 + 2] = (byte) (i10 >>> 16);
    }

    public static void setShort(byte[] bArr, int i3, int i10) {
        bArr[i3] = (byte) (i10 >>> 8);
        bArr[i3 + 1] = (byte) i10;
    }

    public static void setShortLE(byte[] bArr, int i3, int i10) {
        bArr[i3] = (byte) i10;
        bArr[i3 + 1] = (byte) (i10 >>> 8);
    }
}
