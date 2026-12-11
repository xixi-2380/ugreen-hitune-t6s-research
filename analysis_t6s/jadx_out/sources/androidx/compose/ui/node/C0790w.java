package androidx.compose.ui.node;

import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.layout.AbstractC0744a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.node.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0790w extends Y {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C4.u f11753K;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public InterfaceC0788u f11754I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public C0789v f11755J;

    static {
        C4.u uVarF = androidx.compose.ui.graphics.C.f();
        int i3 = C0737u.f11264g;
        uVarF.p(C0737u.f11261d);
        uVarF.x(1.0f);
        uVarF.y(1);
        f11753K = uVarF;
    }

    public C0790w(B b10, InterfaceC0788u interfaceC0788u) {
        super(b10);
        this.f11754I = interfaceC0788u;
        this.f11755J = b10.f11559d != null ? new C0789v(this) : null;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        InterfaceC0788u interfaceC0788u = this.f11754I;
        Y y6 = this.j;
        kotlin.jvm.internal.h.d(y6);
        return interfaceC0788u.d(this, y6, i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        InterfaceC0788u interfaceC0788u = this.f11754I;
        Y y6 = this.j;
        kotlin.jvm.internal.h.d(y6);
        return interfaceC0788u.r(this, y6, i3);
    }

    @Override // androidx.compose.ui.layout.G
    public final androidx.compose.ui.layout.V C(long j) {
        f0(j);
        InterfaceC0788u interfaceC0788u = this.f11754I;
        Y y6 = this.j;
        kotlin.jvm.internal.h.d(y6);
        b1(interfaceC0788u.t(this, y6, j));
        W0();
        return this;
    }

    @Override // androidx.compose.ui.node.Y
    public final void J0() {
        if (this.f11755J == null) {
            this.f11755J = new C0789v(this);
        }
    }

    @Override // androidx.compose.ui.node.Y
    public final M M0() {
        return this.f11755J;
    }

    @Override // androidx.compose.ui.node.Y
    public final androidx.compose.ui.o O0() {
        return ((androidx.compose.ui.o) this.f11754I).f11757a;
    }

    @Override // androidx.compose.ui.node.Y
    public final void Y0(InterfaceC0735s interfaceC0735s) {
        Y y6 = this.j;
        kotlin.jvm.internal.h.d(y6);
        y6.G0(interfaceC0735s);
        if (((androidx.compose.ui.platform.r) E.B(this.f11682i)).getShowLayoutBounds()) {
            H0(interfaceC0735s, f11753K);
        }
    }

    @Override // androidx.compose.ui.layout.V
    public final void a0(long j, float f10, Function1 function1) {
        Z0(j, f10, function1);
        if (this.f11642f) {
            return;
        }
        X0();
        x0().b();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        InterfaceC0788u interfaceC0788u = this.f11754I;
        Y y6 = this.j;
        kotlin.jvm.internal.h.d(y6);
        return interfaceC0788u.s(this, y6, i3);
    }

    @Override // androidx.compose.ui.node.L
    public final int o0(AbstractC0744a abstractC0744a) {
        C0789v c0789v = this.f11755J;
        if (c0789v == null) {
            return E.c(this, abstractC0744a);
        }
        Integer num = (Integer) c0789v.f11648n.get(abstractC0744a);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        InterfaceC0788u interfaceC0788u = this.f11754I;
        Y y6 = this.j;
        kotlin.jvm.internal.h.d(y6);
        return interfaceC0788u.p(this, y6, i3);
    }
}
