package I5;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.ugreen.common.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f2677a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedList f2678b = new LinkedList();
    public static final HashMap c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f2679d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f2680e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f2681f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f2682g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Function1 f2683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static He.c f2684i;
    public static volatile com.facebook.react.defaults.a j;

    public static void a(int i3, String str) {
        Iterator it = s.e1(f2678b).iterator();
        while (it.hasNext()) {
            try {
                ((Function2) it.next()).invoke(str, Integer.valueOf(i3));
                Result.m708constructorimpl(m.f33901a);
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
        }
    }

    public static void b(com.facebook.react.defaults.a aVar) {
        j = aVar;
        J5.e eVar = J5.d.f2913a;
        Application application = (Application) eVar.f2916b;
        if (application == null) {
            application = null;
        }
        if (application == null) {
            aVar.invoke(Boolean.FALSE);
            return;
        }
        if (f2684i == null) {
            f2684i = new He.c(1);
            IntentFilter intentFilter = new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED");
            if (Build.VERSION.SDK_INT >= 33) {
                application.registerReceiver(f2684i, intentFilter, 4);
            } else {
                application.registerReceiver(f2684i, intentFilter);
            }
        }
        BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) eVar.f2917d;
        aVar.invoke(Boolean.valueOf(bluetoothAdapter != null && bluetoothAdapter.isEnabled()));
    }

    public static boolean c(String mac) {
        kotlin.jvm.internal.h.g(mac, "mac");
        return kotlin.jvm.internal.h.b(f2679d.get(e(mac)), Boolean.TRUE);
    }

    public static void d(String mac, boolean z10) {
        kotlin.jvm.internal.h.g(mac, "mac");
        f("UgBleLink mac:" + mac + ", enabled:" + z10);
        f2679d.put(e(mac), Boolean.valueOf(z10));
    }

    public static String e(String str) {
        Locale US = Locale.US;
        kotlin.jvm.internal.h.f(US, "US");
        String upperCase = str.toUpperCase(US);
        kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static void f(String str) {
        boolean z10 = l.f27667a;
        D0.c.B("UgBleLink ", str, "UgBleLink");
    }
}
