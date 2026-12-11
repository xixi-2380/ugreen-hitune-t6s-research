package com.ugreen.iot.ui.dev;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanDeviceActivity f28562b;

    public /* synthetic */ x(ScanDeviceActivity scanDeviceActivity, int i3) {
        this.f28561a = i3;
        this.f28562b = scanDeviceActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28561a;
        kotlin.m mVar = kotlin.m.f33901a;
        ScanDeviceActivity scanDeviceActivity = this.f28562b;
        switch (i3) {
            case 0:
                p022b9.g product = (p022b9.g) obj;
                int i10 = ScanDeviceActivity.w;
                kotlin.jvm.internal.h.g(product, "product");
                kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(scanDeviceActivity), null, null, new ScanDeviceActivity$requestBluetoothPermissionWithResult$1(scanDeviceActivity, new com.facebook.react.runtime.o(6, scanDeviceActivity, product), null), 3);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i11 = ScanDeviceActivity.w;
                scanDeviceActivity.H().p(zBooleanValue, scanDeviceActivity.getLifecycle().b());
                break;
            case 2:
                p008a9.c it = (p008a9.c) obj;
                int i12 = ScanDeviceActivity.w;
                kotlin.jvm.internal.h.g(it, "it");
                scanDeviceActivity.I(it);
                break;
            default:
                p008a9.c it2 = (p008a9.c) obj;
                int i13 = ScanDeviceActivity.w;
                kotlin.jvm.internal.h.g(it2, "it");
                scanDeviceActivity.I(it2);
                break;
        }
        return mVar;
    }
}
