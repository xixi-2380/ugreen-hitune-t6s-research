package p270w6;

import B6.c;
import F6.b;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final B6.a f38141r;

    public a(Context context, f fVar, ve.a aVar) {
        B6.a aVar2 = new B6.a(this, 1);
        this.f38141r = aVar2;
        this.c = context.getApplicationContext();
        this.f331g = null;
        this.f328d = fVar;
        this.f329e = aVar;
        if (c()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.device.action.UUID");
            A6.a.i(this.c, aVar2, intentFilter);
            b.j("scanner initialized", this.f327b);
        }
    }

    @Override // B6.c
    public final boolean e(BluetoothDevice bluetoothDevice) {
        ParcelUuid[] uuids;
        b.j("filterDevice: mScannerParams=" + this.f328d.toString(), this.f327b);
        int type = bluetoothDevice.getType();
        f fVar = this.f328d;
        if (fVar.f38176a != 33 || type == 1) {
            ArrayList<c> arrayList = fVar.f38191s;
            if (arrayList != null && !arrayList.isEmpty() && (uuids = bluetoothDevice.getUuids()) != null && uuids.length > 0) {
                for (c cVar : arrayList) {
                    ParcelUuid[] parcelUuidArr = cVar.f38166p;
                    if (parcelUuidArr != null && parcelUuidArr.length > 0 && !p254u6.b.a(uuids, parcelUuidArr)) {
                        if (cVar.f38154a) {
                            b.i("profile filter failed");
                        }
                        if (this.f327b) {
                            b.i("supportedFeaturesUuids filter failed");
                        }
                    }
                }
            }
            return true;
        }
        if (this.f327b) {
            Locale locale = Locale.US;
            b.i("invalid type: " + type + ", expect type is 1");
            return false;
        }
        return false;
    }

    @Override // B6.c
    public final boolean g() {
        if (this.f332h.isDiscovering()) {
            b.j("cancelDiscovery", this.f327b);
            if (!this.f332h.cancelDiscovery()) {
                b.d("cancelDiscovery failed");
                return false;
            }
        }
        a(0);
        return true;
    }

    @Override // B6.c
    public final boolean h() {
        int i3 = this.f333i;
        return i3 == 2 || i3 == 1;
    }

    @Override // B6.c
    public final void i() {
        Context context = this.c;
        if (context != null) {
            try {
                context.unregisterReceiver(this.f38141r);
            } catch (Exception e10) {
                b.l(e10.toString(), this.f327b);
            }
        }
        super.i();
    }

    @Override // B6.c
    public final boolean k() {
        if (this.f332h.isDiscovering()) {
            this.f332h.cancelDiscovery();
        }
        return this.f332h.startDiscovery();
    }

    @Override // B6.c
    public final boolean l() {
        synchronized (this) {
            this.f337o = false;
            if (!this.j) {
                b.k("presenter not initialized");
                return false;
            }
            Handler handler = this.f331g;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            return g();
        }
    }
}
