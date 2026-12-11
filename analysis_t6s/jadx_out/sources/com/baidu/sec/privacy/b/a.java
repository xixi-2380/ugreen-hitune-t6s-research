package com.baidu.sec.privacy.b;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static JSONObject f19122a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f19123b = true;
    public static SharedPreferences c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static SharedPreferences.Editor f19124d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f19125e = "sofire";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static HashSet<Integer> f19126f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static HashSet<Integer> f19127g = new HashSet<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f19128h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static SharedPreferences.OnSharedPreferenceChangeListener f19129i = new b();

    public static void a(String str) {
        try {
            SharedPreferences sharedPreferences = com.baidu.sec.privacy.a.b.b().getSharedPreferences("prv_config", 0);
            c = sharedPreferences;
            f19124d = sharedPreferences.edit();
            f19125e = str;
            b(d.a(str, f19129i));
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }

    public static void b(String str) {
        try {
            f19122a = null;
            f19126f.clear();
            f19127g.clear();
            f19128h = true;
            try {
                f19122a = new JSONObject(str);
            } catch (Throwable unused) {
                f19122a = new JSONObject();
            }
            a();
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }

    public static boolean c(String str) {
        return c.contains(str);
    }

    public static boolean c() {
        return f19128h;
    }

    public static boolean a(int i3) {
        try {
            if (d.a(f19125e)) {
                return !f19126f.contains(Integer.valueOf(i3));
            }
            return false;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return false;
        }
    }

    public static boolean b() {
        return f19123b;
    }

    public static void a() {
        if (f19122a.optInt("0", 1) == 1) {
            f19123b = true;
        } else {
            f19123b = false;
        }
        JSONArray jSONArrayOptJSONArray = f19122a.optJSONArray("1");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    f19126f.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i3)));
                } catch (JSONException unused) {
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = f19122a.optJSONArray("3");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i10 = 0; i10 < length2; i10++) {
                try {
                    f19127g.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i10)));
                } catch (JSONException unused2) {
                }
            }
        }
        if (f19122a.optInt("4", 1) == 1) {
            f19128h = true;
        } else {
            f19128h = false;
        }
    }

    public static boolean b(int i3) {
        try {
            return f19127g.contains(Integer.valueOf(i3));
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return false;
        }
    }

    public static void b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            f19124d.putString(str, com.baidu.sec.privacy.d.a.a(str2.getBytes()));
            f19124d.putLong(str + "la_in", System.currentTimeMillis());
            f19124d.commit();
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }

    public static void b(String str, int i3) {
        try {
            f19124d.putInt(str, i3);
            f19124d.putLong(str + "la_in", System.currentTimeMillis());
            f19124d.commit();
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }

    public static String a(String str, String str2) {
        try {
            String string = c.getString(str, str2);
            if (TextUtils.isEmpty(string)) {
                return str2;
            }
            try {
                return com.baidu.sec.privacy.d.a.a(string);
            } catch (Exception unused) {
                return str2;
            }
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return str2;
        }
    }

    public static long a(String str, long j) {
        return c.getLong(str, j);
    }

    public static int a(String str, int i3) {
        return c.getInt(str, i3);
    }
}
