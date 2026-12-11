package C6;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements BluetoothAdapter.LeScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f669a;

    public b(c cVar) {
        this.f669a = cVar;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public final void onLeScan(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        c cVar = this.f669a;
        G1.b bVar = cVar.f668f;
        if (bVar != null) {
            ((p270w6.e) bVar.f2102b).b(bluetoothDevice, i3, bArr);
        } else {
            F6.b.j("notifyLeScan, no listeners register", cVar.f665b);
        }
    }
}
