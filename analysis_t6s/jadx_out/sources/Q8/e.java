package Q8;

import Nb.InterfaceC0242b;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Nb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f4302b;
    public final /* synthetic */ BluetoothDevice c;

    public /* synthetic */ e(Context context, BluetoothDevice bluetoothDevice, int i3) {
        this.f4301a = i3;
        this.f4302b = context;
        this.c = bluetoothDevice;
    }

    @Override // Nb.d
    public final void a(InterfaceC0242b interfaceC0242b) {
        switch (this.f4301a) {
            case 0:
                Context context = this.f4302b;
                kotlin.jvm.internal.h.g(context, "$context");
                BluetoothDevice bluetoothDevice = this.c;
                h hVar = new h(bluetoothDevice, interfaceC0242b, 0);
                context.registerReceiver(hVar, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
                interfaceC0242b.setCancellable(new c(2, context, hVar));
                int bondState = bluetoothDevice.getBondState();
                if (bondState == 11) {
                    Ne.b bVar = Ne.d.f3853a;
                    bVar.o("BondProfileHelper");
                    bVar.e("createBond(%s) already bonding, waiting", bluetoothDevice.getAddress());
                    break;
                } else if (bondState == 12) {
                    interfaceC0242b.onComplete();
                    break;
                } else {
                    boolean zE = l.e(2, bluetoothDevice);
                    Ne.b bVar2 = Ne.d.f3853a;
                    bVar2.o("BondProfileHelper");
                    bVar2.e("createBond(%s) result:%b", bluetoothDevice.getAddress(), Boolean.valueOf(zE));
                    if (!zE && !interfaceC0242b.isDisposed()) {
                        interfaceC0242b.onError(new RuntimeException("createBond false for " + bluetoothDevice.getAddress()));
                        break;
                    }
                }
                break;
            default:
                Context context2 = this.f4302b;
                kotlin.jvm.internal.h.g(context2, "$context");
                BluetoothDevice bluetoothDevice2 = this.c;
                h hVar2 = new h(bluetoothDevice2, interfaceC0242b, 1);
                context2.registerReceiver(hVar2, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
                interfaceC0242b.setCancellable(new c(1, context2, hVar2));
                if (bluetoothDevice2.getBondState() != 10) {
                    l.i(bluetoothDevice2);
                } else {
                    interfaceC0242b.onComplete();
                }
                break;
        }
    }
}
