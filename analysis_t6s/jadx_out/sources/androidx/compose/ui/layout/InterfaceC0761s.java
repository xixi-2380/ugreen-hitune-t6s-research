package androidx.compose.ui.layout;

/* JADX INFO: renamed from: androidx.compose.ui.layout.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0761s extends androidx.compose.ui.n {
    default int d(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new K(interfaceC0755l, MeasuringIntrinsics$IntrinsicMinMax.Min, MeasuringIntrinsics$IntrinsicWidthHeight.Width, 0), kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    default int p(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new K(interfaceC0755l, MeasuringIntrinsics$IntrinsicMinMax.Min, MeasuringIntrinsics$IntrinsicWidthHeight.Height, 0), kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }

    default int r(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new K(interfaceC0755l, MeasuringIntrinsics$IntrinsicMinMax.Max, MeasuringIntrinsics$IntrinsicWidthHeight.Width, 0), kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    default int s(androidx.compose.ui.node.L l3, InterfaceC0755l interfaceC0755l, int i3) {
        return t(new C0758o(l3, l3.getLayoutDirection()), new K(interfaceC0755l, MeasuringIntrinsics$IntrinsicMinMax.Max, MeasuringIntrinsics$IntrinsicWidthHeight.Height, 0), kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }

    I t(J j, G g3, long j2);
}
