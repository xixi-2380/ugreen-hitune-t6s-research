package com.quick.qt.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f24633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f24634b;
    private static String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24635d = ak.b().b(ak.f23986n);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f24636a = new b();

        private a() {
        }
    }

    public static synchronized b a(Context context) {
        try {
            if (f24634b == null && context != null) {
                f24634b = context.getApplicationContext();
            }
            if (f24634b != null) {
                c = context.getPackageName();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a.f24636a;
    }

    private SharedPreferences e() {
        Context context = f24634b;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f24635d + c, 0);
    }

    public void b() {
        SharedPreferences sharedPreferencesE = e();
        if (sharedPreferencesE != null) {
            sharedPreferencesE.edit().remove("au_p").remove("au_u").commit();
        }
    }

    public String c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24634b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    public int d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24634b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = e().edit();
        editorEdit.putString("au_p", str);
        editorEdit.putString("au_u", str2);
        editorEdit.commit();
    }

    public String[] a() {
        SharedPreferences sharedPreferencesE = e();
        if (sharedPreferencesE != null) {
            String string = sharedPreferencesE.getString("au_p", null);
            String string2 = sharedPreferencesE.getString("au_u", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return new String[]{string, string2};
            }
        }
        return null;
    }

    public void a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24634b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    public void a(int i3) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24634b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i3).commit();
        }
    }
}
