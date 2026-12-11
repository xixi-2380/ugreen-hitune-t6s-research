package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class aa {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final Map<String, String> f26365W = new HashMap();
    private static aa aq = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f26369D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f26370E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f26371F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f26372G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f26373H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f26375J;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final SharedPreferences f26380O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final SharedPreferences f26381P;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final Context f26387X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private String f26388Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private String f26389Z;
    private String aa;
    private String aj;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26396e;
    public final String k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f26404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f26406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f26407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f26408s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public List<String> f26411v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26397f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26398g = "com.tencent.bugly";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f26399h = "4.1.9.3";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f26400i = "";

    @Deprecated
    public final String j = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f26401l = "unknown";

    /* JADX INFO: renamed from: ab, reason: collision with root package name */
    private String f26391ab = "unknown";
    private String ac = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f26402m = 0;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private String f26392ad = null;

    /* JADX INFO: renamed from: ae, reason: collision with root package name */
    private long f26393ae = -1;
    private long af = -1;
    private long ag = -1;
    private String ah = null;
    private String ai = null;
    private Map<String, PlugInBean> ak = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26403n = false;
    private String al = null;
    private Boolean am = null;
    private String an = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f26409t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f26410u = null;
    private Map<String, PlugInBean> ao = null;
    private Map<String, PlugInBean> ap = null;
    public int w = -1;
    public int x = -1;
    private final Map<String, String> ar = new HashMap();
    private final Map<String, String> as = new HashMap();
    private final Map<String, String> at = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f26412y = "unknown";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f26413z = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f26366A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f26367B = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f26368C = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f26374I = false;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public HashMap<String, String> f26376K = new HashMap<>();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public List<String> f26377L = new ArrayList();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f26378M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public InterfaceC1423q f26379N = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f26382Q = true;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f26383R = true;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f26384S = false;
    private final Object au = new Object();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Object f26385T = new Object();
    private final Object av = new Object();
    private final Object aw = new Object();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Object f26386U = new Object();
    public final Object V = new Object();
    private final Object ax = new Object();
    private final List<Integer> ay = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26390a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f26394b = 1;

    private aa(Context context) {
        this.aj = null;
        this.f26404o = null;
        this.f26406q = null;
        this.f26407r = null;
        this.f26408s = null;
        this.f26411v = null;
        this.f26369D = false;
        this.f26370E = null;
        this.f26371F = null;
        this.f26372G = null;
        this.f26373H = "";
        this.f26375J = false;
        this.f26387X = ap.a(context);
        PackageInfo packageInfoB = C1431z.b(context);
        if (packageInfoB != null) {
            try {
                String str = packageInfoB.versionName;
                this.f26404o = str;
                this.f26370E = str;
                this.f26371F = Integer.toString(packageInfoB.versionCode);
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        this.c = C1431z.a(context);
        this.f26395d = C1431z.a(Process.myPid());
        this.f26406q = C1431z.c(context);
        this.k = "Android " + ab.b() + ",level " + ab.c();
        Map<String, String> mapD = C1431z.d(context);
        if (mapD != null) {
            try {
                this.f26411v = C1431z.a(mapD);
                String str2 = mapD.get("BUGLY_APPID");
                if (str2 != null) {
                    this.f26407r = str2;
                    b("APP_ID", str2);
                }
                String str3 = mapD.get("BUGLY_APP_VERSION");
                if (str3 != null) {
                    this.f26404o = str3;
                }
                String str4 = mapD.get("BUGLY_APP_CHANNEL");
                if (str4 != null) {
                    this.f26408s = str4;
                }
                String str5 = mapD.get("BUGLY_ENABLE_DEBUG");
                if (str5 != null) {
                    this.f26369D = str5.equalsIgnoreCase("true");
                }
                String str6 = mapD.get("com.tencent.rdm.uuid");
                if (str6 != null) {
                    this.f26372G = str6;
                }
                String str7 = mapD.get("BUGLY_APP_BUILD_NO");
                if (!TextUtils.isEmpty(str7)) {
                    this.f26405p = Integer.parseInt(str7);
                }
                String str8 = mapD.get("BUGLY_AREA");
                if (str8 != null) {
                    this.f26373H = str8;
                }
            } catch (Throwable th2) {
                if (!al.a(th2)) {
                    th2.printStackTrace();
                }
            }
        }
        try {
            if (!context.getDatabasePath("bugly_db_").exists()) {
                this.f26375J = true;
                al.c("App is first time to be installed on the device.", new Object[0]);
            }
        } catch (Throwable th3) {
            if (C1422p.c) {
                th3.printStackTrace();
            }
        }
        this.f26380O = ap.a("BUGLY_COMMON_VALUES", context);
        this.f26381P = ap.a("BUGLY_RESERVED_VALUES", context);
        this.aj = ab.a(context);
        E();
        al.c("com info create end", new Object[0]);
    }

    public static int B() {
        return ab.c();
    }

    @Deprecated
    public static boolean C() {
        al.a("Detect if the emulator is unavailable", new Object[0]);
        return false;
    }

    @Deprecated
    public static boolean D() {
        al.a("Detect if the device hook is unavailable", new Object[0]);
        return false;
    }

    private void E() {
        try {
            for (Map.Entry<String, ?> entry : this.f26381P.getAll().entrySet()) {
                al.c("put reserved request data from sp, key:%s value:%s", entry.getKey(), entry.getValue());
                a(entry.getKey(), entry.getValue().toString(), false);
            }
            for (Map.Entry<String, String> entry2 : f26365W.entrySet()) {
                al.c("put reserved request data from cache, key:%s value:%s", entry2.getKey(), entry2.getValue());
                a(entry2.getKey(), entry2.getValue(), true);
            }
            f26365W.clear();
        } catch (Throwable th) {
            al.b(th);
        }
    }

    private String F() {
        if (TextUtils.isEmpty(this.f26392ad)) {
            this.f26392ad = ap.d("androidid", null);
        }
        return this.f26392ad;
    }

    private static String G() {
        String string = UUID.randomUUID().toString();
        return !ap.b(string) ? string.replaceAll("-", "") : string;
    }

    public static synchronized aa b() {
        return aq;
    }

    @Deprecated
    public static String n() {
        return "";
    }

    public final synchronized Map<String, PlugInBean> A() {
        Map<String, PlugInBean> map;
        map = this.ao;
        Map<String, PlugInBean> map2 = this.ap;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    public final boolean a() {
        boolean z10 = this.ay.size() > 0;
        al.c("isAppForeground:%s", Boolean.valueOf(z10));
        return z10;
    }

    public final void c() {
        synchronized (this.au) {
            this.f26388Y = UUID.randomUUID().toString();
        }
    }

    public final String d() {
        String str;
        synchronized (this.au) {
            try {
                if (this.f26388Y == null) {
                    c();
                }
                str = this.f26388Y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final String e() {
        return !ap.b(this.f26396e) ? this.f26396e : this.f26407r;
    }

    public final String f() {
        String str;
        synchronized (this.V) {
            str = this.f26401l;
        }
        return str;
    }

    public final String g() {
        String str = this.aa;
        if (str != null) {
            return str;
        }
        String strD = ap.d("deviceId", null);
        this.aa = strD;
        if (strD != null) {
            return strD;
        }
        String strF = F();
        this.aa = strF;
        if (TextUtils.isEmpty(strF)) {
            this.aa = G();
        }
        String str2 = this.aa;
        if (str2 == null) {
            return "";
        }
        ap.c("deviceId", str2);
        return this.aa;
    }

    public final synchronized String h() {
        String str = this.f26389Z;
        if (str != null) {
            return str;
        }
        String strD = ap.d("deviceModel", null);
        this.f26389Z = strD;
        if (strD != null) {
            al.c("collect device model from sp:%s", strD);
            return this.f26389Z;
        }
        if (!this.f26403n) {
            al.c("not allow collect device model", new Object[0]);
            return "fail";
        }
        String strA = ab.a();
        this.f26389Z = strA;
        al.c("collect device model:%s", strA);
        ap.c("deviceModel", this.f26389Z);
        return this.f26389Z;
    }

    public final synchronized String i() {
        return this.ac;
    }

    public final long j() {
        if (this.f26393ae <= 0) {
            this.f26393ae = ab.e();
        }
        return this.f26393ae;
    }

    public final long k() {
        if (this.af <= 0) {
            this.af = ab.i();
        }
        return this.af;
    }

    public final long l() {
        if (this.ag <= 0) {
            this.ag = ab.k();
        }
        return this.ag;
    }

    public final String m() {
        if (!TextUtils.isEmpty(this.ai)) {
            al.c("get cpu type from so:%s", this.ai);
            return this.ai;
        }
        if (TextUtils.isEmpty(this.aj)) {
            return "unknown";
        }
        al.c("get cpu type from lib dir:%s", this.aj);
        return this.aj;
    }

    public final String o() {
        try {
            Map<String, ?> all = this.f26387X.getSharedPreferences("BuglySdkInfos", 0).getAll();
            if (!all.isEmpty()) {
                synchronized (this.f26385T) {
                    try {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            try {
                                this.f26376K.put(entry.getKey(), entry.getValue().toString());
                            } catch (Throwable th) {
                                al.a(th);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            al.a(th3);
        }
        if (this.f26376K.isEmpty()) {
            al.c("SDK_INFO is empty", new Object[0]);
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry2 : this.f26376K.entrySet()) {
            sb2.append("[");
            sb2.append(entry2.getKey());
            sb2.append(",");
            sb2.append(entry2.getValue());
            sb2.append("] ");
        }
        al.c("SDK_INFO = %s", sb2.toString());
        b("SDK_INFO", sb2.toString());
        return sb2.toString();
    }

    public final synchronized Map<String, PlugInBean> p() {
        Map<String, PlugInBean> map = this.ak;
        if (map != null && map.size() > 0) {
            HashMap map2 = new HashMap(this.ak.size());
            map2.putAll(this.ak);
            return map2;
        }
        return null;
    }

    public final String q() {
        if (this.al == null) {
            this.al = ab.m();
        }
        return this.al;
    }

    public final Boolean r() {
        if (this.am == null) {
            this.am = Boolean.valueOf(ab.q());
        }
        return this.am;
    }

    public final String s() {
        if (this.an == null) {
            String str = ab.n();
            this.an = str;
            al.a("ROM ID: %s", str);
        }
        return this.an;
    }

    public final Map<String, String> t() {
        synchronized (this.av) {
            try {
                if (this.ar.size() <= 0) {
                    return null;
                }
                return new HashMap(this.ar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u() {
        synchronized (this.av) {
            this.ar.clear();
        }
    }

    public final int v() {
        int size;
        synchronized (this.av) {
            size = this.ar.size();
        }
        return size;
    }

    public final Set<String> w() {
        Set<String> setKeySet;
        synchronized (this.av) {
            setKeySet = this.ar.keySet();
        }
        return setKeySet;
    }

    public final Map<String, String> x() {
        synchronized (this.ax) {
            try {
                if (this.as.size() <= 0) {
                    return null;
                }
                return new HashMap(this.as);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Map<String, String> y() {
        synchronized (this.aw) {
            try {
                if (this.at.size() <= 0) {
                    return null;
                }
                return new HashMap(this.at);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int z() {
        int i3;
        synchronized (this.f26386U) {
            i3 = this.w;
        }
        return i3;
    }

    public final void b(String str) {
        al.a("change deviceModel，old:%s new:%s", this.f26389Z, str);
        this.f26389Z = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ap.c("deviceModel", str);
    }

    public final void a(int i3, boolean z10) {
        al.c("setActivityForeState, hash:%s isFore:%s", Integer.valueOf(i3), Boolean.valueOf(z10));
        if (z10) {
            this.ay.add(Integer.valueOf(i3));
        } else {
            this.ay.remove(Integer.valueOf(i3));
            this.ay.remove((Object) 0);
        }
        InterfaceC1423q interfaceC1423q = this.f26379N;
        if (interfaceC1423q != null) {
            interfaceC1423q.setNativeIsAppForeground(this.ay.size() > 0);
        }
    }

    public final synchronized void c(String str) {
        this.f26391ab = String.valueOf(str);
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.ai = str.trim();
    }

    public final String f(String str) {
        String strRemove;
        if (ap.b(str)) {
            al.d("key should not be empty %s", String.valueOf(str));
            return null;
        }
        synchronized (this.av) {
            strRemove = this.ar.remove(str);
        }
        return strRemove;
    }

    public final void b(String str, String str2) {
        if (!ap.b(str) && !ap.b(str2)) {
            synchronized (this.aw) {
                this.at.put(str, str2);
            }
            return;
        }
        al.d("server key&value should not be empty %s %s", String.valueOf(str), String.valueOf(str2));
    }

    public final synchronized void d(String str) {
        this.ac = String.valueOf(str);
    }

    public static synchronized aa a(Context context) {
        try {
            if (aq == null) {
                aq = new aa(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return aq;
    }

    public final String g(String str) {
        String str2;
        if (ap.b(str)) {
            al.d("key should not be empty %s", String.valueOf(str));
            return null;
        }
        synchronized (this.av) {
            str2 = this.ar.get(str);
        }
        return str2;
    }

    public final void a(String str) {
        this.aa = str;
        if (!TextUtils.isEmpty(str)) {
            ap.c("deviceId", str);
        }
        synchronized (this.ax) {
            this.as.put("E8", str);
        }
    }

    public final void a(String str, String str2) {
        if (!ap.b(str) && !ap.b(str2)) {
            synchronized (this.av) {
                this.ar.put(str, str2);
            }
            return;
        }
        al.d("key&value should not be empty %s %s", String.valueOf(str), String.valueOf(str2));
    }

    private void a(String str, String str2, boolean z10) {
        if (ap.b(str)) {
            al.d("key should not be empty %s", str);
            return;
        }
        al.c("putExtraRequestData key:%s value:%s save:%s", str, str2, Boolean.valueOf(z10));
        synchronized (this.ax) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    this.as.remove(str);
                    this.f26381P.edit().remove(str).apply();
                } else {
                    this.as.put(str, str2);
                    if (z10) {
                        this.f26381P.edit().putString(str, str2).apply();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
