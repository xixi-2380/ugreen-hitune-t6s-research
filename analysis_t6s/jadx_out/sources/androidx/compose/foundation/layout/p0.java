package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8749b;

    public p0(J j, String str) {
        this.f8748a = str;
        this.f8749b = C0663c.J(j, androidx.compose.runtime.T.f10671f);
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int a(T.b bVar) {
        return e().f8621d;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int b(T.b bVar) {
        return e().f8620b;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int c(T.b bVar, LayoutDirection layoutDirection) {
        return e().f8619a;
    }

    @Override // androidx.compose.foundation.layout.q0
    public final int d(T.b bVar, LayoutDirection layoutDirection) {
        return e().c;
    }

    public final J e() {
        return (J) this.f8749b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p0) {
            return kotlin.jvm.internal.h.b(e(), ((p0) obj).e());
        }
        return false;
    }

    public final void f(J j) {
        this.f8749b.setValue(j);
    }

    public final int hashCode() {
        return this.f8748a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f8748a);
        sb2.append("(left=");
        sb2.append(e().f8619a);
        sb2.append(", top=");
        sb2.append(e().f8620b);
        sb2.append(", right=");
        sb2.append(e().c);
        sb2.append(", bottom=");
        return D0.c.m(sb2, e().f8621d, ')');
    }
}
