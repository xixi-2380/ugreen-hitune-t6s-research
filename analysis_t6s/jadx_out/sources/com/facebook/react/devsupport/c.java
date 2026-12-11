package com.facebook.react.devsupport;

import android.app.AlertDialog;
import android.view.View;
import com.facebook.react.devsupport.interfaces.DevSupportManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20263b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f20262a = i3;
        this.f20263b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f20262a) {
            case 0:
                ((AlertDialog) this.f20263b).dismiss();
                break;
            case 1:
                ((DevSupportManager.PausedInDebuggerOverlayCommandListener) this.f20263b).onResume();
                break;
            default:
                PerfMonitorOverlayViewManager.createButton$lambda$13$lambda$12((PerfMonitorOverlayViewManager) this.f20263b, view);
                break;
        }
    }
}
