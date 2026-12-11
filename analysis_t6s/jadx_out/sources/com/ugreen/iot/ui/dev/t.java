package com.ugreen.iot.ui.dev;

import F9.C0212o;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ManualScanDeviceOldActivity f28558b;

    public /* synthetic */ t(ManualScanDeviceOldActivity manualScanDeviceOldActivity, int i3) {
        this.f28557a = i3;
        this.f28558b = manualScanDeviceOldActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28557a;
        kotlin.m mVar = kotlin.m.f33901a;
        ManualScanDeviceOldActivity manualScanDeviceOldActivity = this.f28558b;
        switch (i3) {
            case 0:
                return ManualScanDeviceOldActivity$showAppUpgradeDialog$1.invokeSuspend$lambda$1$lambda$0(manualScanDeviceOldActivity);
            case 1:
                int i10 = ManualScanDeviceOldActivity.f28493A;
                String string = manualScanDeviceOldActivity.getString(R.string.bluetooth_not_turned_on);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                manualScanDeviceOldActivity.Q(string);
                com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).k, false);
                com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).j, true);
                manualScanDeviceOldActivity.H(false);
                return mVar;
            case 2:
                int i11 = ManualScanDeviceOldActivity.f28493A;
                String string2 = manualScanDeviceOldActivity.getString(R.string.ble_permission_turn_on_gps_title);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                manualScanDeviceOldActivity.Q(string2);
                com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).k, false);
                com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).j, true);
                manualScanDeviceOldActivity.H(true);
                return mVar;
            case 3:
                int i12 = ManualScanDeviceOldActivity.f28493A;
                return (p022b9.g) manualScanDeviceOldActivity.getIntent().getParcelableExtra("product");
            default:
                int i13 = ManualScanDeviceOldActivity.f28493A;
                return new H9.f(p078fc.b.X(manualScanDeviceOldActivity.getResources().getDisplayMetrics().widthPixels * 0.58f));
        }
    }
}
