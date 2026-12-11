package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.nfc.OnNfcEventCallback;
import com.jieli.jl_rcsp.interfaces.record.OnRecordStateCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.jl_rcsp.model.RecordState;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.NfcMsg;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements WatchCallbackManager.WatchCallbackImpl, BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23429b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(BluetoothDevice bluetoothDevice, Object obj, int i3) {
        this.f23428a = i3;
        this.f23429b = bluetoothDevice;
        this.c = obj;
    }

    @Override // com.jieli.jl_rcsp.tool.WatchCallbackManager.WatchCallbackImpl
    public void onCallback(OnWatchCallback onWatchCallback) {
        switch (this.f23428a) {
            case 0:
                onWatchCallback.onDevicePower(this.f23429b, (BatteryInfo) this.c);
                break;
            case 1:
                onWatchCallback.onNetworkModuleException(this.f23429b, (NetworkInfo) this.c);
                break;
            case 2:
                onWatchCallback.onCurrentWatchInfo(this.f23429b, (String) this.c);
                break;
            default:
                onWatchCallback.onExternalFlashMsg(this.f23429b, (ExternalFlashMsgResponse) this.c);
                break;
        }
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f23428a) {
            case 4:
                ((OnNfcEventCallback) obj).onModifyNfcMsg(this.f23429b, (NfcMsg) this.c);
                break;
            case 5:
                ((OnNfcEventCallback) obj).onNfcMsgChange(this.f23429b, (List) this.c);
                break;
            default:
                ((OnRecordStateCallback) obj).onStateChange(this.f23429b, (RecordState) this.c);
                break;
        }
    }
}
