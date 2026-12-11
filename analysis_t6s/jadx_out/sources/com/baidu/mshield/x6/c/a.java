package com.baidu.mshield.x6.c;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.d.d;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x6.e.f;
import com.baidu.mshield.x6.e.h;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.baidu.mshield.b.d.a {
    public b c;

    public a(Context context, Handler handler) {
        super(context, handler);
        this.f18372b = context;
        this.c = b.a(context);
    }

    public String a(String str) {
        try {
            try {
                String strA = h.a(16);
                String strA2 = this.c.a(strA);
                if (TextUtils.isEmpty(strA2)) {
                    return "";
                }
                String strA3 = a(strA2, h.a(c.a(str.getBytes()), strA.getBytes()));
                com.baidu.mshield.b.c.a.a("getBdid:" + strA3);
                if (TextUtils.isEmpty(strA3)) {
                    return "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(strA3);
                    String string = jSONObject.getString("data");
                    com.baidu.mshield.b.c.a.a("dataStr:" + string);
                    String string2 = jSONObject.getString("skey");
                    if (string != null && string2 != null) {
                        String str2 = new String(h.b(Base64.decode(string, 0), h.d(Base64.decode(string2.getBytes(), 0), e.a(com.baidu.mshield.utility.c.a(this.f18372b)).getBytes())));
                        com.baidu.mshield.b.c.a.a("dataDecrypt:".concat(str2));
                        return str2;
                    }
                } catch (Throwable th) {
                    f.a(th);
                    return "";
                }
                return "";
            } catch (Throwable th2) {
                f.a(th2);
                return "";
            }
        } catch (Throwable th3) {
            f.a(th3);
        }
    }

    public String b(String str) {
        try {
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18372b);
            try {
                try {
                    try {
                        String strA = h.a(16);
                        String strB = this.c.b(strA);
                        if (TextUtils.isEmpty(strB)) {
                            return "";
                        }
                        String strA2 = a(strB, h.a(c.a(str.getBytes()), strA.getBytes()));
                        com.baidu.mshield.b.c.a.a("getCheckZipResponse:" + strA2);
                        if (TextUtils.isEmpty(strA2)) {
                            return "";
                        }
                        bVar.v("");
                        bVar.m(0);
                        bVar.w("");
                        bVar.i(0);
                        bVar.u("");
                        bVar.a(1);
                        try {
                            JSONObject jSONObject = new JSONObject(strA2);
                            String string = jSONObject.getString("data");
                            com.baidu.mshield.b.c.a.a("dataStr:" + string);
                            String string2 = jSONObject.getString("skey");
                            if (string != null && string2 != null) {
                                String str2 = new String(h.b(Base64.decode(string, 0), h.d(Base64.decode(string2.getBytes(), 0), e.a(com.baidu.mshield.utility.c.a(this.f18372b)).getBytes())));
                                com.baidu.mshield.b.c.a.a("dataDecrypt:".concat(str2));
                                return str2;
                            }
                            return "";
                        } catch (Throwable th) {
                            f.a(th);
                            if (bVar.E() == 0) {
                                bVar.h(-3);
                            }
                            return "";
                        }
                    } catch (d unused) {
                        com.baidu.mshield.b.c.a.a("getCheckZipResponse:NetworkErrorWrongResponseCodeException");
                        if (bVar.E() == 0) {
                            bVar.h(-3);
                        }
                        return "";
                    }
                } catch (Throwable th2) {
                    f.a(th2);
                    return "";
                }
            } catch (InterruptedException e10) {
                bVar.a(0);
                f.a(e10);
                return "";
            }
        } catch (Throwable th3) {
            f.a(th3);
        }
    }

    public String c(String str) {
        String strA;
        try {
            try {
                String strA2 = h.a(16);
                String strD = this.c.d(strA2);
                if (TextUtils.isEmpty(strD)) {
                    return "";
                }
                byte[] bArrA = h.a(c.a(str.getBytes()), strA2.getBytes());
                com.baidu.mshield.b.c.a.a("getCharacter:" + strD);
                strA = a(strD, bArrA);
                com.baidu.mshield.b.c.a.a("getCharacter resp:" + strA);
                if (TextUtils.isEmpty(strA)) {
                    return "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(strA);
                    String strOptString = jSONObject.optString("skey");
                    String str2 = new String(h.b(Base64.decode(jSONObject.optString("data").getBytes(), 0), h.d(Base64.decode(strOptString.getBytes(), 0), e.a(com.baidu.mshield.utility.c.a(this.f18372b)).getBytes())));
                    if (TextUtils.isEmpty(str2)) {
                        return "";
                    }
                    com.baidu.mshield.b.c.a.a("getCharacter sdata:".concat(str2));
                    return str2;
                } catch (Throwable th) {
                    f.a(th);
                    return "";
                }
            } catch (Throwable th2) {
                f.a(th2);
                strA = "";
            }
        } catch (Throwable th3) {
            f.a(th3);
            return "";
        }
    }
}
