package V9;

import C4.C0171f;
import N.e;
import Nb.p;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import com.polidea.rxandroidble3.exceptions.BleScanException;
import com.polidea.rxandroidble3.scan.ScanCallbackType;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h;
import p019b6.g;
import p074f6.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends ScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5368b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f5367a = i3;
        this.f5368b = obj;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List results) {
        p pVar;
        switch (this.f5367a) {
            case 0:
                h.g(results, "results");
                Iterator it = results.iterator();
                while (it.hasNext()) {
                    onScanResult(0, (ScanResult) it.next());
                }
                break;
            default:
                n nVar = (n) this.f5368b;
                Iterator it2 = results.iterator();
                while (it2.hasNext()) {
                    ScanResult scanResult = (ScanResult) it2.next();
                    g6.c cVar = nVar.f30380b;
                    cVar.getClass();
                    g6.h hVar = new g6.h(scanResult.getDevice(), scanResult.getRssi(), scanResult.getTimestampNanos(), new e(scanResult.getScanRecord(), cVar.f30595a), ScanCallbackType.CALLBACK_TYPE_BATCH, cVar.f30596b.a(scanResult));
                    if (nVar.f30382e.k(hVar) && (pVar = nVar.f30384g) != null) {
                        pVar.onNext(hVar);
                    }
                }
                break;
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i3) {
        switch (this.f5367a) {
            case 0:
                boolean z10 = l.f27667a;
                Log.e("BtScannerManager", "扫描失败: errorCode=" + i3);
                ((c) this.f5368b).c = false;
                c cVar = (c) this.f5368b;
                cVar.f5372e.post(new E5.h(cVar, i3, 1));
                break;
            default:
                p pVar = ((n) this.f5368b).f30384g;
                if (pVar != null) {
                    int i10 = 5;
                    if (i3 != 1) {
                        if (i3 == 2) {
                            i10 = 6;
                        } else if (i3 == 3) {
                            i10 = 7;
                        } else if (i3 == 4) {
                            i10 = 8;
                        } else if (i3 != 5) {
                            g.g("Encountered unknown scanning error code: %d -> check android.bluetooth.le.ScanCallback", new Object[0]);
                            i10 = Integer.MAX_VALUE;
                        } else {
                            i10 = 9;
                        }
                    }
                    pVar.tryOnError(new BleScanException(i10));
                }
                break;
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i3, ScanResult result) {
        String name;
        String address;
        ScanCallbackType scanCallbackType;
        p pVar;
        switch (this.f5367a) {
            case 0:
                h.g(result, "result");
                try {
                    BluetoothDevice device = result.getDevice();
                    name = device != null ? device.getName() : null;
                    break;
                } catch (SecurityException unused) {
                }
                if (name == null) {
                    ScanRecord scanRecord = result.getScanRecord();
                    name = scanRecord != null ? scanRecord.getDeviceName() : null;
                }
                BluetoothDevice device2 = result.getDevice();
                if (device2 == null || (address = device2.getAddress()) == null) {
                    address = "";
                }
                int rssi = result.getRssi();
                ScanRecord scanRecord2 = result.getScanRecord();
                a aVar = new a(address, name, rssi, scanRecord2 != null ? scanRecord2.getBytes() : null);
                c cVar = (c) this.f5368b;
                cVar.f5372e.post(new A0.a(16, cVar, aVar));
                break;
            default:
                n nVar = (n) this.f5368b;
                C0171f c0171f = nVar.f30382e;
                if (!c0171f.f600b && g.d(3) && g.c.f30246e) {
                    ScanRecord scanRecord3 = result.getScanRecord();
                    g.a("%s, name=%s, rssi=%d, data=%s", e6.b.c(result.getDevice().getAddress()), result.getDevice().getName(), Integer.valueOf(result.getRssi()), e6.b.a(scanRecord3 != null ? scanRecord3.getBytes() : null));
                }
                g6.c cVar2 = nVar.f30380b;
                cVar2.getClass();
                e eVar = new e(result.getScanRecord(), cVar2.f30595a);
                BluetoothDevice device3 = result.getDevice();
                int rssi2 = result.getRssi();
                long timestampNanos = result.getTimestampNanos();
                if (i3 == 1) {
                    scanCallbackType = ScanCallbackType.CALLBACK_TYPE_ALL_MATCHES;
                } else if (i3 == 2) {
                    scanCallbackType = ScanCallbackType.CALLBACK_TYPE_FIRST_MATCH;
                } else if (i3 != 4) {
                    g.g("Unknown callback type %d -> check android.bluetooth.le.ScanSettings", Integer.valueOf(i3));
                    scanCallbackType = ScanCallbackType.CALLBACK_TYPE_UNKNOWN;
                } else {
                    scanCallbackType = ScanCallbackType.CALLBACK_TYPE_MATCH_LOST;
                }
                g6.h hVar = new g6.h(device3, rssi2, timestampNanos, eVar, scanCallbackType, cVar2.f30596b.a(result));
                if (c0171f.k(hVar) && (pVar = nVar.f30384g) != null) {
                    pVar.onNext(hVar);
                    break;
                }
                break;
        }
    }
}
