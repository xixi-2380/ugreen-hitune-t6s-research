package com.google.common.hash;

import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ChecksumHashFunction extends b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final l checksumSupplier;
    private final String toString;

    public ChecksumHashFunction(l lVar, int i3, String str) {
        lVar.getClass();
        this.checksumSupplier = lVar;
        com.google.common.base.y.e(i3, "bits (%s) must be either 32 or 64", i3 == 32 || i3 == 64);
        this.bits = i3;
        str.getClass();
        this.toString = str;
    }

    public int bits() {
        return this.bits;
    }

    @Override // com.google.common.hash.h
    public i newHasher() {
        return new f(this, (Checksum) this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
