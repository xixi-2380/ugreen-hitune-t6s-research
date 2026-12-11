package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11484b;
    public long c = F0.a.a(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11485d = W.f11488b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11486e;

    public V() {
        int i3 = T.i.c;
        this.f11486e = T.i.f4791b;
    }

    public abstract int P(AbstractC0744a abstractC0744a);

    public int T() {
        return (int) (this.c & 4294967295L);
    }

    public int W() {
        return (int) (this.c >> 32);
    }

    public final void Z() {
        this.f11483a = p000a.a.p((int) (this.c >> 32), T.a.k(this.f11485d), T.a.i(this.f11485d));
        int iP = p000a.a.p((int) (this.c & 4294967295L), T.a.j(this.f11485d), T.a.h(this.f11485d));
        this.f11484b = iP;
        int i3 = this.f11483a;
        long j = this.c;
        this.f11486e = ve.a.k((i3 - ((int) (j >> 32))) / 2, (iP - ((int) (j & 4294967295L))) / 2);
    }

    public abstract void a0(long j, float f10, Function1 function1);

    public final void e0(long j) {
        if (T.k.a(this.c, j)) {
            return;
        }
        this.c = j;
        Z();
    }

    public final void f0(long j) {
        if (T.a.c(this.f11485d, j)) {
            return;
        }
        this.f11485d = j;
        Z();
    }

    public Object q() {
        return null;
    }
}
