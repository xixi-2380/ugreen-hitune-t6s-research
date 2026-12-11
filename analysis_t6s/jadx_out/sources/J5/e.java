package J5;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.os.HandlerThread;
import com.bumptech.glide.load.resource.bitmap.y;
import com.ugreen.common.f;
import java.util.LinkedList;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f2914i = 0;
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2916b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2921h;

    public N5.b a(String str) {
        y yVar = (y) this.f2918e;
        if (yVar == null) {
            return null;
        }
        yVar.B();
        for (com.jmesh.blebase.bluetooth.c cVar : yVar.t()) {
            if (cVar != null) {
                N5.b bVar = cVar.f23599i;
                if (bVar.a().equals(str)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public boolean b() {
        BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) this.f2917d;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public boolean c() {
        return ((Application) this.f2916b).getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public void d() {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) this.f2921h;
        if (cVar != null) {
            cVar.f29911d = null;
            Timer timer = (Timer) cVar.f29910b;
            if (timer != null) {
                timer.cancel();
                cVar.f29910b = null;
            }
            f fVar = (f) cVar.c;
            if (fVar != null) {
                fVar.cancel();
                cVar.c = null;
            }
            this.f2921h = null;
        }
    }

    public void e() {
        if (((LinkedList) this.f2921h).peek() == null) {
            ((HandlerThread) this.f2916b).quit();
            ((com.jmesh.blebase.bluetooth.b) this.c).removeCallbacksAndMessages(null);
        } else {
            byte[] bArr = (byte[]) ((LinkedList) this.f2921h).poll();
            I2.b bVarG = ((com.jmesh.blebase.bluetooth.c) this.f2917d).g();
            bVarG.i((String) this.f2918e, (String) this.f2919f);
            bVarG.j(bArr, new I5.e(this, 1), (String) this.f2919f);
        }
    }
}
