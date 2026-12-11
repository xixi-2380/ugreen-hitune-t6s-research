package com.ugreen.iot.utils;

import com.tencent.mars.xlog.Log;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29081b;

    public /* synthetic */ h(k kVar, String str) {
        this.f29080a = 1;
        this.f29081b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.ugreen.rnmodule.ear.controller.j jVar;
        switch (this.f29080a) {
            case 0:
                String str = this.f29081b;
                int[] data = (int[]) obj;
                kotlin.jvm.internal.h.g(data, "data");
                if (k.f29085b.e(com.ugreen.common.g.f27627G, false)) {
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                    if (aVar != null && (jVar = aVar.c) != null) {
                        jVar.invoke(str, data);
                    }
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("data", data);
                    linkedHashMap.put("mac", str);
                    we.d.b().e(new com.ugreen.common.c("ble_data", linkedHashMap, 4));
                }
                break;
            case 1:
                String mac = this.f29081b;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("BluetoothDataDispathUtil", "mac: " + mac + ", 111 ble 通道设置 " + zBooleanValue);
                k.b(mac, zBooleanValue);
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
                if (aVar2 != null) {
                    kotlin.jvm.internal.h.g(mac, "mac");
                    com.ugreen.rnmodule.ear.controller.k kVar = aVar2.f4694d;
                    if (kVar != null) {
                        kVar.invoke(mac, bool);
                    }
                }
                break;
            default:
                String str2 = this.f29081b;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                w2.c cVar = p102ha.a.f30829i;
                if (zBooleanValue2) {
                    cVar.getClass();
                    p102ha.a.g("Notifications enabled onNotifySuccess");
                    if (str2 != null) {
                        I5.i.d(str2, true);
                    }
                    Function1 function1 = p102ha.a.f30828h;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                } else {
                    cVar.getClass();
                    p102ha.a.g("Notifications onNotifyFailed");
                    Function1 function2 = p102ha.a.f30828h;
                    if (function2 != null) {
                        function2.invoke(Boolean.FALSE);
                    }
                }
                break;
        }
        return kotlin.m.f33901a;
    }

    public /* synthetic */ h(String str, int i3) {
        this.f29080a = i3;
        this.f29081b = str;
    }
}
