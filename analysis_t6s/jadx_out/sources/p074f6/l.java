package p074f6;

import C4.C0171f;
import Nb.p;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import com.polidea.rxandroidble3.scan.IsConnectable;
import com.polidea.rxandroidble3.scan.ScanCallbackType;
import e6.b;
import g6.h;
import p019b6.g;
import p113i6.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements BluetoothAdapter.LeScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f30377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f30378b;

    public l(m mVar, p pVar) {
        this.f30378b = mVar;
        this.f30377a = pVar;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public final void onLeScan(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        m mVar = this.f30378b;
        C0171f c0171f = mVar.c;
        if (!c0171f.f600b && g.d(3) && g.c.f30246e) {
            g.a("%s, name=%s, rssi=%d, data=%s", b.c(bluetoothDevice.getAddress()), bluetoothDevice.getName(), Integer.valueOf(i3), b.a(bArr));
        }
        mVar.f30379b.f30595a.getClass();
        h hVar = new h(bluetoothDevice, i3, System.nanoTime(), t.b(bArr), ScanCallbackType.CALLBACK_TYPE_UNSPECIFIED, IsConnectable.LEGACY_UNKNOWN);
        if (c0171f.k(hVar)) {
            this.f30377a.onNext(hVar);
        }
    }
}
