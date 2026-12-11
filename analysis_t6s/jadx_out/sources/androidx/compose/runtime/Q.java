package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements InterfaceC0710u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f10664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f10665b;
    public kotlinx.coroutines.x0 c;

    public Q(kotlin.coroutines.h hVar, Function2 function2) {
        this.f10664a = function2;
        this.f10665b = kotlinx.coroutines.D.c(hVar);
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
        kotlinx.coroutines.x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(kotlinx.coroutines.D.a("Old job was still running!", null));
        }
        this.c = kotlinx.coroutines.D.A(this.f10665b, null, null, this.f10664a, 3);
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
        kotlinx.coroutines.x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.E(new LeftCompositionCancellationException());
        }
        this.c = null;
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        kotlinx.coroutines.x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.E(new LeftCompositionCancellationException());
        }
        this.c = null;
    }
}
