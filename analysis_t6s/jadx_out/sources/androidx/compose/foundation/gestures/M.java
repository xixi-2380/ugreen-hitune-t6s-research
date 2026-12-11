package androidx.compose.foundation.gestures;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.InterfaceC0777i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M extends AbstractC0779k implements InterfaceC0777i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b0 f8449p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0428i f8450q;

    public M(b0 b0Var) {
        this.f8449p = b0Var;
        MouseWheelScrollNode$1 mouseWheelScrollNode$1 = new MouseWheelScrollNode$1(this, null);
        androidx.compose.ui.input.pointer.h hVar = androidx.compose.ui.input.pointer.x.f11442a;
        M0(new androidx.compose.ui.input.pointer.A(mouseWheelScrollNode$1));
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        this.f8450q = C0428i.f8525a;
    }
}
