package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends p095h3.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ByteBuffer f22000e = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @Override // p095h3.d
    /* JADX INFO: renamed from: K */
    public final i c(byte[] bArr) {
        bArr.getClass();
        c0(bArr, 0, bArr.length);
        return this;
    }

    @Override // p095h3.d
    public final i L(char c) {
        this.f22000e.putChar(c);
        a0(2);
        return this;
    }

    public abstract void Z(byte b10);

    @Override // com.google.common.hash.w
    public final /* bridge */ /* synthetic */ w a(int i3) {
        a(i3);
        return this;
    }

    public final void a0(int i3) {
        ByteBuffer byteBuffer = this.f22000e;
        try {
            c0(byteBuffer.array(), 0, i3);
        } finally {
            byteBuffer.clear();
        }
    }

    @Override // com.google.common.hash.w
    public final /* bridge */ /* synthetic */ w b(long j) {
        b(j);
        return this;
    }

    public void b0(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            c0(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        for (int iRemaining = byteBuffer.remaining(); iRemaining > 0; iRemaining--) {
            Z(byteBuffer.get());
        }
    }

    @Override // p095h3.d, com.google.common.hash.w
    public final /* bridge */ /* synthetic */ w c(byte[] bArr) {
        c(bArr);
        return this;
    }

    public abstract void c0(byte[] bArr, int i3, int i10);

    @Override // com.google.common.hash.i
    public final i e(int i3, int i10, byte[] bArr) {
        com.google.common.base.y.n(i3, i3 + i10, bArr.length);
        c0(bArr, i3, i10);
        return this;
    }

    @Override // com.google.common.hash.i
    public final i g(ByteBuffer byteBuffer) {
        b0(byteBuffer);
        return this;
    }

    @Override // com.google.common.hash.i, com.google.common.hash.w
    public final i a(int i3) {
        this.f22000e.putInt(i3);
        a0(4);
        return this;
    }

    @Override // com.google.common.hash.i, com.google.common.hash.w
    public final i b(long j) {
        this.f22000e.putLong(j);
        a0(8);
        return this;
    }
}
