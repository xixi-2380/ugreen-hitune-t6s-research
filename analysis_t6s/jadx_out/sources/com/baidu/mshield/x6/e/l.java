package com.baidu.mshield.x6.e;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mshield.x6.EngineImpl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18579a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f18580b = "";
    public static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f18581d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f18582e = "";

    public static int a(Context context, String str) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strJ;
        String strD;
        String strC;
        String strB;
        String strD2;
        String strC2;
        synchronized (l.class) {
            try {
                com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
                if (System.currentTimeMillis() - bVar.t() < 300000) {
                    return -1;
                }
                String strOptString4 = null;
                String strA = new com.baidu.mshield.x6.c.a(context, null).a(str);
                bVar.b(System.currentTimeMillis());
                com.baidu.mshield.b.c.a.c("ret: " + strA);
                if (TextUtils.isEmpty(strA)) {
                    return -1;
                }
                JSONObject jSONObject = new JSONObject(strA);
                try {
                    strOptString = jSONObject.optString("status");
                } catch (Throwable th) {
                    f.a(th);
                    strOptString = null;
                }
                try {
                    strOptString2 = jSONObject.optString("xid");
                } catch (Throwable th2) {
                    f.a(th2);
                    strOptString2 = null;
                }
                try {
                    strOptString3 = jSONObject.optString("bs");
                } catch (Throwable th3) {
                    f.a(th3);
                    strOptString3 = null;
                }
                if (strOptString != null && strOptString.equals("99999999")) {
                    return -99;
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (com.baidu.mshield.x6.b.b.a()) {
                        strB = new com.baidu.mshield.x6.a.b(context).c();
                        strD2 = b.d(context, "x_o_b_d");
                        strC2 = b.c(context, ".x_o_b_d");
                    } else {
                        strB = new com.baidu.mshield.x6.a.b(context).b();
                        strD2 = b.d(context, "x_b_d");
                        strC2 = b.c(context, ".x_b_d");
                    }
                    if (!strOptString2.equals(strD2) || !strOptString2.equals(strC2) || !strOptString2.equals(strB)) {
                        b.a(context, strOptString2);
                    }
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    if (com.baidu.mshield.x6.b.b.a()) {
                        strJ = new com.baidu.mshield.x6.a.b(context).k();
                        strD = b.d(context, "g_m_o_bs");
                        strC = b.c(context, ".g_m_o_bs");
                    } else {
                        strJ = new com.baidu.mshield.x6.a.b(context).j();
                        strD = b.d(context, "g_m_b_s");
                        strC = b.c(context, ".g_m_b_s");
                    }
                    if (!strOptString3.equals(strD) || !strOptString3.equals(strC) || !strOptString3.equals(strJ)) {
                        b.e(context, strOptString3);
                    }
                }
                try {
                    strOptString4 = jSONObject.optString("ver");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        b.b(context, strOptString4);
                    }
                } catch (Throwable th4) {
                    com.baidu.mshield.b.c.a.c("1" + th4.toString());
                    f.a(th4);
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    b.b(context, strOptString4);
                }
                return 0;
            } catch (Throwable th5) {
                com.baidu.mshield.b.c.a.c("2" + th5.toString());
                f.a(th5);
                return -1;
            }
        }
    }

    public static void b(Context context, String str) {
        int i3;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            JSONObject jSONObject = new JSONObject(str);
            com.baidu.mshield.b.c.a.a("sdata:" + str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("1");
            if (jSONObjectOptJSONObject != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18518a, jSONObjectOptJSONObject.toString());
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("2");
            if (jSONObjectOptJSONObject2 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18519b, jSONObjectOptJSONObject2.toString());
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject3 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.c, jSONObjectOptJSONObject3.toString());
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("4");
            if (jSONObjectOptJSONObject4 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18520d, jSONObjectOptJSONObject4.toString());
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("5");
            if (jSONObjectOptJSONObject5 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18521e, jSONObjectOptJSONObject5.toString());
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("6");
            if (jSONObjectOptJSONObject6 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18522f, jSONObjectOptJSONObject6.toString());
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("7");
            if (jSONObjectOptJSONObject7 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18523g, jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("8");
            if (jSONObjectOptJSONObject8 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18524h, jSONObjectOptJSONObject8.toString());
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("9");
            if (jSONObjectOptJSONObject9 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18525i, jSONObjectOptJSONObject9.toString());
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("10");
            if (jSONObjectOptJSONObject10 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.j, jSONObjectOptJSONObject10.toString());
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("11");
            if (jSONObjectOptJSONObject11 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.k, jSONObjectOptJSONObject11.toString());
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("12");
            if (jSONObjectOptJSONObject12 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18526l, jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("13");
            if (jSONObjectOptJSONObject13 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18527m, jSONObjectOptJSONObject13.toString());
            }
            JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("14");
            if (jSONObjectOptJSONObject14 != null) {
                try {
                    JSONObject jSONObjectOptJSONObject15 = jSONObjectOptJSONObject14.optJSONObject("2");
                    if (jSONObjectOptJSONObject15 != null && jSONObjectOptJSONObject15.has("1")) {
                        String strOptString = jSONObjectOptJSONObject15.optString("1");
                        com.baidu.mshield.b.c.a.a("14 prv 1 origin : " + strOptString);
                        jSONObjectOptJSONObject15.put("1", Base64.encodeToString(com.baidu.mshield.b.a.c.a(strOptString.getBytes()), 0));
                        jSONObjectOptJSONObject14.put("2", jSONObjectOptJSONObject15);
                    }
                } catch (Throwable th) {
                    f.a(th);
                }
                bVar.a(com.baidu.mshield.x6.a.b.f18528n, jSONObjectOptJSONObject14.toString());
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject16 != null) {
                try {
                    JSONObject jSONObject2 = jSONObjectOptJSONObject16.getJSONObject("2");
                    if (jSONObject2 != null && (i3 = jSONObject2.getInt("1")) != bVar.i() && i3 > 0) {
                        bVar.b(i3);
                    }
                } catch (Throwable th2) {
                    f.a(th2);
                }
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("19");
            if (jSONObjectOptJSONObject17 != null) {
                com.baidu.mshield.b.c.a.a("emulator retry policy:" + jSONObjectOptJSONObject17.toString());
                JSONObject jSONObjectOptJSONObject18 = jSONObjectOptJSONObject17.optJSONObject("2");
                StringBuilder sb2 = new StringBuilder("emulator 2 json:");
                sb2.append(jSONObjectOptJSONObject18);
                com.baidu.mshield.b.c.a.a(sb2.toString() == null ? TmpConstant.GROUP_ROLE_UNKNOWN : jSONObjectOptJSONObject18.toString());
                if (jSONObjectOptJSONObject18 != null) {
                    int iOptInt = jSONObjectOptJSONObject18.optInt("1", 0);
                    com.baidu.mshield.b.c.a.a("emulator set totalCount:" + iOptInt);
                    bVar.c(iOptInt);
                }
            }
            JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject19 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18529o, jSONObjectOptJSONObject19.toString());
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("22");
            if (jSONObjectOptJSONObject20 != null) {
                JSONObject jSONObjectOptJSONObject21 = jSONObjectOptJSONObject20.optJSONObject("2");
                com.baidu.mshield.b.c.a.b("intervalJson=" + jSONObjectOptJSONObject21);
                if (jSONObjectOptJSONObject21 != null) {
                    bVar.d(jSONObjectOptJSONObject21.optInt("1", Opcodes.GETFIELD));
                    bVar.e(jSONObjectOptJSONObject21.optInt("2", 360));
                    bVar.f(jSONObjectOptJSONObject21.optInt("3", 360));
                    bVar.l(jSONObjectOptJSONObject21.optInt("6", 10));
                    bVar.j(jSONObjectOptJSONObject21.optInt("7", 10));
                }
            }
            JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("23");
            if (jSONObjectOptJSONObject22 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18530p, jSONObjectOptJSONObject22.toString());
            }
            JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("24");
            if (jSONObjectOptJSONObject23 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18531q, jSONObjectOptJSONObject23.toString());
            }
            JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject("25");
            if (jSONObjectOptJSONObject24 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18532r, jSONObjectOptJSONObject24.toString());
            }
            JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject("26");
            if (jSONObjectOptJSONObject25 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18533s, jSONObjectOptJSONObject25.toString());
            }
            JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("27");
            if (jSONObjectOptJSONObject26 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18534t, jSONObjectOptJSONObject26.toString());
            }
            JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject("28");
            if (jSONObjectOptJSONObject27 != null) {
                bVar.a(com.baidu.mshield.x6.a.b.f18535u, jSONObjectOptJSONObject27.toString());
            }
            bVar.j(f.c());
            com.baidu.mshield.b.c.a.a("pull static Policy for load success");
        } catch (Throwable th3) {
            f.a(th3);
        }
    }

    public static boolean a(Context context) {
        try {
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - bVar.K() > 86400000) {
                bVar.k(1);
                bVar.d(jCurrentTimeMillis);
                com.baidu.mshield.b.c.a.a("time limit , reset last time and count");
            }
            int iJ = bVar.J();
            if (iJ < bVar.I()) {
                int i3 = iJ + 1;
                bVar.k(i3);
                com.baidu.mshield.b.c.a.a("count not limit return true , count : " + i3);
                return true;
            }
            com.baidu.mshield.b.c.a.a("count limit return false ");
            return false;
        } catch (Throwable th) {
            f.a(th);
            return false;
        }
    }

    public static int a(Context context, String str, int i3) {
        String strOptString;
        try {
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            if (!com.baidu.mshield.b.a.d.b(context)) {
                bVar.h(-1);
                return -100;
            }
            String strB = new com.baidu.mshield.x6.c.a(context, null).b(str);
            if (TextUtils.isEmpty(strB)) {
                if (bVar.E() == 0) {
                    bVar.h(-2);
                }
                return -100;
            }
            bVar.u(strB);
            JSONObject jSONObject = new JSONObject(strB);
            com.baidu.mshield.x6.a.c cVar = new com.baidu.mshield.x6.a.c(context);
            try {
                String strOptString2 = jSONObject.optString("token");
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (i3 == 1) {
                        cVar.b(strOptString2);
                        cVar.d(String.valueOf(System.currentTimeMillis()));
                    } else {
                        cVar.a(strOptString2);
                        cVar.c(String.valueOf(System.currentTimeMillis()));
                        cVar.b("");
                        cVar.d("");
                        bVar.c(System.currentTimeMillis());
                    }
                }
                bVar.d(true);
            } catch (Throwable th) {
                f.a(th);
            }
            try {
                strOptString = jSONObject.optString("nc");
            } catch (Throwable th2) {
                f.a(th2);
                strOptString = "";
            }
            if (bVar.m()) {
                bVar.e(false);
            }
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject != null) {
                    if (f.a(context, false)) {
                        bVar.x(jSONObjectOptJSONObject.toString());
                        f18582e = "";
                    } else {
                        f18582e = jSONObjectOptJSONObject.toString();
                        bVar.O();
                    }
                    com.baidu.mshield.b.c.a.a("getZidChecktor ungzRmf : ".concat(new String(com.baidu.mshield.b.a.c.b(Base64.decode(jSONObjectOptJSONObject.optString("1").getBytes(), 0)), "utf-8")));
                } else {
                    f18582e = "";
                }
            } catch (Throwable th3) {
                f.a(th3);
            }
            if (!((TextUtils.equals(strOptString, "1") || (jSONObject.has("nt") && jSONObject.optInt("nt") > 0)) ? a(context) : false)) {
                return 0;
            }
            try {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "1")) {
                    com.baidu.mshield.x6.d.i.a(context).a(2, true);
                }
            } catch (Throwable th4) {
                f.a(th4);
            }
            try {
                int iOptInt = jSONObject.optInt("op");
                bVar.w(jSONObject.optJSONArray("da").toString());
                bVar.i(iOptInt);
                if (jSONObject.has("nt") && jSONObject.optInt("nt") > 0) {
                    bVar.d(false);
                    com.baidu.mshield.x6.e.a.c.a().a(new m(jSONObject.optInt("nt"), context));
                }
                return 0;
            } catch (Throwable th5) {
                f.a(th5);
                return -100;
            }
        } catch (Throwable th6) {
            f.a(th6);
            try {
                com.baidu.mshield.x6.a.b bVar2 = new com.baidu.mshield.x6.a.b(context);
                if (bVar2.E() == 0) {
                    bVar2.h(-4);
                }
            } catch (Throwable th7) {
                f.a(th7);
            }
            return -100;
        }
    }

    public static String b(Context context) {
        try {
            com.baidu.mshield.x6.c.a aVar = new com.baidu.mshield.x6.c.a(context, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("4", com.baidu.mshield.b.b.a.a(context));
            JSONObject jSONObject2 = new JSONObject();
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("1", bVar.u());
            String strY = bVar.y();
            if (TextUtils.isEmpty(strY)) {
                String str = Build.MANUFACTURER;
                com.baidu.mshield.b.c.a.a(" manufacturer: " + str.toLowerCase());
                if (!TextUtils.isEmpty(str)) {
                    strY = com.baidu.mshield.b.f.e.a(str.toLowerCase());
                    bVar.p(strY);
                }
            }
            jSONObject3.put("2", strY);
            String strX = bVar.x();
            if (TextUtils.isEmpty(strX)) {
                String propertyByType = EngineImpl.getInstance(context).getPropertyByType("mod");
                com.baidu.mshield.b.c.a.a(" model: " + propertyByType.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType)) {
                    strX = com.baidu.mshield.b.f.e.a(propertyByType.toLowerCase());
                    bVar.o(strX);
                }
            }
            jSONObject3.put("3", strX);
            String strZ = bVar.z();
            if (TextUtils.isEmpty(strZ)) {
                String lowerCase = Build.ID.toLowerCase();
                com.baidu.mshield.b.c.a.a(" buildId: " + lowerCase);
                strZ = com.baidu.mshield.b.f.e.a(lowerCase);
                bVar.q(strZ);
            }
            jSONObject3.put("4", strZ);
            String strB = bVar.B();
            if (TextUtils.isEmpty(strB)) {
                String strC = com.baidu.mshield.b.a.g.c();
                com.baidu.mshield.b.c.a.a(" romName: " + strC.toLowerCase());
                if (!TextUtils.isEmpty(strC)) {
                    strB = com.baidu.mshield.b.f.e.a(strC.toLowerCase());
                    bVar.s(strB);
                }
            }
            jSONObject3.put("5", strB);
            String strC2 = bVar.C();
            if (TextUtils.isEmpty(strC2)) {
                String strD = com.baidu.mshield.b.a.g.d();
                com.baidu.mshield.b.c.a.a(" romVersion: " + strD.toLowerCase());
                if (!TextUtils.isEmpty(strD)) {
                    strC2 = com.baidu.mshield.b.f.e.a(strD.toLowerCase());
                    bVar.t(strC2);
                }
            }
            jSONObject3.put("6", strC2);
            String strA = bVar.A();
            if (TextUtils.isEmpty(strA)) {
                String propertyByType2 = EngineImpl.getInstance(context).getPropertyByType("arv");
                com.baidu.mshield.b.c.a.a(" romVersion: " + propertyByType2.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType2)) {
                    strA = com.baidu.mshield.b.f.e.a(propertyByType2.toLowerCase());
                    bVar.r(strA);
                }
            }
            jSONObject3.put("7", strA);
            String strF = f.f(context);
            if (TextUtils.isEmpty(strF)) {
                jSONObject3.put("9", "");
            } else {
                try {
                    jSONObject3.put("9", new JSONObject(strF).optString("2", ""));
                } catch (Throwable th) {
                    f.a(th);
                }
            }
            jSONObject2.put("f", jSONObject3);
            jSONObject.put("module_section", new JSONArray().put(jSONObject2));
            com.baidu.mshield.b.c.a.a("f/2/sig post body : " + jSONObject.toString());
            return aVar.c(jSONObject.toString());
        } catch (Throwable unused) {
            return "";
        }
    }
}
