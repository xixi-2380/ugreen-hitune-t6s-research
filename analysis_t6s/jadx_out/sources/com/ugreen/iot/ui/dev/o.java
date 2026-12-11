package com.ugreen.iot.ui.dev;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28554b;

    public /* synthetic */ o(Object obj, int i3) {
        this.f28553a = i3;
        this.f28554b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i3 = this.f28553a;
        Object obj = this.f28554b;
        switch (i3) {
            case 0:
                int i10 = ManualScanDeviceOldActivity.f28493A;
                ((p051dc.a) obj).invoke();
                break;
            case 1:
                int i11 = ScanDeviceOldActivity.w;
                ((p051dc.a) obj).invoke();
                break;
            default:
                int i12 = ManuallyAddDevActivity.f28505l;
                ((ManuallyAddDevActivity) obj).finish();
                break;
        }
    }
}
