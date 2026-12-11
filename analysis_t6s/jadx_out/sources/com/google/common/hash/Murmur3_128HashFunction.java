package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Murmur3_128HashFunction extends b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final h MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final h GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(k.f22008a);

    public Murmur3_128HashFunction(int i3) {
        this.seed = i3;
    }

    public int bits() {
        return 128;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.h
    public i newHasher() {
        int i3 = this.seed;
        u uVar = new u(16);
        long j = i3;
        uVar.f22013h = j;
        uVar.f22014i = j;
        uVar.j = 0;
        return uVar;
    }

    public String toString() {
        return androidx.compose.foundation.text.o.p(new StringBuilder("Hashing.murmur3_128("), this.seed, ")");
    }
}
