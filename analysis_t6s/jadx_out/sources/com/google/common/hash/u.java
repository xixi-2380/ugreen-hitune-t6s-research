package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f22013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f22014i;
    public int j;

    @Override // com.google.common.hash.c
    public final g Z() {
        long j = this.f22013h;
        long j2 = this.j;
        long j3 = j ^ j2;
        long j9 = j2 ^ this.f22014i;
        long j10 = j3 + j9;
        long j11 = j9 + j10;
        long j12 = (j10 ^ (j10 >>> 33)) * (-49064778989728563L);
        long j13 = (j12 ^ (j12 >>> 33)) * (-4265267296055464877L);
        long j14 = (j11 ^ (j11 >>> 33)) * (-49064778989728563L);
        long j15 = (j14 ^ (j14 >>> 33)) * (-4265267296055464877L);
        long j16 = j15 ^ (j15 >>> 33);
        long j17 = (j13 ^ (j13 >>> 33)) + j16;
        this.f22013h = j17;
        this.f22014i = j16 + j17;
        return g.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f22013h).putLong(this.f22014i).array());
    }

    @Override // com.google.common.hash.c
    public final void c0(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
        this.f22013h = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j3 = this.f22014i;
        this.f22013h = ((jRotateLeft2 + j3) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j3;
        this.f22014i = jRotateLeft3;
        this.f22014i = ((Long.rotateLeft(jRotateLeft3, 31) + this.f22013h) * 5) + 944331445;
        this.j += 16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.common.hash.c
    public final void d0(ByteBuffer byteBuffer) {
        long j;
        long j2;
        long j3;
        long j9;
        long j10;
        long j11;
        long j12;
        this.j = byteBuffer.remaining() + this.j;
        long j13 = 0;
        switch (byteBuffer.remaining()) {
            case 1:
                j = 0;
                j12 = j ^ ((long) (byteBuffer.get(0) & 255));
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 2:
                j2 = 0;
                j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                j12 = j ^ ((long) (byteBuffer.get(0) & 255));
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 3:
                j3 = 0;
                j2 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j3;
                j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                j12 = j ^ ((long) (byteBuffer.get(0) & 255));
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 4:
                j9 = 0;
                j3 = j9 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                j2 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j3;
                j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                j12 = j ^ ((long) (byteBuffer.get(0) & 255));
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 5:
                j10 = 0;
                j9 = j10 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                j3 = j9 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                j2 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j3;
                j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                j12 = j ^ ((long) (byteBuffer.get(0) & 255));
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 6:
                j11 = 0;
                j10 = (((long) (byteBuffer.get(5) & 255)) << 40) ^ j11;
                j9 = j10 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                j3 = j9 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                j2 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j3;
                j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                j12 = j ^ ((long) (byteBuffer.get(0) & 255));
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 7:
                j11 = ((long) (byteBuffer.get(6) & 255)) << 48;
                j10 = (((long) (byteBuffer.get(5) & 255)) << 40) ^ j11;
                j9 = j10 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                j3 = j9 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                j2 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j3;
                j = j2 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                j12 = j ^ ((long) (byteBuffer.get(0) & 255));
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 8:
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 9:
                j13 ^= (long) (byteBuffer.get(8) & 255);
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 10:
                j13 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                j13 ^= (long) (byteBuffer.get(8) & 255);
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 11:
                j13 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                j13 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                j13 ^= (long) (byteBuffer.get(8) & 255);
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 12:
                j13 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                j13 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                j13 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                j13 ^= (long) (byteBuffer.get(8) & 255);
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 13:
                j13 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                j13 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                j13 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                j13 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                j13 ^= (long) (byteBuffer.get(8) & 255);
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 14:
                j13 ^= ((long) (byteBuffer.get(13) & 255)) << 40;
                j13 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                j13 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                j13 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                j13 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                j13 ^= (long) (byteBuffer.get(8) & 255);
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            case 15:
                j13 = ((long) (byteBuffer.get(14) & 255)) << 48;
                j13 ^= ((long) (byteBuffer.get(13) & 255)) << 40;
                j13 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                j13 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                j13 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                j13 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                j13 ^= (long) (byteBuffer.get(8) & 255);
                j12 = byteBuffer.getLong();
                this.f22013h = (Long.rotateLeft(j12 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f22013h;
                this.f22014i ^= Long.rotateLeft(j13 * 5545529020109919103L, 33) * (-8663945395140668459L);
                return;
            default:
                throw new AssertionError("Should never get here.");
        }
    }
}
