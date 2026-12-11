package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.joygem.ai.JoyGemChatOperate;
import com.startburst.sdk.api.ISpeekerListCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements BaseCallbackManager.CallbackImpl, ISpeekerListCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23367b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b(BluetoothDevice bluetoothDevice, boolean z10, int i3) {
        this.f23366a = i3;
        this.f23367b = bluetoothDevice;
        this.c = z10;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f23366a) {
            case 0:
                ((OnRcspCallback) obj).onRcspInit((BluetoothDevice) this.f23367b, this.c);
                break;
            default:
                ((OnRcspEventListener) obj).onAuxStatusChange((BluetoothDevice) this.f23367b, this.c);
                break;
        }
    }

    @Override // com.startburst.sdk.api.ISpeekerListCallback
    public void onResult(List list) {
        JoyGemChatOperate.getSpeakerList$lambda$2(this.c, (ISpeekerListCallback) this.f23367b, list);
    }

    public /* synthetic */ b(ISpeekerListCallback iSpeekerListCallback, boolean z10) {
        this.f23366a = 2;
        this.c = z10;
        this.f23367b = iSpeekerListCallback;
    }
}
