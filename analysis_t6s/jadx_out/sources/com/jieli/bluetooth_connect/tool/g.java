package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f22666b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f22668e;

    public /* synthetic */ g(BluetoothGatt bluetoothGatt, int i3, int i10, int i11, int i12) {
        this.f22665a = i12;
        this.f22666b = bluetoothGatt;
        this.c = i3;
        this.f22667d = i10;
        this.f22668e = i11;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22665a) {
            case 0:
                ((OnBtBleListener) obj).onPhyUpdate(this.f22666b, this.c, this.f22667d, this.f22668e);
                break;
            default:
                ((OnBtBleListener) obj).onPhyRead(this.f22666b, this.c, this.f22667d, this.f22668e);
                break;
        }
    }
}
