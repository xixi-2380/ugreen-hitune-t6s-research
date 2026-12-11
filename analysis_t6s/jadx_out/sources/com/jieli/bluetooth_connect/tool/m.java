package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22688b;
    public final /* synthetic */ UUID c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f22689d;

    public /* synthetic */ m(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr, int i3) {
        this.f22687a = i3;
        this.f22688b = bluetoothDevice;
        this.c = uuid;
        this.f22689d = bArr;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public final void onCallback(Object obj) {
        switch (this.f22687a) {
            case 0:
                ((IBluetoothEventCallback) obj).onSppDataNotification(this.f22688b, this.c, this.f22689d);
                break;
            default:
                ((OnBtSppListener) obj).onSppDataNotify(this.f22688b, this.c, this.f22689d);
                break;
        }
    }
}
