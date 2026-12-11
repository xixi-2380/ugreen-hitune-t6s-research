package p128ja;

import D1.e;
import W8.a;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.iot.ui.fragment.datamanager.j;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;
import p095h3.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f33566a = d.b(new j(24));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f33567b;
    public static a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static e f33568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f33569e;

    public static void a() {
        a aVar = c;
        if (aVar != null) {
            boolean z10 = l.f27667a;
            Log.i("OtaUtil", "取消 ota 升级");
            f33569e = true;
            e eVar = f33568d;
            if (eVar != null) {
                eVar.f802d = null;
                eVar.f803e = null;
                Log.i("OtaUtil", "clear otaImp callback");
            }
            aVar.c();
        }
        c = null;
    }

    public static void b(Context context, String mac, int i3, String str, String str2, String md5, String str3, Function1 function1, Function1 function2) {
        Object next;
        h.g(context, "context");
        h.g(mac, "mac");
        h.g(md5, "md5");
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService(BluetoothManager.class)).getAdapter();
        h.f(adapter, "getAdapter(...)");
        Set<BluetoothDevice> bondedDevices = adapter.getBondedDevices();
        h.f(bondedDevices, "getBondedDevices(...)");
        Iterator<T> it = bondedDevices.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!h.b(((BluetoothDevice) next).getAddress(), mac));
        BluetoothDevice bluetoothDevice = (BluetoothDevice) next;
        if (bluetoothDevice != null) {
            V8.a.a(context, bluetoothDevice, str, true, new l(bluetoothDevice, i3, context, str2, md5, str3, function1, function2), new m(i3, bluetoothDevice, context, str, str2, md5, str3, function1, function2, new Ref$IntRef()));
        }
    }
}
