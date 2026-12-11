package com.baidu.mshield.x0.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.rp.Report;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x6.e.k;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18469a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f18470b = {"L3N5c3RlbS94YmluL3N1", "L3N5c3RlbS9iaW4vc3U", "L3N5c3RlbS94YmluLy5zdQ==", "L3N5c3RlbS9iaW4vLnN1", "L3N5c3RlbS9iaW4vLnN1dg==", "L3N5c3RlbS94YmluLy5zdXY=", "L3N5c3RlbS94YmluL2Jkc3U=", "L3N5c3RlbS9iaW4vYmRzdQ==", "L3N5c3RlbS94YmluL2F1", "L3N5c3RlbS9iaW4vYXU=", "L3N5c3RlbS94YmluL2t1LnN1ZA==", "L3N5c3RlbS9iaW4va3Uuc3Vk", "L3N5c3RlbS9iaW4vLnJncw==", "L3N5c3RlbS94YmluLy5yZ3M=", "L3NiaW4vc3U="};
    public static boolean c = false;

    public static String a(Context context) {
        try {
            return new String(com.baidu.mshield.b.f.d.b(Base64.decode(com.baidu.mshield.x0.d.f18480b, 0), "30212102dicudiab".getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b() {
        InputStreamReader inputStreamReader;
        Throwable th;
        LineNumberReader lineNumberReader;
        String strTrim = "";
        try {
            try {
                inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("getprop ro.build.version.security_patch").getInputStream());
                try {
                    lineNumberReader = new LineNumberReader(inputStreamReader);
                    String line = "";
                    while (line != null) {
                        try {
                            line = lineNumberReader.readLine();
                            if (line != null) {
                                strTrim = line.trim();
                                break;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                a(th);
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable th3) {
                                        a(th3);
                                    }
                                }
                                if (lineNumberReader != null) {
                                }
                                return strTrim;
                            } finally {
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable th4) {
                                        a(th4);
                                    }
                                }
                                if (lineNumberReader != null) {
                                    try {
                                        lineNumberReader.close();
                                    } catch (IOException e10) {
                                        a(e10);
                                    }
                                }
                            }
                        }
                    }
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th5) {
                        a(th5);
                    }
                    lineNumberReader.close();
                } catch (Throwable th6) {
                    lineNumberReader = null;
                    th = th6;
                }
            } catch (IOException e11) {
            }
        } catch (Throwable th7) {
            inputStreamReader = null;
            th = th7;
            lineNumberReader = null;
        }
        return strTrim;
    }

    public static String c(Context context) {
        try {
            String str = EngineImpl.sAppkey;
            return str != null ? str : "";
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String d(Context context) {
        try {
            String str = EngineImpl.sSecKey;
            return str != null ? str : "";
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String e(Context context) {
        return "4.1.4";
    }

    public static String f(Context context) {
        try {
            return Long.toString(com.baidu.mshield.b.e.c.a(context, context.getPackageName(), 0).firstInstallTime);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static void g(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strA = "";
        com.baidu.mshield.b.c.a.b("setAliveDate begin");
        int i3 = 0;
        try {
            PackageInfo packageInfoA = com.baidu.mshield.b.e.c.a(context, context.getPackageName(), 16384);
            int i10 = packageInfoA.applicationInfo.flags;
            i3 = ((i10 & 1) == 1 || (i10 & 128) == 128) ? 1 : 0;
            try {
                strA = com.baidu.mshield.b.f.e.a(new File(packageInfoA.applicationInfo.sourceDir));
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            a(th);
        }
        try {
            jSONObject2.put("0", "0");
            jSONObject2.put("15", Integer.toString(i3));
            jSONObject2.put("14", f(context));
            jSONObject2.put("16", b());
            jSONObject2.put("17", strA);
            jSONObject2.put("18", h(context));
            jSONObject2.put("19", i(context));
            jSONObject2.put("990", com.baidu.xclient.gdid.a.b(context));
            jSONObject2.put("989", e(context));
            jSONObject2.put("993", g.b(context));
            jSONObject2.put("995", i.a(context));
            if (a(context, "plc31", true)) {
                jSONObject2.put("997", j(context));
            }
            jSONObject2.put("998", g.a(context));
            jSONObject2.put("999", TextUtils.isEmpty(com.baidu.mshield.utility.c.c(context)) ? com.baidu.mshield.utility.c.d(context) : com.baidu.mshield.utility.c.c(context));
            jSONObject2.put("981", new com.baidu.mshield.x0.j.c(context).c());
            jSONObject.put("0", new JSONObject().put("1001003", jSONObject2));
            com.baidu.mshield.b.c.a.b("setAliveDate begin to report" + jSONObject.toString());
            a(context, jSONObject.toString());
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public static String h(Context context) {
        return com.baidu.mshield.b.a.d.c(context);
    }

    public static int i(Context context) {
        try {
            return com.baidu.mshield.b.e.c.a(context, context.getPackageName(), 0).versionCode;
        } catch (Throwable th) {
            a(th);
            return 0;
        }
    }

    public static String j(Context context) {
        try {
            return com.baidu.xclient.gdid.a.a(context);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static void k(Context context) {
        try {
            synchronized (d.class) {
                try {
                    if (c) {
                        return;
                    }
                    com.baidu.mshield.x0.b.a.d.a().a(new e(context));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public static void l(Context context) {
        try {
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
            List<com.baidu.mshield.x0.j.b> listC = aVar.c();
            if (listC == null) {
                return;
            }
            com.baidu.mshield.b.c.a.b("re_con==" + listC.size());
            for (com.baidu.mshield.x0.j.b bVar : listC) {
                if (a(context, aVar.d(), bVar.f18510b)) {
                    a(context, bVar);
                }
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    public static void m(Context context) {
        com.baidu.mshield.x0.c.a.a().a(new f(context));
    }

    public static boolean n(Context context) {
        try {
            return com.baidu.mshield.b.e.a.b(context, "adb_enabled") > 0;
        } catch (Throwable th) {
            a(th);
            return false;
        }
    }

    public static JSONObject o(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            int i3 = 0;
            for (String str : f18470b) {
                if (new File(new String(Base64.decode(str, 0))).exists()) {
                    jSONObject.put(Integer.toString(i3), "1");
                } else {
                    jSONObject.put(Integer.toString(i3), "0");
                }
                i3++;
            }
            try {
                File file = new File(new String(Base64.decode("L3NiaW5fb3JpZw==", 0)));
                if (!file.exists() || !file.isDirectory()) {
                    jSONObject.put(Integer.toString(i3), "0");
                    return jSONObject;
                }
                jSONObject.put(Integer.toString(i3), "0");
                for (String str2 : file.list()) {
                    com.baidu.mshield.b.c.a.b(str2 + " exits!!");
                    if (str2.startsWith("su")) {
                        jSONObject.put(Integer.toString(i3), "1");
                        return jSONObject;
                    }
                }
                return jSONObject;
            } catch (Throwable th) {
                a(th);
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public static String p(Context context) {
        try {
            File file = new File(context.getFilesDir(), com.baidu.mshield.x0.d.f18479a);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String e() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    public static String c() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String d() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static byte[] a() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f18469a.toCharArray();
            for (int i3 = 0; i3 < 16; i3++) {
                int iNextInt = new Random().nextInt(62);
                if (iNextInt >= 0 && iNextInt < charArray.length) {
                    cArr[i3] = charArray[iNextInt];
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        return new String(cArr).getBytes();
    }

    public static void c(Context context, String str) {
        try {
            Report.getInstance(context).sr(str);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String f() {
        try {
            return new String(com.baidu.mshield.b.f.d.b(Base64.decode(h.f18474b, 2), "30212102dicudiab".getBytes()));
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String a(long j, String str) {
        if (j >= 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return new SimpleDateFormat(str).format(new Date(j));
                }
            } catch (Throwable th) {
                a(th);
            }
        }
        return "";
    }

    public static void a(Context context, String str) {
        try {
            Report.getInstance(context).w(str);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static void a(Throwable th) {
        com.baidu.mshield.b.c.a.a(th);
    }

    public static void b(Context context, JSONArray jSONArray, String str) {
        try {
            c cVar = new c();
            String str2 = EngineImpl.KEY_CUID;
            cVar.c = 0;
            String str3 = com.baidu.mshield.x0.d.f18479a;
            if (jSONArray == null || jSONArray.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
                jSONObject2.put("1", cVar.f18464a);
                jSONObject2.put("2", cVar.f18465b);
                jSONObject2.put("3", String.valueOf(c(context)));
                jSONObject2.put("4", cVar.c);
                jSONObject2.put("5", cVar.f18466d);
                jSONObject2.put("6", cVar.f18467e);
                jSONObject2.put("7", cVar.f18468f);
                jSONObject2.put("8", com.baidu.mshield.x0.d.f18481d);
                jSONObject2.put("9", EngineImpl.sLoadVersion);
                jSONObject2.put("10", str);
                jSONObject.put("Common_section", jSONObject2);
                jSONObject.put("Module_section", jSONArray);
                c(context, jSONObject.toString());
            } catch (Throwable th) {
                a(th);
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            Report.getInstance(context).i(str, str2, str3, str4, str5);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String a(String str, String str2, long j) {
        try {
            return com.baidu.mshield.b.f.e.a(str + j + str2);
        } catch (Throwable th) {
            a(th);
            return null;
        }
    }

    public static boolean a(Context context, String str, boolean z10) {
        try {
            String strA = new com.baidu.mshield.x0.j.a(context).a(str);
            if (TextUtils.isEmpty(strA)) {
                return z10;
            }
            return new JSONObject(strA).optInt("1") == 1;
        } catch (Throwable th) {
            a(th);
            return z10;
        }
    }

    public static boolean a(Context context, String str, boolean z10, com.baidu.mshield.x0.j.a aVar) {
        if (aVar == null) {
            try {
                aVar = new com.baidu.mshield.x0.j.a(context);
            } catch (Throwable th) {
                a(th);
                return z10;
            }
        }
        String strA = aVar.a(str);
        if (TextUtils.isEmpty(strA)) {
            return z10;
        }
        return new JSONObject(strA).optInt("1") == 1;
    }

    public static void a(Context context, String str, c cVar, com.baidu.mshield.x0.j.a aVar) {
        if (cVar == null) {
            return;
        }
        if (aVar == null) {
            try {
                aVar = new com.baidu.mshield.x0.j.a(context);
            } catch (Throwable th) {
                a(th);
                return;
            }
        }
        String strA = aVar.a(str);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(strA);
        cVar.f18467e = jSONObject.optInt("2");
        cVar.f18466d = jSONObject.optInt("3");
        cVar.f18468f = jSONObject.optInt("4");
    }

    public static boolean b(Context context) {
        try {
            if (!k.a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return true;
            }
            NetworkInfo networkInfoA = com.baidu.mshield.b.e.b.a(context);
            if (networkInfoA == null) {
                return false;
            }
            return networkInfoA.isConnected();
        } catch (Throwable th) {
            a(th);
            return false;
        }
    }

    public static void a(Context context, JSONArray jSONArray, String str) {
        try {
            c cVar = new c();
            String str2 = EngineImpl.KEY_CUID;
            cVar.c = 0;
            String str3 = com.baidu.mshield.x0.d.f18479a;
            a(context, cVar, jSONArray, str, true);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static JSONObject b(Context context, com.baidu.mshield.x0.j.b bVar, String str) {
        Throwable th;
        String str2;
        int i3;
        String str3 = "";
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                if ("1001003".endsWith(bVar.f18511d)) {
                    PackageInfo packageInfoA = com.baidu.mshield.b.e.c.a(context, context.getPackageName(), 0);
                    String strA = com.baidu.mshield.b.f.e.a(new File(packageInfoA.applicationInfo.sourceDir));
                    try {
                        str3 = packageInfoA.versionName;
                        int i10 = packageInfoA.versionCode;
                        str2 = str3;
                        str3 = strA;
                        i3 = i10;
                    } catch (Throwable th2) {
                        str2 = str3;
                        str3 = strA;
                        th = th2;
                        a(th);
                        i3 = 0;
                    }
                } else {
                    str2 = "";
                    i3 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = "";
            }
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put("2", "0");
            jSONObject2.put("3", c(context));
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", bVar.f18509a);
            jSONObject2.put("9", bVar.c);
            jSONObject2.put("10", bVar.f18511d);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    if ("1001003".endsWith(bVar.f18511d)) {
                        com.baidu.mshield.b.c.a.b("1001003 createInsertAlive");
                        jSONObject4.put("14", f(context));
                        jSONObject4.put("16", b());
                        jSONObject4.put("17", str3);
                        jSONObject4.put("18", str2);
                        jSONObject4.put("19", i3);
                    }
                    if (a(context, "plc31", false)) {
                        jSONObject4.put("997", j(context));
                    }
                    jSONObject4.put("998", g.a(context));
                    jSONObject4.put("990", com.baidu.xclient.gdid.a.b(context));
                    jSONObject4.put("989", e(context));
                    jSONObject4.put("999", TextUtils.isEmpty(com.baidu.mshield.utility.c.c(context)) ? com.baidu.mshield.utility.c.d(context) : com.baidu.mshield.utility.c.c(context));
                    jSONObject3 = jSONObject4;
                } catch (Throwable th4) {
                    a(th4);
                }
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
            b(context, jSONObject.toString());
        } catch (Throwable th5) {
            a(th5);
        }
        return jSONObject;
    }

    public static void a(Context context, c cVar, JSONArray jSONArray, String str) {
        a(context, cVar, jSONArray, str, true);
    }

    public static void a(Context context, c cVar, JSONArray jSONArray, String str, boolean z10) {
        if (jSONArray == null || jSONArray.length() == 0 || cVar == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                jSONObject3.put("991", j(context));
                jSONObject3.put("995", i.a(context));
                jSONObject3.put("998", g.a(context));
                jSONObject3.put("989", e(context));
            }
            jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
            jSONObject2.put("1", cVar.f18464a);
            jSONObject2.put("2", cVar.f18465b);
            jSONObject2.put("3", String.valueOf(c(context)));
            jSONObject2.put("4", cVar.c);
            jSONObject2.put("5", cVar.f18466d);
            jSONObject2.put("6", cVar.f18467e);
            jSONObject2.put("7", cVar.f18468f);
            jSONObject2.put("8", com.baidu.mshield.x0.d.f18481d);
            jSONObject2.put("9", EngineImpl.sLoadVersion);
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONArray);
            b(context, jSONObject.toString());
        } catch (Throwable th) {
            a(th);
        }
    }

    public static JSONObject a(Context context, String str, JSONArray jSONArray) {
        String str2;
        String string = "";
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strC = c(context);
            String str3 = com.baidu.mshield.x0.d.f18481d;
            String str4 = EngineImpl.sLoadVersion;
            try {
                str2 = com.baidu.mshield.b.e.c.a(context, context.getPackageName(), 0).versionName;
                try {
                    string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
                } catch (Throwable th) {
                    th = th;
                    a(th);
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = "";
            }
            jSONObject.put("1", string);
            jSONObject.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
            jSONObject.put("3", str2);
            jSONObject.put("4", com.baidu.mshield.utility.c.a(context));
            jSONObject.put("5", str);
            jSONObject.put("6", jCurrentTimeMillis);
            jSONObject.put("7", " ");
            jSONObject.put("8", strC);
            jSONObject.put("9", str3);
            jSONObject.put("10", str4);
            jSONObject.put("11", " ");
            jSONObject.put("12", " ");
            jSONObject.put("13", " ");
            jSONObject.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
            if (a(context, "plc31", false)) {
                jSONObject.put("997", j(context));
            }
            jSONObject.put("989", e(context));
            jSONObject.put("module_section", jSONArray);
        } catch (Throwable th3) {
            a(th3);
        }
        return jSONObject;
    }

    public static int b(Context context, String str) {
        try {
            Report.getInstance(context).s(str);
            return 0;
        } catch (Throwable th) {
            a(th);
            return 0;
        }
    }

    public static String b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(com.baidu.mshield.b.f.d.a(str.getBytes(), "30212102dicudiab".getBytes()), 0);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0106 A[Catch: all -> 0x010e, TryCatch #5 {all -> 0x010e, blocks: (B:20:0x0050, B:22:0x0057, B:24:0x006b, B:26:0x0074, B:28:0x0087, B:30:0x0090, B:32:0x0097, B:34:0x00a3, B:36:0x00ac, B:38:0x00c8, B:40:0x00d1, B:42:0x00da, B:44:0x00e3, B:46:0x00ec, B:48:0x00f5, B:50:0x00fe, B:52:0x0106, B:55:0x0111, B:84:0x01ab, B:87:0x01b3, B:88:0x01bc, B:83:0x01a8, B:19:0x004d, B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:103:0x004d, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129 A[Catch: all -> 0x014e, TRY_LEAVE, TryCatch #4 {all -> 0x014e, blocks: (B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:101:0x011c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174 A[Catch: all -> 0x014e, TryCatch #4 {all -> 0x014e, blocks: (B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:101:0x011c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0179 A[Catch: all -> 0x014e, TryCatch #4 {all -> 0x014e, blocks: (B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:101:0x011c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b3 A[Catch: all -> 0x010e, TRY_ENTER, TryCatch #5 {all -> 0x010e, blocks: (B:20:0x0050, B:22:0x0057, B:24:0x006b, B:26:0x0074, B:28:0x0087, B:30:0x0090, B:32:0x0097, B:34:0x00a3, B:36:0x00ac, B:38:0x00c8, B:40:0x00d1, B:42:0x00da, B:44:0x00e3, B:46:0x00ec, B:48:0x00f5, B:50:0x00fe, B:52:0x0106, B:55:0x0111, B:84:0x01ab, B:87:0x01b3, B:88:0x01bc, B:83:0x01a8, B:19:0x004d, B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:103:0x004d, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc A[Catch: all -> 0x010e, TRY_LEAVE, TryCatch #5 {all -> 0x010e, blocks: (B:20:0x0050, B:22:0x0057, B:24:0x006b, B:26:0x0074, B:28:0x0087, B:30:0x0090, B:32:0x0097, B:34:0x00a3, B:36:0x00ac, B:38:0x00c8, B:40:0x00d1, B:42:0x00da, B:44:0x00e3, B:46:0x00ec, B:48:0x00f5, B:50:0x00fe, B:52:0x0106, B:55:0x0111, B:84:0x01ab, B:87:0x01b3, B:88:0x01bc, B:83:0x01a8, B:19:0x004d, B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:103:0x004d, inners: #4 }] */
    public static JSONArray a(Context context, com.baidu.mshield.x0.j.b bVar, String str) {
        String str2;
        String string;
        int i3;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strC;
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = "";
        try {
            PackageInfo packageInfoA = com.baidu.mshield.b.e.c.a(context, context.getPackageName(), 0);
            str2 = packageInfoA.versionName;
            try {
                i3 = packageInfoA.versionCode;
                try {
                    string = packageInfoA.applicationInfo.loadLabel(context.getPackageManager()).toString();
                    try {
                        if ("1001003".endsWith(bVar.f18511d)) {
                            strA = com.baidu.mshield.b.f.e.a(new File(packageInfoA.applicationInfo.sourceDir));
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            a(th);
                        } catch (Throwable th2) {
                            a(th2);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    string = "";
                }
            } catch (Throwable th4) {
                th = th4;
                string = "";
                i3 = 0;
                a(th);
                jSONObject3.put("1", string);
                jSONObject3.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                jSONObject3.put("3", str2);
                jSONObject3.put("4", com.baidu.mshield.utility.c.a(context));
                jSONObject3.put("5", bVar.f18511d);
                jSONObject3.put("6", jCurrentTimeMillis);
                jSONObject3.put("7", "0");
                jSONObject3.put("8", c(context));
                jSONObject3.put("9", bVar.f18509a);
                jSONObject3.put("10", bVar.c);
                com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
                jSONObject3.put("11", aVar.f());
                jSONObject3.put("12", aVar.e());
                jSONObject3.put("13", 1);
                jSONObject3.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                jSONObject3.put("20", com.baidu.mshield.utility.c.c(context));
                jSONObject3.put("21", com.baidu.mshield.utility.c.d(context));
                jSONObject3.put("22", g.a(context));
                jSONObject3.put("23", j(context));
                jSONObject3.put("26", g.b(context));
                jSONObject3.put("28", i.a(context));
                if ("1003003".endsWith(bVar.f18511d)) {
                    jSONObject3.put("29", "x0");
                }
                jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONObject2 = new JSONObject(str);
                        if ("1001003".endsWith(bVar.f18511d)) {
                            com.baidu.mshield.b.c.a.b("1001003 createAlive");
                            jSONObject2.put("14", f(context));
                            jSONObject2.put("16", b());
                            jSONObject2.put("17", strA);
                            jSONObject2.put("18", str2);
                            jSONObject2.put("19", i3);
                        }
                        if (a(context, "plc31", false)) {
                            jSONObject2.put("997", j(context));
                        }
                        jSONObject2.put("998", g.a(context));
                        if (TextUtils.isEmpty(com.baidu.mshield.utility.c.c(context))) {
                            strC = com.baidu.mshield.utility.c.d(context);
                        } else {
                            strC = com.baidu.mshield.utility.c.c(context);
                        }
                        jSONObject2.put("999", strC);
                        jSONObject2.put("990", com.baidu.xclient.gdid.a.b(context));
                        jSONObject2.put("989", e(context));
                        jSONObject2.put("985", com.baidu.mshield.x6.e.e.a(context));
                        jSONObject2.put("971", com.baidu.mshield.x6.e.e.b(context));
                        jSONObject = jSONObject2;
                    } catch (Throwable th5) {
                        a(th5);
                    }
                }
                if (jSONObject.length() == 0) {
                    jSONObject3.put("module_section", new JSONArray());
                } else {
                    jSONObject3.put("module_section", new JSONArray().put(jSONObject));
                }
                return new JSONArray().put(jSONObject3);
            }
        } catch (Throwable th6) {
            th = th6;
            str2 = "";
            string = str2;
        }
        jSONObject3.put("1", string);
        jSONObject3.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject3.put("3", str2);
        jSONObject3.put("4", com.baidu.mshield.utility.c.a(context));
        jSONObject3.put("5", bVar.f18511d);
        jSONObject3.put("6", jCurrentTimeMillis);
        jSONObject3.put("7", "0");
        jSONObject3.put("8", c(context));
        jSONObject3.put("9", bVar.f18509a);
        jSONObject3.put("10", bVar.c);
        com.baidu.mshield.x0.j.a aVar2 = new com.baidu.mshield.x0.j.a(context);
        jSONObject3.put("11", aVar2.f());
        jSONObject3.put("12", aVar2.e());
        jSONObject3.put("13", 1);
        jSONObject3.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        jSONObject3.put("20", com.baidu.mshield.utility.c.c(context));
        jSONObject3.put("21", com.baidu.mshield.utility.c.d(context));
        jSONObject3.put("22", g.a(context));
        jSONObject3.put("23", j(context));
        jSONObject3.put("26", g.b(context));
        jSONObject3.put("28", i.a(context));
        if ("1003003".endsWith(bVar.f18511d)) {
            jSONObject3.put("29", "x0");
        }
        jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject2 = new JSONObject(str);
            if ("1001003".endsWith(bVar.f18511d)) {
                com.baidu.mshield.b.c.a.b("1001003 createAlive");
                jSONObject2.put("14", f(context));
                jSONObject2.put("16", b());
                jSONObject2.put("17", strA);
                jSONObject2.put("18", str2);
                jSONObject2.put("19", i3);
            }
            if (a(context, "plc31", false)) {
                jSONObject2.put("997", j(context));
            }
            jSONObject2.put("998", g.a(context));
            if (TextUtils.isEmpty(com.baidu.mshield.utility.c.c(context))) {
                strC = com.baidu.mshield.utility.c.d(context);
            } else {
                strC = com.baidu.mshield.utility.c.c(context);
            }
            jSONObject2.put("999", strC);
            jSONObject2.put("990", com.baidu.xclient.gdid.a.b(context));
            jSONObject2.put("989", e(context));
            jSONObject2.put("985", com.baidu.mshield.x6.e.e.a(context));
            jSONObject2.put("971", com.baidu.mshield.x6.e.e.b(context));
            jSONObject = jSONObject2;
        }
        if (jSONObject.length() == 0) {
            jSONObject3.put("module_section", new JSONArray());
        } else {
            jSONObject3.put("module_section", new JSONArray().put(jSONObject));
        }
        return new JSONArray().put(jSONObject3);
    }

    public static boolean a(Context context, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            if (str2.equals(context.getPackageName()) || str2.equals(com.baidu.mshield.x0.d.f18479a)) {
                return true;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        if (str2.equals(jSONArray.get(i3))) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        return false;
    }

    public static void a(Context context, com.baidu.mshield.x0.j.b bVar) {
        try {
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
            String strC = aVar.c(bVar.f18511d);
            String strD = d();
            if (strC.equals(strD)) {
                return;
            }
            String strD2 = aVar.d(bVar.f18511d);
            if (!new com.baidu.mshield.x0.g.c(context, null).a(a(context, bVar, strD2).toString())) {
                b(context, bVar, strD2);
            }
            aVar.c(bVar.f18511d, strD);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(com.baidu.mshield.b.f.d.b(Base64.decode(str, 0), "30212102dicudiab".getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[Catch: all -> 0x000a, TRY_LEAVE, TryCatch #0 {all -> 0x000a, blocks: (B:4:0x0004, B:7:0x000c, B:9:0x0016, B:11:0x0027), top: B:15:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016 A[Catch: all -> 0x000a, TryCatch #0 {all -> 0x000a, blocks: (B:4:0x0004, B:7:0x000c, B:9:0x0016, B:11:0x0027), top: B:15:0x0004 }] */
    public static String a(Context context, com.baidu.mshield.x0.j.a aVar, String str, String str2) {
        String strA;
        JSONObject jSONObject;
        if (aVar == null) {
            try {
                aVar = new com.baidu.mshield.x0.j.a(context);
                strA = aVar.a(str);
                if (!TextUtils.isEmpty(strA)) {
                    jSONObject = new JSONObject(strA).getJSONObject("5");
                    if (jSONObject.has(str2)) {
                        return jSONObject.optString(str2, "");
                    }
                }
            } catch (Throwable th) {
                a(th);
            }
        } else {
            strA = aVar.a(str);
            if (!TextUtils.isEmpty(strA)) {
                jSONObject = new JSONObject(strA).getJSONObject("5");
                if (jSONObject.has(str2)) {
                    return jSONObject.optString(str2, "");
                }
            }
        }
        return "";
    }

    public static JSONArray a(JSONArray jSONArray, int i3) {
        JSONArray jSONArray2 = new JSONArray();
        try {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (i10 != i3) {
                    jSONArray2.put(jSONArray.get(i10));
                }
            }
            return jSONArray2;
        } catch (Throwable th) {
            a(th);
            return jSONArray2;
        }
    }
}
