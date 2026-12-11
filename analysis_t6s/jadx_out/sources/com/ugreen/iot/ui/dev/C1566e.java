package com.ugreen.iot.ui.dev;

import com.ugreen.iot.adapter.C1557v;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1566e implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f28539b;

    public /* synthetic */ C1566e(com.ugreen.iot.base.f fVar, int i3) {
        this.f28538a = i3;
        this.f28539b = fVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28538a;
        com.ugreen.iot.base.f fVar = this.f28539b;
        switch (i3) {
            case 0:
                int i10 = ManualScanDeviceActivity.f28486q;
                return (p022b9.g) ((ManualScanDeviceActivity) fVar).getIntent().getParcelableExtra("product");
            case 1:
                ScanDeviceActivity scanDeviceActivity = (ScanDeviceActivity) fVar;
                int i11 = ScanDeviceActivity.w;
                return new C1557v(scanDeviceActivity, new x(scanDeviceActivity, 0));
            default:
                int i12 = ScanPairingModeActivity.f28527m;
                return (p022b9.g) ((ScanPairingModeActivity) fVar).getIntent().getParcelableExtra("product");
        }
    }
}
