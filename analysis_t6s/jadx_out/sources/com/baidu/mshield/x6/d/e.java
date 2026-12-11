package com.baidu.mshield.x6.d;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comapi.map.MapController;
import com.quick.qt.analytics.pro.az;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.mshield.x6.a.c f18548b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18549d;

    public e(Context context, int i3) {
        this(context, i3, 0);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0190 A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #4 {all -> 0x006f, blocks: (B:5:0x0006, B:7:0x0062, B:9:0x0068, B:25:0x0096, B:27:0x009c, B:31:0x00a4, B:33:0x00b6, B:35:0x00c6, B:37:0x00e8, B:39:0x00f8, B:43:0x010f, B:45:0x0116, B:47:0x0130, B:49:0x0139, B:51:0x0147, B:53:0x0155, B:55:0x0165, B:57:0x0172, B:59:0x017f, B:61:0x0190, B:63:0x019a, B:64:0x01a1, B:66:0x01ac, B:70:0x01b7, B:72:0x01c6, B:78:0x01e5, B:85:0x01fa, B:88:0x0202, B:93:0x0221, B:95:0x0237, B:97:0x0242, B:99:0x0255, B:98:0x024f, B:83:0x01f5, B:77:0x01e2, B:14:0x0072, B:16:0x0078, B:24:0x0093, B:74:0x01ce, B:18:0x007e, B:20:0x008a, B:80:0x01ed), top: B:114:0x0006, outer: #3, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c6 A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #4 {all -> 0x006f, blocks: (B:5:0x0006, B:7:0x0062, B:9:0x0068, B:25:0x0096, B:27:0x009c, B:31:0x00a4, B:33:0x00b6, B:35:0x00c6, B:37:0x00e8, B:39:0x00f8, B:43:0x010f, B:45:0x0116, B:47:0x0130, B:49:0x0139, B:51:0x0147, B:53:0x0155, B:55:0x0165, B:57:0x0172, B:59:0x017f, B:61:0x0190, B:63:0x019a, B:64:0x01a1, B:66:0x01ac, B:70:0x01b7, B:72:0x01c6, B:78:0x01e5, B:85:0x01fa, B:88:0x0202, B:93:0x0221, B:95:0x0237, B:97:0x0242, B:99:0x0255, B:98:0x024f, B:83:0x01f5, B:77:0x01e2, B:14:0x0072, B:16:0x0078, B:24:0x0093, B:74:0x01ce, B:18:0x007e, B:20:0x008a, B:80:0x01ed), top: B:114:0x0006, outer: #3, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0200  */
    /* JADX WARN: Code duplicated, block: B:95:0x0237 A[Catch: all -> 0x006f, TryCatch #4 {all -> 0x006f, blocks: (B:5:0x0006, B:7:0x0062, B:9:0x0068, B:25:0x0096, B:27:0x009c, B:31:0x00a4, B:33:0x00b6, B:35:0x00c6, B:37:0x00e8, B:39:0x00f8, B:43:0x010f, B:45:0x0116, B:47:0x0130, B:49:0x0139, B:51:0x0147, B:53:0x0155, B:55:0x0165, B:57:0x0172, B:59:0x017f, B:61:0x0190, B:63:0x019a, B:64:0x01a1, B:66:0x01ac, B:70:0x01b7, B:72:0x01c6, B:78:0x01e5, B:85:0x01fa, B:88:0x0202, B:93:0x0221, B:95:0x0237, B:97:0x0242, B:99:0x0255, B:98:0x024f, B:83:0x01f5, B:77:0x01e2, B:14:0x0072, B:16:0x0078, B:24:0x0093, B:74:0x01ce, B:18:0x007e, B:20:0x008a, B:80:0x01ed), top: B:114:0x0006, outer: #3, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0242 A[Catch: all -> 0x006f, TryCatch #4 {all -> 0x006f, blocks: (B:5:0x0006, B:7:0x0062, B:9:0x0068, B:25:0x0096, B:27:0x009c, B:31:0x00a4, B:33:0x00b6, B:35:0x00c6, B:37:0x00e8, B:39:0x00f8, B:43:0x010f, B:45:0x0116, B:47:0x0130, B:49:0x0139, B:51:0x0147, B:53:0x0155, B:55:0x0165, B:57:0x0172, B:59:0x017f, B:61:0x0190, B:63:0x019a, B:64:0x01a1, B:66:0x01ac, B:70:0x01b7, B:72:0x01c6, B:78:0x01e5, B:85:0x01fa, B:88:0x0202, B:93:0x0221, B:95:0x0237, B:97:0x0242, B:99:0x0255, B:98:0x024f, B:83:0x01f5, B:77:0x01e2, B:14:0x0072, B:16:0x0078, B:24:0x0093, B:74:0x01ce, B:18:0x007e, B:20:0x008a, B:80:0x01ed), top: B:114:0x0006, outer: #3, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x024f A[Catch: all -> 0x006f, TryCatch #4 {all -> 0x006f, blocks: (B:5:0x0006, B:7:0x0062, B:9:0x0068, B:25:0x0096, B:27:0x009c, B:31:0x00a4, B:33:0x00b6, B:35:0x00c6, B:37:0x00e8, B:39:0x00f8, B:43:0x010f, B:45:0x0116, B:47:0x0130, B:49:0x0139, B:51:0x0147, B:53:0x0155, B:55:0x0165, B:57:0x0172, B:59:0x017f, B:61:0x0190, B:63:0x019a, B:64:0x01a1, B:66:0x01ac, B:70:0x01b7, B:72:0x01c6, B:78:0x01e5, B:85:0x01fa, B:88:0x0202, B:93:0x0221, B:95:0x0237, B:97:0x0242, B:99:0x0255, B:98:0x024f, B:83:0x01f5, B:77:0x01e2, B:14:0x0072, B:16:0x0078, B:24:0x0093, B:74:0x01ce, B:18:0x007e, B:20:0x008a, B:80:0x01ed), top: B:114:0x0006, outer: #3, inners: #0, #1, #2 }] */
    public void a() {
        JSONObject jSONObject;
        com.baidu.mshield.x6.a.b bVar;
        long jCurrentTimeMillis;
        String strG;
        Object obj;
        String strF;
        String strA;
        JSONObject jSONObjectA;
        int iA;
        int i3;
        try {
            synchronized (e.class) {
                try {
                    com.baidu.mshield.b.c.a.a("startzidcheck===" + this.c + ";" + i.f18555b);
                    i.f18555b = true;
                    Object objA = com.baidu.mshield.x6.e.b.a(this.f18547a);
                    String strB = this.f18548b.b();
                    String strA2 = this.f18548b.a();
                    String strC = this.f18548b.c();
                    String strD = this.f18548b.d();
                    String strE = this.f18548b.e();
                    Object obj2 = strB + MqttTopic.MULTI_LEVEL_WILDCARD + strC;
                    if (!TextUtils.isEmpty(strD) || TextUtils.isEmpty(strE)) {
                        if (!TextUtils.isEmpty(strD) && !TextUtils.isEmpty(strE)) {
                            try {
                                if (Long.parseLong(strE) > Long.parseLong(strD) && !TextUtils.isEmpty(strC)) {
                                    strB = strC;
                                }
                            } catch (Throwable th) {
                                com.baidu.mshield.x6.e.f.a(th);
                            }
                        }
                        if (TextUtils.isEmpty(strB) || TextUtils.isEmpty(strA2)) {
                            strA2 = strB;
                        }
                        Object objA2 = com.baidu.mshield.utility.c.a(this.f18547a);
                        jSONObject = new JSONObject();
                        jSONObject.put("token", strA2);
                        jSONObject.put("ut", com.baidu.mshield.x6.e.f.h(this.f18547a));
                        jSONObject.put("magic", objA);
                        jSONObject.put("token_rt", this.f18548b.d());
                        bVar = new com.baidu.mshield.x6.a.b(this.f18547a);
                        bVar.g(this.c);
                        Object objA3 = com.baidu.mshield.utility.c.a(this.f18547a);
                        jSONObject.put("mz", objA2);
                        jSONObject.put(com.quick.qt.analytics.pro.j.aK, com.baidu.mshield.x6.e.b.c(this.f18547a));
                        jSONObject.put(az.al, objA3);
                        jSONObject.put("act_st", String.valueOf(this.f18549d));
                        jSONObject.put("chn_st", com.baidu.mshield.x6.e.f.a(this.f18547a, "plc95", false) ? "1" : "0");
                        jSONObject.put("os_ver", EngineImpl.getInstance(this.f18547a).getPropertyByType("arl"));
                        jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("1", bVar.q());
                        jSONObject2.put("2", bVar.r());
                        jSONObject2.put("3", jCurrentTimeMillis);
                        jSONObject2.put("4", bVar.s());
                        jSONObject.put("reason", jSONObject2);
                        jSONObject.put("tp", String.valueOf(this.c));
                        jSONObject.put("tk", obj2);
                        jSONObject.put("pd", String.valueOf(Process.myPid()));
                        jSONObject.put("lrc", String.valueOf(bVar.E()));
                        jSONObject.put("cc", bVar.F());
                        strG = bVar.G();
                        if (!TextUtils.isEmpty(strG)) {
                            jSONObject.put("dc", String.valueOf(com.baidu.mshield.x6.e.d.a(bVar.H(), strG)));
                        }
                        jSONObject.put("lre", bVar.D());
                        if (bVar.m()) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        jSONObject.put("ipo", obj);
                        strF = com.baidu.mshield.x6.e.f.f(this.f18547a);
                        if (TextUtils.isEmpty(strF)) {
                            jSONObject.put("rmf", "");
                        } else {
                            try {
                                jSONObject.put("rmf", new JSONObject(strF).optString("2", ""));
                            } catch (Throwable th2) {
                                com.baidu.mshield.x6.e.f.a(th2);
                            }
                        }
                        a(jSONObject);
                        bVar.h(0);
                        strA = "";
                        try {
                            strA = com.baidu.mshield.utility.c.a(this.f18547a);
                        } catch (Throwable th3) {
                            com.baidu.mshield.x6.e.f.a(th3);
                        }
                        if (TextUtils.isEmpty(strA)) {
                            strA = "";
                        }
                        jSONObject.put(EngineImpl.KEY_CUID, strA);
                        jSONObjectA = com.baidu.mshield.x6.e.f.a(this.f18547a, jSONObject, com.baidu.mshield.x6.e.g.f18577d, false);
                        iA = com.baidu.mshield.x6.e.l.a(this.f18547a, jSONObjectA.toString(), this.f18549d);
                        for (i3 = 1; iA == -100 && i3 < 3; i3++) {
                            Thread.sleep(2000L);
                            iA = com.baidu.mshield.x6.e.l.a(this.f18547a, jSONObjectA.toString(), this.f18549d);
                        }
                        if (iA == -100) {
                            bVar.d(false);
                            if (com.baidu.mshield.b.a.d.b(this.f18547a)) {
                                f.a(this.f18547a).a(300000L);
                            }
                        } else {
                            bVar.a(jCurrentTimeMillis);
                            bVar.h(1);
                        }
                    } else {
                        if (!TextUtils.isEmpty(strC)) {
                            strB = strC;
                        }
                        if (TextUtils.isEmpty(strB)) {
                            strA2 = strB;
                        } else {
                            strA2 = strB;
                        }
                        Object objA4 = com.baidu.mshield.utility.c.a(this.f18547a);
                        jSONObject = new JSONObject();
                        jSONObject.put("token", strA2);
                        jSONObject.put("ut", com.baidu.mshield.x6.e.f.h(this.f18547a));
                        jSONObject.put("magic", objA);
                        jSONObject.put("token_rt", this.f18548b.d());
                        bVar = new com.baidu.mshield.x6.a.b(this.f18547a);
                        bVar.g(this.c);
                        Object objA5 = com.baidu.mshield.utility.c.a(this.f18547a);
                        jSONObject.put("mz", objA4);
                        jSONObject.put(com.quick.qt.analytics.pro.j.aK, com.baidu.mshield.x6.e.b.c(this.f18547a));
                        jSONObject.put(az.al, objA5);
                        jSONObject.put("act_st", String.valueOf(this.f18549d));
                        jSONObject.put("chn_st", com.baidu.mshield.x6.e.f.a(this.f18547a, "plc95", false) ? "1" : "0");
                        jSONObject.put("os_ver", EngineImpl.getInstance(this.f18547a).getPropertyByType("arl"));
                        jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("1", bVar.q());
                        jSONObject3.put("2", bVar.r());
                        jSONObject3.put("3", jCurrentTimeMillis);
                        jSONObject3.put("4", bVar.s());
                        jSONObject.put("reason", jSONObject3);
                        jSONObject.put("tp", String.valueOf(this.c));
                        jSONObject.put("tk", obj2);
                        jSONObject.put("pd", String.valueOf(Process.myPid()));
                        jSONObject.put("lrc", String.valueOf(bVar.E()));
                        jSONObject.put("cc", bVar.F());
                        strG = bVar.G();
                        if (!TextUtils.isEmpty(strG)) {
                            jSONObject.put("dc", String.valueOf(com.baidu.mshield.x6.e.d.a(bVar.H(), strG)));
                        }
                        jSONObject.put("lre", bVar.D());
                        if (bVar.m()) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        jSONObject.put("ipo", obj);
                        strF = com.baidu.mshield.x6.e.f.f(this.f18547a);
                        if (TextUtils.isEmpty(strF)) {
                            jSONObject.put("rmf", "");
                        } else {
                            jSONObject.put("rmf", new JSONObject(strF).optString("2", ""));
                        }
                        a(jSONObject);
                        bVar.h(0);
                        strA = "";
                        strA = com.baidu.mshield.utility.c.a(this.f18547a);
                        if (TextUtils.isEmpty(strA)) {
                            strA = "";
                        }
                        jSONObject.put(EngineImpl.KEY_CUID, strA);
                        jSONObjectA = com.baidu.mshield.x6.e.f.a(this.f18547a, jSONObject, com.baidu.mshield.x6.e.g.f18577d, false);
                        iA = com.baidu.mshield.x6.e.l.a(this.f18547a, jSONObjectA.toString(), this.f18549d);
                        while (iA == -100) {
                            Thread.sleep(2000L);
                            iA = com.baidu.mshield.x6.e.l.a(this.f18547a, jSONObjectA.toString(), this.f18549d);
                        }
                        if (iA == -100) {
                            bVar.d(false);
                            if (com.baidu.mshield.b.a.d.b(this.f18547a)) {
                                f.a(this.f18547a).a(300000L);
                            }
                        } else {
                            bVar.a(jCurrentTimeMillis);
                            bVar.h(1);
                        }
                    }
                    i.f18555b = false;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            com.baidu.mshield.x6.e.f.a(th5);
        }
        i.f18555b = false;
    }

    public e(Context context, int i3, int i10) {
        this.f18547a = context;
        this.c = i3;
        this.f18549d = i10;
        this.f18548b = new com.baidu.mshield.x6.a.c(context);
    }

    public final void a(JSONObject jSONObject) {
        Throwable th;
        String strOptString;
        String str;
        Object obj;
        String str2;
        String strOptString2 = "";
        try {
            String strF = com.baidu.mshield.x6.e.f.f(this.f18547a);
            if (TextUtils.isEmpty(strF)) {
                str2 = "";
                obj = str2;
            } else {
                JSONObject jSONObject2 = new JSONObject(strF);
                String strOptString3 = jSONObject2.optString("1");
                if (TextUtils.isEmpty(strOptString3)) {
                    str = "";
                } else {
                    str = new String(com.baidu.mshield.b.a.c.b(Base64.decode(strOptString3.getBytes(), 0)), "utf-8");
                    com.baidu.mshield.b.c.a.a("doRmfDetect ungzDrf : ".concat(str));
                }
                try {
                    strOptString = jSONObject2.optString("3");
                    try {
                        strOptString2 = jSONObject2.optString("2");
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            com.baidu.mshield.x6.e.f.a(th);
                            try {
                                jSONObject.put("15094", com.baidu.mshield.x6.e.f.b(th));
                            } catch (Throwable th3) {
                                com.baidu.mshield.x6.e.f.a(th3);
                            }
                        } catch (Throwable th4) {
                            com.baidu.mshield.x6.e.f.a(th4);
                            return;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    strOptString = "";
                }
                obj = strOptString;
                str2 = strOptString2;
                strOptString2 = str;
            }
        } catch (Throwable th6) {
            th = th6;
            strOptString = "";
            str = strOptString;
        }
        jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
        com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18547a);
        String strV = bVar.v();
        if (TextUtils.isEmpty(strV)) {
            strV = MqttTopic.MULTI_LEVEL_WILDCARD;
        }
        boolean zA = com.baidu.mshield.x6.e.f.a(this.f18547a, false);
        jSONObject.put("15082", str2 + MqttTopic.MULTI_LEVEL_WILDCARD + strV + MqttTopic.MULTI_LEVEL_WILDCARD + (zA ? 1 : 0));
        jSONObject.put("15083", obj);
        String strQ = bVar.Q();
        if (TextUtils.isEmpty(strQ)) {
            strQ = MqttTopic.MULTI_LEVEL_WILDCARD;
        }
        jSONObject.put("15112", str2 + MqttTopic.MULTI_LEVEL_WILDCARD + strQ + MqttTopic.MULTI_LEVEL_WILDCARD + (zA ? 1 : 0));
        boolean zH = com.baidu.xclient.gdid.a.h(this.f18547a);
        jSONObject.put("15006", zH ? "1" : "0");
        if (TextUtils.isEmpty(strOptString2)) {
            com.baidu.mshield.b.c.a.a("real machine sig is empty");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zH) {
            String strA = a(strOptString2, true);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            com.baidu.mshield.b.c.a.a("cpp param 2 result : " + strA);
            jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
            jSONObject.put("15085", strA);
            jSONObject.put("isj", "0");
            jSONObject.put("ise", "1");
            com.baidu.mshield.b.c.a.b("native cpp=" + strA);
            return;
        }
        String strA2 = a(strOptString2, false);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        com.baidu.mshield.b.c.a.a("java param 2 result : " + strA2);
        jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis));
        jSONObject.put("15085", strA2);
        jSONObject.put("isj", "1");
        jSONObject.put("ise", "0");
    }

    public final String a(String str, boolean z10) {
        String strValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    int iOptInt = jSONObjectOptJSONObject.optInt("eid");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("pattern");
                    String strOptString = jSONObjectOptJSONObject.optString(MapController.ITEM_LAYER_TAG);
                    String strOptString2 = jSONObjectOptJSONObject.optString(TmpConstant.PROPERTY_VALUE);
                    if (iOptInt2 != 0) {
                        str2 = "";
                        if (iOptInt2 == 2 || iOptInt2 == 3) {
                            String[] strArrSplit = strOptString.split("\\|");
                            String str3 = strArrSplit[0];
                            String str4 = strArrSplit[1];
                            str2 = strArrSplit.length == 3 ? strArrSplit[2] : "";
                            if (iOptInt2 == 2) {
                                if (z10) {
                                    strValueOf = (String) com.baidu.xclient.gdid.a.a(25, strOptString, strOptString2, (Object) null);
                                } else {
                                    strValueOf = com.baidu.mshield.x6.e.j.a(str3, str4, str2, strOptString2);
                                }
                            } else if (z10) {
                                strValueOf = (String) com.baidu.xclient.gdid.a.a(26, strOptString, strOptString2, (Object) null);
                            } else {
                                strValueOf = com.baidu.mshield.x6.e.j.b(str3, str4, str2, strOptString2);
                            }
                        }
                        jSONObject.put(String.valueOf(iOptInt), str2);
                    } else if (z10) {
                        strValueOf = (String) com.baidu.xclient.gdid.a.a(24, strOptString, strOptString2, (Object) null);
                    } else {
                        strValueOf = String.valueOf(com.baidu.mshield.x6.e.f.a(strOptString));
                    }
                    str2 = strValueOf;
                    jSONObject.put(String.valueOf(iOptInt), str2);
                } catch (Throwable th) {
                    com.baidu.mshield.x6.e.f.a(th);
                }
            }
        } catch (Throwable th2) {
            com.baidu.mshield.x6.e.f.a(th2);
        }
        return jSONObject.toString();
    }
}
