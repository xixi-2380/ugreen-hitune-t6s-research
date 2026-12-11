package com.baidu.sec.privacy.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.ac.F;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f19132a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f19133b = "";
    public static String c = "";

    public static boolean a() {
        try {
            SharedPreferences sharedPreferencesB = b();
            if (sharedPreferencesB == null) {
                sharedPreferencesB = com.baidu.sec.privacy.a.b.b().getSharedPreferences("leroadcfg", 0);
            }
            return sharedPreferencesB.getBoolean("s_a_pl", false);
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return false;
        }
    }

    public static SharedPreferences b() {
        return b("getPlatformSharedSharedPreferences");
    }

    public static SharedPreferences c() {
        return b("getPlatformPrivateSharedPreferences");
    }

    public static SharedPreferences b(String str) {
        try {
            return (SharedPreferences) F.class.getDeclaredMethod(str, Context.class).invoke(F.class.getDeclaredMethod("getInstance", null).invoke(F.class, null), com.baidu.sec.privacy.a.b.b());
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return null;
        }
    }

    public static boolean a(String str) {
        try {
            if (f19132a) {
                return true;
            }
            if (com.baidu.sec.privacy.a.b.c()) {
                com.baidu.sec.privacy.b bVarD = com.baidu.sec.privacy.a.b.d();
                if (bVarD != null) {
                    f19132a = bVarD.a();
                }
                return f19132a;
            }
            com.baidu.sec.privacy.a aVarA = com.baidu.sec.privacy.a.b.a();
            if (aVarA != null) {
                boolean zA = aVarA.a();
                f19132a = zA;
                return zA;
            }
            try {
                Class<?> cls = Class.forName("com.baidu." + str + ".ac.F");
                Method method = null;
                Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(cls, null);
                for (Method method2 : Class.forName("com.baidu." + str + ".ac.FI").getDeclaredMethods()) {
                    if ("cp".equals(method2.getName())) {
                        method = method2;
                        break;
                    }
                }
                if (method == null) {
                    f19132a = a();
                } else {
                    f19132a = ((Boolean) method.invoke(objInvoke, com.baidu.sec.privacy.a.b.b())).booleanValue();
                }
            } catch (Throwable unused) {
                f19132a = a();
            }
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
        return f19132a;
    }

    public static String a(String str, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                sharedPreferencesC = com.baidu.sec.privacy.a.b.b().getSharedPreferences(c, 0);
            }
            sharedPreferencesC.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return sharedPreferencesC.getString(f19133b, "");
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return "";
        }
    }

    public static void a(String str, boolean z10, com.baidu.sec.privacy.b bVar) {
        try {
            if (z10) {
                if (bVar == null) {
                    return;
                }
                c = bVar.b();
                f19133b = bVar.c();
                return;
            }
            if ("sofire".equals(str)) {
                str = "";
            }
            c = "leroad" + str + "cfg";
            f19133b = "p_s_p_c";
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }
}
