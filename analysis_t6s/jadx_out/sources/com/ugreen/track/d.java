package com.ugreen.track;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.foundation.text.o;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.utils.e;
import com.ugreen.iot.utils.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.enums.EnumEntries;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile g f29647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f29648b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f29649d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f29650e = new ConcurrentHashMap();

    public static final void a(String mac) {
        h.g(mac, "mac");
        if (q.N0(mac)) {
            return;
        }
        String strL = l(mac);
        boolean zContainsKey = f29649d.containsKey(v(strL, BluetoothConnectTrackReporter$ConnectionChannel.BLE));
        ConcurrentHashMap concurrentHashMap = c;
        if (zContainsKey) {
            concurrentHashMap.putIfAbsent(strL, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            if (concurrentHashMap.containsKey(strL)) {
                return;
            }
            d(mac);
        }
    }

    public static boolean b(String str) {
        EnumEntries entries = BluetoothConnectTrackReporter$ConnectionChannel.getEntries();
        if (entries != null && entries.isEmpty()) {
            return false;
        }
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            if (f29649d.containsKey(v(str, (BluetoothConnectTrackReporter$ConnectionChannel) it.next()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(String mac, BluetoothConnectTrackReporter$ConnectChannel bluetoothConnectTrackReporter$ConnectChannel) {
        if (f29647a == null) {
            return false;
        }
        String channel = bluetoothConnectTrackReporter$ConnectChannel.name();
        h.g(mac, "mac");
        h.g(channel, "channel");
        return g.b().contains(g.a(mac, channel));
    }

    public static final void d(String mac) {
        h.g(mac, "mac");
        i(mac, BluetoothConnectTrackReporter$ConnectionChannel.BLE, 2, false);
    }

    public static final void e(String mac) {
        h.g(mac, "mac");
        i(mac, BluetoothConnectTrackReporter$ConnectionChannel.BLE, 2, true);
    }

    public static final void f(String mac) {
        h.g(mac, "mac");
        i(mac, BluetoothConnectTrackReporter$ConnectionChannel.SPP, 2, false);
    }

    public static final void g(String mac) {
        h.g(mac, "mac");
        i(mac, BluetoothConnectTrackReporter$ConnectionChannel.SPP, 2, true);
    }

    public static final void h(String mac) {
        h.g(mac, "mac");
        i(mac, BluetoothConnectTrackReporter$ConnectionChannel.CLASSIC_BT, 2, false);
    }

    public static void i(String str, BluetoothConnectTrackReporter$ConnectionChannel bluetoothConnectTrackReporter$ConnectionChannel, int i3, boolean z10) {
        if (q.N0(str)) {
            return;
        }
        String strL = l(str);
        String strV = v(strL, bluetoothConnectTrackReporter$ConnectionChannel);
        ConcurrentHashMap concurrentHashMap = f29649d;
        if (z10 && concurrentHashMap.containsKey(strV)) {
            return;
        }
        if (bluetoothConnectTrackReporter$ConnectionChannel == BluetoothConnectTrackReporter$ConnectionChannel.BLE) {
            c.put(strL, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        f29648b.remove(strV);
        f29650e.remove(strV);
        concurrentHashMap.put(strV, Integer.valueOf(i3));
    }

    public static final void j(String mac) {
        h.g(mac, "mac");
        BluetoothConnectTrackReporter$ConnectionChannel bluetoothConnectTrackReporter$ConnectionChannel = BluetoothConnectTrackReporter$ConnectionChannel.BLE;
        BluetoothConnectTrackReporter$ConnectChannel channel = BluetoothConnectTrackReporter$ConnectChannel.BLE;
        h.g(channel, "channel");
        i(mac, bluetoothConnectTrackReporter$ConnectionChannel, c(mac, channel) ? 1 : 0, false);
    }

    public static final void k(String mac) {
        h.g(mac, "mac");
        BluetoothConnectTrackReporter$ConnectionChannel bluetoothConnectTrackReporter$ConnectionChannel = BluetoothConnectTrackReporter$ConnectionChannel.SPP;
        BluetoothConnectTrackReporter$ConnectChannel channel = BluetoothConnectTrackReporter$ConnectChannel.SPP;
        h.g(channel, "channel");
        i(mac, bluetoothConnectTrackReporter$ConnectionChannel, c(mac, channel) ? 1 : 0, false);
    }

    public static String l(String str) {
        String upperCase = q.l1(str).toString().toUpperCase(Locale.ROOT);
        h.f(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static final void m(Context context) {
        h.g(context, "context");
        f29648b.clear();
        c.clear();
        f29649d.clear();
        f29650e.clear();
    }

    public static final void n(Context context, String mac, boolean z10, a aVar) {
        h.g(context, "context");
        h.g(mac, "mac");
        String str = aVar.f29644b;
        if (str == null) {
            str = z10 ? "0" : "8";
        }
        q(context, BluetoothConnectTrackReporter$ConnectionChannel.BLE, mac, z10, new b(aVar.f29643a), a.a(aVar, str, null, 23));
    }

    public static final void o(Context context, String mac, boolean z10, b options) {
        h.g(context, "context");
        h.g(mac, "mac");
        h.g(options, "options");
        q(context, BluetoothConnectTrackReporter$ConnectionChannel.CLASSIC_BT, mac, z10, options, null);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0227  */
    /* JADX WARN: Code duplicated, block: B:118:0x022b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0249  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    public static void q(Context context, BluetoothConnectTrackReporter$ConnectionChannel bluetoothConnectTrackReporter$ConnectionChannel, String str, boolean z10, b bVar, a aVar) {
        a aVar2;
        String str2;
        String upperCase;
        String str3;
        long jLongValue;
        Long l3;
        String strJ;
        Object objM708constructorimpl;
        Object next;
        DeviceBean deviceBean;
        S9.a aVar3;
        long jElapsedRealtime;
        if (q.N0(str)) {
            return;
        }
        String strL = l(str);
        String strV = v(strL, bluetoothConnectTrackReporter$ConnectionChannel);
        ConcurrentHashMap concurrentHashMap = f29648b;
        Boolean bool = (Boolean) concurrentHashMap.get(strV);
        if (!z10) {
            Boolean bool2 = Boolean.TRUE;
            if (h.b(bool, bool2) && !b(strL)) {
                concurrentHashMap.put(strV, Boolean.FALSE);
                f29649d.remove(strV);
                f29650e.remove(strV);
                if (bluetoothConnectTrackReporter$ConnectionChannel == BluetoothConnectTrackReporter$ConnectionChannel.BLE) {
                    c.remove(strL);
                    return;
                }
                return;
            }
            if (h.b(f29650e.get(strV), bool2)) {
                return;
            }
            if (h.b(bool, Boolean.FALSE) && !b(strL)) {
                return;
            }
        } else if (h.b(bool, Boolean.TRUE)) {
            return;
        }
        String str4 = null;
        if (bluetoothConnectTrackReporter$ConnectionChannel == BluetoothConnectTrackReporter$ConnectionChannel.BLE && z10) {
            aVar2 = aVar == null ? new a(str4, str4, 31) : aVar;
            if (aVar2.c != null) {
                c.remove(strL);
            } else {
                Long l10 = (Long) c.remove(strL);
                if (l10 != null) {
                    jElapsedRealtime = SystemClock.elapsedRealtime() - l10.longValue();
                    if (jElapsedRealtime < 0) {
                        jElapsedRealtime = 0;
                    }
                } else {
                    jElapsedRealtime = 0;
                }
                aVar2 = a.a(aVar2, null, Long.valueOf(jElapsedRealtime), 15);
            }
        } else {
            aVar2 = aVar;
        }
        concurrentHashMap.put(strV, Boolean.valueOf(z10));
        if (z10) {
            f29650e.remove(strV);
            if (f29647a != null) {
                String channel = bluetoothConnectTrackReporter$ConnectionChannel.name();
                h.g(channel, "channel");
                Set setI1 = s.i1(g.b());
                setI1.add(g.a(strL, channel));
                g.c.m("track_connect_history", new Gson().toJson(setI1));
            }
        } else {
            f29650e.put(strV, Boolean.TRUE);
        }
        int i3 = c.f29646a[bluetoothConnectTrackReporter$ConnectionChannel.ordinal()];
        if (i3 == 1) {
            str2 = "android_classic_bt_connect";
        } else if (i3 == 2) {
            str2 = "ble_connect";
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "android_spp_connect";
        }
        String str5 = str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String upperCase2 = q.l1(x.s0(x.s0(strL, ":", ""), "-", "")).toString().toUpperCase(Locale.ROOT);
        h.f(upperCase2, "toUpperCase(...)");
        if (upperCase2.length() != 12) {
            upperCase = q.l1(strL).toString().toUpperCase(Locale.ROOT);
            h.f(upperCase, "toUpperCase(...)");
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= upperCase2.length()) {
                upperCase = s.I0(q.y0(upperCase2), ":", null, null, null, 62);
                break;
            }
            char cCharAt = upperCase2.charAt(i10);
            if (('0' > cCharAt || cCharAt >= ':') && ('A' > cCharAt || cCharAt >= 'G')) {
                upperCase = q.l1(strL).toString().toUpperCase(Locale.ROOT);
                h.f(upperCase, "toUpperCase(...)");
                break;
            }
            i10++;
        }
        linkedHashMap.put("product_mac_address", upperCase);
        String typeName = bVar.f29645a;
        if (typeName == null) {
            if (f29647a == null) {
                typeName = null;
            } else {
                String strI = g.f29079b.i(ak.f23976a);
                if (strI == null || (strJ = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), strI.concat("-info")).j(com.ugreen.common.g.f27661z, "")) == null || q.N0(strJ)) {
                    deviceBean = null;
                } else {
                    try {
                        objM708constructorimpl = Result.m708constructorimpl((ArrayList) new Gson().fromJson(strJ, new e().getType()));
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(f.a(th));
                    }
                    if (Result.m714isFailureimpl(objM708constructorimpl)) {
                        objM708constructorimpl = null;
                    }
                    ArrayList arrayList = (ArrayList) objM708constructorimpl;
                    if (arrayList == null) {
                        deviceBean = null;
                    } else {
                        Iterator it = arrayList.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!strL.equalsIgnoreCase(((DeviceBean) next).getMac()));
                        deviceBean = (DeviceBean) next;
                    }
                }
                if (deviceBean == null || (typeName = deviceBean.getTypeName()) == null) {
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    aVar3 = com.th3rdwave.safeareacontext.g.f26796b;
                    if (aVar3 != null || !strL.equalsIgnoreCase(aVar3.f4692a) || (typeName = aVar3.f4693b) == null || q.N0(typeName)) {
                        typeName = null;
                    }
                } else {
                    if (q.N0(typeName)) {
                        typeName = null;
                    }
                    if (typeName == null) {
                        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                        }
                        aVar3 = com.th3rdwave.safeareacontext.g.f26796b;
                        if (aVar3 != null) {
                            typeName = null;
                        } else {
                            typeName = null;
                        }
                    }
                }
            }
        }
        if (typeName != null && !q.N0(typeName)) {
            linkedHashMap.put("product_model", q.l1(typeName).toString());
        }
        int i11 = c.f29646a[bluetoothConnectTrackReporter$ConnectionChannel.ordinal()];
        if (i11 == 1) {
            linkedHashMap.put("android_classic_bt_connect_result", Boolean.valueOf(z10));
        } else if (i11 == 2) {
            linkedHashMap.put("ble_connect_result", Boolean.valueOf(z10));
            linkedHashMap.put("ble_connect_type", String.valueOf(u(strL, BluetoothConnectTrackReporter$ConnectionChannel.BLE, null, z10)));
            if (aVar2 == null || (str3 = aVar2.f29644b) == null) {
                str3 = z10 ? "0" : "8";
            }
            linkedHashMap.put("ble_connect_error_code", str3);
            if (z10) {
                if (aVar2 == null || (l3 = aVar2.c) == null) {
                    jLongValue = 0;
                } else {
                    Long l11 = l3.longValue() >= 0 ? l3 : null;
                    if (l11 != null) {
                        jLongValue = l11.longValue();
                    } else {
                        jLongValue = 0;
                    }
                }
                linkedHashMap.put("ble_connect_duration_ms", Long.valueOf(jLongValue));
            }
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put("android_spp_connect_result", Boolean.valueOf(z10));
            linkedHashMap.put("android_spp_connect_type", String.valueOf(u(strL, BluetoothConnectTrackReporter$ConnectionChannel.SPP, null, z10)));
        }
        R5.a.q(context, str5, linkedHashMap);
        if (z10 && bluetoothConnectTrackReporter$ConnectionChannel == BluetoothConnectTrackReporter$ConnectionChannel.CLASSIC_BT) {
            f29649d.remove(strV);
        }
    }

    public static final void r(Context context, String mac, boolean z10, b options) {
        h.g(context, "context");
        h.g(mac, "mac");
        h.g(options, "options");
        q(context, BluetoothConnectTrackReporter$ConnectionChannel.SPP, mac, z10, options, null);
    }

    public static final void t(String mac) {
        h.g(mac, "mac");
        if (!q.N0(mac)) {
            String strL = l(mac);
            Iterator<E> it = BluetoothConnectTrackReporter$ConnectionChannel.getEntries().iterator();
            while (it.hasNext()) {
                String strV = v(strL, (BluetoothConnectTrackReporter$ConnectionChannel) it.next());
                f29648b.remove(strV);
                f29649d.remove(strV);
                f29650e.remove(strV);
            }
            c.remove(strL);
        }
        if (f29647a != null) {
            Set setI1 = s.i1(g.b());
            setI1.remove(g.a(mac, "BLE"));
            setI1.remove(g.a(mac, "SPP"));
            g.c.m("track_connect_history", new Gson().toJson(setI1));
        }
    }

    public static int u(String str, BluetoothConnectTrackReporter$ConnectionChannel bluetoothConnectTrackReporter$ConnectionChannel, Integer num, boolean z10) {
        BluetoothConnectTrackReporter$ConnectChannel bluetoothConnectTrackReporter$ConnectChannel;
        if (num != null) {
            return num.intValue();
        }
        String strV = v(str, bluetoothConnectTrackReporter$ConnectionChannel);
        ConcurrentHashMap concurrentHashMap = f29649d;
        if (z10) {
            Integer num2 = (Integer) concurrentHashMap.remove(strV);
            if (num2 != null) {
                return num2.intValue();
            }
        } else {
            Integer num3 = (Integer) concurrentHashMap.get(strV);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        int i3 = c.f29646a[bluetoothConnectTrackReporter$ConnectionChannel.ordinal()];
        if (i3 == 1) {
            bluetoothConnectTrackReporter$ConnectChannel = null;
        } else if (i3 == 2) {
            bluetoothConnectTrackReporter$ConnectChannel = BluetoothConnectTrackReporter$ConnectChannel.BLE;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            bluetoothConnectTrackReporter$ConnectChannel = BluetoothConnectTrackReporter$ConnectChannel.SPP;
        }
        return (bluetoothConnectTrackReporter$ConnectChannel == null || c(str, bluetoothConnectTrackReporter$ConnectChannel)) ? 2 : 0;
    }

    public static String v(String str, BluetoothConnectTrackReporter$ConnectionChannel bluetoothConnectTrackReporter$ConnectionChannel) {
        return o.o(str, "|", bluetoothConnectTrackReporter$ConnectionChannel.name());
    }
}
