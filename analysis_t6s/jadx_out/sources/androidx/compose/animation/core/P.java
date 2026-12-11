package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC0376d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f8166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f8167b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0385m f8169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0385m f8170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0385m f8171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0385m f8173i;

    public P(InterfaceC0379g interfaceC0379g, Z z10, Object obj, Object obj2, AbstractC0385m abstractC0385m) {
        c0 c0VarA = interfaceC0379g.a(z10);
        this.f8166a = c0VarA;
        this.f8167b = z10;
        this.c = obj;
        this.f8168d = obj2;
        a0 a0Var = (a0) z10;
        AbstractC0385m abstractC0385m2 = (AbstractC0385m) a0Var.f8211a.invoke(obj);
        this.f8169e = abstractC0385m2;
        Function1 function1 = a0Var.f8211a;
        AbstractC0385m abstractC0385m3 = (AbstractC0385m) function1.invoke(obj2);
        this.f8170f = abstractC0385m3;
        AbstractC0385m abstractC0385mM = abstractC0385m != null ? AbstractC0374b.m(abstractC0385m) : ((AbstractC0385m) function1.invoke(obj)).c();
        this.f8171g = abstractC0385mM;
        this.f8172h = c0VarA.b(abstractC0385m2, abstractC0385m3, abstractC0385mM);
        this.f8173i = c0VarA.m(abstractC0385m2, abstractC0385m3, abstractC0385mM);
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final boolean a() {
        return this.f8166a.a();
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final AbstractC0385m b(long j) {
        if (c(j)) {
            return this.f8173i;
        }
        return this.f8166a.r(j, this.f8169e, this.f8170f, this.f8171g);
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final long d() {
        return this.f8172h;
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final Z e() {
        return this.f8167b;
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final Object f(long j) {
        if (c(j)) {
            return this.f8168d;
        }
        AbstractC0385m abstractC0385mW = this.f8166a.w(j, this.f8169e, this.f8170f, this.f8171g);
        int iB = abstractC0385mW.b();
        for (int i3 = 0; i3 < iB; i3++) {
            if (Float.isNaN(abstractC0385mW.a(i3))) {
                throw new IllegalStateException(("AnimationVector cannot contain a NaN. " + abstractC0385mW + ". Animation: " + this + ", playTimeNanos: " + j).toString());
            }
        }
        return ((a0) this.f8167b).f8212b.invoke(abstractC0385mW);
    }

    @Override // androidx.compose.animation.core.InterfaceC0376d
    public final Object g() {
        return this.f8168d;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.c + " -> " + this.f8168d + ",initial velocity: " + this.f8171g + ", duration: " + (this.f8172h / 1000000) + " ms,animationSpec: " + this.f8166a;
    }
}
