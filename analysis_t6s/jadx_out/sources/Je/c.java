package Je;

import B4.z;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3000a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f3001b = null;
    public static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d f3002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HandlerThread f3003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static b f3004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f3005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f3006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f3007i;
    public static volatile c j;
    public static volatile a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f3008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f3009m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f3010n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f3011o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f3012p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f3013q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f3014r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f3015s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f3016t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f3017u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f3018v;
    public static int w;

    public c() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f3003e = handlerThread;
        handlerThread.start();
        f3004f = new b(f3003e.getLooper());
        Context context = f3001b;
        a aVar = new a();
        aVar.f2999a = context;
        k = aVar;
        try {
            int i3 = f3001b.getPackageManager().getPackageInfo("com.vivo.vms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
        }
    }

    public static String a(c cVar, int i3, int i10, int i11, int i12) {
        cVar.getClass();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i3);
        stringBuffer.append(",");
        stringBuffer.append(i10);
        stringBuffer.append(";");
        stringBuffer.append(i11);
        stringBuffer.append(",");
        stringBuffer.append(i12);
        return stringBuffer.toString();
    }

    public static String b(String str) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class, String.class).invoke(cls, str, "0");
            } catch (Exception e10) {
                Log.e("VMS_SDK_Client", "getProperty: invoke is error" + e10.getMessage());
                return "0";
            }
        } catch (Throwable unused) {
            return "0";
        }
    }

    public static void c(int i3) {
        Message messageObtainMessage = f3004f.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i3);
        if (i3 == 1 || i3 == 2 || i3 == 6) {
            bundle.putString("appid", null);
        }
        messageObtainMessage.setData(bundle);
        f3004f.sendMessage(messageObtainMessage);
    }

    public static boolean d() {
        if (!c) {
            c = "1".equals(b("persist.sys.identifierid.supported")) || "1".equals(b("persist.sys.identifierid"));
        }
        return c;
    }

    public static c e(Context context) {
        if (!d()) {
            return null;
        }
        if (f3001b == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            f3001b = context;
        }
        if (j == null) {
            synchronized (c.class) {
                try {
                    if (j == null) {
                        j = new c();
                        c cVar = j;
                        cVar.getClass();
                        Executors.newScheduledThreadPool(1).scheduleWithFixedDelay(new z(cVar, 5), 600L, 600L, TimeUnit.SECONDS);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public static void f(int i3, String str) {
        if (i3 == 0) {
            if (str == null) {
                f3009m++;
                return;
            } else {
                f3008l++;
                return;
            }
        }
        if (i3 == 1) {
            if (str == null) {
                f3011o++;
                return;
            } else {
                f3010n++;
                return;
            }
        }
        if (i3 == 2) {
            if (str == null) {
                f3013q++;
                return;
            } else {
                f3012p++;
                return;
            }
        }
        switch (i3) {
            case 8:
                if (str != null) {
                    f3014r++;
                } else {
                    f3015s++;
                }
                break;
            case 9:
                if (str != null) {
                    f3016t++;
                } else {
                    f3017u++;
                }
                break;
            case 10:
                if (str != null) {
                    f3018v++;
                } else {
                    w++;
                }
                break;
        }
    }
}
