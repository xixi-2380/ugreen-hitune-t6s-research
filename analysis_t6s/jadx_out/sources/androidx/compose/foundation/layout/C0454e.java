package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.L0;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0454e implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8703b;
    public final C0682i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f8704d;

    public C0454e(int i3, String str) {
        this.f8702a = i3;
        this.f8703b = str;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.c = C0663c.J(p093h0.c.f30714e, t3);
        this.f8704d = C0663c.J(Boolean.TRUE, t3);
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int a(T.b bVar) {
        return e().f30717d;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int b(T.b bVar) {
        return e().f30716b;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int c(T.b bVar, LayoutDirection layoutDirection) {
        return e().f30715a;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int d(T.b bVar, LayoutDirection layoutDirection) {
        return e().c;
    }

    public final p093h0.c e() {
        return (p093h0.c) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0454e) {
            return this.f8702a == ((C0454e) obj).f8702a;
        }
        return false;
    }

    public final void f(L0 l3, int i3) {
        int i10 = this.f8702a;
        if (i3 == 0 || (i3 & i10) != 0) {
            this.c.setValue(l3.f12715a.g(i10));
            this.f8704d.setValue(Boolean.valueOf(l3.f12715a.q(i10)));
        }
    }

    public final int hashCode() {
        return this.f8702a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f8703b);
        sb2.append('(');
        sb2.append(e().f30715a);
        sb2.append(", ");
        sb2.append(e().f30716b);
        sb2.append(", ");
        sb2.append(e().c);
        sb2.append(", ");
        return D0.c.m(sb2, e().f30717d, ')');
    }
}
