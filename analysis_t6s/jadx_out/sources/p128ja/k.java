package p128ja;

import I5.g;
import T4.c;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.iot.ui.fragment.datamanager.j;
import com.ugreen.rnmodule.ear.controller.e;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.EmptySet;
import kotlin.d;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.text.x;
import p051dc.a;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f33531a = "k";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f33532b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static BluetoothAdapter f33534e;
    public static final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f33533d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f33535f = d.b(new j(23));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConcurrentHashMap.KeySetView f33536g = ConcurrentHashMap.newKeySet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap.KeySetView f33537h = ConcurrentHashMap.newKeySet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ConcurrentHashMap f33538i = new ConcurrentHashMap();

    public static final void a(BluetoothAdapter bluetoothAdapter, int i3, BluetoothProfile bluetoothProfile) {
        if (bluetoothProfile != null) {
            try {
                bluetoothAdapter.closeProfileProxy(i3, bluetoothProfile);
                Set setEntrySet = f33538i.entrySet();
                h.f(setEntrySet, "<get-entries>(...)");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Object value = ((Map.Entry) it.next()).getValue();
                    h.f(value, "<get-value>(...)");
                    g gVar = (g) value;
                    if (gVar.f33521a == bluetoothProfile && i3 == 2) {
                        gVar.f33521a = null;
                    }
                    if (gVar.f33522b == bluetoothProfile && i3 == 1) {
                        gVar.f33522b = null;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static final void b(String str, BluetoothDevice bluetoothDevice, BluetoothProfile bluetoothProfile, int i3, a aVar) {
        LinkedList linkedList;
        LinkedHashMap linkedHashMap;
        try {
            List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
            h.f(connectedDevices, "getConnectedDevices(...)");
            if (!connectedDevices.isEmpty()) {
                Iterator<T> it = connectedDevices.iterator();
                while (it.hasNext()) {
                    if (h.b(((BluetoothDevice) it.next()).getAddress(), str)) {
                        p("profile[" + i3 + "] already connected: " + str);
                        a aVar2 = f33532b;
                        if (aVar2 != null && (linkedHashMap = aVar2.f33504d) != null) {
                        }
                        a aVar3 = f33532b;
                        if (aVar3 != null && (linkedList = aVar3.c) != null) {
                            Iterator it2 = linkedList.iterator();
                            while (it2.hasNext()) {
                                ((o) it2.next()).invoke(str, 1, Boolean.FALSE);
                            }
                        }
                        aVar.invoke();
                        d(str);
                        return;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        boolean zBooleanValue = false;
        try {
            if (i3 == 1) {
                try {
                    Object objInvoke = BluetoothHeadset.class.getMethod("connect", BluetoothDevice.class).invoke((BluetoothHeadset) bluetoothProfile, bluetoothDevice);
                    h.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                } catch (NoSuchMethodException e11) {
                    e11.printStackTrace();
                } catch (InvocationTargetException e12) {
                    e12.printStackTrace();
                }
            } else if (i3 == 2) {
                try {
                    Object objInvoke2 = BluetoothA2dp.class.getMethod("connect", BluetoothDevice.class).invoke((BluetoothA2dp) bluetoothProfile, bluetoothDevice);
                    h.e(objInvoke2, "null cannot be cast to non-null type kotlin.Boolean");
                    zBooleanValue = ((Boolean) objInvoke2).booleanValue();
                } catch (IllegalAccessException e13) {
                    e13.printStackTrace();
                } catch (NoSuchMethodException e14) {
                    e14.printStackTrace();
                } catch (InvocationTargetException e15) {
                    e15.printStackTrace();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        p("profile[" + i3 + "] invoke connect: " + zBooleanValue);
        ((Handler) f33535f.getValue()).postDelayed(new f(bluetoothProfile, str, i3, aVar, System.currentTimeMillis(), 0), 500L);
    }

    public static Set c(BluetoothAdapter bluetoothAdapter) {
        Object objM708constructorimpl;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            return EmptySet.INSTANCE;
        }
        try {
            Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
            if (bondedDevices == null) {
                bondedDevices = EmptySet.INSTANCE;
            }
            objM708constructorimpl = Result.m708constructorimpl(bondedDevices);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
            objM708constructorimpl = EmptySet.INSTANCE;
        }
        return (Set) objM708constructorimpl;
    }

    public static void d(String str) {
        ConcurrentHashMap concurrentHashMap = f33538i;
        g gVar = (g) concurrentHashMap.get(str);
        if (gVar == null || (gVar.f33521a == null && gVar.f33522b == null)) {
            f33536g.remove(str);
            concurrentHashMap.remove(str);
            ((Handler) f33535f.getValue()).post(new g(str, 2));
        }
    }

    public static void e(Context context, String str) {
        Object next;
        h.g(context, "context");
        if (str.length() == 0) {
            return;
        }
        ConcurrentHashMap.KeySetView keySetView = f33536g;
        if (keySetView.contains(str)) {
            p("connect ignored, already in progress: ".concat(str));
            return;
        }
        keySetView.add(str);
        BluetoothAdapter bluetoothAdapterI = f33534e;
        if (bluetoothAdapterI == null) {
            bluetoothAdapterI = i(context);
            f33534e = bluetoothAdapterI;
        }
        BluetoothAdapter bluetoothAdapter = bluetoothAdapterI;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            p("Bluetooth disabled or unavailable, abort connect");
            keySetView.remove(str);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 && c.a(context, "android.permission.BLUETOOTH_CONNECT") != 0) {
            p("Missing BLUETOOTH_CONNECT permission, abort connect");
            keySetView.remove(str);
            return;
        }
        Iterator it = c(bluetoothAdapter).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!h.b(((BluetoothDevice) next).getAddress(), str));
        BluetoothDevice bluetoothDevice = (BluetoothDevice) next;
        if (bluetoothDevice == null) {
            p("Device not bonded, abort connect: ".concat(str));
            keySetView.remove(str);
            return;
        }
        q(context);
        ArrayList arrayList = c;
        arrayList.clear();
        arrayList.add(str);
        ConcurrentHashMap concurrentHashMap = f33538i;
        g gVar = (g) concurrentHashMap.get(str);
        if (gVar == null) {
            gVar = new g();
            gVar.f33521a = null;
            gVar.f33522b = null;
            concurrentHashMap.put(str, gVar);
        }
        g gVar2 = gVar;
        bluetoothAdapter.getProfileProxy(context, new i(gVar2, str, bluetoothDevice, bluetoothAdapter, 0), 2);
        bluetoothAdapter.getProfileProxy(context, new i(gVar2, str, bluetoothDevice, bluetoothAdapter, 1), 1);
    }

    public static final void f(BluetoothProfile bluetoothProfile, String str, int i3, a aVar, long j) {
        LinkedList linkedList;
        LinkedHashMap linkedHashMap;
        try {
            List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
            h.f(connectedDevices, "getConnectedDevices(...)");
            if (!connectedDevices.isEmpty()) {
                Iterator<T> it = connectedDevices.iterator();
                while (it.hasNext()) {
                    if (h.b(((BluetoothDevice) it.next()).getAddress(), str)) {
                        a aVar2 = f33532b;
                        if (aVar2 != null && (linkedHashMap = aVar2.f33504d) != null) {
                        }
                        a aVar3 = f33532b;
                        if (aVar3 != null && (linkedList = aVar3.c) != null) {
                            Iterator it2 = linkedList.iterator();
                            while (it2.hasNext()) {
                                ((o) it2.next()).invoke(str, 1, Boolean.FALSE);
                            }
                        }
                        p("profile[" + i3 + "] connected: " + str);
                        aVar.invoke();
                        d(str);
                        return;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (System.currentTimeMillis() - j <= 12000) {
            ((Handler) f33535f.getValue()).postDelayed(new f(bluetoothProfile, str, i3, aVar, j, 1), 500L);
            return;
        }
        p("profile[" + i3 + "] connect timeout: " + str);
        aVar.invoke();
        d(str);
    }

    public static void g(Context context, String mac, Function1 function1) {
        BluetoothDevice remoteDevice;
        h.g(context, "context");
        h.g(mac, "mac");
        BluetoothAdapter bluetoothAdapterI = i(context);
        if (bluetoothAdapterI == null || (remoteDevice = bluetoothAdapterI.getRemoteDevice(mac)) == null) {
            return;
        }
        if (remoteDevice.getBondState() == 10) {
            a aVar = f33532b;
            if (aVar != null) {
                HashMap map = aVar.f33505e;
                if (map.get(mac) == null) {
                    map.put(mac, function1);
                }
            }
            remoteDevice.createBond();
            return;
        }
        a aVar2 = f33532b;
        if ((aVar2 != null ? a.c(aVar2, null, remoteDevice.getBondState(), 1) : 0) == 1) {
            function1.invoke(1);
        }
        String name = remoteDevice.getName();
        String address = remoteDevice.getAddress();
        int bondState = remoteDevice.getBondState();
        StringBuilder sbO = androidx.media3.common.d.o("createBond: device=", name, "(", address, ") bondState:");
        sbO.append(bondState);
        p(sbO.toString());
    }

    public static void h(Context context, String str) {
        Set<BluetoothDevice> bondedDevices;
        h.g(context, "context");
        if (str.length() == 0) {
            return;
        }
        ConcurrentHashMap.KeySetView keySetView = f33537h;
        if (keySetView.contains(str)) {
            p("disconnect ignored, already in progress: ".concat(str));
            return;
        }
        keySetView.add(str);
        BluetoothAdapter bluetoothAdapter = f33534e;
        BluetoothDevice bluetoothDevice = null;
        Object obj = null;
        bluetoothDevice = null;
        if (bluetoothAdapter != null && (bondedDevices = bluetoothAdapter.getBondedDevices()) != null) {
            for (Object obj2 : bondedDevices) {
                if (h.b(((BluetoothDevice) obj2).getAddress(), str)) {
                    obj = obj2;
                    break;
                }
            }
            bluetoothDevice = (BluetoothDevice) obj;
        }
        if (bluetoothDevice == null) {
            keySetView.remove(str);
            return;
        }
        ArrayList arrayList = f33533d;
        arrayList.clear();
        arrayList.add(str);
        q(context);
        BluetoothAdapter bluetoothAdapter2 = f33534e;
        if (bluetoothAdapter2 != null) {
            bluetoothAdapter2.getProfileProxy(context, new j(bluetoothDevice, bluetoothAdapter2, str), 2);
            bluetoothAdapter2.getProfileProxy(context, new J5.c(bluetoothDevice, bluetoothAdapter2, 2), 1);
        }
    }

    public static BluetoothAdapter i(Context context) {
        Object objM708constructorimpl;
        try {
            BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(BluetoothManager.class);
            objM708constructorimpl = Result.m708constructorimpl(bluetoothManager != null ? bluetoothManager.getAdapter() : null);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        return (BluetoothAdapter) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
    }

    public static String j(Context context) {
        String name;
        h.g(context, "context");
        String string = null;
        try {
            name = BluetoothAdapter.getDefaultAdapter().getName();
        } catch (Exception e10) {
            e10.printStackTrace();
            name = null;
        }
        p("getDeviceName1: " + name);
        if (name != null && name.length() != 0) {
            return name;
        }
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_name");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        p("getDeviceName2: " + string);
        return string;
    }

    public static boolean k(Context context, String mac) {
        Object next;
        Object objM708constructorimpl;
        BluetoothDevice remoteDevice;
        h.g(context, "context");
        h.g(mac, "mac");
        Iterator it = c(i(context)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!h.b(((BluetoothDevice) next).getAddress(), mac));
        boolean z10 = false;
        if (((BluetoothDevice) next) == null) {
            return false;
        }
        try {
            BluetoothAdapter bluetoothAdapterI = i(context);
            if (bluetoothAdapterI != null && (remoteDevice = bluetoothAdapterI.getRemoteDevice(mac)) != null && remoteDevice.getBondState() == 12) {
                z10 = true;
            }
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    public static boolean l(Context context, String str, int i3, Function1 function1) {
        BluetoothDevice bluetoothDevice;
        LinkedHashMap linkedHashMap;
        Iterator it = c(i(context)).iterator();
        do {
            if (!it.hasNext()) {
                bluetoothDevice = null;
                break;
            }
            bluetoothDevice = (BluetoothDevice) it.next();
            p("isConnected:" + bluetoothDevice.getName() + "(" + bluetoothDevice.getAddress() + ")");
        } while (!x.n0(bluetoothDevice.getAddress(), str, true));
        if (bluetoothDevice != null) {
            try {
                Object objInvoke = BluetoothDevice.class.getDeclaredMethod("isConnected", null).invoke(bluetoothDevice, null);
                h.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) objInvoke).booleanValue()) {
                    a aVar = f33532b;
                    if (aVar != null && (linkedHashMap = aVar.f33504d) != null) {
                        String address = bluetoothDevice.getAddress();
                        if (address == null) {
                            address = "";
                        }
                    }
                    function1.invoke(Boolean.TRUE);
                    return true;
                }
                if (1 == i3) {
                    function1.invoke(Boolean.FALSE);
                    return false;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                if (1 == i3) {
                    function1.invoke(Boolean.FALSE);
                }
            }
        } else if (1 == i3) {
            function1.invoke(Boolean.FALSE);
            return false;
        }
        return false;
    }

    public static boolean m(Context context, String str) {
        h.g(context, "context");
        a aVar = f33532b;
        if (aVar == null) {
            return l(context, str, 0, new e(8));
        }
        for (Map.Entry entry : aVar.f33504d.entrySet()) {
            p("isConnected find mac is " + entry.getKey() + ", req:" + str);
            if (x.n0((String) entry.getKey(), str, true)) {
                return true;
            }
        }
        if (str == null) {
            str = "";
        }
        p("isConnected find mac: ".concat(str));
        return false;
    }

    public static boolean n(Context context, String str, Function1 function1) {
        h.g(context, "context");
        return l(context, str, 1, new com.facebook.react.defaults.a(function1, 2));
    }

    public static boolean o(Context context) {
        h.g(context, "context");
        BluetoothAdapter bluetoothAdapterI = i(context);
        return bluetoothAdapterI != null && bluetoothAdapterI.isEnabled();
    }

    public static void p(String str) {
        boolean z10 = l.f27667a;
        Log.i(f33531a, str);
    }

    public static void q(Context context) {
        if (c.a(context, "android.permission.BLUETOOTH_SCAN") != 0) {
            return;
        }
        try {
            BluetoothAdapter bluetoothAdapterI = i(context);
            if (bluetoothAdapterI == null || !bluetoothAdapterI.isDiscovering()) {
                return;
            }
            bluetoothAdapterI.cancelDiscovery();
            p("cancelDiscovery before connect");
        } catch (Throwable unused) {
        }
    }
}
