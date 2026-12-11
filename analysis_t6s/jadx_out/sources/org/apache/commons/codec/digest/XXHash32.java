package org.apache.commons.codec.digest;

import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class XXHash32 implements Checksum {
    private static final int BUF_SIZE = 16;
    private static final int PRIME1 = -1640531535;
    private static final int PRIME2 = -2048144777;
    private static final int PRIME3 = -1028477379;
    private static final int PRIME4 = 668265263;
    private static final int PRIME5 = 374761393;
    private static final int ROTATE_BITS = 13;
    private final byte[] buffer;
    private final byte[] oneByte;
    private int pos;
    private final int seed;
    private final int[] state;
    private int totalLen;

    public XXHash32() {
        this(0);
    }

    private static long fromLittleEndian(byte[] bArr, int i3, int i10) {
        if (i10 > 8) {
            throw new IllegalArgumentException("can't read more than eight bytes into a long value");
        }
        long j = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j |= (((long) bArr[i3 + i11]) & 255) << (i11 * 8);
        }
        return j;
    }

    private static int getInt(byte[] bArr, int i3) {
        return (int) (fromLittleEndian(bArr, i3, 4) & 4294967295L);
    }

    private void initializeState() {
        int[] iArr = this.state;
        int i3 = this.seed;
        iArr[0] = 606290984 + i3;
        iArr[1] = PRIME2 + i3;
        iArr[2] = i3;
        iArr[3] = i3 - PRIME1;
    }

    private void process(byte[] bArr, int i3) {
        int[] iArr = this.state;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int iRotateLeft = Integer.rotateLeft((getInt(bArr, i3) * PRIME2) + i10, 13) * PRIME1;
        int iRotateLeft2 = Integer.rotateLeft((getInt(bArr, i3 + 4) * PRIME2) + i11, 13) * PRIME1;
        int iRotateLeft3 = Integer.rotateLeft((getInt(bArr, i3 + 8) * PRIME2) + i12, 13) * PRIME1;
        int iRotateLeft4 = Integer.rotateLeft((getInt(bArr, i3 + 12) * PRIME2) + i13, 13) * PRIME1;
        int[] iArr2 = this.state;
        iArr2[0] = iRotateLeft;
        iArr2[1] = iRotateLeft2;
        iArr2[2] = iRotateLeft3;
        iArr2[3] = iRotateLeft4;
        this.pos = 0;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        int iRotateLeft;
        int i3 = 0;
        if (this.totalLen > 16) {
            iRotateLeft = Integer.rotateLeft(this.state[3], 18) + Integer.rotateLeft(this.state[2], 12) + Integer.rotateLeft(this.state[1], 7) + Integer.rotateLeft(this.state[0], 1);
        } else {
            iRotateLeft = this.state[2] + PRIME5;
        }
        int iRotateLeft2 = iRotateLeft + this.totalLen;
        int i10 = this.pos - 4;
        while (i3 <= i10) {
            iRotateLeft2 = Integer.rotateLeft((getInt(this.buffer, i3) * PRIME3) + iRotateLeft2, 17) * PRIME4;
            i3 += 4;
        }
        while (i3 < this.pos) {
            iRotateLeft2 = PRIME1 * Integer.rotateLeft(((this.buffer[i3] & 255) * PRIME5) + iRotateLeft2, 11);
            i3++;
        }
        int i11 = ((iRotateLeft2 >>> 15) ^ iRotateLeft2) * PRIME2;
        int i12 = (i11 ^ (i11 >>> 13)) * PRIME3;
        return ((long) (i12 ^ (i12 >>> 16))) & 4294967295L;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        initializeState();
        this.totalLen = 0;
        this.pos = 0;
    }

    @Override // java.util.zip.Checksum
    public void update(int i3) {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) (i3 & 255);
        update(bArr, 0, 1);
    }

    public XXHash32(int i3) {
        this.oneByte = new byte[1];
        this.state = new int[4];
        this.buffer = new byte[16];
        this.seed = i3;
        initializeState();
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i3, int i10) {
        if (i10 <= 0) {
            return;
        }
        this.totalLen += i10;
        int i11 = i3 + i10;
        int i12 = this.pos;
        if (i12 + i10 < 16) {
            System.arraycopy(bArr, i3, this.buffer, i12, i10);
            this.pos += i10;
            return;
        }
        if (i12 > 0) {
            int i13 = 16 - i12;
            System.arraycopy(bArr, i3, this.buffer, i12, i13);
            process(this.buffer, 0);
            i3 += i13;
        }
        int i14 = i11 - 16;
        while (i3 <= i14) {
            process(bArr, i3);
            i3 += 16;
        }
        if (i3 < i11) {
            int i15 = i11 - i3;
            this.pos = i15;
            System.arraycopy(bArr, i3, this.buffer, 0, i15);
        }
    }
}
