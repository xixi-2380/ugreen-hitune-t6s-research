package M5;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.react.runtime.o;
import com.google.common.reflect.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements BluetoothAdapter.LeScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f3396b;
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f3397d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HandlerThread f3398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ M4.d f3401h;

    public d(M4.d dVar) {
        this.f3401h = dVar;
    }

    public final void a(N5.b bVar) {
        Handler handler;
        BluetoothDevice bluetoothDevice = bVar.f3748a;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            handler = this.f3397d;
            if (!zHasNext) {
                break;
            }
            N5.b bVar2 = (N5.b) it.next();
            if (bVar2.f3748a.equals(bluetoothDevice)) {
                atomicBoolean.set(true);
                if (!Arrays.equals(bVar2.f3749b, bVar.f3749b)) {
                    bVar2.f3749b = bVar.f3749b;
                    handler.post(new a(this, bVar, 0));
                }
            }
        }
        if (atomicBoolean.get()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("device detected  ------  name: ");
        sb2.append(bluetoothDevice != null ? bluetoothDevice.getName() : null);
        sb2.append("  mac: ");
        sb2.append(bVar.a());
        sb2.append("  Rssi: ");
        sb2.append(bVar.c);
        sb2.append("  scanRecord: ");
        sb2.append(p000a.b.D(bVar.f3749b, true));
        Log.i(LinkFormat.DOMAIN, sb2.toString());
        arrayList.add(bVar);
        handler.post(new a(this, bVar, 1));
    }

    public final void b(boolean z10) {
        this.c.clear();
        Handler handler = this.f3397d;
        handler.removeCallbacksAndMessages(null);
        c cVar = this.f3399f;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        if (z10) {
            long j = this.f3395a;
            if (j > 0) {
                handler.postDelayed(new b(0), j);
            }
        }
        handler.post(new A4.b(this, z10, 1));
    }

    public final void c(N5.b bVar) {
        y yVar = ((d) this.f3401h.f3369e).f3396b;
        if (yVar != null) {
            x xVar = (x) yVar.f19568b;
            if (((LinkedHashSet) xVar.c).contains(bVar.a())) {
                return;
            }
            LinkedHashSet linkedHashSet = (LinkedHashSet) xVar.c;
            String strA = bVar.a();
            h.f(strA, "getMac(...)");
            linkedHashSet.add(strA);
            ((o) yVar.c).invoke(bVar);
        }
    }

    public final void d() {
        this.f3400g = false;
        c cVar = this.f3399f;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f3398e;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f3398e = null;
        }
        this.f3399f = null;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public final void onLeScan(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        if (bluetoothDevice != null && this.f3400g) {
            Message messageObtainMessage = this.f3399f.obtainMessage();
            messageObtainMessage.what = 0;
            messageObtainMessage.obj = new N5.b(bluetoothDevice, i3, bArr, System.currentTimeMillis());
            this.f3399f.sendMessage(messageObtainMessage);
        }
    }
}
