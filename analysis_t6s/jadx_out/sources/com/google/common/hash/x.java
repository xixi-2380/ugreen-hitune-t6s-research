package com.google.common.hash;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22021i;
    public long j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f22022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f22023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f22024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f22025o;

    public x(int i3, int i10, long j, long j2) {
        super(8);
        this.f22024n = 0L;
        this.f22025o = 0L;
        this.f22020h = i3;
        this.f22021i = i10;
        this.j = 8317987319222330741L ^ j;
        this.k = 7237128888997146477L ^ j2;
        this.f22022l = 7816392313619706465L ^ j;
        this.f22023m = 8387220255154660723L ^ j2;
    }

    @Override // com.google.common.hash.c
    public final g Z() {
        long j = this.f22025o ^ (this.f22024n << 56);
        this.f22025o = j;
        this.f22023m ^= j;
        f0(this.f22020h);
        this.j = j ^ this.j;
        this.f22022l ^= 255;
        f0(this.f22021i);
        return g.fromLong(((this.j ^ this.k) ^ this.f22022l) ^ this.f22023m);
    }

    @Override // com.google.common.hash.c
    public final void c0(ByteBuffer byteBuffer) {
        this.f22024n += 8;
        long j = byteBuffer.getLong();
        this.f22023m ^= j;
        f0(this.f22020h);
        this.j = j ^ this.j;
    }

    @Override // com.google.common.hash.c
    public final void d0(ByteBuffer byteBuffer) {
        this.f22024n += (long) byteBuffer.remaining();
        int i3 = 0;
        while (byteBuffer.hasRemaining()) {
            this.f22025o ^= (((long) byteBuffer.get()) & 255) << i3;
            i3 += 8;
        }
    }

    public final void f0(int i3) {
        for (int i10 = 0; i10 < i3; i10++) {
            long j = this.j;
            long j2 = this.k;
            this.j = j + j2;
            this.f22022l += this.f22023m;
            this.k = Long.rotateLeft(j2, 13);
            long jRotateLeft = Long.rotateLeft(this.f22023m, 16);
            long j3 = this.k;
            long j9 = this.j;
            this.k = j3 ^ j9;
            this.f22023m = jRotateLeft ^ this.f22022l;
            long jRotateLeft2 = Long.rotateLeft(j9, 32);
            long j10 = this.f22022l;
            long j11 = this.k;
            this.f22022l = j10 + j11;
            this.j = jRotateLeft2 + this.f22023m;
            this.k = Long.rotateLeft(j11, 17);
            long jRotateLeft3 = Long.rotateLeft(this.f22023m, 21);
            long j12 = this.k;
            long j13 = this.f22022l;
            this.k = j12 ^ j13;
            this.f22023m = jRotateLeft3 ^ this.j;
            this.f22022l = Long.rotateLeft(j13, 32);
        }
    }
}
