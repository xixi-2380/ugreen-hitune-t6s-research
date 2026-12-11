package com.baidu.sec.privacy.c;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements com.baidu.sec.privacy.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile a f19134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f19135b;
    public com.baidu.sec.privacy.c.a.a<String> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.baidu.sec.privacy.c.a.a<Integer> f19136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.baidu.sec.privacy.c.a.a<Integer> f19137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.baidu.sec.privacy.c.a.a<String> f19138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.baidu.sec.privacy.c.a.a<String> f19139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.baidu.sec.privacy.c.a.a<String> f19140h;

    public a(Context context) {
        f19135b = context;
    }

    public final String b() {
        return com.baidu.sec.privacy.d.b.a(f19135b);
    }

    public final String d(String str) {
        try {
            return Settings.System.getString(f19135b.getContentResolver(), str);
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return "";
        }
    }

    public boolean e() {
        if (com.baidu.sec.privacy.d.c.a(f19135b)) {
            return true;
        }
        return com.baidu.sec.privacy.b.a.b();
    }

    public final Object f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split("&&");
            if (strArrSplit.length != 2) {
                return null;
            }
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            if ("1".equals(str2)) {
                return d(str3);
            }
            if ("2".equals(str2)) {
                return Integer.valueOf(e(str3));
            }
            return null;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }

    public final String g(String str) {
        try {
            return Settings.Secure.getString(f19135b.getContentResolver(), str);
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return "";
        }
    }

    public final int h(String str) {
        try {
            return Settings.Secure.getInt(f19135b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public String a(String str, boolean z10) {
        return a(str, z10, false);
    }

    public int b(String str, boolean z10) {
        return b(str, z10, false);
    }

    public final String c() {
        return com.baidu.sec.privacy.d.b.b(f19135b);
    }

    public final String d() {
        try {
            return com.baidu.sec.privacy.d.d.a(f19135b);
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return "";
        }
    }

    public final int e(String str) {
        try {
            return Settings.System.getInt(f19135b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public static a a(Context context) {
        if (f19134a == null) {
            synchronized (a.class) {
                f19134a = new a(context);
            }
        }
        return f19134a;
    }

    public int b(String str, boolean z10, boolean z11) {
        if (z10) {
            if (this.f19136d == null) {
                this.f19136d = new c(this);
            }
            return com.baidu.sec.privacy.d.h.a(f19135b, 42, D0.c.k("2&&", str), -1, z11, this.f19136d, new Object[0]);
        }
        if (com.baidu.sec.privacy.d.h.a(f19135b, 42)) {
            return e(str);
        }
        return com.baidu.sec.privacy.d.h.a(f19135b, -1, z11);
    }

    public int c(String str, boolean z10) {
        return c(str, z10, false);
    }

    public int c(String str, boolean z10, boolean z11) {
        if (z10) {
            if (this.f19137e == null) {
                this.f19137e = new d(this);
            }
            return com.baidu.sec.privacy.d.h.a(f19135b, 48, D0.c.k("2&&", str), -1, z11, this.f19137e, new Object[0]);
        }
        if (com.baidu.sec.privacy.d.h.a(f19135b, 48)) {
            return h(str);
        }
        return com.baidu.sec.privacy.d.h.a(f19135b, -1, z11);
    }

    public String a(String str, boolean z10, boolean z11) {
        if (z10) {
            if (this.c == null) {
                this.c = new b(this);
            }
            return com.baidu.sec.privacy.d.h.a(f19135b, 42, D0.c.k("1&&", str), z11, this.c, new Object[0]);
        }
        if (com.baidu.sec.privacy.d.h.a(f19135b, 42)) {
            return d(str);
        }
        return com.baidu.sec.privacy.d.h.a(f19135b, z11);
    }

    public Pair<String, String> f() {
        if (this.f19140h == null) {
            this.f19140h = new g(this);
        }
        String strA = com.baidu.sec.privacy.d.h.a(f19135b, 64, false, this.f19140h, new Object[0]);
        String str = "";
        if (com.baidu.sec.privacy.d.h.a("64")) {
            str = "" + com.baidu.sec.privacy.b.a.a("64la_in", 0L);
        }
        return new Pair<>(strA, str);
    }

    public static Object b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split("&&");
            if (strArrSplit.length != 2) {
                return null;
            }
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            if ("1".equals(str2)) {
                return a(com.baidu.sec.privacy.a.b.b()).g(str3);
            }
            if ("2".equals(str2)) {
                return Integer.valueOf(a(com.baidu.sec.privacy.a.b.b()).h(str3));
            }
            return null;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }

    @Override // com.baidu.sec.privacy.a.a
    public boolean a() {
        return com.baidu.sec.privacy.b.d.a(com.baidu.sec.privacy.b.a.f19125e);
    }

    @Override // com.baidu.sec.privacy.a.a
    public File a(String str) {
        try {
            if (com.baidu.sec.privacy.d.h.a(f19135b, 44)) {
                return new File(str);
            }
            return null;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return null;
        }
    }

    public String a(boolean z10) {
        if (this.f19138f == null) {
            this.f19138f = new e(this);
        }
        return com.baidu.sec.privacy.d.h.a(f19135b, 7, z10, this.f19138f, new Object[0]);
    }

    @Override // com.baidu.sec.privacy.a.a
    public Class a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        if (com.baidu.sec.privacy.d.h.a(f19135b, 54)) {
            return classLoader.loadClass(str);
        }
        return null;
    }

    public String b(boolean z10) {
        if (this.f19139g == null) {
            this.f19139g = new f(this);
        }
        return com.baidu.sec.privacy.d.h.a(f19135b, 8, z10, this.f19139g, new Object[0]);
    }

    public boolean a(String str, String str2) {
        try {
            if (com.baidu.sec.privacy.d.h.a(f19135b, 42) && com.baidu.sec.privacy.d.g.a(f19135b, new String[]{"android.permission.WRITE_SETTINGS"})) {
                return Settings.System.putString(f19135b.getContentResolver(), str, str2);
            }
            return false;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return false;
        }
    }
}
