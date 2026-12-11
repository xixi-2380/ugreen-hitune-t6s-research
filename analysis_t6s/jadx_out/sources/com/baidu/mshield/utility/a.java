package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import androidx.compose.foundation.text.o;
import com.baidu.mshield.MyProvider;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.rp.Report;
import com.baidu.mshield.x0.EngineImpl;
import com.jieli.component.utils.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18433a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f18434b = null;
    public static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f18435d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f18436e = -1;

    public static String a(Context context) {
        try {
            StringBuilder sb2 = new StringBuilder("host=");
            String str = f.f18442a;
            sb2.append(str);
            com.baidu.mshield.b.c.a.b(sb2.toString());
            return new String(F.getInstance().ad(Base64.decode(str, 0), "30212102dicudiab".getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String[] b(Context context) {
        String str = f18433a;
        String str2 = f18434b;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.baidu.mshield.b.c.a.b("get key key select by in memory!");
            return new String[]{str, str2};
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strD = com.baidu.mshield.sharedpreferences.a.a(context).d();
            if (!TextUtils.isEmpty(strD)) {
                String[] strArrSplit = strD.split("-");
                if (strArrSplit.length == 2) {
                    com.baidu.mshield.b.c.a.b("get key key select by  from Info");
                    return strArrSplit;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strE = com.baidu.mshield.sharedpreferences.a.a(context).e();
            if (!TextUtils.isEmpty(strE)) {
                String[] strArrSplit2 = strE.split("-");
                if (strArrSplit2.length == 2) {
                    com.baidu.mshield.b.c.a.b("get key key select by  in mark");
                    return strArrSplit2;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.baidu.mshield.b.c.a.b("get key key select by by default");
            str = "985050001";
            str2 = "83162820e470e3b72501f0683504560e";
        }
        return new String[]{str, str2};
    }

    public static String[] c(Context context) {
        if (!TextUtils.isEmpty(f18433a) && !TextUtils.isEmpty(f18434b)) {
            return new String[]{f18433a, f18434b};
        }
        String strD = com.baidu.mshield.sharedpreferences.a.a(context).d();
        if (TextUtils.isEmpty(strD)) {
            return new String[0];
        }
        String[] strArrSplit = strD.split("-");
        if (strArrSplit == null || strArrSplit.length != 2) {
            return new String[2];
        }
        f18433a = strArrSplit[0];
        f18434b = strArrSplit[1];
        return strArrSplit;
    }

    public static void d(Context context) {
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
        if (System.currentTimeMillis() - aVarA.h() <= 86400000) {
            aVarA.e(aVarA.l() + 1);
            return;
        }
        HashMap map = new HashMap();
        map.put("0", Integer.valueOf(aVarA.l() + 1));
        aVarA.e(0);
        aVarA.i();
        a(context, "1067119", map);
    }

    public static JSONObject e(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strE = com.baidu.xclient.gdid.a.e(context);
            if (strE == null) {
                strE = "";
            }
            jSONObject.put("0", strE);
            String strD = com.baidu.xclient.gdid.a.d(context);
            if (strD == null) {
                strD = "";
            }
            jSONObject.put("1", strD);
            String strG = com.baidu.xclient.gdid.a.g(context);
            if (strG == null) {
                strG = "";
            }
            jSONObject.put("2", strG);
            String str = Build.HOST;
            if (str == null) {
                str = "";
            }
            jSONObject.put("3", str);
            String strA = c.a();
            if (strA == null) {
                strA = "";
            }
            jSONObject.put("4", strA);
            String strF = com.baidu.xclient.gdid.a.f(context);
            if (strF == null) {
                strF = "";
            }
            jSONObject.put("5", strF);
            String str2 = Build.VERSION.CODENAME;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("6", str2);
            String str3 = Build.VERSION.INCREMENTAL;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("7", str3);
            jSONObject.put("8", c.a(context));
            String strC = com.baidu.xclient.gdid.a.c(context);
            if (strC == null) {
                strC = "";
            }
            jSONObject.put("9", strC);
            String strA2 = com.baidu.mshield.core.a.a("mod");
            if (strA2 == null) {
                strA2 = "";
            }
            jSONObject.put("10", strA2);
            jSONObject.put("11", c.i(context));
            String strA3 = com.baidu.mshield.core.a.a("arv");
            if (strA3 == null) {
                strA3 = "";
            }
            jSONObject.put("12", strA3);
            jSONObject.put("13", c.b(context));
            jSONObject.put("14", "");
            jSONObject.put("15", c.j(context));
            jSONObject.put("16", c.l(context));
            jSONObject.put("17", c.m(context));
            jSONObject.put("18", c.n(context));
            jSONObject.put("20", com.baidu.mshield.core.a.a("arl"));
            return jSONObject;
        } catch (Throwable th) {
            a(th);
            return jSONObject;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static int f(Context context) {
        NetworkInfo networkInfoA;
        try {
            networkInfoA = com.baidu.mshield.b.e.b.a(context);
        } catch (Throwable th) {
            a(th);
            networkInfoA = null;
        }
        if (networkInfoA == null) {
            return 0;
        }
        if (1 == networkInfoA.getType()) {
            return 2;
        }
        networkInfoA.getType();
        return 1;
    }

    public static int g(Context context) {
        int iH;
        try {
            if (MyProvider.a() || TextUtils.isEmpty(i(context)) || (iH = h(context)) == 1) {
                return 1;
            }
            if (iH == 2) {
                return 0;
            }
            return MyProvider.a() ? 1 : 0;
        } catch (Throwable th) {
            a(th);
            return -1;
        }
    }

    public static int h(Context context) {
        try {
            String strI = i(context);
            if (TextUtils.isEmpty(c)) {
                c = a(Process.myPid());
            }
            if (TextUtils.isEmpty(c)) {
                return 0;
            }
            if (TextUtils.isEmpty(strI)) {
                return context.getPackageName().equals(c) ? 3 : 4;
            }
            return strI.equals(c) ? 1 : 2;
        } catch (Throwable th) {
            a(th);
            return 0;
        }
    }

    public static String i(Context context) {
        try {
            if (TextUtils.isEmpty(f18435d) && f18436e != 1) {
                try {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(context.getPackageName() + ".mshield.ac.provider", 0);
                    if (providerInfoResolveContentProvider != null && !providerInfoResolveContentProvider.multiprocess) {
                        f18435d = providerInfoResolveContentProvider.processName;
                    }
                } catch (Throwable th) {
                    a(th);
                }
                f18436e = 1;
                return f18435d;
            }
            return f18435d;
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public static void a(Throwable th) {
        com.baidu.mshield.b.c.a.a(th);
    }

    public static void a(String str, String str2) {
        f18433a = str;
        f18434b = str2;
    }

    public static void a(Context context, String str, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "");
            jSONObject2.put("2", "");
            String[] strArrB = b(context);
            jSONObject2.put("3", (strArrB == null || strArrB.length != 2 || TextUtils.isEmpty(strArrB[0]) || TextUtils.isEmpty(strArrB[1])) ? "985050001" : strArrB[0]);
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", "mshield");
            jSONObject2.put("9", "4.1.4");
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            if (map != null && map.size() > 0) {
                jSONObject.put("Module_section", new JSONObject(map));
            } else {
                jSONObject.put("Module_section", new JSONObject());
            }
            Report report = Report.getInstance(context);
            String string = jSONObject.toString();
            com.baidu.mshield.b.c.a.b("sendEventUDC:" + string);
            report.s(string);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static void b(Context context, String str) {
        String strValueOf = "";
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("0");
                if (jSONObjectOptJSONObject != null) {
                    String strValueOf2 = "";
                    while (jSONObjectOptJSONObject.keys().hasNext()) {
                        strValueOf2 = String.valueOf(jSONObjectOptJSONObject.keys().next());
                        if (!TextUtils.isEmpty(strValueOf2)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        aVarA.c(strValueOf2, jSONObjectOptJSONObject.optString(strValueOf2));
                    }
                }
            } catch (Throwable th) {
                a(th);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("1");
                if (jSONObjectOptJSONObject2 != null) {
                    while (jSONObjectOptJSONObject2.keys().hasNext()) {
                        strValueOf = String.valueOf(jSONObjectOptJSONObject2.keys().next());
                        if (!TextUtils.isEmpty(strValueOf)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf)) {
                        aVarA.d(strValueOf, jSONObjectOptJSONObject2.optString(strValueOf));
                    }
                }
            } catch (Throwable th2) {
                a(th2);
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("2");
                if (jSONArrayOptJSONArray != null) {
                    com.baidu.mshield.b.c.a.b("setAliveData rp= " + jSONArrayOptJSONArray.toString());
                    aVarA.n(jSONArrayOptJSONArray.toString());
                }
            } catch (Throwable th3) {
                a(th3);
            }
        } catch (Throwable th4) {
            a(th4);
        }
    }

    public static void a(Context context, byte[] bArr) {
        try {
            String[] strArrB = b(context);
            if (strArrB.length == 2) {
                if (TextUtils.isEmpty(strArrB[0]) || TextUtils.isEmpty(strArrB[1]) || !"200080".equals(strArrB[0]) || !context.getPackageName().equals(Constants.PACKAGE_NAME_MAP_BAIDU) || bArr == null) {
                    return;
                }
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    bArr[i3] = (byte) (bArr[i3] ^ 246);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONObject a(Context context, com.baidu.mshield.rp.a.a aVar, String str, boolean z10) {
        return a(context, aVar.f18391a, aVar.c, z10 ? aVar.f18393d : aVar.f18394e, str);
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5) {
        b.a(context).a(false);
        b.a(context).c();
        com.baidu.mshield.rp.a.a aVar = new com.baidu.mshield.rp.a.a();
        aVar.f18391a = str;
        aVar.f18392b = str2;
        aVar.c = str3;
        aVar.f18393d = str4;
        aVar.f18394e = str5;
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            return;
        }
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
        List<com.baidu.mshield.rp.a.a> listU = aVarA.u();
        if (listU == null || !listU.contains(aVar)) {
            aVarA.a(aVar);
            if (!aVarA.l(aVar.f18394e)) {
                b.a(context).a(aVar);
            }
            b.a(context).a();
            b.a(context).b();
            return;
        }
        aVarA.a(listU, aVar);
        b.a(context).a();
    }

    public static void a(Context context, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("Common_section");
            long jOptLong = jSONObjectOptJSONObject.optLong("0");
            String strOptString = jSONObjectOptJSONObject.optString("10");
            int iOptInt = jSONObjectOptJSONObject.optInt("5");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("6");
            int iOptInt3 = jSONObjectOptJSONObject.optInt("7");
            int iOptInt4 = jSONObjectOptJSONObject.optInt("11");
            String strOptString2 = jSONObjectOptJSONObject.optString("12", "");
            if (iOptInt2 == 0) {
                iOptInt2 = 1;
            }
            com.baidu.mshield.rp.c.a aVar = new com.baidu.mshield.rp.c.a();
            aVar.f18400d = str;
            aVar.f18399b = strOptString;
            aVar.f18403g = iOptInt;
            aVar.c = 3;
            aVar.f18401e = jOptLong;
            aVar.f18402f = iOptInt2;
            aVar.f18404h = iOptInt3;
            aVar.f18405i = iOptInt4;
            aVar.j = strOptString2;
            b.a(context).a(aVar);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String a() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
    }

    public static JSONObject a(Context context, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put("2", "0");
            String[] strArrB = b(context);
            if (strArrB.length == 2) {
                jSONObject2.put("3", strArrB[0]);
            } else {
                jSONObject2.put("3", "985050001");
            }
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", str);
            jSONObject2.put("9", str2);
            jSONObject2.put("10", str3);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str4)) {
                try {
                    jSONObject3 = new JSONObject(str4);
                } catch (Throwable th) {
                    a(th);
                }
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
        } catch (Throwable th2) {
            a(th2);
        }
        return jSONObject;
    }

    public static void a(Context context, long j) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, new Intent("com.b.r.p"), 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                a(th);
            }
            try {
                alarmManager.set(0, System.currentTimeMillis() + j, broadcast);
            } catch (Throwable th2) {
                a(th2);
            }
        } catch (Throwable th3) {
            a(th3);
        }
    }

    public static String a(byte[] bArr) {
        String string = "";
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            StringBuilder sbW = o.w(string);
            sbW.append(hexString.toUpperCase());
            string = sbW.toString();
        }
        return string;
    }

    public static JSONObject a(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2;
        long jOptLong;
        String strOptString;
        String str;
        String str2;
        String str3;
        String strOptString2;
        Context context2;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject2 = jSONObject.getJSONObject("Common_section");
        } catch (Throwable th) {
            a(th);
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            String strOptString3 = jSONObject2.optString("10");
            jOptLong = jSONObject2.optLong("0");
            String strOptString4 = jSONObject2.optString("1");
            String strOptString5 = jSONObject2.optString("3");
            strOptString2 = jSONObject2.optString("8");
            str3 = strOptString5;
            str2 = strOptString4;
            str = strOptString3;
            strOptString = jSONObject2.optString("9");
        } else {
            jOptLong = jCurrentTimeMillis;
            strOptString = "";
            str = strOptString;
            str2 = str;
            str3 = str2;
            strOptString2 = str3;
        }
        try {
            String string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            try {
                str5 = string;
                str4 = "";
                context2 = context;
                try {
                    str6 = com.baidu.mshield.b.e.c.a(context2, context.getPackageName(), 0).versionName;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        a(th);
                        str6 = str4;
                    } catch (Throwable th3) {
                        a(th3);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str5 = string;
                str4 = "";
                context2 = context;
            }
        } catch (Throwable th5) {
            th = th5;
            context2 = context;
            str4 = "";
            str5 = str4;
        }
        jSONObject3.put("1", str5);
        jSONObject3.put("2", com.baidu.mshield.core.a.a("p"));
        jSONObject3.put("3", str6);
        jSONObject3.put("4", c.a(context2));
        jSONObject3.put("5", str);
        jSONObject3.put("6", jOptLong);
        jSONObject3.put("7", str2);
        jSONObject3.put("8", str3);
        jSONObject3.put("9", strOptString2);
        jSONObject3.put("10", strOptString);
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context2);
        jSONObject3.put("11", aVarA.I());
        jSONObject3.put("12", aVarA.H());
        jSONObject3.put("13", 0);
        jSONObject3.put("14", com.baidu.mshield.core.a.a("ws"));
        jSONObject3.put("20", c.c(context2));
        jSONObject3.put("21", c.h(context2));
        jSONObject3.put("22", c.b(context2));
        String strN = aVarA.n();
        if (TextUtils.isEmpty(strN)) {
            try {
                strN = com.baidu.xclient.gdid.a.a(context2);
                if (TextUtils.isEmpty(strN)) {
                    strN = str4;
                }
                aVarA.d(strN);
            } catch (Throwable unused) {
            }
        }
        jSONObject3.put("23", strN);
        jSONObject3.put("25", com.baidu.mshield.rp.b.a(context2));
        jSONObject3.put("26", com.baidu.mshield.rp.b.b(context2));
        jSONObject3.put("27", com.baidu.mshield.rp.b.c(context2));
        jSONObject3.put("28", EngineImpl.getInstance(context2).getNui());
        jSONObject3.put("30", str4);
        Object obj = jSONObject.get("Module_section");
        if (obj instanceof JSONArray) {
            jSONObject3.put("module_section", obj);
        } else {
            jSONObject3.put("module_section", new JSONArray().put(obj));
        }
        return jSONObject3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.StringBuilder] */
    public static String a(int i3) {
        ?? r3;
        String processName;
        ?? A10 = 0;
        A10 = 0;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                try {
                    if (!TextUtils.isEmpty(processName)) {
                        com.baidu.mshield.b.c.a.b("getProcessName return by P+:" + processName);
                        return processName.trim();
                    }
                } catch (Throwable th) {
                    th = th;
                    A10 = processName;
                    a(th);
                    r3 = A10;
                }
            } else {
                processName = null;
            }
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                A10 = objInvoke instanceof String;
                if (A10 != 0) {
                    processName = (String) objInvoke;
                }
                if (!TextUtils.isEmpty(processName)) {
                    com.baidu.mshield.b.c.a.b("getProcessName return by reflect:" + processName);
                    return processName.trim();
                }
            } catch (Throwable th2) {
                a(th2);
            }
            A10 = a(String.format("/proc/%d/cmdline", Integer.valueOf(i3)));
            boolean zIsEmpty = TextUtils.isEmpty(A10);
            r3 = A10;
            if (!zIsEmpty) {
                com.baidu.mshield.b.c.a.b("getProcessName return by cmdline:" + A10);
                return A10.trim();
            }
        } catch (Throwable th3) {
            th = th3;
            a(th);
            r3 = A10;
        }
        return r3;
    }

    public static String a(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                String strA = a(fileInputStream);
                try {
                    fileInputStream.close();
                    return strA;
                } catch (Throwable th) {
                    a(th);
                    return strA;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    a(th);
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            a(th3);
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static String a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append('\n');
                }
                sb2.append(line);
            } else {
                return sb2.toString();
            }
        }
    }
}
