package p150la;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.BtEventCallback;
import kotlin.jvm.internal.h;
import p222ra.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends BtEventCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35665b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, int i3) {
        this.f35665b = i3;
        this.c = obj;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
    public final void onConnection(BluetoothDevice device, int i3) {
        switch (this.f35665b) {
            case 0:
                d dVar = (d) this.c;
                e eVar = dVar.c;
                if (eVar == null) {
                    h.n("realOtaManager");
                    throw null;
                }
                eVar.getDeviceInfo();
                d.b("bluetoothCallback: onConnection status: " + i3);
                W8.b bVar = dVar.f35671f;
                if (bVar == null || i3 != 1) {
                    return;
                }
                e eVar2 = dVar.c;
                if (eVar2 == null) {
                    h.n("realOtaManager");
                    throw null;
                }
                eVar2.getBluetoothOption().setFirmwareFilePath(bVar.f5571a);
                e eVar3 = dVar.c;
                if (eVar3 != null) {
                    eVar3.startOTA((c) dVar.f35672g.getValue());
                    return;
                } else {
                    h.n("realOtaManager");
                    throw null;
                }
            default:
                h.g(device, "device");
                c cVar = (c) this.c;
                cVar.h("-onConnection- " + device + "\tstatus = " + i3);
                if (i3 == 1) {
                    cVar.h("setInitWatchOK : isInitOTAOK = " + cVar.f37527a + ", true");
                    if (!cVar.f37527a) {
                        cVar.f37527a = true;
                        cVar.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
    public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
        switch (this.f35665b) {
            case 0:
                d.b("onMandatoryUpgrade");
                break;
            default:
                super.onMandatoryUpgrade(bluetoothDevice);
                break;
        }
    }
}
