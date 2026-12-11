package com.ugreen.iot.utils;

import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.base.MyApplication;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements p051dc.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.o f29083b;

    public /* synthetic */ i(p051dc.o oVar, int i3) {
        this.f29082a = i3;
        this.f29083b = oVar;
    }

    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        com.ugreen.rnmodule.ear.controller.k kVar;
        switch (this.f29082a) {
            case 0:
                com.ugreen.iot.ui.fragment.home.f fVar = (com.ugreen.iot.ui.fragment.home.f) this.f29083b;
                String mac = (String) obj;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                ((Boolean) obj3).getClass();
                kotlin.jvm.internal.h.g(mac, "mac");
                MMKV mmkv = k.f29085b;
                boolean z10 = false;
                boolean zE = mmkv.e(com.ugreen.common.g.f27626F, false);
                boolean zE2 = mmkv.e(com.ugreen.common.g.f27627G, false);
                k kVar2 = k.f29084a;
                StringBuilder sbQ = D0.c.q("state change mac: ", iIntValue, mac, ", state: ", ", isEarPage: ");
                sbQ.append(zE);
                sbQ.append(", isRnPage: ");
                sbQ.append(zE2);
                String string = sbQ.toString();
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.i("BluetoothDataDispathUtil", string);
                fVar.invoke(mac, num, Boolean.valueOf(zE || zE2));
                if (iIntValue == 1) {
                    String str2 = p128ja.k.f33531a;
                    MyApplication myApplication = F0.a.f1568a;
                    if (myApplication == null) {
                        kotlin.jvm.internal.h.n("app");
                        throw null;
                    }
                    if (p128ja.k.m(myApplication, mac)) {
                        z10 = true;
                    }
                }
                MyApplication myApplication2 = F0.a.f1568a;
                if (myApplication2 == null) {
                    kotlin.jvm.internal.h.n("app");
                    throw null;
                }
                com.ugreen.track.d.o(myApplication2, mac, z10, new com.ugreen.track.b(null, 7));
                if (zE) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("mac", mac);
                    linkedHashMap.put("state", num);
                    we.d.b().e(new com.ugreen.common.c("bt_con_state", linkedHashMap, 4));
                } else if (zE2) {
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                    if (aVar != null && (str = aVar.f4692a) != null && str.equalsIgnoreCase(mac) && (kVar = aVar.f4697g) != null) {
                        kVar.invoke(mac, num);
                    }
                }
                return kotlin.m.f33901a;
            default:
                com.ugreen.iot.ui.fragment.home.f fVar2 = (com.ugreen.iot.ui.fragment.home.f) this.f29083b;
                String softwarePackageSerialNo = (String) obj;
                String name = (String) obj2;
                String remainingSizeStr = (String) obj3;
                kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
                kotlin.jvm.internal.h.g(name, "name");
                kotlin.jvm.internal.h.g(remainingSizeStr, "remainingSizeStr");
                fVar2.invoke(softwarePackageSerialNo, name, remainingSizeStr);
                return kotlin.m.f33901a;
        }
    }
}
