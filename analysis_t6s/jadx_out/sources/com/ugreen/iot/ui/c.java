package com.ugreen.iot.ui;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f28464b;

    public /* synthetic */ c(MainActivity mainActivity, int i3) {
        this.f28463a = i3;
        this.f28464b = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f28463a;
        MainActivity mainActivity = this.f28464b;
        switch (i3) {
            case 0:
                int i10 = MainActivity.f28444t;
                mainActivity.L();
                break;
            default:
                mainActivity.f28449p = true;
                mainActivity.L();
                break;
        }
    }
}
