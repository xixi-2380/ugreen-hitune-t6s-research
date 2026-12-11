package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements h {
    public g hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    public g hashInt(int i3) {
        return newHasher(4).a(i3).f();
    }

    public g hashLong(long j) {
        return newHasher(8).b(j).f();
    }

    @Override // com.google.common.hash.h
    public <T> g hashObject(T t3, Funnel<? super T> funnel) {
        p095h3.d dVar = (p095h3.d) newHasher();
        dVar.getClass();
        funnel.funnel(t3, dVar);
        return dVar.f();
    }

    public g hashString(CharSequence charSequence, Charset charset) {
        return newHasher().d(charSequence, charset).f();
    }

    public g hashUnencodedChars(CharSequence charSequence) {
        p095h3.d dVar = (p095h3.d) newHasher(charSequence.length() * 2);
        dVar.getClass();
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            dVar.L(charSequence.charAt(i3));
        }
        return dVar.f();
    }

    public i newHasher(int i3) {
        com.google.common.base.y.e(i3, "expectedInputSize must be >= 0 but was %s", i3 >= 0);
        return newHasher();
    }

    public g hashBytes(byte[] bArr, int i3, int i10) {
        com.google.common.base.y.n(i3, i3 + i10, bArr.length);
        return newHasher(i10).e(i3, i10, bArr).f();
    }

    public g hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).g(byteBuffer).f();
    }
}
