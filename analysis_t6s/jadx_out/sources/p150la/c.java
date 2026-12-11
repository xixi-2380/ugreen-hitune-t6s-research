package p150la;

import E5.h;
import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.base.BaseError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements IUpgradeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f35666a;

    public c(d dVar) {
        this.f35666a = dVar;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
    public final void onCancelOTA() {
        d.b("onCancelOTA");
        this.f35666a.d();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
    public final void onError(BaseError baseError) {
        d.b("onError:" + baseError);
        this.f35666a.d();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
    public final void onProgress(int i3, float f10) {
        if (i3 == 1) {
            int i10 = (int) f10;
            d dVar = this.f35666a;
            dVar.f35668b.k(new h(dVar, i10, 11));
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
    public final void onStartOTA() {
        d.b("onStartOTA");
        d dVar = this.f35666a;
        dVar.f35668b.k(new a(dVar, 0));
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
    public final void onStopOTA() {
        d.b("onStopOTA");
        d.b("ota upgradeSuccess");
        d dVar = this.f35666a;
        dVar.f35668b.k(new a(dVar, 1));
        dVar.a();
        e eVar = dVar.c;
        if (eVar == null) {
            kotlin.jvm.internal.h.n("realOtaManager");
            throw null;
        }
        BluetoothDevice bluetoothDevice = dVar.f35669d;
        kotlin.jvm.internal.h.d(bluetoothDevice);
        eVar.onBtDeviceConnection(bluetoothDevice, 0);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
    public final void onNeedReconnect(String str, boolean z10) {
    }
}
