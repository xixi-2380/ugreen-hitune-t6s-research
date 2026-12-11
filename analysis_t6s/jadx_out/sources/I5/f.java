package I5;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jmesh.blebase.exception.BleException;
import com.jmesh.blebase.exception.OtherException;
import com.jmesh.blebase.utils.BleLruHashMap;
import com.ugreen.common.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f2672a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f2673b = new HashMap();
    public static final b c = new b();

    public static void a(String str, L5.b bVar) {
        com.jmesh.blebase.bluetooth.c cVar;
        HashMap map = f2673b;
        g("调用 ble 连接 mac: ".concat(str));
        HashMap map2 = f2672a;
        Object obj = map2.get(str);
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.h.b(obj, bool)) {
            g("当前正在连接或已经连接成功，过滤...");
            map.put(str, bVar);
            return;
        }
        map2.put(str, bool);
        map.put(str, bVar);
        g("开始 ble 连接...");
        d(str, 0, null, 0, null, null, 124);
        J5.e eVar = J5.d.f2913a;
        b bVar2 = c;
        eVar.getClass();
        N5.b bVar3 = new N5.b(((BluetoothAdapter) eVar.f2917d).getRemoteDevice(str.toUpperCase()), 0, null, 0L);
        if (bVar2 == null) {
            eVar.getClass();
            throw new IllegalArgumentException("BleGattCallback can not be Null!");
        }
        if (!eVar.b()) {
            Log.e("e", "Bluetooth not enable!");
            bVar2.a(bVar3, new OtherException("Bluetooth not enable!"));
            return;
        }
        if (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper()) {
            Log.w("e", "Be careful: currentThread is not MainThread!");
        }
        if (bVar3.f3748a == null) {
            bVar2.a(bVar3, new OtherException("Not Found Device Exception Occurred!"));
            return;
        }
        y yVar = (y) eVar.f2918e;
        synchronized (yVar) {
            cVar = new com.jmesh.blebase.bluetooth.c(bVar3);
            if (!((HashMap) yVar.c).containsKey(cVar.f())) {
                ((HashMap) yVar.c).put(cVar.f(), cVar);
            }
        }
        ((p192p2.d) eVar.c).getClass();
        cVar.c(bVar3, bVar2, 30000L);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    public static void b(String mac) {
        boolean z10;
        kotlin.jvm.internal.h.g(mac, "mac");
        g("disconnect mac: ".concat(mac));
        f2672a.remove(mac);
        f2673b.remove(mac);
        J5.e eVar = J5.d.f2913a;
        N5.b bVarA = eVar.a(mac);
        y yVar = (y) eVar.f2918e;
        if (yVar != null) {
            synchronized (yVar) {
                synchronized (yVar) {
                    if (bVarA == null) {
                        z10 = false;
                    } else if (((BleLruHashMap) yVar.f19568b).containsKey(Integer.valueOf(bVarA.f3751e))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            if (z10) {
                yVar.s(bVarA).d();
            }
        }
    }

    public static void c(String str, int i3, N5.b bVar, int i10, BluetoothGatt bluetoothGatt, BleException bleException, boolean z10) {
        for (Map.Entry entry : f2673b.entrySet()) {
            if (kotlin.jvm.internal.h.b(entry.getKey(), str)) {
                if (i3 == 0) {
                    ((L5.b) entry.getValue()).d();
                    return;
                }
                if (i3 == 1) {
                    ((L5.b) entry.getValue()).b(i10, bVar, bluetoothGatt);
                    return;
                } else if (i3 == 2) {
                    ((L5.b) entry.getValue()).c(z10, bVar, bluetoothGatt, i10);
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    ((L5.b) entry.getValue()).a(bVar, bleException);
                    return;
                }
            }
        }
    }

    public static /* synthetic */ void d(String str, int i3, N5.b bVar, int i10, BluetoothGatt bluetoothGatt, BleException bleException, int i11) {
        if ((i11 & 4) != 0) {
            bVar = null;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        if ((i11 & 16) != 0) {
            bluetoothGatt = null;
        }
        if ((i11 & 32) != 0) {
            bleException = null;
        }
        c(str, i3, bVar, i10, bluetoothGatt, bleException, false);
    }

    public static boolean e(String mac) {
        ArrayList arrayList;
        ArrayList<N5.b> arrayList2;
        kotlin.jvm.internal.h.g(mac, "mac");
        g("isConnect mac: ".concat(mac));
        y yVar = (y) J5.d.f2913a.f2918e;
        if (yVar == null) {
            arrayList2 = null;
        } else {
            synchronized (yVar) {
                yVar.B();
                arrayList = new ArrayList();
                for (com.jmesh.blebase.bluetooth.c cVar : yVar.t()) {
                    if (cVar != null) {
                        arrayList.add(cVar.f23599i);
                    }
                }
            }
            arrayList2 = arrayList;
        }
        for (N5.b bVar : arrayList2) {
            if (bVar != null && bVar.a().equals(mac)) {
                return true;
            }
        }
        return false;
    }

    public static void f(String mac, String serviceId, String notifyId, Function1 function1, p pVar) {
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(notifyId, "notifyId");
        g("setBLENotify 设置 ble notify 通道...");
        J5.e eVar = J5.d.f2913a;
        N5.b bVarA = eVar.a(mac);
        c cVar = new c(function1, pVar, mac, serviceId);
        com.jmesh.blebase.bluetooth.c cVarS = ((y) eVar.f2918e).s(bVarA);
        if (cVarS == null) {
            cVar.c(new OtherException("This device not connect!"));
            return;
        }
        I2.b bVarG = cVarS.g();
        bVarG.i(serviceId, notifyId);
        BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) bVarG.c;
        if (bluetoothGattCharacteristic == null || (bluetoothGattCharacteristic.getProperties() | 16) <= 0) {
            cVar.c(new OtherException("this characteristic not support notify!"));
            return;
        }
        bVarG.b();
        cVar.f3200b = notifyId;
        cVar.f3201d = (com.jmesh.blebase.bluetooth.d) bVarG.f2616e;
        com.jmesh.blebase.bluetooth.c cVar2 = (com.jmesh.blebase.bluetooth.c) bVarG.f2615d;
        synchronized (cVar2) {
            cVar2.c.put(notifyId, cVar);
        }
        com.jmesh.blebase.bluetooth.d dVar = (com.jmesh.blebase.bluetooth.d) bVarG.f2616e;
        dVar.sendMessageDelayed(dVar.obtainMessage(17, cVar), 5000);
        bVarG.d((BluetoothGatt) bVarG.f2613a, (BluetoothGattCharacteristic) bVarG.c, true, cVar);
    }

    public static void g(String str) {
        boolean z10 = l.f27667a;
        D0.c.B("BleManagerUtil ", str, "BleManagerUtil");
    }

    public static boolean h(String mac, String serviceId, String notifyId) {
        com.jmesh.blebase.bluetooth.c cVarS;
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(notifyId, "notifyId");
        J5.e eVar = J5.d.f2913a;
        N5.b bVarA = eVar.a(mac);
        boolean zD = false;
        if (bVarA == null || (cVarS = ((y) eVar.f2918e).s(bVarA)) == null) {
            return false;
        }
        I2.b bVarG = cVarS.g();
        bVarG.i(serviceId, notifyId);
        BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) bVarG.c;
        if (bluetoothGattCharacteristic != null && (bluetoothGattCharacteristic.getProperties() | 16) > 0) {
            zD = bVarG.d((BluetoothGatt) bVarG.f2613a, (BluetoothGattCharacteristic) bVarG.c, false, null);
        }
        if (!zD) {
            return zD;
        }
        synchronized (cVarS) {
            if (cVarS.c.containsKey(notifyId)) {
                cVarS.c.remove(notifyId);
            }
        }
        return zD;
    }

    public static void i(String mac, String serviceId, String writeId, byte[] bytes, Function1 function1) {
        byte[] bArr;
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(writeId, "writeId");
        kotlin.jvm.internal.h.g(bytes, "bytes");
        g("writeChar 发送指令...");
        J5.e eVar = J5.d.f2913a;
        N5.b bVarA = eVar.a(mac);
        e eVar2 = new e(function1, 0);
        com.jmesh.blebase.bluetooth.c cVarS = ((y) eVar.f2918e).s(bVarA);
        if (cVarS == null) {
            eVar2.c(new OtherException("This device not connect!"));
            return;
        }
        if (bytes.length <= eVar.f2915a) {
            I2.b bVarG = cVarS.g();
            bVarG.i(serviceId, writeId);
            bVarG.j(bytes, eVar2, writeId);
            return;
        }
        J5.e eVar3 = new J5.e();
        HandlerThread handlerThread = new HandlerThread("splitWriter");
        eVar3.f2916b = handlerThread;
        handlerThread.start();
        eVar3.c = new com.jmesh.blebase.bluetooth.b(eVar3, handlerThread.getLooper(), 1);
        eVar3.f2917d = cVarS;
        eVar3.f2918e = serviceId;
        eVar3.f2919f = writeId;
        eVar3.f2920g = eVar2;
        Log.w("e", "Be careful: split count beyond 20! Ensure MTU higher than 23!");
        LinkedList linkedList = new LinkedList();
        int i3 = 0;
        do {
            int length = bytes.length - i3;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bytes, i3, bArr2, 0, bytes.length - i3);
            if (length <= 256) {
                bArr = new byte[length];
                System.arraycopy(bArr2, 0, bArr, 0, length);
                i3 += length;
            } else {
                byte[] bArr3 = new byte[256];
                System.arraycopy(bytes, i3, bArr3, 0, 256);
                i3 += 256;
                bArr = bArr3;
            }
            linkedList.offer(bArr);
        } while (i3 < bytes.length);
        eVar3.f2921h = linkedList;
        eVar3.f2915a = linkedList.size();
        eVar3.e();
    }
}
