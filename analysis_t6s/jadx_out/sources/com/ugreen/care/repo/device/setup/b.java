package com.ugreen.care.repo.device.setup;

import M5.f;
import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.react.runtime.o;
import com.google.common.reflect.x;
import com.jmesh.blebase.state.BleScanState;
import com.ugreen.care.domain.repo.k;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.ugreen.care.domain.device.setup.repo.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f27507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f27508b;
    public final U0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f27509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f27510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.facebook.react.packagerconnection.a f27512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G0 f27513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U0 f27514i;

    public b(k kVar) {
        x xVar = new x(21);
        this.f27507a = kVar;
        this.f27508b = xVar;
        U0 u0C = AbstractC2086k.c(null);
        this.c = u0C;
        this.f27509d = new LinkedHashMap();
        this.f27510e = new Handler(Looper.getMainLooper());
        this.f27512g = new com.facebook.react.packagerconnection.a(this, 21);
        this.f27513h = new G0(u0C);
        this.f27514i = (U0) xVar.f22066d;
    }

    public final void a() {
        LinkedHashMap linkedHashMap = this.f27509d;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Collection collectionValues = linkedHashMap.values();
        h.f(collectionValues, "<get-values>(...)");
        this.c.k(s.e1(collectionValues));
    }

    public final void b(Function1 function1, long j) {
        x xVar = this.f27508b;
        o oVar = new o(3, this, function1);
        xVar.getClass();
        if (((Boolean) ((U0) xVar.f22065b).getValue()).booleanValue()) {
            return;
        }
        U0 u3 = (U0) xVar.f22065b;
        Boolean bool = Boolean.TRUE;
        u3.getClass();
        u3.l(null, bool);
        J5.e eVar = J5.d.f2913a;
        y yVar = new y(15, xVar, oVar);
        int iC = (int) kotlin.time.a.c(j);
        eVar.getClass();
        M4.d dVar = f.f3404a;
        BleScanState bleScanState = (BleScanState) dVar.f3368d;
        BleScanState bleScanState2 = BleScanState.STATE_SCANNING;
        if (bleScanState == bleScanState2) {
            Log.e("e", "ble is scanning！");
            return;
        }
        int i3 = 0;
        if (!eVar.b()) {
            Log.e("e", "Bluetooth not enable!");
            yVar.z(false);
            return;
        }
        ((p192p2.d) eVar.c).getClass();
        ((p192p2.d) eVar.c).getClass();
        ((p192p2.d) eVar.c).getClass();
        ((p192p2.d) eVar.c).getClass();
        long j2 = iC;
        synchronized (dVar) {
            BleScanState bleScanState3 = (BleScanState) dVar.f3368d;
            BleScanState bleScanState4 = BleScanState.STATE_IDLE;
            if (bleScanState3 != bleScanState4) {
                Log.w(LinkFormat.DOMAIN, "scan action already exists, complete the previous scan action first");
                yVar.z(false);
                return;
            }
            int i10 = dVar.f3367b + 1;
            dVar.f3367b = i10;
            dVar.c = false;
            M5.d dVar2 = (M5.d) dVar.f3369e;
            dVar2.f3395a = j2;
            dVar2.f3396b = yVar;
            HandlerThread handlerThread = new HandlerThread(M5.d.class.getSimpleName());
            dVar2.f3398e = handlerThread;
            handlerThread.start();
            dVar2.f3399f = new M5.c(dVar2.f3398e.getLooper(), dVar2);
            dVar2.f3400g = true;
            boolean zStartLeScan = ((BluetoothAdapter) eVar.f2917d).startLeScan(null, (M5.d) dVar.f3369e);
            if (!zStartLeScan) {
                dVar.c = true;
                ((BluetoothAdapter) eVar.f2917d).stopLeScan((M5.d) dVar.f3369e);
                new Thread(new M5.e(dVar, i10, i3)).start();
            }
            if (!zStartLeScan) {
                bleScanState2 = bleScanState4;
            }
            dVar.f3368d = bleScanState2;
            ((M5.d) dVar.f3369e).b(zStartLeScan);
        }
    }

    public final void c(long j) {
        if (((Boolean) this.f27514i.getValue()).booleanValue()) {
            return;
        }
        this.f27510e.removeCallbacks(this.f27512g);
        this.f27511f = false;
        this.f27509d.clear();
        this.c.k(EmptyList.INSTANCE);
        b(new K5.d(this, 10), j);
    }

    public final void d() {
        this.f27510e.removeCallbacks(this.f27512g);
        this.f27511f = false;
        a();
        U0 u3 = (U0) this.f27508b.f22065b;
        if (((Boolean) u3.getValue()).booleanValue()) {
            J5.d.f2913a.getClass();
            f.f3404a.b();
            u3.l(null, Boolean.FALSE);
        }
    }
}
