package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.AbstractC0825p0;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0467s implements r, InterfaceC0465p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.b f8754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8755b;

    public C0467s(androidx.compose.ui.layout.c0 c0Var, long j) {
        this.f8754a = c0Var;
        this.f8755b = j;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0465p
    public final androidx.compose.ui.p b(androidx.compose.ui.p pVar, androidx.compose.ui.i iVar) {
        return new BoxChildDataElement(iVar, false, AbstractC0825p0.f11982a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0467s)) {
            return false;
        }
        C0467s c0467s = (C0467s) obj;
        return kotlin.jvm.internal.h.b(this.f8754a, c0467s.f8754a) && T.a.c(this.f8755b, c0467s.f8755b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f8755b) + (this.f8754a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f8754a + ", constraints=" + ((Object) T.a.l(this.f8755b)) + ')';
    }
}
