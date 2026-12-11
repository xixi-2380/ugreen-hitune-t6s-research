package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements BaseCbManager.CallbackImpl, BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22659b;
    public final /* synthetic */ int c;

    public /* synthetic */ d(BluetoothDevice bluetoothDevice, int i3, int i10) {
        this.f22658a = i10;
        this.f22659b = bluetoothDevice;
        this.c = i3;
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        switch (this.f22658a) {
            case 0:
                ((OnBtBleListener) obj).onBleConnection(this.f22659b, this.c);
                break;
            case 1:
                ((OnBtBleListener) obj).onBleBond(this.f22659b, this.c);
                break;
            case 2:
                ((IBluetoothEventCallback) obj).onConnection(this.f22659b, this.c);
                break;
            case 3:
                ((IBluetoothEventCallback) obj).onHfpStatus(this.f22659b, this.c);
                break;
            case 4:
                ((IBluetoothEventCallback) obj).onBondStatus(this.f22659b, this.c);
                break;
            case 5:
                ((IBluetoothEventCallback) obj).onBtDeviceConnectStatus(this.f22659b, this.c);
                break;
            case 6:
                ((IBluetoothEventCallback) obj).onA2dpStatus(this.f22659b, this.c);
                break;
            case 7:
                ((IBluetoothEventCallback) obj).onBleConnection(this.f22659b, this.c);
                break;
            case 8:
                ((IBluetoothEventCallback) obj).onSppStatus(this.f22659b, this.c);
                break;
            case 9:
                ((OnBrEdrListener) obj).onHfpStatus(this.f22659b, this.c);
                break;
            case 10:
                ((OnBrEdrListener) obj).onBrEdrConnection(this.f22659b, this.c);
                break;
            case 11:
                ((OnBrEdrListener) obj).onA2dpStatus(this.f22659b, this.c);
                break;
            default:
                ((OnBtDevicePairListener) obj).onBtDeviceBond(this.f22659b, this.c);
                break;
        }
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f22658a) {
            case 13:
                ((OnRcspCallback) obj).onConnectStateChange(this.f22659b, this.c);
                break;
            case 14:
                ((OnRcspEventListener) obj).onDeviceModeChange(this.f22659b, this.c);
                break;
            case 15:
                ((OnRcspEventListener) obj).onPhoneCallStatusChange(this.f22659b, this.c);
                break;
            case 16:
                ((OnRcspEventListener) obj).onPeripheralsModeChange(this.f22659b, this.c);
                break;
            default:
                ((OnRcspEventListener) obj).onSportsState(this.f22659b, this.c);
                break;
        }
    }
}
