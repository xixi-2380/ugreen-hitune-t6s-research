package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends p095h3.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ByteBuffer f22001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22003g;

    public c(int i3) {
        com.google.common.base.y.f(i3 % i3 == 0);
        this.f22001e = ByteBuffer.allocate(i3 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f22002f = i3;
        this.f22003g = i3;
    }

    @Override // p095h3.d
    public final i L(char c) {
        this.f22001e.putChar(c);
        b0();
        return this;
    }

    public abstract g Z();

    @Override // com.google.common.hash.w
    public final /* bridge */ /* synthetic */ w a(int i3) {
        a(i3);
        return this;
    }

    public final void a0() {
        ByteBuffer byteBuffer = this.f22001e;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f22003g) {
            c0(byteBuffer);
        }
        byteBuffer.compact();
    }

    @Override // com.google.common.hash.w
    public final /* bridge */ /* synthetic */ w b(long j) {
        b(j);
        return this;
    }

    public final void b0() {
        if (this.f22001e.remaining() < 8) {
            a0();
        }
    }

    public abstract void c0(ByteBuffer byteBuffer);

    public abstract void d0(ByteBuffer byteBuffer);

    @Override // com.google.common.hash.i
    public final i e(int i3, int i10, byte[] bArr) {
        e0(ByteBuffer.wrap(bArr, i3, i10).order(ByteOrder.LITTLE_ENDIAN));
        return this;
    }

    public final void e0(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBuffer2 = this.f22001e;
        if (iRemaining <= byteBuffer2.remaining()) {
            byteBuffer2.put(byteBuffer);
            b0();
            return;
        }
        int iPosition = this.f22002f - byteBuffer2.position();
        for (int i3 = 0; i3 < iPosition; i3++) {
            byteBuffer2.put(byteBuffer.get());
        }
        a0();
        while (byteBuffer.remaining() >= this.f22003g) {
            c0(byteBuffer);
        }
        byteBuffer2.put(byteBuffer);
    }

    @Override // com.google.common.hash.i
    public final g f() {
        a0();
        ByteBuffer byteBuffer = this.f22001e;
        byteBuffer.flip();
        if (byteBuffer.remaining() > 0) {
            d0(byteBuffer);
            byteBuffer.position(byteBuffer.limit());
        }
        return Z();
    }

    @Override // com.google.common.hash.i
    public final i g(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            e0(byteBuffer);
            return this;
        } finally {
            byteBuffer.order(byteOrderOrder);
        }
    }

    @Override // com.google.common.hash.i, com.google.common.hash.w
    public final i a(int i3) {
        this.f22001e.putInt(i3);
        b0();
        return this;
    }

    @Override // com.google.common.hash.i, com.google.common.hash.w
    public final i b(long j) {
        this.f22001e.putLong(j);
        b0();
        return this;
    }
}
