package C6;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import android.os.ParcelUuid;
import java.util.ArrayList;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BluetoothLeScanner f672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f673h;

    public e(Context context) {
        super(context);
        this.f673h = new d(this);
        F6.b.j("LeScannerV21 init", this.f665b);
        BluetoothAdapter bluetoothAdapter = this.c;
        if (bluetoothAdapter != null) {
            this.f672g = bluetoothAdapter.getBluetoothLeScanner();
        }
        if (this.f672g == null) {
            F6.b.d("mBluetoothLeScanner == null");
        }
    }

    @Override // C6.a
    public final boolean a(f fVar) {
        BluetoothAdapter bluetoothAdapter = this.c;
        if (!(bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled())) {
            F6.b.k("BT Adapter is not turned ON");
            F6.b.k("startScan failed");
            return false;
        }
        boolean z10 = this.f665b;
        F6.b.j("LeScanner--startScan", z10);
        if (this.f668f == null) {
            F6.b.j("no listeners register", z10);
        }
        this.f666d = true;
        this.f667e = fVar;
        if (this.f672g == null) {
            F6.b.d("getBluetoothLeScanner...");
            this.f672g = bluetoothAdapter.getBluetoothLeScanner();
        }
        if (this.f672g == null) {
            F6.b.k("mBluetoothLeScanner is null");
            b();
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<p280x6.a> arrayList2 = fVar.f38190r;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            F6.b.j("contains " + arrayList2.size() + " filters", z10);
            for (p280x6.a aVar : arrayList2) {
                ScanFilter.Builder builder = new ScanFilter.Builder();
                String str = aVar.f38419b;
                ParcelUuid parcelUuid = aVar.f38421e;
                builder.setDeviceAddress(str).setDeviceName(aVar.f38418a).setManufacturerData(aVar.f38426l, aVar.f38427m, aVar.f38428n);
                if (aVar.k != null) {
                    builder.setServiceUuid(parcelUuid, aVar.f38422f);
                } else {
                    builder.setServiceUuid(parcelUuid);
                }
                ParcelUuid parcelUuid2 = aVar.f38425i;
                if (parcelUuid2 != null) {
                    builder.setServiceData(parcelUuid2, aVar.j);
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    builder.setServiceSolicitationUuid(aVar.f38423g);
                }
                arrayList.add(builder.build());
                F6.b.j(aVar.toString(), z10);
            }
        }
        ScanSettings.Builder scanMode = new ScanSettings.Builder().setScanMode(fVar.c);
        if (Build.VERSION.SDK_INT >= 26) {
            scanMode.setPhy(fVar.f38186n).setLegacy(false);
        }
        try {
            this.f672g.startScan(arrayList, scanMode.build(), this.f673h);
            return true;
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return false;
        }
    }

    @Override // C6.a
    public final boolean b() {
        G1.b bVar = this.f668f;
        if (bVar != null) {
            p270w6.e eVar = (p270w6.e) bVar.f2102b;
            F6.b.j("onLeScanStop", eVar.f327b);
            eVar.a(3);
        } else {
            F6.b.j("no listeners register", this.f665b);
        }
        this.f666d = false;
        BluetoothAdapter bluetoothAdapter = this.c;
        if (!(bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled())) {
            F6.b.k("BT Adapter is not turned ON");
            return false;
        }
        if (this.f672g == null) {
            F6.b.k("BluetoothLeScanner has not been initialized");
            return false;
        }
        try {
            F6.b.i("stop LE Scan");
            this.f672g.stopScan(this.f673h);
            return true;
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return false;
        }
    }
}
