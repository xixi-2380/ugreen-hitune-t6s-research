package androidx.compose.ui.node;

import androidx.compose.ui.layout.C0758o;
import androidx.compose.ui.layout.InterfaceC0755l;

/* JADX INFO: renamed from: androidx.compose.ui.node.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0788u extends InterfaceC0778j {
    default int d(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new Z(interfaceC0755l, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    default int p(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new Z(interfaceC0755l, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }

    default int r(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new Z(interfaceC0755l, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    default int s(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new Z(interfaceC0755l, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }

    androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2);
}
