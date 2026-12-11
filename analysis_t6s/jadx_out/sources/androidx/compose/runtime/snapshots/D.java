package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D extends C0703b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0703b f10901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f10902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f10903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Function1 f10904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Function1 f10905s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f10906t;

    public D(C0703b c0703b, Function1 function1, Function1 function2, boolean z10, boolean z11) {
        Function1 function1I;
        Function1 function1X;
        super(0, k.f10932e, l.l(z10, function1, (c0703b == null || (function1X = c0703b.f()) == null) ? ((C0702a) l.j.get()).f10911e : function1X), l.b(function2, (c0703b == null || (function1I = c0703b.i()) == null) ? ((C0702a) l.j.get()).f10912f : function1I));
        this.f10901o = c0703b;
        this.f10902p = z10;
        this.f10903q = z11;
        this.f10904r = this.f10911e;
        this.f10905s = this.f10912f;
        this.f10906t = Thread.currentThread().getId();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    public final void A(androidx.collection.w wVar) {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    public final C0703b B(Function1 function1, Function1 function2) {
        Function1 function1L = l.l(true, function1, this.f10904r);
        Function1 function1B = l.b(function2, this.f10905s);
        return !this.f10902p ? new D(C().B(null, function1B), function1L, function1B, false, true) : C().B(function1L, function1B);
    }

    public final C0703b C() {
        C0703b c0703b = this.f10901o;
        return c0703b == null ? (C0703b) l.j.get() : c0703b;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void c() {
        C0703b c0703b;
        this.c = true;
        if (!this.f10903q || (c0703b = this.f10901o) == null) {
            return;
        }
        c0703b.c();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final int d() {
        return C().d();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final k e() {
        return C().e();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final Function1 f() {
        return this.f10904r;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final boolean g() {
        return C().g();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final int h() {
        return C().h();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final Function1 i() {
        return this.f10905s;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void k() {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void l() {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void m() {
        C().m();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void n(y yVar) {
        C().n(yVar);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void q(int i3) {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void r(k kVar) {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void s(int i3) {
        C().s(i3);
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final g t(Function1 function1) {
        Function1 function1L = l.l(true, function1, this.f10904r);
        return !this.f10902p ? l.h(C().t(null), function1L, true) : C().t(function1L);
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    public final q v() {
        return C().v();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    public final androidx.collection.w w() {
        return C().w();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    /* JADX INFO: renamed from: x */
    public final Function1 f() {
        return this.f10904r;
    }
}
