package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener;
import com.jieli.jl_rcsp.interfaces.network.OnNetworkListener;
import com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.settings.SettingData;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkOTAState;
import com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f23126b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(BluetoothDevice bluetoothDevice, Object obj, int i3) {
        this.f23125a = i3;
        this.f23126b = bluetoothDevice;
        this.c = obj;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public final void onPost(Object obj) {
        switch (this.f23125a) {
            case 0:
                ((OnDataTransferListener) obj).onError(this.f23126b, (BaseError) this.c);
                break;
            case 1:
                ((OnNetworkListener) obj).onNetworkInfo(this.f23126b, (NetworkInfo) this.c);
                break;
            case 2:
                ((OnNetworkListener) obj).onNetworkOTAState(this.f23126b, (NetworkOTAState) this.c);
                break;
            case 3:
                ((OnSettingFunctionListener) obj).onSettingFunction(this.f23126b, (SettingFunction) this.c);
                break;
            default:
                ((OnSettingFunctionListener) obj).onSettingData(this.f23126b, (SettingData) this.c);
                break;
        }
    }
}
