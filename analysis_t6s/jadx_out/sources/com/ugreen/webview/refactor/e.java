package com.ugreen.webview.refactor;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothController f29964b;

    public /* synthetic */ e(BluetoothController bluetoothController, int i3) {
        this.f29963a = i3;
        this.f29964b = bluetoothController;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29963a) {
            case 0:
                return BluetoothController.C17411.C01491.invokeSuspend$lambda$0(this.f29964b, ((Boolean) obj).booleanValue());
            case 1:
                return BluetoothController.sppConnectSuccess$lambda$5(this.f29964b, (int[]) obj);
            case 2:
                return BluetoothController.addBleEnableListener$lambda$3(this.f29964b, ((Boolean) obj).booleanValue());
            default:
                return BluetoothController.startBleNotify$lambda$12(this.f29964b, ((Boolean) obj).booleanValue());
        }
    }
}
