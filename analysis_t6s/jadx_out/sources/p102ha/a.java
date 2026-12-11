package p102ha;

import I5.f;
import I5.i;
import android.os.Handler;
import com.facebook.react.bridge.b;
import com.ugreen.common.l;
import com.ugreen.iot.adapter.Q;
import com.ugreen.rnmodule.ear.controller.e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.UUID;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import w2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f30822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final UUID f30823b;
    public static String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f30824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f30825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LinkedHashMap f30826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedList f30827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Function1 f30828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f30829i;

    static {
        UUID uuidFromString = UUID.fromString("66666666-6666-6666-6666-666666666666");
        h.f(uuidFromString, "fromString(...)");
        f30822a = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("77777777-7777-7777-7777-777777777777");
        h.f(uuidFromString2, "fromString(...)");
        f30823b = uuidFromString2;
        h.f(UUID.fromString("77777777-7777-7777-7777-777777777777"), "fromString(...)");
        c = "66666666-6666-6666-6666-666666666666";
        f30824d = "77777777-7777-7777-7777-777777777777";
        f30826f = new LinkedHashMap();
        f30827g = new LinkedList();
        f30829i = new c(20);
    }

    public static void a(String mac) {
        h.g(mac, "mac");
        b();
        String strE = i.e(mac);
        HashMap map = i.c;
        Boolean bool = Boolean.FALSE;
        map.put(strE, bool);
        i.f2679d.put(strE, bool);
        i.f2680e.put(strE, bool);
        i.f2681f.put(strE, bool);
        i.f2682g.remove(strE);
        HashMap map2 = f.f2672a;
        f.b(strE);
    }

    public static void b() {
        if (f30825e) {
            return;
        }
        f30825e = true;
        i.f2678b.push(new b(28));
        i.f2683h = new e(5);
    }

    public static void c(Function1 function1) {
        b();
        i.b(new com.facebook.react.defaults.a(function1, 1));
    }

    public static boolean d(String mac) {
        Object objM708constructorimpl;
        h.g(mac, "mac");
        b();
        Handler handler = i.f2677a;
        try {
            HashMap map = f.f2672a;
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(f.e(i.e(mac))));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    public static boolean e(String mac) {
        h.g(mac, "mac");
        b();
        return i.c(mac);
    }

    public static void f(String deviceId, String serviceId, String characteristicId, Function1 function1) {
        h.g(deviceId, "deviceId");
        h.g(serviceId, "serviceId");
        h.g(characteristicId, "characteristicId");
        b();
        c = serviceId;
        f30824d = characteristicId;
        f30828h = function1;
        if (!h.b(i.f2681f.get(i.e(deviceId)), Boolean.TRUE)) {
            g("notifyBLECharacteristicValueChange onReady 未就绪");
            function1.invoke(Boolean.FALSE);
            return;
        }
        UUID uuidFromString = UUID.fromString(serviceId);
        UUID uuidFromString2 = UUID.fromString(characteristicId);
        HashMap map = f.f2672a;
        Locale US = Locale.US;
        h.f(US, "US");
        String upperCase = deviceId.toUpperCase(US);
        h.f(upperCase, "toUpperCase(...)");
        String string = uuidFromString.toString();
        h.f(string, "toString(...)");
        String string2 = uuidFromString2.toString();
        h.f(string2, "toString(...)");
        f.f(upperCase, string, string2, new com.ugreen.iot.utils.h(deviceId, 2), new Q(1, uuidFromString2, deviceId));
    }

    public static void g(String str) {
        boolean z10 = l.f27667a;
        D0.c.B("UgreenBle ", str, "UgreenBle");
    }

    public static void h(String mac, byte[] bArr, UUID uuid, UUID uuid2) throws Exception {
        h.g(mac, "mac");
        b();
        g("ble writeChar byte:" + F0.a.j(bArr) + ", mac: " + mac);
        if (uuid == null) {
            uuid = f30822a;
        }
        String string = uuid.toString();
        h.f(string, "toString(...)");
        if (uuid2 == null) {
            uuid2 = f30823b;
        }
        String string2 = uuid2.toString();
        h.f(string2, "toString(...)");
        e eVar = new e(6);
        String strE = i.e(mac);
        if (h.b(i.f2679d.get(strE), Boolean.TRUE)) {
            HashMap map = f.f2672a;
            f.i(strE, string, string2, bArr, eVar);
        } else {
            i.f("writeChar 过滤：notify 未就绪 ".concat(strE));
            eVar.invoke(Boolean.FALSE);
        }
    }
}
