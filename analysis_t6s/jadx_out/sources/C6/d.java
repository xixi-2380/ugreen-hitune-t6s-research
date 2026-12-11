package C6;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.Build;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends ScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f671a;

    public d(e eVar) {
        this.f671a = eVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i3) {
        super.onScanFailed(i3);
        e eVar = this.f671a;
        F6.b.l("scan failed with " + i3, eVar.f664a);
        G1.b bVar = eVar.f668f;
        if (bVar == null) {
            F6.b.j("no listeners register", eVar.f665b);
            return;
        }
        F6.b.j("onLeScanFailed:" + i3, ((p270w6.e) bVar.f2102b).f327b);
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i3, ScanResult scanResult) {
        super.onScanResult(i3, scanResult);
        e eVar = this.f671a;
        if (eVar.f666d) {
            f fVar = eVar.f667e;
            if (fVar == null || !fVar.f38187o || Build.VERSION.SDK_INT < 26 || scanResult.isConnectable()) {
                ScanRecord scanRecord = scanResult.getScanRecord();
                BluetoothDevice device = scanResult.getDevice();
                int rssi = scanResult.getRssi();
                byte[] bytes = scanRecord != null ? scanRecord.getBytes() : new byte[0];
                G1.b bVar = eVar.f668f;
                if (bVar != null) {
                    ((p270w6.e) bVar.f2102b).b(device, rssi, bytes);
                } else {
                    F6.b.j("notifyLeScan, no listeners register", eVar.f665b);
                }
            }
        }
    }
}
