package Q8;

import Nb.InterfaceC0242b;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f4308b;
    public final /* synthetic */ InterfaceC0242b c;

    public /* synthetic */ h(BluetoothDevice bluetoothDevice, InterfaceC0242b interfaceC0242b, int i3) {
        this.f4307a = i3;
        this.f4308b = bluetoothDevice;
        this.c = interfaceC0242b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f4307a) {
            case 0:
                if (kotlin.jvm.internal.h.b(intent != null ? intent.getAction() : null, "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    String address = bluetoothDevice != null ? bluetoothDevice.getAddress() : null;
                    BluetoothDevice bluetoothDevice2 = this.f4308b;
                    if (kotlin.jvm.internal.h.b(address, bluetoothDevice2.getAddress())) {
                        int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                        Ne.b bVar = Ne.d.f3853a;
                        bVar.o("BondProfileHelper");
                        bVar.e("bondStateChanged(%s) state:%d", bluetoothDevice2.getAddress(), Integer.valueOf(intExtra));
                        InterfaceC0242b interfaceC0242b = this.c;
                        if (intExtra == 10) {
                            interfaceC0242b.onError(new IllegalStateException("Bond failed for " + bluetoothDevice2.getAddress()));
                            break;
                        } else if (intExtra == 12) {
                            interfaceC0242b.onComplete();
                            break;
                        }
                    }
                }
                break;
            default:
                if (kotlin.jvm.internal.h.b(intent != null ? intent.getAction() : null, "android.bluetooth.device.action.BOND_STATE_CHANGED") && kotlin.jvm.internal.h.b((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE"), this.f4308b) && intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10) == 10) {
                    this.c.onComplete();
                }
                break;
        }
    }
}
