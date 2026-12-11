package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.model.device.AlarmBean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23382b;
    public final /* synthetic */ AlarmBean c;

    public /* synthetic */ i(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, int i3) {
        this.f23381a = i3;
        this.f23382b = bluetoothDevice;
        this.c = alarmBean;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public final void onPost(Object obj) {
        switch (this.f23381a) {
            case 0:
                ((OnRcspEventListener) obj).onAlarmStop(this.f23382b, this.c);
                break;
            default:
                ((OnRcspEventListener) obj).onAlarmNotify(this.f23382b, this.c);
                break;
        }
    }
}
