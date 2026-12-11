package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0755l f11472b;
    public final Enum c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Enum f11473d;

    public /* synthetic */ K(InterfaceC0755l interfaceC0755l, Enum r3, Enum r5, int i3) {
        this.f11471a = i3;
        this.f11472b = interfaceC0755l;
        this.c = r3;
        this.f11473d = r5;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int A(int i3) {
        switch (this.f11471a) {
            case 0:
                break;
        }
        return this.f11472b.A(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int B(int i3) {
        switch (this.f11471a) {
            case 0:
                break;
        }
        return this.f11472b.B(i3);
    }

    @Override // androidx.compose.ui.layout.G
    public final V C(long j) {
        switch (this.f11471a) {
            case 0:
                MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax = (MeasuringIntrinsics$IntrinsicMinMax) this.c;
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight = (MeasuringIntrinsics$IntrinsicWidthHeight) this.f11473d;
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight2 = MeasuringIntrinsics$IntrinsicWidthHeight.Width;
                InterfaceC0755l interfaceC0755l = this.f11472b;
                if (measuringIntrinsics$IntrinsicWidthHeight == measuringIntrinsics$IntrinsicWidthHeight2) {
                    return new C0752i(measuringIntrinsics$IntrinsicMinMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? interfaceC0755l.B(T.a.h(j)) : interfaceC0755l.A(T.a.h(j)), T.a.d(j) ? T.a.h(j) : 32767, 1);
                }
                return new C0752i(T.a.e(j) ? T.a.i(j) : 32767, measuringIntrinsics$IntrinsicMinMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? interfaceC0755l.d(T.a.i(j)) : interfaceC0755l.t(T.a.i(j)), 1);
            default:
                IntrinsicMinMax intrinsicMinMax = (IntrinsicMinMax) this.c;
                IntrinsicWidthHeight intrinsicWidthHeight = (IntrinsicWidthHeight) this.f11473d;
                IntrinsicWidthHeight intrinsicWidthHeight2 = IntrinsicWidthHeight.Width;
                InterfaceC0755l interfaceC0755l2 = this.f11472b;
                if (intrinsicWidthHeight == intrinsicWidthHeight2) {
                    return new C0752i(intrinsicMinMax == IntrinsicMinMax.Max ? interfaceC0755l2.B(T.a.h(j)) : interfaceC0755l2.A(T.a.h(j)), T.a.d(j) ? T.a.h(j) : 32767, 0);
                }
                return new C0752i(T.a.e(j) ? T.a.i(j) : 32767, intrinsicMinMax == IntrinsicMinMax.Max ? interfaceC0755l2.d(T.a.i(j)) : interfaceC0755l2.t(T.a.i(j)), 0);
        }
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int d(int i3) {
        switch (this.f11471a) {
            case 0:
                break;
        }
        return this.f11472b.d(i3);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final Object q() {
        switch (this.f11471a) {
            case 0:
                break;
        }
        return this.f11472b.q();
    }

    @Override // androidx.compose.ui.layout.InterfaceC0755l
    public final int t(int i3) {
        switch (this.f11471a) {
            case 0:
                break;
        }
        return this.f11472b.t(i3);
    }
}
