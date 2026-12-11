package androidx.compose.ui.node;

import androidx.compose.ui.layout.AbstractC0744a;

/* JADX INFO: renamed from: androidx.compose.ui.node.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0785q extends M {
    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        C0780l c0780l = this.f11645i.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.d((Y) b10.f11577z.f11667d, b10.j(), i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        C0780l c0780l = this.f11645i.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.b((Y) b10.f11577z.f11667d, b10.j(), i3);
    }

    @Override // androidx.compose.ui.layout.G
    public final androidx.compose.ui.layout.V C(long j) {
        f0(j);
        Y y6 = this.f11645i;
        androidx.compose.runtime.collection.d dVarS = y6.f11682i.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                G g3 = ((B) objArr[i10]).f11548A.f11635p;
                kotlin.jvm.internal.h.d(g3);
                g3.f11587i = LayoutNode$UsageByParent.NotUsed;
                i10++;
            } while (i10 < i3);
        }
        B b10 = y6.f11682i;
        M.C0(this, b10.f11570q.a(this, b10.j(), j));
        return this;
    }

    @Override // androidx.compose.ui.node.M
    public final void D0() {
        G g3 = this.f11645i.f11682i.f11548A.f11635p;
        kotlin.jvm.internal.h.d(g3);
        g3.x0();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        C0780l c0780l = this.f11645i.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.e((Y) b10.f11577z.f11667d, b10.j(), i3);
    }

    @Override // androidx.compose.ui.node.L
    public final int o0(AbstractC0744a abstractC0744a) {
        G g3 = this.f11645i.f11682i.f11548A.f11635p;
        kotlin.jvm.internal.h.d(g3);
        C c = g3.f11593q;
        if (!g3.j) {
            J j = g3.x;
            if (j.c == LayoutNode$LayoutState.LookaheadMeasuring) {
                c.f11702f = true;
                if (c.f11699b) {
                    j.f11629h = true;
                    j.f11630i = true;
                }
            } else {
                c.f11703g = true;
            }
        }
        C0785q c0785q = g3.x().f11746J;
        if (c0785q != null) {
            c0785q.f11643g = true;
        }
        g3.r();
        C0785q c0785q2 = g3.x().f11746J;
        if (c0785q2 != null) {
            c0785q2.f11643g = false;
        }
        Integer num = (Integer) c.f11705i.get(abstractC0744a);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f11648n.put(abstractC0744a, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        C0780l c0780l = this.f11645i.f11682i.f11571r;
        androidx.compose.ui.layout.H hE = c0780l.e();
        B b10 = (B) c0780l.f11735b;
        return hE.c((Y) b10.f11577z.f11667d, b10.j(), i3);
    }
}
