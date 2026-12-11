package com.ugreen.webview.refactor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29970b;

    public /* synthetic */ h(Object obj, int i3) {
        this.f29969a = i3;
        this.f29970b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29969a) {
            case 0:
                MagicBoxController.dispatch$lambda$15$lambda$14((MagicBoxController) this.f29970b);
                break;
            case 1:
                MagicBoxController.dispatch$lambda$17$lambda$16((MagicBoxController) this.f29970b);
                break;
            default:
                BluetoothController.bleUnEnableTip$lambda$14((BluetoothController) this.f29970b);
                break;
        }
    }
}
