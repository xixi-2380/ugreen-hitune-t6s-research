package com.baidu.mshield.x0.g;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.b.d;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends com.baidu.mshield.b.d.a {
    public b c;

    public c(Context context, Handler handler) {
        super(context, handler);
        this.f18372b = context;
        this.c = b.a(context);
    }

    public boolean a(String str) {
        com.baidu.mshield.b.c.a.b("j=" + str);
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            byte[] bArrA = d.a();
            String strB = this.c.b(URLEncoder.encode(Base64.encodeToString(com.baidu.mshield.b.f.d.c(bArrA, e.a(com.baidu.mshield.utility.c.a(this.f18372b)).getBytes()), 0)));
            byte[] bArrA2 = this.c.a(bArrA, str);
            if (bArrA2 == null) {
                return true;
            }
            try {
                String strA = a(strB, bArrA2);
                if (TextUtils.isEmpty(strA)) {
                    return false;
                }
                try {
                    new JSONObject(strA).getInt("response");
                    return true;
                } catch (Throwable th) {
                    d.a(th);
                    return true;
                }
            } catch (Throwable th2) {
                d.a(th2);
                return false;
            }
        } catch (Throwable th3) {
            d.a(th3);
            return true;
        }
    }
}
