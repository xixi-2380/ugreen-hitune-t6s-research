package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11132b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11138i;
    public float j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public W f11139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f11141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public T.b f11142o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Q f11143p;

    public final void a(float f10) {
        if (this.f11133d == f10) {
            return;
        }
        this.f11131a |= 4;
        this.f11133d = f10;
    }

    @Override // T.b
    public final float b() {
        return this.f11142o.b();
    }

    public final void d(long j) {
        if (C0737u.c(this.f11136g, j)) {
            return;
        }
        this.f11131a |= 64;
        this.f11136g = j;
    }

    public final void e(boolean z10) {
        if (this.f11140m != z10) {
            this.f11131a |= 16384;
            this.f11140m = z10;
        }
    }

    public final void h(Q q3) {
        if (kotlin.jvm.internal.h.b(this.f11143p, q3)) {
            return;
        }
        this.f11131a |= 131072;
        this.f11143p = q3;
    }

    public final void i(float f10) {
        if (this.f11132b == f10) {
            return;
        }
        this.f11131a |= 1;
        this.f11132b = f10;
    }

    @Override // T.b
    public final float i0() {
        return this.f11142o.i0();
    }

    public final void j(float f10) {
        if (this.c == f10) {
            return;
        }
        this.f11131a |= 2;
        this.c = f10;
    }

    public final void k(float f10) {
        if (this.f11135f == f10) {
            return;
        }
        this.f11131a |= 32;
        this.f11135f = f10;
    }

    public final void m(W w) {
        if (kotlin.jvm.internal.h.b(this.f11139l, w)) {
            return;
        }
        this.f11131a |= 8192;
        this.f11139l = w;
    }

    public final void p(long j) {
        if (C0737u.c(this.f11137h, j)) {
            return;
        }
        this.f11131a |= 128;
        this.f11137h = j;
    }

    public final void q(long j) {
        long j2 = this.k;
        int i3 = c0.c;
        if (j2 == j) {
            return;
        }
        this.f11131a |= 4096;
        this.k = j;
    }

    public final void r(float f10) {
        if (this.f11134e == f10) {
            return;
        }
        this.f11131a |= 16;
        this.f11134e = f10;
    }
}
