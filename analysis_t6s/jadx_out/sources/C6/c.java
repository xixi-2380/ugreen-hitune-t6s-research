package C6;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.UUID;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f670g;

    public c(Context context) {
        super(context);
        this.f670g = new b(this);
        F6.b.j("LeScannerV19 init", this.f665b);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    @Override // C6.a
    public final boolean a(f fVar) {
        UUID[] uuidArr;
        BluetoothAdapter bluetoothAdapter = this.c;
        if (!(bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled())) {
            F6.b.k("BT Adapter is not turned ON");
            return false;
        }
        boolean z10 = this.f665b;
        F6.b.j("LeScanner--startScan", z10);
        if (this.f668f == null) {
            F6.b.j("no listeners register", z10);
        }
        this.f666d = true;
        this.f667e = fVar;
        ArrayList<p280x6.a> arrayList = fVar.f38190r;
        if (arrayList == null || arrayList.size() <= 0) {
            uuidArr = null;
        } else {
            F6.b.j("contains " + arrayList.size() + " filters", z10);
            ArrayList arrayList2 = new ArrayList();
            for (p280x6.a aVar : arrayList) {
                F6.b.i(aVar.toString());
                ParcelUuid parcelUuid = aVar.f38421e;
                if (parcelUuid != null) {
                    arrayList2.add(parcelUuid);
                }
            }
            int size = arrayList2.size();
            if (size > 0) {
                uuidArr = new UUID[size];
                for (int i3 = 0; i3 < size; i3++) {
                    if (arrayList2.get(i3) != null) {
                        uuidArr[i3] = ((ParcelUuid) arrayList2.get(i3)).getUuid();
                    }
                }
            } else {
                uuidArr = null;
            }
        }
        try {
            return bluetoothAdapter.startLeScan(uuidArr, this.f670g);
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
        try {
            bluetoothAdapter.stopLeScan(this.f670g);
            return true;
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return false;
        }
    }
}
