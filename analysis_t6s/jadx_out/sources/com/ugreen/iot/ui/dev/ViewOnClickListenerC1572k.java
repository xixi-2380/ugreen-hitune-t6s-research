package com.ugreen.iot.ui.dev;

import android.content.Intent;
import android.view.View;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1572k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ManualScanDeviceOldActivity f28546b;

    public /* synthetic */ ViewOnClickListenerC1572k(ManualScanDeviceOldActivity manualScanDeviceOldActivity, int i3) {
        this.f28545a = i3;
        this.f28546b = manualScanDeviceOldActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i3 = this.f28545a;
        ManualScanDeviceOldActivity manualScanDeviceOldActivity = this.f28546b;
        switch (i3) {
            case 0:
                int i10 = ManualScanDeviceOldActivity.f28493A;
                manualScanDeviceOldActivity.w = true;
                manualScanDeviceOldActivity.K().l();
                manualScanDeviceOldActivity.finish();
                return;
            case 1:
                int i11 = ManualScanDeviceOldActivity.f28493A;
                manualScanDeviceOldActivity.N();
                return;
            case 2:
                int i12 = ManualScanDeviceOldActivity.f28493A;
                manualScanDeviceOldActivity.w = true;
                manualScanDeviceOldActivity.K().l();
                manualScanDeviceOldActivity.startActivity(new Intent(manualScanDeviceOldActivity, (Class<?>) ConnectHelpActivity.class));
                return;
            case 3:
                int i13 = ManualScanDeviceOldActivity.f28493A;
                manualScanDeviceOldActivity.N();
                return;
            case 4:
                com.ugreen.iot.ui.permission.f fVar = manualScanDeviceOldActivity.f28502v;
                if (fVar != null) {
                    fVar.g();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("blePermissionController");
                    throw null;
                }
            case 5:
                com.ugreen.iot.ui.permission.f fVar2 = manualScanDeviceOldActivity.f28502v;
                if (fVar2 != null) {
                    fVar2.g();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("blePermissionController");
                    throw null;
                }
            case 6:
                com.ugreen.iot.ui.permission.f fVar3 = manualScanDeviceOldActivity.f28502v;
                if (fVar3 != null) {
                    fVar3.g();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("blePermissionController");
                    throw null;
                }
            default:
                int i14 = ManualScanDeviceOldActivity.f28493A;
                manualScanDeviceOldActivity.w = true;
                manualScanDeviceOldActivity.K().l();
                manualScanDeviceOldActivity.startActivity(new Intent(manualScanDeviceOldActivity, (Class<?>) ConnectHelpActivity.class));
                return;
        }
    }
}
