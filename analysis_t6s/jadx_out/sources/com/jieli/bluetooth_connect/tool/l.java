package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f22683b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f22685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f22686f;

    public /* synthetic */ l(BluetoothGatt bluetoothGatt, int i3, int i10, int i11, int i12, int i13) {
        this.f22682a = i13;
        this.f22683b = bluetoothGatt;
        this.c = i3;
        this.f22684d = i10;
        this.f22685e = i11;
        this.f22686f = i12;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22682a) {
            case 0:
                ((OnBtBleListener) obj).onConnectionUpdatedCallback(this.f22683b, this.c, this.f22684d, this.f22685e, this.f22686f);
                break;
            default:
                ((IBluetoothEventCallback) obj).onConnectionUpdated(this.f22683b, this.c, this.f22684d, this.f22685e, this.f22686f);
                break;
        }
    }
}
