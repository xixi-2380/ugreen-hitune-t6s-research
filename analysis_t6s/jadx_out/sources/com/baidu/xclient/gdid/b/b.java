package com.baidu.xclient.gdid.b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.baidu.mshield.b.f.d;
import com.baidu.mshield.b.f.e;
import com.baidu.xclient.gdid.c;
import com.baidu.xclient.gdid.g;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f19198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f19199b = g.f19237a;

    public b(Context context) {
    }

    public static synchronized b a(Context context) {
        return new b(context);
    }

    public final void b() {
        try {
            f19198a = new String(d.b(Base64.decode(this.f19199b, 0), "30212102dicudiab".getBytes("utf-8")));
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public final String a() {
        if (TextUtils.isEmpty(f19198a)) {
            b();
        }
        return f19198a;
    }

    public String a(String str, String str2) {
        String str3 = c.c;
        String str4 = c.f19202d;
        String strA = "";
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb2 = new StringBuilder();
        try {
            strA = a(str3, str4, jCurrentTimeMillis);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
        sb2.append(a());
        sb2.append(str);
        sb2.append("250/");
        sb2.append(str3);
        d1.C(sb2, "/", jCurrentTimeMillis, "/");
        return o.u(sb2, strA, "?skey=", str2);
    }

    public String a(String str, String str2, long j) {
        try {
            return e.a(str + j + str2);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
            return "";
        }
    }

    public byte[] a(byte[] bArr, String str) {
        byte[] bArrA;
        try {
            bArrA = com.baidu.mshield.b.a.c.a(str.getBytes("utf-8"));
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
            bArrA = null;
        }
        return d.a(bArrA, bArr);
    }
}
