package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23374b;
    public final /* synthetic */ List c;

    public /* synthetic */ e(BluetoothDevice bluetoothDevice, int i3, List list) {
        this.f23373a = i3;
        this.f23374b = bluetoothDevice;
        this.c = list;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public final void onPost(Object obj) {
        switch (this.f23373a) {
            case 0:
                ((OnRcspEventListener) obj).onAlarmDefaultBellListChange(this.f23374b, this.c);
                break;
            case 1:
                ((OnRcspEventListener) obj).onVoiceModeList(this.f23374b, this.c);
                break;
            default:
                ((OnRcspEventListener) obj).onFmChannelsChange(this.f23374b, this.c);
                break;
        }
    }
}
