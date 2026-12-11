package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0710u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f10632b;

    public E(Function1 function1) {
        this.f10631a = function1;
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
        this.f10632b = (F) this.f10631a.invoke(C0663c.f10683h);
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        F f10 = this.f10632b;
        if (f10 != null) {
            f10.dispose();
        }
        this.f10632b = null;
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
    }
}
