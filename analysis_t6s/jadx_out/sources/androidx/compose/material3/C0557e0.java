package androidx.compose.material3;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.InterfaceC0787t;

/* JADX INFO: renamed from: androidx.compose.material3.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0557e0 extends AbstractC0779k implements androidx.compose.ui.node.j0, InterfaceC0777i, InterfaceC0787t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public D3 f10142p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10143q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10144r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10145s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.A f10146t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.A f10147u;

    public C0557e0(D3 d10, boolean z10) {
        this.f10142p = d10;
        this.f10143q = z10;
        ClockDialNode$pointerInputTapNode$1 clockDialNode$pointerInputTapNode$1 = new ClockDialNode$pointerInputTapNode$1(this, null);
        androidx.compose.ui.input.pointer.h hVar = androidx.compose.ui.input.pointer.x.f11442a;
        androidx.compose.ui.input.pointer.A a2 = new androidx.compose.ui.input.pointer.A(clockDialNode$pointerInputTapNode$1);
        M0(a2);
        this.f10146t = a2;
        androidx.compose.ui.input.pointer.A a10 = new androidx.compose.ui.input.pointer.A(new ClockDialNode$pointerInputDragNode$1(this, null));
        M0(a10);
        this.f10147u = a10;
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        this.f10146t.Z();
        this.f10147u.Z();
    }

    @Override // androidx.compose.ui.node.InterfaceC0787t
    public final void h(long j) {
        this.f10142p.c.setValue(new T.i(F0.a.D(j)));
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(androidx.compose.ui.input.pointer.h hVar, PointerEventPass pointerEventPass, long j) {
        this.f10146t.x(hVar, pointerEventPass, j);
        this.f10147u.x(hVar, pointerEventPass, j);
    }
}
