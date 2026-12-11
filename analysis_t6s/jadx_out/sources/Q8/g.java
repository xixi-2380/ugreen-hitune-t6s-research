package Q8;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f4306b;

    public /* synthetic */ g(int i3, BluetoothDevice bluetoothDevice) {
        this.f4305a = i3;
        this.f4306b = bluetoothDevice;
    }

    @Override // Ob.a
    public final void run() {
        int i3 = this.f4305a;
        BluetoothDevice device = this.f4306b;
        switch (i3) {
            case 0:
                kotlin.jvm.internal.h.g(device, "$device");
                try {
                    ((Boolean) BluetoothDevice.class.getMethod("cancelBondProcess", null).invoke(device, null)).booleanValue();
                } catch (Exception e10) {
                    Ne.d.f3853a.n(e10, "cancelBondProcess %s error", device.getAddress());
                    return;
                }
                break;
            case 1:
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("BondProfileHelper");
                bVar.e("removeBond(%s) end:%d", device.getAddress(), Integer.valueOf(device.getBondState()));
                break;
            default:
                l.i(device);
                break;
        }
    }
}
