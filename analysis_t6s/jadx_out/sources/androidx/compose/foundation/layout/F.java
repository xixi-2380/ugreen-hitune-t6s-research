package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class F implements androidx.compose.ui.modifier.c, androidx.compose.ui.modifier.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0682i0 f8605a = C0663c.J(new C(), androidx.compose.runtime.T.f10671f);

    public abstract q0 a(q0 q0Var);

    @Override // androidx.compose.ui.modifier.f
    public final androidx.compose.ui.modifier.h getKey() {
        return u0.f8784a;
    }

    @Override // androidx.compose.ui.modifier.f
    public final Object getValue() {
        return (q0) this.f8605a.getValue();
    }

    @Override // androidx.compose.ui.modifier.c
    public final void p0(androidx.compose.ui.modifier.g gVar) {
        this.f8605a.setValue(a((q0) gVar.a(u0.f8784a)));
    }
}
