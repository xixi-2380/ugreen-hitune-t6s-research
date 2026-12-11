package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class HashCode$IntHashCode extends g implements Serializable {
    private static final long serialVersionUID = 0;
    final int hash;

    public HashCode$IntHashCode(int i3) {
        this.hash = i3;
    }

    @Override // com.google.common.hash.g
    public byte[] asBytes() {
        int i3 = this.hash;
        return new byte[]{(byte) i3, (byte) (i3 >> 8), (byte) (i3 >> 16), (byte) (i3 >> 24)};
    }

    @Override // com.google.common.hash.g
    public int asInt() {
        return this.hash;
    }

    @Override // com.google.common.hash.g
    public long asLong() {
        throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
    }

    @Override // com.google.common.hash.g
    public int bits() {
        return 32;
    }

    @Override // com.google.common.hash.g
    public boolean equalsSameBits(g gVar) {
        return this.hash == gVar.asInt();
    }

    public long padToLong() {
        return ((long) this.hash) & 4294967295L;
    }

    @Override // com.google.common.hash.g
    public void writeBytesToImpl(byte[] bArr, int i3, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i3 + i11] = (byte) (this.hash >> (i11 * 8));
        }
    }
}
