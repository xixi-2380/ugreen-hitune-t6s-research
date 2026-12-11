package com.journeyapps.barcodescanner;

import android.content.Intent;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f23651b;

    public /* synthetic */ h(k kVar, int i3) {
        this.f23650a = i3;
        this.f23651b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f23650a;
        k kVar = this.f23651b;
        switch (i3) {
            case 0:
                Log.d("k", "Finishing due to inactivity");
                kVar.f23657a.finish();
                break;
            default:
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.putExtra("TIMEOUT", true);
                kVar.f23657a.setResult(0, intent);
                kVar.a();
                break;
        }
    }
}
