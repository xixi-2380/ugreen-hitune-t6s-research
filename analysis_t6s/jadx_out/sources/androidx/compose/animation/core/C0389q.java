package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.animation.core.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0389q implements InterfaceC0376d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f8265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f8266b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0385m f8267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0385m f8268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0385m f8269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8271h;

    public C0389q(r rVar, Z z10, Object obj, AbstractC0385m abstractC0385m) {
        g0 g0Var = new g0(rVar.f8272a);
        this.f8265a = g0Var;
        this.f8266b = z10;
        this.c = obj;
        a0 a0Var = (a0) z10;
        AbstractC0385m abstractC0385m2 = (AbstractC0385m) a0Var.f8211a.invoke(obj);
        this.f8267d = abstractC0385m2;
        this.f8268e = AbstractC0374b.m(abstractC0385m);
        Function1 function1 = a0Var.f8212b;
        if (g0Var.f8243d == null) {
            g0Var.f8243d = abstractC0385m2.c();
        }
        AbstractC0385m abstractC0385m3 = g0Var.f8243d;
        if (abstractC0385m3 == null) {
            kotlin.jvm.internal.h.n("targetVector");
            throw null;
        }
        int iB = abstractC0385m3.b();
        for (int i3 = 0; i3 < iB; i3++) {
            AbstractC0385m abstractC0385m4 = g0Var.f8243d;
            if (abstractC0385m4 == null) {
                kotlin.jvm.internal.h.n("targetVector");
                throw null;
            }
            abstractC0385m4.e(g0Var.f8241a.e(abstractC0385m2.a(i3), abstractC0385m.a(i3)), i3);
        }
        AbstractC0385m abstractC0385m5 = g0Var.f8243d;
        if (abstractC0385m5 == null) {
            kotlin.jvm.internal.h.n("targetVector");
            throw null;
        }
        this.f8270g = function1.invoke(abstractC0385m5);
        if (g0Var.c == null) {
            g0Var.c = abstractC0385m2.c();
        }
        AbstractC0385m abstractC0385m6 = g0Var.c;
        if (abstractC0385m6 == null) {
            kotlin.jvm.internal.h.n("velocityVector");
            throw null;
        }
        int iB2 = abstractC0385m6.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB2; i10++) {
            abstractC0385m2.getClass();
            jMax = Math.max(jMax, g0Var.f8241a.d(abstractC0385m.a(i10)));
        }
        this.f8271h = jMax;
        AbstractC0385m abstractC0385mM = AbstractC0374b.m(this.f8265a.a(jMax, this.f8267d, abstractC0385m));
        this.f8269f = abstractC0385mM;
        int iB3 = abstractC0385mM.b();
        for (int i11 = 0; i11 < iB3; i11++) {
            AbstractC0385m abstractC0385m7 = this.f8269f;
            float fA = abstractC0385m7.a(i11);
            float f10 = this.f8265a.f8244e;
            abstractC0385m7.e(p000a.a.o(fA, -f10, f10), i11);
        }
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final boolean a() {
        return false;
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final AbstractC0385m b(long j) {
        if (c(j)) {
            return this.f8269f;
        }
        return this.f8265a.a(j, this.f8267d, this.f8268e);
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final long d() {
        return this.f8271h;
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final Z e() {
        return this.f8266b;
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final Object f(long j) {
        if (c(j)) {
            return this.f8270g;
        }
        Function1 function1 = ((a0) this.f8266b).f8212b;
        g0 g0Var = this.f8265a;
        AbstractC0385m abstractC0385m = g0Var.f8242b;
        AbstractC0385m abstractC0385m2 = this.f8267d;
        if (abstractC0385m == null) {
            g0Var.f8242b = abstractC0385m2.c();
        }
        AbstractC0385m abstractC0385m3 = g0Var.f8242b;
        if (abstractC0385m3 == null) {
            kotlin.jvm.internal.h.n("valueVector");
            throw null;
        }
        int iB = abstractC0385m3.b();
        for (int i3 = 0; i3 < iB; i3++) {
            AbstractC0385m abstractC0385m4 = g0Var.f8242b;
            if (abstractC0385m4 == null) {
                kotlin.jvm.internal.h.n("valueVector");
                throw null;
            }
            abstractC0385m4.e(g0Var.f8241a.b(abstractC0385m2.a(i3), this.f8268e.a(i3), j), i3);
        }
        AbstractC0385m abstractC0385m5 = g0Var.f8242b;
        if (abstractC0385m5 != null) {
            return function1.invoke(abstractC0385m5);
        }
        kotlin.jvm.internal.h.n("valueVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final Object g() {
        return this.f8270g;
    }
}
