package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface i extends w {
    @Override // com.google.common.hash.w
    i a(int i3);

    @Override // com.google.common.hash.w
    i b(long j);

    i e(int i3, int i10, byte[] bArr);

    g f();

    i g(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: h */
    i d(CharSequence charSequence, Charset charset);
}
