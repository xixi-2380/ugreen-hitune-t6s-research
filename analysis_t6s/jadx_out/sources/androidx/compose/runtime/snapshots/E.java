package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f10907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f10909g;

    public E(g gVar, Function1 function1, boolean z10) {
        Function1 function1F;
        super(0, k.f10932e);
        this.f10907e = gVar;
        this.f10908f = z10;
        this.f10909g = l.l(false, function1, (gVar == null || (function1F = gVar.f()) == null) ? ((C0702a) l.j.get()).f10911e : function1F);
        Thread.currentThread().getId();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void c() {
        g gVar;
        this.c = true;
        if (!this.f10908f || (gVar = this.f10907e) == null) {
            return;
        }
        gVar.c();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final int d() {
        return u().d();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final k e() {
        return u().e();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final Function1 f() {
        return this.f10909g;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final boolean g() {
        return u().g();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final Function1 i() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void k() {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void l() {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void m() {
        u().m();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void n(y yVar) {
        u().n(yVar);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final g t(Function1 function1) {
        return l.h(u().t(null), l.l(true, function1, this.f10909g), true);
    }

    public final g u() {
        g gVar = this.f10907e;
        return gVar == null ? (g) l.j.get() : gVar;
    }
}
