package com.baidu.mshield.x0.g;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.g;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.b.d;
import com.baidu.mshield.x6.e.f;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONArray;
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

    public HashMap<String, String> b() {
        HashMap<String, String> map;
        String strA;
        String str;
        HashMap<String, String> map2 = new HashMap<>();
        String strOptString = "";
        try {
            byte[] bArrA = d.a();
            map = null;
            try {
                try {
                    strA = this.c.a(URLEncoder.encode(Base64.encodeToString(com.baidu.mshield.b.f.d.c(bArrA, e.a(com.baidu.mshield.utility.c.a(this.f18372b)).getBytes()), 0)));
                } catch (Throwable th) {
                    th = th;
                    d.a(th);
                    return map;
                }
            } catch (Throwable th2) {
                d.a(th2);
                strA = "";
            }
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(this.f18372b);
                String str2 = strA;
                jSONObject2.put("so", aVar.g());
                jSONObject.put("jwl", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String strA2 = aVar.a("plc114");
                if (TextUtils.isEmpty(strA2)) {
                    jSONObject4.put("4", "0");
                    jSONObject4.put("5", "0");
                    jSONObject4.put("6", "0");
                } else {
                    JSONObject jSONObject5 = new JSONObject(strA2);
                    if (jSONObject5.has("5") && jSONObject5.optJSONObject("5").has("uv6")) {
                        String strOptString2 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("4", "");
                        String strOptString3 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("5", "");
                        String strOptString4 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("6", "");
                        jSONObject4.put("4", strOptString2);
                        jSONObject4.put("5", strOptString3);
                        jSONObject4.put("6", strOptString4);
                    }
                }
                jSONObject3.put("uv6", jSONObject4);
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("4", "");
                String strA3 = aVar.a("plc115");
                if (!TextUtils.isEmpty(strA3)) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(strA3).optJSONObject("5");
                    if (jSONObjectOptJSONObject.has("uv4") && jSONObjectOptJSONObject.optJSONObject("uv4").has("4")) {
                        jSONObject6.put("4", jSONObjectOptJSONObject.optJSONObject("uv4").optString("4"));
                    }
                }
                jSONObject3.put("uv4", jSONObject6);
                jSONObject.put("sec", jSONObject3);
                try {
                    String strW = new com.baidu.mshield.x6.a.b(this.f18372b).w();
                    if (!TextUtils.isEmpty(strW)) {
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("ver", strW);
                        jSONObject.put("sig", jSONObject7);
                    }
                } catch (Throwable th3) {
                    d.a(th3);
                }
                try {
                    com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18372b);
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("1", bVar.u());
                    String strY = bVar.y();
                    if (TextUtils.isEmpty(strY)) {
                        String str3 = Build.MANUFACTURER;
                        com.baidu.mshield.b.c.a.b(" manufacturer: " + str3.toLowerCase());
                        if (!TextUtils.isEmpty(str3)) {
                            strY = e.a(str3.toLowerCase());
                            bVar.p(strY);
                        }
                    }
                    jSONObject8.put("2", strY);
                    String strX = bVar.x();
                    if (TextUtils.isEmpty(strX)) {
                        String propertyByType = EngineImpl.getInstance(this.f18372b).getPropertyByType("mod");
                        com.baidu.mshield.b.c.a.b(" model: " + propertyByType.toLowerCase());
                        if (!TextUtils.isEmpty(propertyByType)) {
                            strX = e.a(propertyByType.toLowerCase());
                            bVar.o(strX);
                        }
                    }
                    jSONObject8.put("3", strX);
                    String strZ = bVar.z();
                    if (TextUtils.isEmpty(strZ)) {
                        String lowerCase = Build.ID.toLowerCase();
                        com.baidu.mshield.b.c.a.b(" buildId: " + lowerCase);
                        strZ = e.a(lowerCase);
                        bVar.q(strZ);
                    }
                    jSONObject8.put("4", strZ);
                    String strB = bVar.B();
                    if (TextUtils.isEmpty(strB)) {
                        String strC = g.c();
                        com.baidu.mshield.b.c.a.b(" romName: " + strC.toLowerCase());
                        if (!TextUtils.isEmpty(strC)) {
                            strB = e.a(strC.toLowerCase());
                            bVar.s(strB);
                        }
                    }
                    jSONObject8.put("5", strB);
                    String strC2 = bVar.C();
                    if (TextUtils.isEmpty(strC2)) {
                        String strD = g.d();
                        com.baidu.mshield.b.c.a.b(" romVersion: " + strD.toLowerCase());
                        if (!TextUtils.isEmpty(strD)) {
                            strC2 = e.a(strD.toLowerCase());
                            bVar.t(strC2);
                        }
                    }
                    jSONObject8.put("6", strC2);
                    String strA4 = bVar.A();
                    if (TextUtils.isEmpty(strA4)) {
                        String propertyByType2 = EngineImpl.getInstance(this.f18372b).getPropertyByType("arv");
                        com.baidu.mshield.b.c.a.b(" romVersion: " + propertyByType2.toLowerCase());
                        if (!TextUtils.isEmpty(propertyByType2)) {
                            strA4 = e.a(propertyByType2.toLowerCase());
                            bVar.r(strA4);
                        }
                    }
                    jSONObject8.put("7", strA4);
                    String strF = f.f(this.f18372b);
                    if (TextUtils.isEmpty(strF)) {
                        jSONObject8.put("9", "");
                    } else {
                        try {
                            jSONObject8.put("9", new JSONObject(strF).optString("2", ""));
                        } catch (Throwable th4) {
                            d.a(th4);
                        }
                    }
                    jSONObject.put("f", jSONObject8);
                } catch (Throwable th5) {
                    d.a(th5);
                }
                try {
                    jSONObject.put("prv", "1");
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put("cu", d.j(this.f18372b));
                    jSONObject9.put("zi", com.baidu.mshield.utility.c.a(this.f18372b));
                    jSONObject9.put("cuw", new com.baidu.mshield.x6.a.c(this.f18372b).f());
                    jSONObject.put("ids", jSONObject9);
                } catch (Throwable th6) {
                    d.a(th6);
                }
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                String string = d.a(this.f18372b, "1044103", jSONArray).toString();
                byte[] bArrA2 = this.c.a(bArrA, string);
                com.baidu.mshield.b.c.a.b("getPolicy: " + string);
                String strA5 = a(str2, bArrA2);
                new com.baidu.mshield.x6.a.b(this.f18372b).a(System.currentTimeMillis(), !TextUtils.isEmpty(strA5));
                com.baidu.mshield.b.c.a.b("get policy r: " + strA5);
                if (TextUtils.isEmpty(strA5)) {
                    return null;
                }
                try {
                    JSONObject jSONObject10 = new JSONObject(strA5);
                    String strOptString5 = jSONObject10.optString("skey");
                    strOptString = jSONObject10.optString("data");
                    str = new String(com.baidu.mshield.b.a.c.b(com.baidu.mshield.b.f.d.b(Base64.decode(strOptString.getBytes(), 0), com.baidu.mshield.b.f.d.d(Base64.decode(strOptString5.getBytes(), 0), a().getBytes()))));
                } catch (Throwable th7) {
                    d.a(th7);
                    str = strOptString;
                }
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                com.baidu.mshield.b.c.a.b("policy d: " + str);
                map2.put("url", str2);
                map2.put("source", strA5);
                map2.put("decrpt", str);
                return map2;
            } catch (Throwable th8) {
                d.a(th8);
                return null;
            }
        } catch (Throwable th9) {
            th = th9;
            map = null;
        }
    }
}
