package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.layout.InterfaceC0761s;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H implements InterfaceC0761s, androidx.compose.ui.modifier.c, androidx.compose.ui.modifier.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f8610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8611b;
    public final C0682i0 c;

    public H(q0 q0Var) {
        this.f8610a = q0Var;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f8611b = C0663c.J(q0Var, t3);
        this.c = C0663c.J(q0Var, t3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H) {
            return kotlin.jvm.internal.h.b(((H) obj).f8610a, this.f8610a);
        }
        return false;
    }

    @Override // androidx.compose.ui.modifier.f
    public final androidx.compose.ui.modifier.h getKey() {
        return u0.f8784a;
    }

    @Override // androidx.compose.ui.modifier.f
    public final Object getValue() {
        return (q0) this.c.getValue();
    }

    public final int hashCode() {
        return this.f8610a.hashCode();
    }

    @Override // androidx.compose.ui.modifier.c
    public final void p0(androidx.compose.ui.modifier.g gVar) {
        q0 q0Var = (q0) gVar.a(u0.f8784a);
        q0 q0Var2 = this.f8610a;
        this.f8611b.setValue(new A(q0Var2, q0Var));
        this.c.setValue(new m0(q0Var, q0Var2));
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        C0682i0 c0682i0 = this.f8611b;
        final int iC = ((q0) c0682i0.getValue()).c(j, j.getLayoutDirection());
        final int iB = ((q0) c0682i0.getValue()).b(j);
        int iD = ((q0) c0682i0.getValue()).d(j, j.getLayoutDirection()) + iC;
        int iA = ((q0) c0682i0.getValue()).a(j) + iB;
        final androidx.compose.ui.layout.V vC = g3.C(kotlin.reflect.full.a.M(-iD, -iA, j2));
        return j.S(kotlin.reflect.full.a.n(vC.f11483a + iD, j2), kotlin.reflect.full.a.m(vC.f11484b + iA, j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.InsetsPaddingModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                androidx.compose.ui.layout.U.d(u3, vC, iC, iB);
            }
        });
    }
}
