package p127j7;

import X6.b;
import android.bluetooth.BluetoothDevice;
import t6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f33500b;

    public c(b bVar) {
        this.f33500b = bVar;
    }

    @Override // t6.a
    public final void onHidStateChanged(BluetoothDevice bluetoothDevice, int i3) {
        V6.a aVar;
        String str;
        super.onHidStateChanged(bluetoothDevice, i3);
        if (i3 == 2 && (aVar = this.f33500b.f33489n) != null && (aVar instanceof b)) {
            b bVar = (b) aVar;
            if (bluetoothDevice == null || (str = bVar.f5309F) == null || !str.equals(bluetoothDevice.getAddress()) || i3 != 2) {
                return;
            }
            F6.b.j("profile connected", bVar.f5328a);
            bVar.w();
        }
    }
}
