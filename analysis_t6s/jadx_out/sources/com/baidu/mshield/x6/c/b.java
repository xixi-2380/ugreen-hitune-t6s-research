package com.baidu.mshield.x6.c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.utility.c;
import com.baidu.mshield.x6.e.f;
import com.baidu.mshield.x6.e.h;
import java.net.URLEncoder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18540b = "";

    public b(Context context) {
        this.f18539a = context;
    }

    public static synchronized b a(Context context) {
        return new b(context);
    }

    public String b(String str) {
        return a() + e("c/11/z") + "?skey=" + c(str);
    }

    public String c(String str) {
        return URLEncoder.encode(Base64.encodeToString(h.c(str.getBytes(), e.a(c.a(this.f18539a)).getBytes()), 0));
    }

    public String d(String str) {
        return a() + e("f/2/sig") + "?skey=" + c(str);
    }

    public final String e(String str) {
        String strA;
        try {
            String strA2 = f.a();
            String strB = f.b();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strA = f.a(strA2, strB, jCurrentTimeMillis);
            } catch (Throwable th) {
                f.a(th);
                strA = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append("/" + strA2);
            stringBuffer.append("/" + jCurrentTimeMillis);
            stringBuffer.append("/" + strA);
            return stringBuffer.toString();
        } catch (Throwable th2) {
            f.a(th2);
            return "";
        }
    }

    public final String a() {
        if (!TextUtils.isEmpty(this.f18540b)) {
            return this.f18540b;
        }
        String strA = f.a(this.f18539a);
        if (!TextUtils.isEmpty(strA)) {
            this.f18540b = strA;
        }
        return this.f18540b;
    }

    public String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a());
        if (com.baidu.mshield.x6.b.b.a()) {
            sb2.append(e("f/2/ejc"));
        } else {
            sb2.append(e("f/2/jc"));
        }
        sb2.append("?skey=");
        sb2.append(c(str));
        return sb2.toString();
    }
}
