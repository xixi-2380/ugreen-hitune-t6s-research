package com.baidu.mshield.x0.g;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.x0.b.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18500b = "";

    public b(Context context) {
        this.f18499a = context;
    }

    public static synchronized b a(Context context) {
        return new b(context);
    }

    public String b(String str) {
        StringBuilder sb2 = new StringBuilder();
        String strC = d.c();
        sb2.append(a("p/1/r", str));
        sb2.append("&msg_id=" + strC);
        return sb2.toString();
    }

    public final String a() {
        if (!TextUtils.isEmpty(this.f18500b)) {
            return this.f18500b;
        }
        String strA = d.a(this.f18499a);
        if (!TextUtils.isEmpty(strA)) {
            this.f18500b = strA;
        }
        return this.f18500b;
    }

    public byte[] a(byte[] bArr, String str) {
        byte[] bArrA = null;
        try {
            bArrA = com.baidu.mshield.b.a.c.a(str.getBytes("utf-8"));
            return com.baidu.mshield.b.f.d.a(bArrA, bArr);
        } catch (Throwable th) {
            d.a(th);
            return bArrA;
        }
    }

    public String a(String str) {
        return a("s/5/aio", str);
    }

    public final String a(String str, String str2, String str3) {
        String strA;
        try {
            String strC = d.c(this.f18499a);
            String strD = d.d(this.f18499a);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strA = d.a(strC, strD, jCurrentTimeMillis);
            } catch (Throwable th) {
                d.a(th);
                strA = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(a());
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append("/" + strC);
            stringBuffer.append("/" + jCurrentTimeMillis);
            stringBuffer.append("/" + strA);
            stringBuffer.append("?skey=" + str2);
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("&page=" + str3);
            }
            return stringBuffer.toString();
        } catch (Throwable th2) {
            d.a(th2);
            return "";
        }
    }

    public final String a(String str, String str2) {
        return a(str, str2, "");
    }
}
