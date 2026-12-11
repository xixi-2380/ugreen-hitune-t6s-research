package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0471w implements androidx.compose.ui.modifier.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q0 f8789b;

    public C0471w(Function1 function1) {
        this.f8788a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0471w) {
            return kotlin.jvm.internal.h.b(((C0471w) obj).f8788a, this.f8788a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8788a.hashCode();
    }

    @Override // androidx.compose.ui.modifier.c
    public final void p0(androidx.compose.ui.modifier.g gVar) {
        q0 q0Var = (q0) gVar.a(u0.f8784a);
        if (kotlin.jvm.internal.h.b(q0Var, this.f8789b)) {
            return;
        }
        this.f8789b = q0Var;
        this.f8788a.invoke(q0Var);
    }
}
