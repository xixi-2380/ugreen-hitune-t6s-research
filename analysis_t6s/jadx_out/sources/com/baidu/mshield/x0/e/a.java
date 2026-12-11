package com.baidu.mshield.x0.e;

import android.content.Context;
import android.os.Debug;
import android.text.TextUtils;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.b.d;
import com.baidu.mshield.x0.f.c;
import com.baidu.mshield.x6.EngineImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f18489a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f18490b = -1;
    public static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f18491d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f18492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Map<Integer, Boolean> f18493f = new HashMap(100);

    public static String a(Context context, String str, int i3, String str2) {
        synchronized (a.class) {
            try {
                com.baidu.mshield.b.c.a.b("accountId: " + str + " eventId: " + i3);
                com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
                ArrayList arrayList = new ArrayList();
                try {
                    String strA = d.a(context, aVar, "plc104", "7");
                    if (!TextUtils.isEmpty(strA)) {
                        JSONArray jSONArray = new JSONArray(strA);
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            arrayList.add(jSONArray.getString(i10));
                        }
                    }
                } catch (Throwable th) {
                    d.a(th);
                }
                if (f18491d == -1) {
                    f18491d = aVar.m();
                }
                if (f18492e == 0) {
                    f18492e = aVar.n();
                }
                if (!arrayList.contains(String.valueOf(i3))) {
                    return "";
                }
                if (f18493f.get(Integer.valueOf(i3)) == null && f18493f.size() <= 100) {
                    f18493f.put(Integer.valueOf(i3), Boolean.TRUE);
                } else if (System.currentTimeMillis() - f18492e < f18491d * 1000) {
                    return "";
                }
                new com.baidu.mshield.x0.f.a().a(context, 2, 0, 0L);
                EngineImpl.getInstance(context).bdsd(4, false);
                aVar.f(System.currentTimeMillis());
                f18492e = System.currentTimeMillis();
                return "";
            } catch (Throwable th2) {
                d.a(th2);
            }
        }
    }

    public static void b(Context context, JSONObject jSONObject) {
        try {
            if (d.a(context, "plc36", true)) {
                jSONObject.put("30", String.valueOf(c.a(context)));
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void c(Context context, JSONObject jSONObject) {
        String strD;
        try {
            if (d.a(context, "plc84", true)) {
                try {
                    strD = c.d(context);
                } catch (Throwable th) {
                    d.a(th);
                    strD = "";
                }
                jSONObject.put("71", strD);
            }
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public static void d(Context context, JSONObject jSONObject) {
        try {
            if (d.a(context, "plc71", false)) {
                jSONObject.put("59", a(c.e(context)));
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static boolean e(Context context, JSONObject jSONObject) {
        try {
            boolean zA = d.a(context, "plc18", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_PROXY  status : " + zA);
            if (zA) {
                c = d.e();
                com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
                String strB = aVar.b("n_l_c_n_k_p_p");
                String strA = TextUtils.isEmpty(c) ? " " : e.a(c);
                aVar.b("n_l_c_n_k_p_p", strA);
                com.baidu.mshield.b.c.a.b("report debug : 10 compare: " + strB + " : " + strA);
                jSONObject.put("10", c);
                if (strA != null && !strA.equalsIgnoreCase(strB)) {
                    return true;
                }
            } else {
                c = "";
            }
            com.baidu.mshield.b.c.a.b("getSafetyFactor proxyIp finish Time:" + c);
            return false;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static boolean f(Context context, JSONObject jSONObject) {
        String[] strArr;
        try {
            boolean zA = d.a(context, "plc15", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_SAFE_SCAN_COMMON status : " + zA);
            if (zA) {
                JSONObject jSONObjectO = d.o(context);
                com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
                String strB = aVar.b("n_l_c_n_k_i_r");
                StringBuilder sb2 = new StringBuilder();
                int i3 = 0;
                while (true) {
                    strArr = d.f18470b;
                    if (i3 >= strArr.length) {
                        break;
                    }
                    sb2.append(jSONObjectO.opt(Integer.toString(i3)));
                    i3++;
                }
                sb2.append(jSONObjectO.opt(Integer.toString(strArr.length)));
                sb2.toString().contains("1");
                String strA = e.a(sb2.toString());
                aVar.b("n_l_c_n_k_i_r", strA);
                com.baidu.mshield.b.c.a.b("report debug : 12 compare: " + strB + " : " + strA);
                jSONObject.put("12", jSONObjectO);
                if (strA != null && !strA.equalsIgnoreCase(strB)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return false;
    }

    public static boolean g(Context context, JSONObject jSONObject) {
        try {
            boolean zA = d.a(context, "plc20", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_USB_DEBUG  status : " + zA);
            if (zA) {
                f18490b = d.n(context) ? 1 : 0;
                com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
                String strB = aVar.b("n_l_c_n_k_d_m");
                String strValueOf = String.valueOf(f18490b);
                aVar.b("n_l_c_n_k_d_m", strValueOf);
                com.baidu.mshield.b.c.a.b("report debug : 7 compare: " + strB + " : " + strValueOf);
                jSONObject.put("7", strValueOf);
                StringBuilder sb2 = new StringBuilder("getSafetyFactor isDebugMode finish Time:");
                sb2.append(f18490b);
                com.baidu.mshield.b.c.a.b(sb2.toString());
                if (!strValueOf.equalsIgnoreCase(strB)) {
                    return true;
                }
            } else {
                f18490b = -1;
            }
            return false;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static void h(Context context, JSONObject jSONObject) {
        try {
            int i3 = 1;
            if (!d.a(context, "plc03", true)) {
                f18489a = -1;
                return;
            }
            com.baidu.mshield.b.c.a.b("injectStatus is true");
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) com.baidu.xclient.gdid.a.a(19, context.getPackageName(), d.p(context), Integer.valueOf(aVar.o()));
            com.baidu.mshield.b.c.a.b("jni inject result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(str)) {
                if (!str.startsWith("1")) {
                    i3 = str.startsWith("-1") ? -1 : 0;
                }
                f18489a = i3;
                com.baidu.mshield.b.c.a.b("injectRet is not empty, isjnject: " + f18489a);
            }
            jSONObject.put("1", TextUtils.isEmpty(str) ? "" : str);
            com.baidu.mshield.b.c.a.b("getSafetyFactor isInject finish Time: " + str);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.b("load jni lib fail: " + th);
            d.a(th);
        }
    }

    public static boolean i(Context context, JSONObject jSONObject) {
        try {
            boolean zA = d.a(context, "plc16", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_APP_DEBUG  status : " + zA);
            if (!zA) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) com.baidu.xclient.gdid.a.a(18, d.p(context), (Object) null, (Object) null);
            com.baidu.mshield.b.c.a.b("jni debug result=" + str + ", time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            StringBuilder sb2 = new StringBuilder("Debug.isDebuggerConnected()=");
            sb2.append(Debug.isDebuggerConnected());
            com.baidu.mshield.b.c.a.b(sb2.toString());
            if (!TextUtils.isEmpty(str) && !str.startsWith("1")) {
                str.startsWith("-1");
            }
            String strA = TextUtils.isEmpty(str) ? " " : e.a(str);
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
            String strB = aVar.b("n_l_c_n_k_i_d");
            aVar.b("n_l_c_n_k_i_d", strA);
            com.baidu.mshield.b.c.a.b("report debug : 2 compare: " + strB + " : " + strA + ":-" + str);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("2", str);
            return (strA == null || strA.equalsIgnoreCase(strB)) ? false : true;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static void j(Context context, JSONObject jSONObject) {
        try {
            boolean zA = d.a(context, "plc83", true);
            com.baidu.mshield.b.c.a.b("new roo=" + zA);
            if (zA) {
                jSONObject.put("69", "");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = (String) com.baidu.xclient.gdid.a.a(20, (Object) null, (Object) null, (Object) null);
                com.baidu.mshield.b.c.a.b("jni root result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                jSONObject.put("69", str);
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void a(Context context, JSONObject jSONObject) {
        h(context, jSONObject);
        i(context, jSONObject);
        g(context, jSONObject);
        f(context, jSONObject);
        b(context, jSONObject);
        c(context, jSONObject);
        d(context, jSONObject);
        e(context, jSONObject);
        j(context, jSONObject);
    }

    public static String a(List<String> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next());
                stringBuffer.append(";");
            }
            return stringBuffer.substring(0, stringBuffer.length() - 1);
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }
}
