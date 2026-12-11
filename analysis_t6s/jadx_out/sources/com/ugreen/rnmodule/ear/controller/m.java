package com.ugreen.rnmodule.ear.controller;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f29542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f29543b;
    public DeviceEventManagerModule.RCTDeviceEventEmitter c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f29544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f29545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x0 f29546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f29547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f29548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f29549i;
    public final String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f29550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Qd.m f29551m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Qd.m f29552n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29553o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f29554p;

    public m() {
        Zc.e eVar = L.f35054a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a;
        y0 y0VarE = D.e();
        dVar.getClass();
        this.f29544d = D.c(G2.a.H(y0VarE, dVar));
        Zc.d dVar2 = L.f35055b;
        y0 y0VarE2 = D.e();
        dVar2.getClass();
        this.f29545e = D.c(G2.a.H(y0VarE2, dVar2));
        this.f29547g = "66666666-6666-6666-6666-666666666666";
        this.f29548h = "77777777-7777-7777-7777-777777777777";
        this.f29549i = "0000FFE0-0000-1000-8000-00805F9B34FB";
        this.j = "0000FFE1-0000-1000-8000-00805F9B34FB";
        this.k = "66666666-6666-6666-6666-666666666666";
        this.f29550l = "77777777-7777-7777-7777-777777777777";
        this.f29551m = new Qd.m(false);
        this.f29552n = new Qd.m(true);
        this.f29554p = 3;
    }

    public static boolean i(String str, String str2) {
        Object objM708constructorimpl;
        boolean z10 = false;
        if (str.length() == 0 || str2.length() == 0) {
            return false;
        }
        try {
            V8.b bVarC = V8.a.c(str, str2);
            if (bVarC != null && bVarC.d()) {
                z10 = true;
            }
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            m("isSppConnectedSafe error: " + thM711exceptionOrNullimpl.getMessage());
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    public static void k(String str, int[] iArr, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter) {
        kotlin.jvm.internal.h.g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i3 : iArr) {
            arrayList.add(Byte.valueOf((byte) i3));
        }
        rCTDeviceEventEmitter.emit("onBluetoothDataReceived", com.ugreen.rnmodule.communication.h.b(E.O(new Pair("data", kotlin.collections.p.D0(kotlin.collections.s.a1(arrayList), "", new e(1))), new Pair("deviceUniqueCode", str))));
    }

    public static void m(String str) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("UGREENEarConnectionController", str);
    }

    public final void a(String str) {
        m("blueToothConnect mac: " + str);
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar != null && !aVar.f4700l) {
            com.ugreen.track.d.g(str);
            c(str, false);
            return;
        }
        m("blueToothConnect goto connect ble mac: " + str);
        com.ugreen.track.d.e(str);
        b(str);
    }

    public final void b(String str) {
        m("connectBle mac: " + str + " (jmesh)");
        if (this.f29552n.d(str)) {
            f(str);
            return;
        }
        LinkedHashMap linkedHashMapS = androidx.media3.common.d.s("mac", str);
        linkedHashMapS.put("sUUID", this.k);
        linkedHashMapS.put("nUUID", this.f29550l);
        linkedHashMapS.put("scan", Boolean.FALSE);
        we.d.b().e(new com.ugreen.common.c("con_ble", linkedHashMapS, 4));
    }

    public final void c(final String mac, boolean z10) {
        String str;
        m("connectSpp mac: " + mac + ", isRetry: " + z10);
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar == null || (str = aVar.f4701m) == null) {
            str = "";
        }
        kotlin.jvm.internal.h.g(mac, "mac");
        V8.b bVarC = V8.a.c(mac, str);
        if (bVarC == null || !bVarC.d()) {
            if (!z10) {
                this.f29553o = 0;
            }
            com.ugreen.common.utils.r.a(mac, 2000L, new p051dc.a() { // from class: com.ugreen.rnmodule.ear.controller.h
                @Override // p051dc.a
                public final Object invoke() {
                    m mVar = this.f29532a;
                    x0 x0Var = mVar.f29546f;
                    if (x0Var != null) {
                        x0Var.a(null);
                    }
                    mVar.f29546f = D.A(mVar.f29545e, null, null, new UGREENEarConnectionController$connectSpp$1$1(mVar, mac, 2000L, null), 3);
                    return kotlin.m.f33901a;
                }
            });
        } else {
            this.f29553o = 0;
            f(mac);
            l(mac);
        }
    }

    public final Context d() {
        Context context = this.f29542a;
        if (context == null) {
            throw new IllegalStateException("EarBluetoothConnectionController 未初始化，请先调用 init(context)");
        }
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.h.n("appContext");
        throw null;
    }

    public final void e(String str) {
        i iVar = this.f29543b;
        if (iVar != null) {
            BluetoothConnectionState bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
            iVar.invoke(str, bluetoothConnectionState, bluetoothConnectionState);
        }
        Context context = this.f29542a;
        if (context == null) {
            kotlin.jvm.internal.h.n("appContext");
            throw null;
        }
        com.ugreen.track.d.o(context, str, false, new com.ugreen.track.b(null, 7));
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar == null || !aVar.f4700l) {
            o(str, false);
        } else {
            n(str, "1", false);
        }
    }

    public final void f(String str) {
        String str2 = p128ja.k.f33531a;
        if (p128ja.k.o(d())) {
            g(str, new i(this, str, 1));
        } else {
            e(str);
        }
    }

    public final void g(String mac, p051dc.o oVar) {
        String str;
        BluetoothConnectionState bluetoothConnectionState;
        kotlin.jvm.internal.h.g(mac, "mac");
        if (kotlin.jvm.internal.h.b(this.f29550l, this.j)) {
            boolean zD = this.f29551m.d(mac);
            BluetoothConnectionState bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
            oVar.invoke(bluetoothConnectionState2, zD ? BluetoothConnectionState.CONNECTED : bluetoothConnectionState2, Boolean.TRUE);
            return;
        }
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        BluetoothConnectionState bluetoothConnectionStateA = aVar != null ? aVar.a(mac) : null;
        BluetoothConnectionState bluetoothConnectionState3 = BluetoothConnectionState.DISCONNECTED;
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar2 == null || !aVar2.f4700l) {
            if (aVar2 == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar3 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar3 == null || (str = aVar3.f4701m) == null) {
                str = "";
            }
            bluetoothConnectionState = i(mac, str) ? BluetoothConnectionState.CONNECTED : BluetoothConnectionState.DISCONNECTED;
        } else {
            bluetoothConnectionState = h(mac) ? BluetoothConnectionState.CONNECTED : BluetoothConnectionState.DISCONNECTED;
        }
        kotlin.jvm.internal.h.d(bluetoothConnectionStateA);
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar4 = com.th3rdwave.safeareacontext.g.f26796b;
        oVar.invoke(bluetoothConnectionStateA, bluetoothConnectionState, Boolean.valueOf(aVar4 != null && aVar4.f4700l));
    }

    public final boolean h(String str) {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        if (str.length() == 0) {
            return false;
        }
        if (kotlin.jvm.internal.h.b(this.f29550l, this.j)) {
            try {
                objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(this.f29551m.d(str)));
            } catch (Throwable th) {
                objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl2);
            if (thM711exceptionOrNullimpl != null) {
                m("isBleConnectedAndNotifySafe salver error: " + thM711exceptionOrNullimpl.getMessage());
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                objM708constructorimpl2 = bool;
            }
            return ((Boolean) objM708constructorimpl2).booleanValue();
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(this.f29552n.d(str)));
        } catch (Throwable th2) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
        }
        Throwable thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl2 != null) {
            m("isBleConnectedAndNotifySafe jmesh error: " + thM711exceptionOrNullimpl2.getMessage());
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool2;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    public final void j(String str) {
        Object objM708constructorimpl;
        He.d dVar;
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        Boolean boolValueOf = aVar != null ? Boolean.valueOf(aVar.f4700l) : null;
        kotlin.jvm.internal.h.d(boolValueOf);
        int i3 = 0;
        if (boolValueOf.booleanValue()) {
            f(str);
            n(str, "8", false);
            try {
                if (kotlin.jvm.internal.h.b(this.f29550l, this.j)) {
                    this.f29551m.c(str);
                } else {
                    com.ugreen.aiisolate.d dVar2 = com.th3rdwave.safeareacontext.g.f26800g;
                    if (dVar2 != null) {
                        dVar2.a(str);
                    }
                    this.f29552n.c(str);
                }
                objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                m("notifyClassicState disconnect error: " + thM711exceptionOrNullimpl.getMessage());
            }
        } else {
            f(str);
            V8.b bVar = J.c.f2842f;
            if (bVar != null && (dVar = bVar.f5357b) != null) {
                String address = ((BluetoothDevice) dVar.f2552a).getAddress();
                kotlin.jvm.internal.h.f(address, "getAddress(...)");
                J.c.s(address, (String) dVar.f2553b);
            }
        }
        String str2 = p128ja.k.f33531a;
        if (p128ja.k.o(d())) {
            g(str, new i(this, str, i3));
        } else {
            e(str);
        }
    }

    public final void l(String mac) {
        String str;
        if (this.c == null) {
            return;
        }
        c cVar = new c(2, this, mac);
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar == null || (str = aVar.f4701m) == null) {
            str = "";
        }
        kotlin.jvm.internal.h.g(mac, "mac");
        V8.b bVarC = V8.a.c(mac, str);
        if (bVarC != null) {
            bVarC.f5359e = cVar;
        }
    }

    public final void n(String str, String str2, boolean z10) {
        Context context = this.f29542a;
        if (context != null) {
            com.ugreen.track.d.n(context, str, z10, new com.ugreen.track.a((String) null, str2, 23));
        } else {
            kotlin.jvm.internal.h.n("appContext");
            throw null;
        }
    }

    public final void o(String str, boolean z10) {
        Context context = this.f29542a;
        if (context != null) {
            com.ugreen.track.d.r(context, str, z10, new com.ugreen.track.b(null, 7));
        } else {
            kotlin.jvm.internal.h.n("appContext");
            throw null;
        }
    }
}
