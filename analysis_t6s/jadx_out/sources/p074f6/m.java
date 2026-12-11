package p074f6;

import C4.C0171f;
import Nb.p;
import android.bluetooth.BluetoothAdapter;
import androidx.compose.foundation.text.o;
import g6.c;
import p019b6.g;
import p113i6.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f30379b;
    public final C0171f c;

    public m(s sVar, c cVar, C0171f c0171f) {
        super(sVar);
        this.f30379b = cVar;
        this.c = c0171f;
    }

    @Override // p074f6.k
    public final Object c(p pVar) {
        return new l(this, pVar);
    }

    @Override // p074f6.k
    public final boolean d(s sVar, Object obj) {
        BluetoothAdapter.LeScanCallback leScanCallback = (BluetoothAdapter.LeScanCallback) obj;
        if (this.c.f600b) {
            g.a("No library side filtering —> debug logs of scanned devices disabled", new Object[0]);
        }
        BluetoothAdapter bluetoothAdapter = sVar.f31112a;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter.startLeScan(leScanCallback);
        }
        throw s.f31111b;
    }

    @Override // p074f6.k
    public final void e(s sVar, Object obj) {
        BluetoothAdapter.LeScanCallback leScanCallback = (BluetoothAdapter.LeScanCallback) obj;
        BluetoothAdapter bluetoothAdapter = sVar.f31112a;
        if (bluetoothAdapter == null) {
            throw s.f31111b;
        }
        bluetoothAdapter.stopLeScan(leScanCallback);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ScanOperationApi18{");
        C0171f c0171f = this.c;
        if (c0171f.f600b) {
            str = "";
        } else {
            str = "ANY_MUST_MATCH -> " + c0171f;
        }
        return o.t(sb2, str, '}');
    }
}
