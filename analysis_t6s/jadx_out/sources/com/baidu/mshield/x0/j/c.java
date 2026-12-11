package com.baidu.mshield.x0.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.x0.b.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f18513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f18514b;
    public SharedPreferences c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences.Editor f18515d;

    public c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f18513a = platformSharedSharedPreferences;
            this.f18514b = platformSharedSharedPreferences.edit();
            SharedPreferences platformPrivateSharedPreferences = F.getInstance().getPlatformPrivateSharedPreferences(context);
            this.c = platformPrivateSharedPreferences;
            this.f18515d = platformPrivateSharedPreferences.edit();
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public String a() {
        return this.f18513a.getString("xytk", "");
    }

    public void b(String str) {
        this.f18514b.putString("xytk2", str);
        this.f18514b.apply();
    }

    public String c() {
        return this.f18513a.getString("s_h_d_id", "");
    }

    public void d(String str) {
        this.f18514b.putString("rpnewuid", str);
        this.f18514b.commit();
    }

    public String e() {
        return this.f18513a.getString("rpnewuid", "");
    }

    public String f() {
        String string = this.f18513a.getString("rpnewuidn", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            return new String(com.baidu.mshield.b.f.a.b(Base64.decode(string, 10), "MzAyMTIxMDJkaWN1ZGlhYg==".getBytes()), "UTF-8");
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public void a(String str) {
        this.f18514b.putString("xytk", str);
        this.f18514b.apply();
    }

    public void c(String str) {
        this.f18514b.putString("sgud", str);
        this.f18514b.commit();
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f18514b.putString("rpnewuidn", "");
            this.f18514b.commit();
            return;
        }
        try {
            this.f18514b.putString("rpnewuidn", new String(Base64.encode(com.baidu.mshield.b.f.a.a(str.getBytes("UTF-8"), "MzAyMTIxMDJkaWN1ZGlhYg==".getBytes()), 10), "UTF-8"));
            this.f18514b.commit();
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public String b() {
        return this.f18513a.getString("xytk2", "");
    }

    public String d() {
        return this.f18513a.getString("sgud", "");
    }

    public void f(String str) {
        this.f18515d.putString("p_s_p_c", str);
        this.f18515d.commit();
    }
}
