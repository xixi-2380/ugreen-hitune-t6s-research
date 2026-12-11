package com.jieli.jl_bt_ota.impl;

import com.facebook.react.modules.toast.ToastModule;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22796a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22797b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22799e;

    public /* synthetic */ c(ToastModule toastModule, String str, int i3, int i10) {
        this.f22798d = toastModule;
        this.f22799e = str;
        this.f22797b = i3;
        this.c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22796a) {
            case 0:
                ((BluetoothOTAManager) this.f22798d).a(this.f22797b, this.c, (IActionCallback) this.f22799e);
                break;
            default:
                ToastModule.showWithGravity$lambda$1((ToastModule) this.f22798d, (String) this.f22799e, this.f22797b, this.c);
                break;
        }
    }

    public /* synthetic */ c(BluetoothOTAManager bluetoothOTAManager, int i3, int i10, IActionCallback iActionCallback) {
        this.f22798d = bluetoothOTAManager;
        this.f22797b = i3;
        this.c = i10;
        this.f22799e = iActionCallback;
    }
}
