package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22650b;
    public final /* synthetic */ UUID c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f22651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f22652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f22653f;

    public /* synthetic */ b(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3, int i10) {
        this.f22649a = i10;
        this.f22650b = bluetoothDevice;
        this.c = uuid;
        this.f22651d = uuid2;
        this.f22652e = bArr;
        this.f22653f = i3;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22649a) {
            case 0:
                ((OnBtBleListener) obj).onBleWriteStatus(this.f22650b, this.c, this.f22651d, this.f22652e, this.f22653f);
                break;
            default:
                ((IBluetoothEventCallback) obj).onBleWriteStatus(this.f22650b, this.c, this.f22651d, this.f22652e, this.f22653f);
                break;
        }
    }
}
