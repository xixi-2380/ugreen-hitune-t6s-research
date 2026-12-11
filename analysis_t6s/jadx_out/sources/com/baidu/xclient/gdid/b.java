package com.baidu.xclient.gdid;

import android.content.Context;
import android.util.Base64;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.quick.qt.analytics.pro.az;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f19196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f19197b;

    public static b a() {
        if (f19196a == null) {
            synchronized (b.class) {
                try {
                    if (f19196a == null) {
                        f19196a = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19196a;
    }

    public void b() {
        long jB = f.a().b();
        if (System.currentTimeMillis() - jB < f.a().c()) {
            return;
        }
        c();
    }

    public final void c() {
        String strB;
        try {
            if (com.baidu.xclient.gdid.e.d.a(this.f19197b) && com.baidu.mshield.b.e.a.c(this.f19197b) && (strB = new com.baidu.xclient.gdid.b.a(this.f19197b, null).b()) != null) {
                f.a().a(System.currentTimeMillis());
                if ("".equals(strB)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strB);
                f.a().a(jSONObject.optInt("1", 1));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("2");
                if (jSONObjectOptJSONObject != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("j");
                    if (jOptLong >= 0) {
                        f.a().d(jOptLong * com.baidu.xclient.gdid.d.a.f19212a);
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("m", -1);
                    if (iOptInt != -1) {
                        if (iOptInt == 1) {
                            f.a().a(true);
                        } else {
                            f.a().a(false);
                        }
                    }
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("e", -1);
                    if (iOptInt2 != -1) {
                        if (iOptInt2 == 1) {
                            f.a().b(true);
                        } else {
                            f.a().b(false);
                        }
                    }
                    int iOptInt3 = jSONObjectOptJSONObject.optInt(LinkFormat.DOMAIN, -1);
                    if (iOptInt3 == 1) {
                        f.a().c(true);
                    } else if (iOptInt3 == 0) {
                        f.a().c(false);
                    }
                    int iOptInt4 = jSONObjectOptJSONObject.optInt(az.aC, -1);
                    if (iOptInt4 != -1) {
                        if (iOptInt4 == 1) {
                            f.a().g(true);
                        } else {
                            f.a().g(false);
                        }
                    }
                    int iOptInt5 = jSONObjectOptJSONObject.optInt("w", -1);
                    if (iOptInt5 != -1) {
                        if (iOptInt5 == 1) {
                            f.a().i(true);
                        } else {
                            f.a().i(false);
                        }
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("p", "-1");
                    if (!strOptString.equals("-1")) {
                        f.a().f(strOptString);
                    }
                    f.a().b(Base64.encodeToString(jSONObjectOptJSONObject.toString().getBytes(), 1));
                    int iOptInt6 = jSONObjectOptJSONObject.optInt("o", -1);
                    if (iOptInt6 == 1) {
                        f.a().h(true);
                    } else if (iOptInt6 == 0) {
                        f.a().h(false);
                    }
                    int iOptInt7 = jSONObjectOptJSONObject.optInt(az.av, -1);
                    if (iOptInt7 == 1) {
                        f.a().j(true);
                    } else if (iOptInt7 == 0) {
                        f.a().j(false);
                    }
                    int iOptInt8 = jSONObjectOptJSONObject.optInt(az.aH, -1);
                    if (iOptInt8 == 1) {
                        f.a().k(true);
                    } else if (iOptInt8 == 0) {
                        f.a().k(false);
                    }
                    int iOptInt9 = jSONObjectOptJSONObject.optInt("n", -1);
                    if (iOptInt9 == 1) {
                        f.a().l(true);
                    } else if (iOptInt9 == 0) {
                        f.a().l(false);
                    }
                    int iOptInt10 = jSONObjectOptJSONObject.optInt(LinkFormat.HOST, -1);
                    if (iOptInt10 == 1) {
                        f.a().e(true);
                    } else if (iOptInt10 == 0) {
                        f.a().e(false);
                    }
                    int iOptInt11 = jSONObjectOptJSONObject.optInt("f", -1);
                    if (iOptInt11 == 1) {
                        f.a().f(true);
                    } else if (iOptInt11 == 0) {
                        f.a().f(false);
                    }
                    int iOptInt12 = jSONObjectOptJSONObject.optInt("aa", -1);
                    if (iOptInt12 == 1) {
                        f.a().d(true);
                    } else if (iOptInt12 == 0) {
                        f.a().d(false);
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("6");
                if (jSONObjectOptJSONObject2 != null) {
                    f.a().b(((long) jSONObjectOptJSONObject2.optInt("1", 0)) * com.baidu.xclient.gdid.d.a.f19212a);
                    f.a().f(((long) jSONObjectOptJSONObject2.optInt("2", 0)) * com.baidu.xclient.gdid.d.a.f19212a);
                    f.a().h(((long) jSONObjectOptJSONObject2.optInt("4", 0)) * com.baidu.xclient.gdid.d.a.f19212a);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("7");
                if (jSONObjectOptJSONObject3 != null) {
                    f.a().e(jSONObjectOptJSONObject3.optInt("s", -1));
                    f.a().b(jSONObjectOptJSONObject3.optInt(LinkFormat.DOMAIN, -1));
                    f.a().c(jSONObjectOptJSONObject3.optInt("j", -1));
                    f.a().d(jSONObjectOptJSONObject3.optInt(az.aF, -1));
                    f.a().f(jSONObjectOptJSONObject3.optInt("o", -1));
                }
                String strOptString2 = jSONObject.optString("5");
                if (f.a().f().equals(strOptString2)) {
                    return;
                }
                f.a().a(strOptString2);
                String strOptString3 = jSONObject.optString("3", "");
                String strOptString4 = jSONObject.optString("4", "");
                String strOptString5 = jSONObject.optString("8", "");
                f.a().d(strOptString3);
                f.a().e(strOptString4);
                f.a().g(strOptString5);
            }
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
    }

    public void a(Context context) {
        this.f19197b = context;
        b();
    }
}
