package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22695b;
    public final /* synthetic */ ParcelUuid[] c;

    public /* synthetic */ p(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr, int i3) {
        this.f22694a = i3;
        this.f22695b = bluetoothDevice;
        this.c = parcelUuidArr;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22694a) {
            case 0:
                ((IBluetoothEventCallback) obj).onDeviceUuidsDiscovery(this.f22695b, this.c);
                break;
            default:
                ((OnBrEdrListener) obj).onDeviceUuids(this.f22695b, this.c);
                break;
        }
    }
}
