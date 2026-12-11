package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.xclient.gdid.e.d;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f19244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Native f19245b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f19246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f19247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f19249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f19250h;

    public c(Context context) {
        this.f19245b = new Native(context);
    }

    public static c a(Context context) {
        if (f19244a == null) {
            synchronized (c.class) {
                try {
                    if (f19244a == null) {
                        f19244a = new c(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19244a;
    }

    public String b() {
        String str = null;
        try {
            str = (String) this.f19245b.jnictl(6, null, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str == null ? "" : str;
    }

    public int c() {
        String str = null;
        try {
            str = (String) this.f19245b.jnictl(7, null, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        if (str == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public String d() {
        String str = null;
        try {
            str = (String) this.f19245b.jnictl(14, null, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public String e() {
        try {
            return (String) this.f19245b.jnictl(17, null, null, null);
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public String f() {
        if (TextUtils.isEmpty(this.c)) {
            this.c = c("ro.product.manufacturer");
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = Build.MANUFACTURER;
        }
        return this.c;
    }

    public String g() {
        if (TextUtils.isEmpty(this.f19246d)) {
            this.f19246d = c("ro.product.name");
        }
        if (TextUtils.isEmpty(this.f19246d)) {
            this.f19246d = Build.PRODUCT;
        }
        return this.f19246d;
    }

    public String h() {
        if (TextUtils.isEmpty(this.f19247e)) {
            this.f19247e = c("ro.hardware");
        }
        if (TextUtils.isEmpty(this.f19247e)) {
            this.f19247e = Build.HARDWARE;
        }
        return this.f19247e;
    }

    public String i() {
        if (TextUtils.isEmpty(this.f19248f)) {
            this.f19248f = c("ro.product.device");
        }
        if (TextUtils.isEmpty(this.f19248f)) {
            this.f19248f = Build.DEVICE;
        }
        return this.f19248f;
    }

    public String j() {
        if (TextUtils.isEmpty(this.f19249g)) {
            this.f19249g = c("ro.product.board");
        }
        if (TextUtils.isEmpty(this.f19249g)) {
            this.f19249g = Build.BOARD;
        }
        return this.f19249g;
    }

    public String k() {
        if (TextUtils.isEmpty(this.f19250h)) {
            this.f19250h = c("ro.product.brand");
        }
        if (TextUtils.isEmpty(this.f19250h)) {
            this.f19250h = Build.BRAND;
        }
        return this.f19250h;
    }

    public Object a(int i3, Object obj, Object obj2, Object obj3) {
        try {
            return this.f19245b.jnictl(i3, obj, obj2, obj3);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public String b(String str) {
        String str2 = null;
        try {
            byte[] bArr = (byte[]) this.f19245b.jnictl(9, str, null, null);
            if (bArr != null) {
                str2 = new String(bArr);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public String c(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f19245b.jnictl(10, str, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public String d(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f19245b.jnictl(11, str, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public String e(String str) {
        String str2;
        try {
            str2 = (String) this.f19245b.jnictl(13, str, null, null);
        } catch (Throwable th) {
            d.a(th);
            str2 = "";
        }
        return TextUtils.isEmpty(str2) ? "|" : str2;
    }

    public String a() {
        return this.f19245b.a();
    }

    public String a(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f19245b.jnictl(8, str, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public byte[] a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[8];
                    new SecureRandom().nextBytes(bArr2);
                    byte[] bArr3 = new byte[bArr.length + 8];
                    System.arraycopy(bArr2, 0, bArr3, 0, 8);
                    System.arraycopy(bArr, 0, bArr3, 8, bArr.length);
                    return (byte[]) this.f19245b.jnictl(12, bArr3, null, null);
                }
            } catch (Throwable th) {
                d.a(th);
            }
        }
        return null;
    }
}
