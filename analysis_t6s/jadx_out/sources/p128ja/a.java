package p128ja;

import D0.c;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.common.d;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;
import p051dc.o;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f33503b = new ArrayList();
    public final LinkedList c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f33504d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f33505e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f33506f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedList f33507g = new LinkedList();

    public static boolean b(Context context, BluetoothDevice bluetoothDevice) {
        String name;
        String address;
        ArrayList arrayList = com.ugreen.common.a.f27545f;
        String str = "";
        if (bluetoothDevice == null || (name = bluetoothDevice.getName()) == null) {
            name = "";
        }
        if (arrayList.contains(name)) {
            return false;
        }
        String str2 = k.f33531a;
        if (bluetoothDevice != null && (address = bluetoothDevice.getAddress()) != null) {
            str = address;
        }
        return !k.k(context, str);
    }

    public static int c(a aVar, Intent intent, int i3, int i10) {
        if ((i10 & 1) != 0) {
            intent = null;
        }
        if ((i10 & 2) != 0) {
            i3 = 10;
        }
        aVar.getClass();
        if (intent != null) {
            i3 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
        }
        String strB = B.b(i3, "配对状态改变 bondState: ");
        boolean z10 = l.f27667a;
        Log.i("BTBroadcastReceiver", strB);
        switch (i3) {
            case 10:
                return 0;
            case 11:
                return 2;
            case 12:
                return 1;
            default:
                return i3;
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, String str, Context context) {
        String address;
        if (bluetoothDevice == null || (address = bluetoothDevice.getAddress()) == null) {
            return;
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((o) it.next()).invoke(address, Integer.valueOf(i3), Boolean.FALSE);
            StringBuilder sbQ = c.q("connectStateChanged 更新连接状态 name: ", i3, bluetoothDevice.getName(), ", newState: ", ", device: ");
            sbQ.append(bluetoothDevice);
            String string = sbQ.toString();
            boolean z10 = l.f27667a;
            Log.i("BTBroadcastReceiver", string);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i3;
        String address;
        String address2;
        String name;
        String address3;
        String address4;
        String address5;
        h.g(context, "context");
        h.g(intent, "intent");
        int i10 = Build.VERSION.SDK_INT;
        BluetoothDevice bluetoothDevice = i10 >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        String strH = d.h("接到广播 onReceive: ", intent.getAction(), ", device mac: ", bluetoothDevice != null ? bluetoothDevice.getAddress() : null);
        boolean z10 = l.f27667a;
        Log.i("BTBroadcastReceiver", strH);
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            ArrayList arrayList = this.f33503b;
            LinkedHashMap linkedHashMap = this.f33504d;
            switch (iHashCode) {
                case -1780914469:
                    if (action.equals("android.bluetooth.adapter.action.DISCOVERY_FINISHED") && this.f33502a != 0) {
                        this.f33502a = 0;
                    }
                    break;
                case -1530327060:
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1)) {
                            case 10:
                                i3 = 0;
                                break;
                            case 11:
                                i3 = 3;
                                break;
                            case 12:
                                i3 = 1;
                                break;
                            case 13:
                                i3 = 2;
                                break;
                            default:
                                i3 = -1;
                                break;
                        }
                        if (i3 == 0) {
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                Iterator it = this.c.iterator();
                                while (it.hasNext()) {
                                    ((o) it.next()).invoke(entry.getKey(), 0, Boolean.FALSE);
                                    boolean z11 = l.f27667a;
                                    Log.i("BTBroadcastReceiver", "stateChanged 关闭蓝牙...");
                                }
                            }
                            linkedHashMap.clear();
                        }
                        Iterator it2 = this.f33507g.iterator();
                        while (it2.hasNext()) {
                            ((Function1) it2.next()).invoke(Integer.valueOf(i3));
                        }
                        break;
                    }
                    break;
                case -301431627:
                    if (action.equals("android.bluetooth.device.action.ACL_CONNECTED") && !b(context, bluetoothDevice)) {
                        if (bluetoothDevice == null || (address = bluetoothDevice.getAddress()) == null) {
                            address = "";
                        }
                        linkedHashMap.put(address, 1);
                        a(bluetoothDevice, 1, "ACTION_ACL_CONNECTED", context);
                    }
                    break;
                case 6759640:
                    if (action.equals("android.bluetooth.adapter.action.DISCOVERY_STARTED")) {
                        arrayList.clear();
                        if (1 != this.f33502a) {
                            this.f33502a = 1;
                        }
                        break;
                    }
                    break;
                case 1123270207:
                    if (action.equals("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED")) {
                        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", -1);
                        if (intExtra == 0) {
                            n.c(linkedHashMap).remove(bluetoothDevice != null ? bluetoothDevice.getAddress() : null);
                            a(bluetoothDevice, 0, "ACTION_CONNECTION_STATE_CHANGED", context);
                        } else if (intExtra == 2 && !b(context, bluetoothDevice)) {
                            if (bluetoothDevice == null || (address2 = bluetoothDevice.getAddress()) == null) {
                                address2 = "";
                            }
                            linkedHashMap.put(address2, 1);
                            a(bluetoothDevice, 1, "ACTION_CONNECTION_STATE_CHANGED", context);
                        }
                        break;
                    }
                    break;
                case 1167529923:
                    if (action.equals("android.bluetooth.device.action.FOUND")) {
                        if (2 != this.f33502a) {
                            this.f33502a = 2;
                        }
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            extras.getShort("android.bluetooth.device.extra.RSSI", (short) -120);
                        }
                        if (bluetoothDevice != null && (name = bluetoothDevice.getName()) != null && name.length() > 0) {
                            arrayList.add(bluetoothDevice);
                            break;
                        }
                    }
                    break;
                case 1821585647:
                    if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                        n.c(linkedHashMap).remove(bluetoothDevice != null ? bluetoothDevice.getAddress() : null);
                        a(bluetoothDevice, 0, "ACTION_ACL_DISCONNECTED", context);
                        break;
                    }
                    break;
                case 2116862345:
                    if (action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                        int iC = c(this, intent, 0, 2);
                        HashMap map = this.f33506f;
                        if (iC == 1) {
                            Function1 function1 = (Function1) this.f33505e.get(bluetoothDevice != null ? bluetoothDevice.getAddress() : null);
                            if (function1 != null) {
                                function1.invoke(1);
                            }
                            BluetoothDevice bluetoothDevice2 = i10 >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            if (bluetoothDevice == null || (address4 = bluetoothDevice.getAddress()) == null) {
                                address4 = "";
                            }
                            map.put(address4, bluetoothDevice2);
                            if (bluetoothDevice == null || (address5 = bluetoothDevice.getAddress()) == null) {
                                address5 = "";
                            }
                            linkedHashMap.put(address5, 1);
                            a(bluetoothDevice, 1, "ACTION_ACL_CONNECTED", context);
                        } else {
                            if (bluetoothDevice == null || (address3 = bluetoothDevice.getAddress()) == null) {
                                address3 = "";
                            }
                            map.remove(address3);
                        }
                        break;
                    }
                    break;
            }
        }
    }
}
