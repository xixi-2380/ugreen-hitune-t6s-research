package com.ugreen.iot.utils;

import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.base.MyApplication;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f29084a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MMKV f29085b = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");

    public static void b(String str, boolean z10) {
        MyApplication myApplication = F0.a.f1568a;
        if (myApplication != null) {
            com.ugreen.track.d.n(myApplication, str, z10, new com.ugreen.track.a((String) null, z10 ? "0" : "7", 23));
        } else {
            kotlin.jvm.internal.h.n("app");
            throw null;
        }
    }

    public final void a(String mac, String serviceId, String characteristicId) {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        com.ugreen.rnmodule.ear.controller.k kVar;
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(characteristicId, "characteristicId");
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(p102ha.a.d(mac) && p102ha.a.e(mac)));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            String strK = D0.c.k("onBleNotify check state error: ", thM711exceptionOrNullimpl.getMessage());
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("BluetoothDataDispathUtil", strK);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        if (!((Boolean) objM708constructorimpl).booleanValue()) {
            try {
                ConcurrentHashMap concurrentHashMap = p128ja.e.f33514a;
                p102ha.a.f(mac, serviceId, characteristicId, new p128ja.c(new h(this, mac), 0));
                objM708constructorimpl2 = Result.m708constructorimpl(kotlin.m.f33901a);
            } catch (Throwable th2) {
                objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th2));
            }
            Throwable thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(objM708constructorimpl2);
            if (thM711exceptionOrNullimpl2 != null) {
                String strK2 = D0.c.k("onBleNotify enableBleNotify error: ", thM711exceptionOrNullimpl2.getMessage());
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.i("BluetoothDataDispathUtil", strK2);
                return;
            }
            return;
        }
        String strC = androidx.compose.foundation.text.o.C("mac: ", mac, ", 000 ble 通道设置 true");
        boolean z12 = com.ugreen.common.l.f27667a;
        Log.i("BluetoothDataDispathUtil", strC);
        com.ugreen.track.d.a(mac);
        b(mac, true);
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar == null || (kVar = aVar.f4694d) == null) {
            return;
        }
        kVar.invoke(mac, Boolean.TRUE);
    }
}
