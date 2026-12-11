package com.google.android.exoplayer2;

import C4.AbstractC0166a;

/* JADX INFO: renamed from: com.google.android.exoplayer2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1135d implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20746a;
    public Y c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p146l4.H f20750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1155y[] f20751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f20752h;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.bitmap.y f20747b = new com.bumptech.glide.load.resource.bitmap.y(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f20753i = Long.MIN_VALUE;

    public AbstractC1135d(int i3) {
        this.f20746a = i3;
    }

    public final ExoPlaybackException e(Exception exc, C1155y c1155y, boolean z10, int i3) {
        int iW;
        if (c1155y == null || this.k) {
            iW = 4;
        } else {
            this.k = true;
            try {
                iW = w(c1155y) & 7;
                this.k = false;
            } catch (ExoPlaybackException unused) {
                this.k = false;
                iW = 4;
            } catch (Throwable th) {
                this.k = false;
                throw th;
            }
        }
        return ExoPlaybackException.createForRenderer(exc, g(), this.f20748d, c1155y, iW, z10, i3);
    }

    public C4.o f() {
        return null;
    }

    public abstract String g();

    public final boolean h() {
        return this.f20753i == Long.MIN_VALUE;
    }

    public abstract boolean i();

    public abstract boolean j();

    public abstract void k();

    public abstract void m(long j, boolean z10);

    public abstract void q(C1155y[] c1155yArr, long j, long j2);

    public final int r(com.bumptech.glide.load.resource.bitmap.y yVar, O3.c cVar, int i3) {
        p146l4.H h10 = this.f20750f;
        h10.getClass();
        int iA = h10.a(yVar, cVar, i3);
        if (iA == -4) {
            if (cVar.b(4)) {
                this.f20753i = Long.MIN_VALUE;
                return this.j ? -4 : -3;
            }
            long j = cVar.f3877f + this.f20752h;
            cVar.f3877f = j;
            this.f20753i = Math.max(this.f20753i, j);
            return iA;
        }
        if (iA == -5) {
            C1155y c1155y = (C1155y) yVar.c;
            c1155y.getClass();
            long j2 = c1155y.f20973p;
            if (j2 != Long.MAX_VALUE) {
                C1154x c1154xA = c1155y.a();
                c1154xA.f20945o = j2 + this.f20752h;
                yVar.c = new C1155y(c1154xA);
            }
        }
        return iA;
    }

    public abstract void s(long j, long j2);

    public final void t(C1155y[] c1155yArr, p146l4.H h10, long j, long j2) {
        AbstractC0166a.i(!this.j);
        this.f20750f = h10;
        if (this.f20753i == Long.MIN_VALUE) {
            this.f20753i = j;
        }
        this.f20751g = c1155yArr;
        this.f20752h = j2;
        q(c1155yArr, j, j2);
    }

    public final void u() {
        AbstractC0166a.i(this.f20749e == 0);
        this.f20747b.q();
        n();
    }

    public abstract int w(C1155y c1155y);

    public int x() {
        return 0;
    }

    public void n() {
    }

    public void o() {
    }

    public void p() {
    }

    @Override // com.google.android.exoplayer2.V
    public void a(int i3, Object obj) {
    }

    public void l(boolean z10, boolean z11) {
    }

    public void v(float f10, float f11) {
    }
}
