package androidx.compose.ui.node;

import androidx.compose.ui.layout.C0752i;
import androidx.compose.ui.layout.InterfaceC0755l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements androidx.compose.ui.layout.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0755l f11696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NodeMeasuringIntrinsics$IntrinsicMinMax f11697b;
    public final NodeMeasuringIntrinsics$IntrinsicWidthHeight c;

    public Z(InterfaceC0755l interfaceC0755l, NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax, NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight) {
        this.f11696a = interfaceC0755l;
        this.f11697b = nodeMeasuringIntrinsics$IntrinsicMinMax;
        this.c = nodeMeasuringIntrinsics$IntrinsicWidthHeight;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        return this.f11696a.A(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        return this.f11696a.B(i3);
    }

    @Override // androidx.compose.ui.layout.G
    public final androidx.compose.ui.layout.V C(long j) {
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight = this.c;
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight2 = NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width;
        NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax = this.f11697b;
        InterfaceC0755l interfaceC0755l = this.f11696a;
        if (nodeMeasuringIntrinsics$IntrinsicWidthHeight == nodeMeasuringIntrinsics$IntrinsicWidthHeight2) {
            return new C0752i(nodeMeasuringIntrinsics$IntrinsicMinMax == NodeMeasuringIntrinsics$IntrinsicMinMax.Max ? interfaceC0755l.B(T.a.h(j)) : interfaceC0755l.A(T.a.h(j)), T.a.d(j) ? T.a.h(j) : 32767, 2);
        }
        return new C0752i(T.a.e(j) ? T.a.i(j) : 32767, nodeMeasuringIntrinsics$IntrinsicMinMax == NodeMeasuringIntrinsics$IntrinsicMinMax.Max ? interfaceC0755l.d(T.a.i(j)) : interfaceC0755l.t(T.a.i(j)), 2);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        return this.f11696a.d(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final Object q() {
        return this.f11696a.q();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        return this.f11696a.t(i3);
    }
}
