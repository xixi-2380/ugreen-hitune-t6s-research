package com.baidu.mshield;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f18385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f18386b;

    public c(Context context) {
        try {
            SharedPreferences sharedPreferencesB = com.baidu.mshield.sharedpreferences.a.a(context).b("msgzpfc");
            this.f18385a = sharedPreferencesB;
            this.f18386b = sharedPreferencesB.edit();
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.c(th.getMessage());
        }
    }

    public boolean a() {
        return this.f18385a.getInt("cloud_sw", 0) == 1;
    }

    public int b() {
        return this.f18385a.getInt("wm_in_ma_cco", 3);
    }

    public void a(String str, int i3) {
        this.f18386b.putInt("wm_in_cco" + str, i3);
        this.f18386b.commit();
    }

    public int a(String str) {
        return this.f18385a.getInt("wm_in_cco" + str, 0);
    }
}
