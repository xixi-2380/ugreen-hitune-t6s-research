package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1079c implements InterfaceC1088l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20144a = false;

    public static boolean a(int i3) {
        return (i3 & 1) == 1;
    }

    public static boolean b(int i3) {
        return !a(i3);
    }

    public static boolean l(int i3, int i10) {
        return (i3 & i10) == i10;
    }

    public final synchronized void c() {
        if (this.f20144a) {
            return;
        }
        this.f20144a = true;
        try {
            d();
        } catch (Exception e10) {
            k(e10);
        }
    }

    public abstract void d();

    public final synchronized void e(Throwable th) {
        if (this.f20144a) {
            return;
        }
        this.f20144a = true;
        try {
            f(th);
        } catch (Exception e10) {
            k(e10);
        }
    }

    public abstract void f(Throwable th);

    public final synchronized void g(int i3, Object obj) {
        if (this.f20144a) {
            return;
        }
        this.f20144a = a(i3);
        try {
            h(i3, obj);
        } catch (Exception e10) {
            k(e10);
        }
    }

    public abstract void h(int i3, Object obj);

    public final synchronized void i(float f10) {
        if (this.f20144a) {
            return;
        }
        try {
            j(f10);
        } catch (Exception e10) {
            k(e10);
        }
    }

    public abstract void j(float f10);

    public final void k(Exception exc) {
        Class<?> cls = getClass();
        if (p252u2.a.f37781a.a(6)) {
            p252u2.b.c(6, cls.getSimpleName(), "unhandled exception", exc);
        }
    }
}
