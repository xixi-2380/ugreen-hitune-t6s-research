package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class HashCode$BytesHashCode extends g implements Serializable {
    private static final long serialVersionUID = 0;
    final byte[] bytes;

    public HashCode$BytesHashCode(byte[] bArr) {
        bArr.getClass();
        this.bytes = bArr;
    }

    @Override // com.google.common.hash.g
    public byte[] asBytes() {
        return (byte[]) this.bytes.clone();
    }

    @Override // com.google.common.hash.g
    public int asInt() {
        byte[] bArr = this.bytes;
        com.google.common.base.y.o(bArr.length, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length >= 4);
        byte[] bArr2 = this.bytes;
        return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
    }

    @Override // com.google.common.hash.g
    public long asLong() {
        byte[] bArr = this.bytes;
        com.google.common.base.y.o(bArr.length, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length >= 8);
        return padToLong();
    }

    @Override // com.google.common.hash.g
    public int bits() {
        return this.bytes.length * 8;
    }

    @Override // com.google.common.hash.g
    public boolean equalsSameBits(g gVar) {
        if (this.bytes.length != gVar.getBytesInternal().length) {
            return false;
        }
        boolean z10 = true;
        int i3 = 0;
        while (true) {
            byte[] bArr = this.bytes;
            if (i3 >= bArr.length) {
                return z10;
            }
            z10 &= bArr[i3] == gVar.getBytesInternal()[i3];
            i3++;
        }
    }

    @Override // com.google.common.hash.g
    public byte[] getBytesInternal() {
        return this.bytes;
    }

    public long padToLong() {
        long j = this.bytes[0] & 255;
        for (int i3 = 1; i3 < Math.min(this.bytes.length, 8); i3++) {
            j |= (((long) this.bytes[i3]) & 255) << (i3 * 8);
        }
        return j;
    }

    @Override // com.google.common.hash.g
    public void writeBytesToImpl(byte[] bArr, int i3, int i10) {
        System.arraycopy(this.bytes, 0, bArr, i3, i10);
    }
}
