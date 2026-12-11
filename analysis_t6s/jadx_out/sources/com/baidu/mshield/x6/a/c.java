package com.baidu.mshield.x6.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.x6.e.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f18537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f18538b;

    public c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f18537a = platformSharedSharedPreferences;
            this.f18538b = platformSharedSharedPreferences.edit();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public String a() {
        return this.f18537a.getString("xytk_m", "");
    }

    public String b() {
        return this.f18537a.getString("xytk", "");
    }

    public String c() {
        return this.f18537a.getString("xytk2", "");
    }

    public String d() {
        return this.f18537a.getString("xytkrt", "");
    }

    public String e() {
        return this.f18537a.getString("xytkrt2", "");
    }

    public String f() {
        return this.f18537a.getString("wmcudd", "");
    }

    public void a(String str) {
        this.f18538b.putString("xytk", str);
        this.f18538b.commit();
    }

    public void b(String str) {
        this.f18538b.putString("xytk2", str);
        this.f18538b.commit();
    }

    public void c(String str) {
        this.f18538b.putString("xytkrt", str);
        this.f18538b.commit();
    }

    public void d(String str) {
        this.f18538b.putString("xytkrt2", str);
        this.f18538b.commit();
    }
}
