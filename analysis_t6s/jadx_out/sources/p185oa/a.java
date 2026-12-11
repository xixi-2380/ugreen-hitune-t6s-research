package p185oa;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.ugreen.unisdk.h6magic.utlis.b;
import p265va.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p199pa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36300b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f36299a = i3;
        this.f36300b = obj;
    }

    @Override // p199pa.a
    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        switch (this.f36299a) {
            case 0:
                b bVar = (b) this.f36300b;
                b bVar2 = bVar.f36304e;
                if (bVar2 != null) {
                    bVar2.a(bluetoothDevice, i3);
                }
                if (i3 != 2) {
                    b.b("BLE: " + (bluetoothDevice != null ? bluetoothDevice.getAddress() : null) + " 连接失败 state: " + i3);
                    if (bVar.f36306g) {
                        bVar.f36306g = false;
                        b.b("reConnect ble device bleAddress: " + bVar.f36305f);
                        bVar.a(bVar.f36305f);
                    }
                } else {
                    b.b("BLE: " + (bluetoothDevice != null ? bluetoothDevice.getAddress() : null) + " 连接成功 state: " + i3);
                    bVar.f36305f = "";
                }
                break;
            default:
                c cVar = (c) this.f36300b;
                int i10 = i3 != 1 ? i3 != 2 ? 0 : 1 : 3;
                if (i10 == 1) {
                    c.d(cVar, bluetoothDevice);
                    if (cVar.f37967i == null) {
                        cVar.setTargetDevice(bluetoothDevice);
                    }
                } else if (BluetoothUtil.deviceEquals(cVar.f37967i, bluetoothDevice)) {
                    cVar.notifyBtDeviceConnection(bluetoothDevice, i10);
                    if (i10 == 2 || i10 == 0) {
                        cVar.setTargetDevice(null);
                    }
                }
                break;
        }
    }

    @Override // p199pa.a
    public void b(BluetoothDevice bluetoothDevice, byte[] bArr) {
        switch (this.f36299a) {
            case 1:
                c cVar = (c) this.f36300b;
                if (BluetoothUtil.deviceEquals(bluetoothDevice, cVar.f37967i)) {
                    cVar.notifyReceiveDeviceData(bluetoothDevice, bArr);
                }
                break;
        }
    }
}
