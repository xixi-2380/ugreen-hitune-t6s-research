package com.ugreen.rnmodule.ear.controller;

import com.facebook.react.bridge.ReactApplicationContext;
import com.tencent.mars.xlog.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static void a(ReactApplicationContext reactApplicationContext) {
        String str;
        String str2;
        com.ugreen.rnmodule.rn.h hVar;
        int iA = T4.c.a(reactApplicationContext, "android.permission.ACCESS_FINE_LOCATION");
        int iA2 = T4.c.a(reactApplicationContext, "android.permission.ACCESS_COARSE_LOCATION");
        if (iA != 0 && iA2 != 0) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("UGREENDeviceConroller", "No location permission");
            if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar != null) {
                bVar.f4708h = new com.ugreen.iot.ui.fragment.datamanager.j(19);
            }
            if (bVar == null) {
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            S9.b bVar2 = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar2 == null || (hVar = bVar2.f4707g) == null) {
                return;
            }
            hVar.invoke();
            return;
        }
        if (com.th3rdwave.safeareacontext.g.f26797d == null) {
            com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
        }
        S9.b bVar3 = com.th3rdwave.safeareacontext.g.f26797d;
        if (bVar3 != null) {
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            String str3 = "";
            if (aVar == null || (str = aVar.f4692a) == null) {
                str = "";
            }
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar2 != null && (str2 = aVar2.f4693b) != null) {
                str3 = str2;
            }
            com.ugreen.aiaudio.vendor.sparkchain.B b10 = bVar3.f4704d;
            if (b10 != null) {
                b10.invoke(str, str3);
            }
        }
    }
}
