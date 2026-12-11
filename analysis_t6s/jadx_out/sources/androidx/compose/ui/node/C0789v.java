package androidx.compose.ui.node;

import androidx.compose.ui.layout.AbstractC0744a;

/* JADX INFO: renamed from: androidx.compose.ui.node.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0789v extends M {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0790w f11752o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0789v(C0790w c0790w) {
        super(c0790w);
        this.f11752o = c0790w;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        C0790w c0790w = this.f11752o;
        InterfaceC0788u interfaceC0788u = c0790w.f11754I;
        Y y6 = c0790w.j;
        kotlin.jvm.internal.h.d(y6);
        M mM0 = y6.M0();
        kotlin.jvm.internal.h.d(mM0);
        return interfaceC0788u.d(this, mM0, i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        C0790w c0790w = this.f11752o;
        InterfaceC0788u interfaceC0788u = c0790w.f11754I;
        Y y6 = c0790w.j;
        kotlin.jvm.internal.h.d(y6);
        M mM0 = y6.M0();
        kotlin.jvm.internal.h.d(mM0);
        return interfaceC0788u.r(this, mM0, i3);
    }

    @Override // androidx.compose.ui.layout.G
    public final androidx.compose.ui.layout.V C(long j) {
        f0(j);
        C0790w c0790w = this.f11752o;
        InterfaceC0788u interfaceC0788u = c0790w.f11754I;
        Y y6 = c0790w.j;
        kotlin.jvm.internal.h.d(y6);
        M mM0 = y6.M0();
        kotlin.jvm.internal.h.d(mM0);
        M.C0(this, interfaceC0788u.t(this, mM0, j));
        return this;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        C0790w c0790w = this.f11752o;
        InterfaceC0788u interfaceC0788u = c0790w.f11754I;
        Y y6 = c0790w.j;
        kotlin.jvm.internal.h.d(y6);
        M mM0 = y6.M0();
        kotlin.jvm.internal.h.d(mM0);
        return interfaceC0788u.s(this, mM0, i3);
    }

    @Override // androidx.compose.ui.node.L
    public final int o0(AbstractC0744a abstractC0744a) {
        int iC = E.c(this, abstractC0744a);
        this.f11648n.put(abstractC0744a, Integer.valueOf(iC));
        return iC;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        C0790w c0790w = this.f11752o;
        InterfaceC0788u interfaceC0788u = c0790w.f11754I;
        Y y6 = c0790w.j;
        kotlin.jvm.internal.h.d(y6);
        M mM0 = y6.M0();
        kotlin.jvm.internal.h.d(mM0);
        return interfaceC0788u.p(this, mM0, i3);
    }
}
