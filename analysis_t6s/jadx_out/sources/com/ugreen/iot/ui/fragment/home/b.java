package com.ugreen.iot.ui.fragment.home;

import android.app.Dialog;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28748b;
    public final /* synthetic */ DevicesFragment c;

    public /* synthetic */ b(Dialog dialog, DevicesFragment devicesFragment, int i3) {
        this.f28747a = i3;
        this.f28748b = dialog;
        this.c = devicesFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28747a) {
            case 0:
                Dialog dialog = (Dialog) this.f28748b;
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
                DevicesFragment devicesFragment = this.c;
                devicesFragment.f28735m = null;
                devicesFragment.f28736n = null;
                devicesFragment.f28737o = false;
                devicesFragment.f28738p = null;
                break;
            case 1:
                Dialog dialog2 = (Dialog) this.f28748b;
                if (dialog2.isShowing()) {
                    dialog2.dismiss();
                }
                DevicesFragment devicesFragment2 = this.c;
                devicesFragment2.f28735m = null;
                devicesFragment2.f28736n = null;
                devicesFragment2.f28737o = false;
                ArrayList arrayList = devicesFragment2.f28738p;
                devicesFragment2.f28738p = null;
                if (arrayList != null) {
                    devicesFragment2.K(arrayList);
                }
                break;
            default:
                DevicesFragment$gotoConnectSpp$1$1$1$1.invokeSuspend$lambda$0(this.c, (String) this.f28748b);
                break;
        }
    }

    public /* synthetic */ b(DevicesFragment devicesFragment, String str) {
        this.f28747a = 2;
        this.c = devicesFragment;
        this.f28748b = str;
    }
}
