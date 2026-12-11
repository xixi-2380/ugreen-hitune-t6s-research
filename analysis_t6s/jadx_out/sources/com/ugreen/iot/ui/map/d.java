package com.ugreen.iot.ui.map;

import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import com.google.gson.Gson;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.h;
import com.ugreen.common.l;
import com.ugreen.iot.ui.fragment.datamanager.j;
import com.ugreen.iot.ui.fragment.home.i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.text.q;
import kotlin.text.x;
import kotlinx.coroutines.D;
import l9.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f28811a = kotlin.d.b(new j(3));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f28812b = new LinkedHashMap();

    public static String a(String str, String str2) {
        return b() + "_" + str + "_" + str2;
    }

    public static String b() {
        String strJ = h.b(h.f27662b.q(), "cur_info").j("userId", "");
        return strJ == null ? "" : strJ;
    }

    public static a c(String deviceName, String mac) {
        Object next;
        a aVarE;
        a aVar;
        a aVarE2;
        kotlin.jvm.internal.h.g(deviceName, "deviceName");
        kotlin.jvm.internal.h.g(mac, "mac");
        if (!q.N0(deviceName) && (aVarE2 = e(a(deviceName, mac))) != null) {
            return aVarE2;
        }
        if (!q.N0(mac)) {
            String strConcat = b().concat("_");
            String strConcat2 = "_".concat(mac);
            Iterator it = f28812b.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Map.Entry entry = (Map.Entry) next;
                if (x.v0((String) entry.getKey(), strConcat, false) && x.m0((String) entry.getKey(), strConcat2, false)) {
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null && (aVar = (a) entry2.getValue()) != null) {
                return h(aVar);
            }
            try {
                String[] strArrA = d().a();
                if (strArrA != null) {
                    for (String str : strArrA) {
                        kotlin.jvm.internal.h.d(str);
                        if (x.v0(str, strConcat, false) && x.m0(str, strConcat2, false) && (aVarE = e(str)) != null) {
                            return aVarE;
                        }
                    }
                }
            } catch (Exception e10) {
                boolean z10 = l.f27667a;
                Log.i("DeviceLocationManager", "loadEntryByMac failed, mac=" + mac + ", e=" + e10);
                return null;
            }
        }
        return null;
    }

    public static MMKV d() {
        return h.b(h.f27662b.q(), "device_location");
    }

    public static a e(String str) {
        LinkedHashMap linkedHashMap = f28812b;
        a aVar = (a) linkedHashMap.get(str);
        if (aVar != null) {
            return h(aVar);
        }
        String strJ = d().j(str, null);
        if (strJ == null) {
            return null;
        }
        try {
            Object objFromJson = ((Gson) f28811a.getValue()).fromJson(strJ, new b().getType());
            kotlin.jvm.internal.h.f(objFromJson, "fromJson(...)");
            a aVarH = h((a) objFromJson);
            linkedHashMap.put(str, aVarH);
            return aVarH;
        } catch (Exception e10) {
            boolean z10 = l.f27667a;
            Log.i("DeviceLocationManager", "parse DeviceLocationEntry from MMKV failed, key=" + str + ", e=" + e10);
            return null;
        }
    }

    public static void f(H h10, String deviceName, String mac, i iVar) {
        kotlin.jvm.internal.h.g(deviceName, "deviceName");
        kotlin.jvm.internal.h.g(mac, "mac");
        String strA = a(deviceName, mac);
        long jCurrentTimeMillis = System.currentTimeMillis();
        a aVarC = c(deviceName, mac);
        if (aVarC == null || jCurrentTimeMillis - aVarC.k >= 900000) {
            D.A(A.h(h10), null, null, new DeviceLocationManager$requestLocationForDevice$1(false, h10, strA, iVar, aVarC, deviceName, mac, null), 3);
            return;
        }
        boolean z10 = l.f27667a;
        Log.i("DeviceLocationManager", "use cached location for key=" + strA + ", within 15 minutes");
        iVar.invoke(aVarC);
    }

    public static a g(String deviceName, String mac, e location) {
        kotlin.jvm.internal.h.g(deviceName, "deviceName");
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(location, "location");
        String strA = a(deviceName, mac);
        a aVar = new a(deviceName, mac, location.f35660a, location.f35661b, location.c.name(), null, null, null, null, null, System.currentTimeMillis());
        f28812b.put(strA, aVar);
        try {
            d().m(strA, ((Gson) f28811a.getValue()).toJson(aVar));
            return aVar;
        } catch (Exception e10) {
            boolean z10 = l.f27667a;
            Log.i("DeviceLocationManager", "save DeviceLocationEntry to MMKV failed, key=" + strA + ", e=" + e10);
            return aVar;
        }
    }

    public static a h(a aVar) {
        String deviceName = aVar.f28798a;
        String mac = aVar.f28799b;
        double d10 = aVar.c;
        double d11 = aVar.f28800d;
        String coordType = aVar.f28801e;
        long j = aVar.k;
        kotlin.jvm.internal.h.g(deviceName, "deviceName");
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(coordType, "coordType");
        return new a(deviceName, mac, d10, d11, coordType, null, null, null, null, null, j);
    }
}
