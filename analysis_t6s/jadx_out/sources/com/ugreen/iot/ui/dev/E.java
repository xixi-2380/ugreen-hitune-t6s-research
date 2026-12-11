package com.ugreen.iot.ui.dev;

import F9.C0220x;
import androidx.p011lifecycle.C0963v;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanDeviceOldActivity f28477b;

    public /* synthetic */ E(ScanDeviceOldActivity scanDeviceOldActivity, int i3) {
        this.f28476a = i3;
        this.f28477b = scanDeviceOldActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28476a;
        kotlin.m mVar = kotlin.m.f33901a;
        ScanDeviceOldActivity scanDeviceOldActivity = this.f28477b;
        switch (i3) {
            case 0:
                int i10 = ScanDeviceOldActivity.w;
                C0963v c0963vH = androidx.p011lifecycle.A.h(scanDeviceOldActivity);
                Zc.e eVar = kotlinx.coroutines.L.f35054a;
                kotlinx.coroutines.D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new ScanDeviceOldActivity$showAppUpgradeDialog$1(scanDeviceOldActivity, null), 2);
                return mVar;
            case 1:
                return ScanDeviceOldActivity$showAppUpgradeDialog$1.invokeSuspend$lambda$1$lambda$0(scanDeviceOldActivity);
            case 2:
                int i11 = ScanDeviceOldActivity.w;
                BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(((C0220x) scanDeviceOldActivity.B()).f2049b);
                bottomSheetBehaviorC.J(true);
                bottomSheetBehaviorC.L(false);
                bottomSheetBehaviorC.f21069J = false;
                bottomSheetBehaviorC.N(4);
                return bottomSheetBehaviorC;
            case 3:
                int i12 = ScanDeviceOldActivity.w;
                return new H9.f(p078fc.b.X(scanDeviceOldActivity.getResources().getDisplayMetrics().widthPixels * 0.58f));
            default:
                int i13 = ScanDeviceOldActivity.w;
                scanDeviceOldActivity.H().r();
                return mVar;
        }
    }
}
