package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.base.BaseError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22883b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f22882a = i3;
        this.f22883b = obj;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f22882a) {
            case 0:
                ((IBluetoothCallback) obj).onError((BaseError) this.f22883b);
                break;
            case 1:
                ((IUpgradeCallback) obj).onError((BaseError) this.f22883b);
                break;
            default:
                ((IBluetoothCallback) obj).onMandatoryUpgrade((BluetoothDevice) this.f22883b);
                break;
        }
    }
}
