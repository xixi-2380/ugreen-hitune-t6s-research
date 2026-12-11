package com.journeyapps.barcodescanner;

import C4.C0171f;
import android.app.AlertDialog;
import android.os.Handler;
import com.google.android.exoplayer2.C1140i;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f23656n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CaptureActivity f23657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DecoratedBarcodeView f23658b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1140i f23663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0171f f23664i;
    public final Handler j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f23666m;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23659d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23660e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23661f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23662g = false;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p056e1.h f23665l = new p056e1.h(this, 21);

    public k(CaptureActivity captureActivity, DecoratedBarcodeView decoratedBarcodeView) {
        f fVar = new f(this, 1);
        this.f23666m = false;
        this.f23657a = captureActivity;
        this.f23658b = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().j.add(fVar);
        this.j = new Handler();
        this.f23663h = new C1140i(captureActivity, new h(this, 0));
        this.f23664i = new C0171f(captureActivity);
    }

    public final void a() {
        DecoratedBarcodeView decoratedBarcodeView = this.f23658b;
        P5.f fVar = decoratedBarcodeView.getBarcodeView().f23630a;
        if (fVar == null || fVar.f4049g) {
            this.f23657a.finish();
        } else {
            this.k = true;
        }
        decoratedBarcodeView.f23611a.g();
        this.f23663h.a();
    }

    public final void b(String str) {
        CaptureActivity captureActivity = this.f23657a;
        if (captureActivity.isFinishing() || this.f23662g || this.k) {
            return;
        }
        if (str.isEmpty()) {
            str = captureActivity.getString(R.string.zxing_msg_camera_framework_bug);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(captureActivity);
        builder.setTitle(captureActivity.getString(R.string.zxing_app_name));
        builder.setMessage(str);
        builder.setPositiveButton(R.string.zxing_button_ok, new i(this, 0));
        builder.setOnCancelListener(new j(this, 0));
        builder.show();
    }
}
