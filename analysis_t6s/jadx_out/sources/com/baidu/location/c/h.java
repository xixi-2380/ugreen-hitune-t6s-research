package com.baidu.location.c;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.baidu.location.BDLocation;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f16521a = "http://ofloc.map.baidu.com/offline_loc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f16522b;
    private static volatile h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Object f16523d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f16524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f16525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.baidu.location.c.c f16526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l f16527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f16528i;
    private ExecutorService j = null;

    public enum a {
        NEED_TO_LOG,
        NO_NEED_TO_LOG
    }

    public enum b {
        IS_MIX_MODE,
        IS_NOT_MIX_MODE
    }

    public enum c {
        NETWORK_UNKNOWN,
        NETWORK_WIFI,
        NETWORK_2G,
        NETWORK_3G,
        NETWORK_4G
    }

    private h() {
        File file;
        File file2 = null;
        try {
            file = new File(f16522b.getFilesDir(), "ofld");
            try {
                if (!file.exists()) {
                    file.mkdir();
                }
            } catch (Exception unused) {
                file2 = file;
                file = file2;
            }
        } catch (Exception unused2) {
        }
        this.f16524e = file;
        com.baidu.location.c.c cVar = new com.baidu.location.c.c(this);
        this.f16526g = cVar;
        this.f16525f = new k(cVar.a());
        f fVar = new f(this, cVar.a());
        this.f16528i = fVar;
        this.f16527h = new l(this, cVar.a(), fVar.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri c(String str) {
        return Uri.parse("content://" + str + "/");
    }

    private void q() {
        this.f16528i.g();
    }

    private boolean r() {
        String packageName = f16522b.getPackageName();
        ProviderInfo providerInfoResolveContentProvider = null;
        for (String str : this.f16528i.o()) {
            try {
                providerInfoResolveContentProvider = f16522b.getPackageManager().resolveContentProvider(str, 0);
            } catch (Exception unused) {
                providerInfoResolveContentProvider = null;
            }
            if (providerInfoResolveContentProvider != null) {
                break;
            }
        }
        return providerInfoResolveContentProvider == null || packageName.equals(providerInfoResolveContentProvider.packageName);
    }

    public long a(String str) {
        return this.f16528i.a(str);
    }

    public Context b() {
        return f16522b;
    }

    public boolean d() {
        return this.f16528i.h();
    }

    public boolean e() {
        return this.f16528i.i();
    }

    public boolean f() {
        return this.f16528i.j();
    }

    public boolean g() {
        return this.f16528i.k();
    }

    public boolean h() {
        return this.f16528i.m();
    }

    public void i() {
        if (com.baidu.location.e.o.b()) {
            return;
        }
        this.f16525f.a();
    }

    public k j() {
        return this.f16525f;
    }

    public l k() {
        return this.f16527h;
    }

    public f l() {
        return this.f16528i;
    }

    public void m() {
        if (!r() || com.baidu.location.e.o.b()) {
            return;
        }
        this.f16526g.b();
    }

    public double o() {
        NetworkInfo activeNetworkInfo;
        c cVar;
        try {
            activeNetworkInfo = ((ConnectivityManager) f16522b.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            th.printStackTrace();
            activeNetworkInfo = null;
        }
        c cVar2 = c.NETWORK_UNKNOWN;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            cVar = cVar2;
        } else {
            cVar = activeNetworkInfo.getType() == 1 ? c.NETWORK_WIFI : cVar2;
            if (activeNetworkInfo.getType() == 0) {
                int subtype = activeNetworkInfo.getSubtype();
                if (subtype == 1 || subtype == 2 || subtype == 4 || subtype == 7 || subtype == 11) {
                    cVar = c.NETWORK_2G;
                } else if (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) {
                    cVar = c.NETWORK_3G;
                } else if (subtype == 13) {
                    cVar = c.NETWORK_4G;
                }
            }
        }
        if (cVar == cVar2) {
            return this.f16528i.b();
        }
        if (cVar == c.NETWORK_WIFI) {
            return this.f16528i.c();
        }
        if (cVar == c.NETWORK_2G) {
            return this.f16528i.d();
        }
        if (cVar == c.NETWORK_3G) {
            return this.f16528i.e();
        }
        if (cVar == c.NETWORK_4G) {
            return this.f16528i.f();
        }
        return 0.0d;
    }

    public BDLocation a(com.baidu.location.d.a aVar, com.baidu.location.d.l lVar, BDLocation bDLocation, b bVar, a aVar2) {
        String strD;
        int iA;
        if (bVar == b.IS_MIX_MODE) {
            iA = this.f16528i.a();
            strD = com.baidu.location.e.b.a().d() + "&mixMode=1";
        } else {
            strD = com.baidu.location.e.b.a().d();
            iA = 0;
        }
        String[] strArrA = j.a(aVar, lVar, bDLocation, strD, (aVar2 == a.NEED_TO_LOG ? Boolean.TRUE : Boolean.FALSE).booleanValue(), iA);
        if (strArrA.length <= 0) {
            return null;
        }
        BDLocation bDLocationA = a(strArrA);
        if (bDLocationA != null) {
            bDLocationA.getLocType();
        }
        return bDLocationA;
    }

    public File c() {
        return this.f16524e;
    }

    private BDLocation a(String[] strArr) {
        new BDLocation();
        if (this.j == null) {
            this.j = Executors.newSingleThreadExecutor();
        }
        FutureTask futureTask = (FutureTask) this.j.submit(new i(this, strArr));
        try {
            return (BDLocation) futureTask.get(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            futureTask.cancel(true);
            return null;
        }
    }

    public static h a() {
        h hVar;
        synchronized (f16523d) {
            try {
                if (c == null) {
                    if (f16522b == null) {
                        a(com.baidu.location.f.getServiceContext());
                    }
                    c = new h();
                }
                c.q();
                hVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public static void a(Context context) {
        if (f16522b == null) {
            f16522b = context;
            com.baidu.location.e.b.a().a(f16522b);
        }
    }

    public void n() {
    }
}
