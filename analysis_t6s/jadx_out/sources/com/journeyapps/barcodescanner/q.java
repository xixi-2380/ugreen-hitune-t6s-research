package com.journeyapps.barcodescanner;

import C4.u;
import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.google.android.exoplayer2.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f23669a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, Context context) {
        super(context, 3);
        this.f23669a = uVar;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i3) {
        int rotation;
        u uVar = this.f23669a;
        WindowManager windowManager = (WindowManager) uVar.f638b;
        P p3 = (P) uVar.f639d;
        if (windowManager == null || p3 == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == uVar.c) {
            return;
        }
        uVar.c = rotation;
        ((BarcodeView) p3.f20693b).c.postDelayed(new com.facebook.react.packagerconnection.a(p3, 15), 250L);
    }
}
