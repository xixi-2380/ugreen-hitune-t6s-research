package V8;

import D4.t;
import He.d;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import androidx.compose.foundation.text.o;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f5354a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f5355b = Executors.newCachedThreadPool();
    public static final LinkedHashMap c = new LinkedHashMap();

    public static void a(Context context, BluetoothDevice bluetoothDevice, String uuid, boolean z10, Function1 function1, Function1 function2) {
        h.g(context, "context");
        h.g(uuid, "uuid");
        String address = bluetoothDevice.getAddress();
        h.f(address, "getAddress(...)");
        String strD = d(address, uuid);
        boolean z11 = l.f27667a;
        Log.i("BTConnectManager", "getDeviceManager isOta: " + z10);
        LinkedHashMap linkedHashMap = c;
        ExecutorService executorService = f5355b;
        ConcurrentHashMap concurrentHashMap = f5354a;
        if (!z10) {
            if (concurrentHashMap.containsKey(strD)) {
                b bVar = (b) concurrentHashMap.get(strD);
                if (bVar != null) {
                    bVar.a();
                }
                b bVar2 = (b) concurrentHashMap.get(strD);
                if (bVar2 != null) {
                    bVar2.f5357b = null;
                }
                concurrentHashMap.remove(strD);
            }
            h.f(executorService, "executorService");
            concurrentHashMap.put(strD, new b(executorService, new d(context, bluetoothDevice, uuid), linkedHashMap));
        } else if (!concurrentHashMap.containsKey(strD)) {
            h.f(executorService, "executorService");
            concurrentHashMap.put(strD, new b(executorService, new d(context, bluetoothDevice, uuid), linkedHashMap));
        }
        Object obj = concurrentHashMap.get(strD);
        h.d(obj);
        b bVar3 = (b) obj;
        bVar3.f5362h = bVar3.f5356a.submit(new t(2, bVar3, function1, function2));
    }

    public static void b(String str, String uuid) {
        h.g(uuid, "uuid");
        String strD = d(str, uuid);
        ConcurrentHashMap concurrentHashMap = f5354a;
        if (concurrentHashMap.containsKey(strD)) {
            concurrentHashMap.remove(strD);
        } else {
            boolean z10 = l.f27667a;
            Log.i("BTConnectManager", "disconnect failed key not found!");
        }
    }

    public static b c(String str, String str2) {
        return (b) f5354a.get(d(str, str2));
    }

    public static String d(String str, String str2) {
        return o.o(str, "-", str2);
    }
}
