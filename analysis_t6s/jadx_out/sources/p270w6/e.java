package p270w6;

import B6.c;
import G1.b;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import java.util.Locale;
import org.bouncycastle.jcajce.util.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f38174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f38175s = new b(this, 1);

    public e(Context context, f fVar, ve.a aVar) {
        this.c = context.getApplicationContext();
        this.f328d = fVar;
        this.f329e = aVar;
        if (c()) {
            this.f38174r = new a(this.c, Build.VERSION.SDK_INT);
        }
    }

    @Override // B6.c
    public final boolean e(BluetoothDevice bluetoothDevice) {
        int type = bluetoothDevice.getType();
        if (this.f328d.f38176a != 18 || type == 2) {
            return true;
        }
        if (!this.f327b) {
            return false;
        }
        Locale locale = Locale.US;
        F6.b.i("filter, invalid type: " + type + ", expect type is 2");
        return false;
    }

    @Override // B6.c
    public final boolean g() {
        a aVar = this.f38174r;
        synchronized (aVar) {
            C6.a aVar2 = (C6.a) aVar.f36565b;
            if (aVar2 != null) {
                aVar2.f668f = null;
            }
        }
        if (((C6.a) this.f38174r.f36565b).f666d) {
            F6.b.j("stop the le scan process", this.f327b);
            if (!((C6.a) this.f38174r.f36565b).b()) {
                F6.b.k("scanLeDevice failed");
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
    public final boolean k() {
        a aVar = this.f38174r;
        b bVar = this.f38175s;
        synchronized (aVar) {
            C6.a aVar2 = (C6.a) aVar.f36565b;
            if (aVar2 != null) {
                aVar2.f668f = bVar;
            }
        }
        a aVar3 = this.f38174r;
        f fVar = this.f328d;
        C6.a aVar4 = (C6.a) aVar3.f36565b;
        BluetoothAdapter bluetoothAdapter = aVar4.c;
        if (bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled()) {
            return aVar4.a(fVar);
        }
        F6.b.d("BT Adapter is not enable");
        return false;
    }

    @Override // B6.c
    public final boolean l() {
        synchronized (this) {
            this.f337o = false;
            if (!this.j) {
                F6.b.k("presenter not initialized");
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
