package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class HashCode$LongHashCode extends g implements Serializable {
    private static final long serialVersionUID = 0;
    final long hash;

    public HashCode$LongHashCode(long j) {
        this.hash = j;
    }

    @Override // com.google.common.hash.g
    public byte[] asBytes() {
        long j = this.hash;
        return new byte[]{(byte) j, (byte) (j >> 8), (byte) (j >> 16), (byte) (j >> 24), (byte) (j >> 32), (byte) (j >> 40), (byte) (j >> 48), (byte) (j >> 56)};
    }

    @Override // com.google.common.hash.g
    public int asInt() {
        return (int) this.hash;
    }

    @Override // com.google.common.hash.g
    public long asLong() {
        return this.hash;
    }

    @Override // com.google.common.hash.g
    public int bits() {
        return 64;
    }

    @Override // com.google.common.hash.g
    public boolean equalsSameBits(g gVar) {
        return this.hash == gVar.asLong();
    }

    public long padToLong() {
        return this.hash;
    }

    @Override // com.google.common.hash.g
    public void writeBytesToImpl(byte[] bArr, int i3, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i3 + i11] = (byte) (this.hash >> (i11 * 8));
        }
    }
}
