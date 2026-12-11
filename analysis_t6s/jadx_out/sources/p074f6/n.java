package p074f6;

import C4.C0171f;
import Nb.p;
import V9.b;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.os.ParcelUuid;
import androidx.compose.foundation.text.o;
import g6.a;
import g6.c;
import java.util.ArrayList;
import java.util.Arrays;
import p019b6.g;
import p113i6.s;
import p126j6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f30380b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f30381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0171f f30382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p126j6.a[] f30383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f30384g;

    public n(s sVar, c cVar, a aVar, d dVar, C0171f c0171f, p126j6.a[] aVarArr) {
        super(sVar);
        this.f30380b = cVar;
        this.f30381d = dVar;
        this.f30382e = c0171f;
        this.f30383f = aVarArr;
        this.c = aVar;
        this.f30384g = null;
    }

    @Override // p074f6.k
    public final Object c(p pVar) {
        this.f30384g = pVar;
        return new b(this, 1);
    }

    @Override // p074f6.k
    public final boolean d(s sVar, Object obj) {
        ArrayList arrayList;
        ScanCallback scanCallback = (ScanCallback) obj;
        if (this.f30382e.f600b) {
            g.a("No library side filtering —> debug logs of scanned devices disabled", new Object[0]);
        }
        a aVar = this.c;
        aVar.getClass();
        p126j6.a[] aVarArr = this.f30383f;
        if (aVarArr == null || aVarArr.length <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(aVarArr.length);
            for (p126j6.a aVar2 : aVarArr) {
                ScanFilter.Builder builder = new ScanFilter.Builder();
                ParcelUuid parcelUuid = aVar2.f33451g;
                if (parcelUuid != null) {
                    builder.setServiceData(parcelUuid, aVar2.f33452h, aVar2.f33453i);
                }
                String str = aVar2.f33447b;
                if (str != null) {
                    builder.setDeviceAddress(str);
                }
                arrayList.add(builder.setDeviceName(aVar2.f33446a).setManufacturerData(aVar2.j, aVar2.k, aVar2.f33454l).setServiceUuid(aVar2.c, aVar2.f33448d).build());
            }
        }
        ScanSettings scanSettingsA = aVar.a(this.f30381d);
        BluetoothAdapter bluetoothAdapter = sVar.f31112a;
        if (bluetoothAdapter == null) {
            throw s.f31111b;
        }
        bluetoothAdapter.getBluetoothLeScanner().startScan(arrayList, scanSettingsA, scanCallback);
        return true;
    }

    @Override // p074f6.k
    public final void e(s sVar, Object obj) {
        ScanCallback scanCallback = (ScanCallback) obj;
        BluetoothAdapter bluetoothAdapter = sVar.f31112a;
        if (bluetoothAdapter == null) {
            throw s.f31111b;
        }
        if (bluetoothAdapter.isEnabled()) {
            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            if (bluetoothLeScanner == null) {
                g.g("Cannot call BluetoothLeScanner.stopScan(ScanCallback) on 'null' reference; BluetoothAdapter.isEnabled() == %b", Boolean.valueOf(bluetoothAdapter.isEnabled()));
            } else {
                bluetoothLeScanner.stopScan(scanCallback);
            }
        } else {
            g.f("BluetoothAdapter is disabled, calling BluetoothLeScanner.stopScan(ScanCallback) may cause IllegalStateException", new Object[0]);
        }
        p pVar = this.f30384g;
        if (pVar != null) {
            pVar.onComplete();
            this.f30384g = null;
        }
    }

    public final String toString() {
        String str;
        p126j6.a[] aVarArr = this.f30383f;
        boolean z10 = aVarArr == null || aVarArr.length == 0;
        C0171f c0171f = this.f30382e;
        boolean z11 = c0171f.f600b;
        StringBuilder sb2 = new StringBuilder("ScanOperationApi21{");
        String str2 = "";
        if (z10) {
            str = "";
        } else {
            str = "ANY_MUST_MATCH -> nativeFilters=" + Arrays.toString(aVarArr);
        }
        sb2.append(str);
        sb2.append((z10 || z11) ? "" : " and then ");
        if (!z11) {
            str2 = "ANY_MUST_MATCH -> " + c0171f;
        }
        return o.t(sb2, str2, '}');
    }
}
