package com.baidu.xclient.gdid;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f19200a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f19201b = null;
    public static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f19202d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap<String, String> f19203e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.baidu.xclient.gdid.d.b f19204f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f19206h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AtomicBoolean f19205g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap<String, String> f19207i = new ConcurrentHashMap<>();

    public static c a() {
        if (f19200a == null) {
            synchronized (c.class) {
                try {
                    if (f19200a == null) {
                        f19200a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19200a;
    }

    public String b(String str) {
        return com.baidu.xclient.gdid.jni.c.a(f19201b).d(str);
    }

    public String c(String str) {
        try {
            HashMap<String, String> map = f19203e;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.e.d.a(th2);
            return "";
        }
    }

    public synchronized String[] d() {
        String[] strArr = {"", ""};
        String str = this.f19206h;
        if (TextUtils.isEmpty(str)) {
            return strArr;
        }
        String str2 = this.f19207i.get(str);
        strArr[0] = str;
        strArr[1] = str2;
        return strArr;
    }

    public String e() {
        return "";
    }

    public final void f() {
        JSONObject jSONObjectC;
        try {
            if (com.baidu.xclient.gdid.e.d.a(f19201b) && com.baidu.mshield.b.e.a.c(f19201b) && (jSONObjectC = c()) != null) {
                if (!new com.baidu.xclient.gdid.b.a(f19201b, null).a(com.baidu.xclient.gdid.e.d.a(f19201b, jSONObjectC, "1072101").toString())) {
                    h.a().a(f19201b);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                f.a().g(jCurrentTimeMillis);
                f.a().c(jCurrentTimeMillis);
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public final void g() {
        try {
            this.f19204f = new com.baidu.xclient.gdid.d.b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(com.baidu.xclient.gdid.d.b.f19214a);
            f19201b.registerReceiver(this.f19204f, intentFilter);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public final void h() {
        try {
            f19201b.unregisterReceiver(this.f19204f);
            this.f19204f = null;
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public final void i() {
        JSONObject jSONObject;
        String strL = f.a().l();
        String strQ = f.a().q();
        f.a().p();
        if (TextUtils.isEmpty(strQ)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(strQ);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        if (TextUtils.isEmpty(strL)) {
            return;
        }
        this.f19207i.put(strL, jSONObject.toString());
        this.f19206h = strL;
    }

    public Object a(int i3, Object obj, Object obj2, Object obj3) {
        return com.baidu.xclient.gdid.jni.c.a(f19201b).a(i3, obj, obj2, obj3);
    }

    public void b() {
        try {
            h();
            this.f19205g.set(false);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public JSONObject c() {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = new StringBuilder();
            a(jSONObject, sb2);
            a(jSONObject);
            b(jSONObject, sb2);
            b(jSONObject);
            jSONObject.put("15057", sb2);
            jSONObject.put("15006", TextUtils.isEmpty(com.baidu.xclient.gdid.jni.c.a(f19201b).a()) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
            return null;
        }
    }

    public String a(Context context) {
        try {
            String strC = c("p");
            if (!TextUtils.isEmpty(strC)) {
                return strC;
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
        return context.getPackageName();
    }

    public final void b(JSONObject jSONObject) {
        try {
            jSONObject.put("12006", com.baidu.mshield.b.e.a.c(f19201b, "screen_brightness"));
        } catch (Throwable unused) {
            try {
                jSONObject.put("12006", -1);
            } catch (Throwable th) {
                try {
                    com.baidu.xclient.gdid.e.d.a(th);
                } catch (Throwable th2) {
                    com.baidu.xclient.gdid.e.d.a(th2);
                }
            }
        }
    }

    public String a(String str) {
        return com.baidu.xclient.gdid.jni.c.a(f19201b).a(str);
    }

    public final void b(JSONObject jSONObject, StringBuilder sb2) {
        StringBuilder sb3;
        String str;
        try {
            a(jSONObject, "02018", com.baidu.xclient.gdid.e.c.a("02018", c("arid"), sb2));
            jSONObject.put("02015", c("arv"));
            jSONObject.put("02016", c("arl"));
            jSONObject.put("02002", com.baidu.xclient.gdid.jni.c.a(f19201b).f());
            jSONObject.put("02003", c("mod"));
            jSONObject.put("02004", com.baidu.xclient.gdid.jni.c.a(f19201b).k());
            jSONObject.put("02005", com.baidu.xclient.gdid.jni.c.a(f19201b).j());
            jSONObject.put("02006", com.baidu.xclient.gdid.jni.c.a(f19201b).i());
            jSONObject.put("02007", com.baidu.xclient.gdid.jni.c.a(f19201b).h());
            jSONObject.put("02008", com.baidu.xclient.gdid.jni.c.a(f19201b).g());
            jSONObject.put("15023", com.baidu.xclient.gdid.c.a.a());
            jSONObject.put("15021", com.baidu.xclient.gdid.c.a.c());
            jSONObject.put("15020", com.baidu.xclient.gdid.c.a.b());
            jSONObject.put("15022", com.baidu.xclient.gdid.c.a.d());
            String strC = com.baidu.mshield.b.a.g.c();
            String strD = com.baidu.mshield.b.a.g.d();
            jSONObject.put("15029", strC);
            jSONObject.put("15030", strD);
            a(jSONObject, "15048", com.baidu.xclient.gdid.jni.b.a(f19201b).a());
            a(jSONObject, "p", com.baidu.mshield.b.a.e.a() ? "1" : "0");
            a(jSONObject, "s", com.baidu.xclient.gdid.jni.c.a(f19201b).a());
            a(jSONObject, "11005", String.valueOf(com.baidu.mshield.b.a.e.b()));
            String strC2 = com.baidu.mshield.b.a.e.c();
            if (!TextUtils.isEmpty(strC2)) {
                if (strC2.contains("64")) {
                    sb3 = new StringBuilder();
                    str = "64 ";
                } else {
                    sb3 = new StringBuilder();
                    str = "32 ";
                }
                sb3.append(str);
                sb3.append(strC2);
                strC2 = sb3.toString();
            }
            a(jSONObject, "11003", strC2);
            a(jSONObject, "02010", com.baidu.xclient.gdid.c.a.a(f19201b));
            a(jSONObject, "02012", com.baidu.xclient.gdid.c.a.d(f19201b));
            a(jSONObject, "02059", com.baidu.xclient.gdid.jni.c.a(f19201b).e());
            try {
                com.baidu.xclient.gdid.e.f fVar = new com.baidu.xclient.gdid.e.f();
                fVar.a(10, 10);
                String strGlGetString = fVar.f19226f.glGetString(7937);
                a(jSONObject, "20081", fVar.f19226f.glGetString(7936));
                a(jSONObject, "20082", strGlGetString);
                fVar.b();
            } catch (Throwable th) {
                com.baidu.xclient.gdid.e.d.a(th);
            }
            a(jSONObject, "12001", com.baidu.xclient.gdid.c.a.e(f19201b));
            a(jSONObject, "12007", String.valueOf(com.baidu.xclient.gdid.c.a.f(f19201b)));
            a(jSONObject, "06011", String.valueOf(com.baidu.xclient.gdid.c.a.g(f19201b)));
            a(jSONObject, "06012", String.valueOf(com.baidu.xclient.gdid.c.a.h(f19201b) ? 1 : 0));
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.e.d.a(th2);
        }
    }

    public void a(Context context, String str, String str2) {
        try {
            if (this.f19205g.get()) {
                return;
            }
            f19201b = context;
            c = str;
            f19202d = str2;
            i();
            this.f19205g.set(true);
            new Thread(new d(this)).start();
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public final void b(boolean z10) {
        if (z10) {
            com.baidu.xclient.gdid.e.b.c().postDelayed(new e(this), 65000L);
        } else {
            h.a().a(f19201b);
        }
    }

    public void a(Context context, String str, String str2, HashMap<String, String> map) {
        f19201b = context;
        c = str;
        f19202d = str2;
        if (map != null) {
            HashMap<String, String> map2 = f19203e;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    public void a(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f19203e) {
                    try {
                        for (String str : map.keySet()) {
                            f19203e.put(str, map.get(str));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                com.baidu.xclient.gdid.e.d.a(th2);
            }
        }
    }

    public final void a(JSONObject jSONObject) {
        try {
            a(jSONObject, "15027", com.baidu.xclient.gdid.a.a.a(f19201b));
            a(jSONObject, "15003", com.baidu.mshield.b.b.a.a(f19201b));
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public final void a(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            jSONObject.put(str, str2);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public final void a(JSONObject jSONObject, StringBuilder sb2) {
        try {
            a(jSONObject, "15200", "C");
            a(jSONObject, "01001", com.baidu.xclient.gdid.e.a.a(f19201b));
            a(jSONObject, "15017", (String) com.baidu.xclient.gdid.e.d.d(f19201b).first);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public void a(boolean z10) {
        if (f.a().r()) {
            return;
        }
        if (f.a().s()) {
            b(z10);
            return;
        }
        long jD = f.a().d();
        if (System.currentTimeMillis() - jD < f.a().e()) {
            b(z10);
        } else {
            f();
        }
    }

    public void a(boolean z10, boolean z11) {
        try {
            b.a().a(f19201b);
            a(z10);
            if (z11) {
                long jH = f.a().h();
                long jI = f.a().i();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - jH;
                if (j >= jI) {
                    f.a().e(jCurrentTimeMillis);
                } else {
                    jI -= j;
                }
                com.baidu.xclient.gdid.d.a.a(f19201b, jI);
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }
}
