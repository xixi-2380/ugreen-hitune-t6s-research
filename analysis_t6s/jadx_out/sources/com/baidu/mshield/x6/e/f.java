package com.baidu.mshield.x6.e;

import android.content.Context;
import android.nfc.NfcManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.MH;
import com.baidu.mshield.x6.EngineImpl;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.UnknownHostException;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f {
    public static String a() {
        String str = EngineImpl.sAppkey;
        return str != null ? str : "";
    }

    public static String b() {
        String str = EngineImpl.sSecKey;
        return str != null ? str : "";
    }

    public static String c() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String d(Context context) {
        try {
            return MH.getVersion(context);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String e(Context context) {
        if (!TextUtils.isEmpty(l.f18581d)) {
            return l.f18581d;
        }
        g(context);
        return l.f18581d;
    }

    public static String f(Context context) {
        try {
            return a(context, false) ? new com.baidu.mshield.x6.a.b(context).N() : l.f18582e;
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static void g(Context context) {
        try {
            String strB = l.b(context);
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            if (TextUtils.isEmpty(strB)) {
                bVar.a(System.currentTimeMillis(), false);
                return;
            }
            JSONObject jSONObject = new JSONObject(strB);
            try {
                String strOptString = jSONObject.optString("sig");
                if (TextUtils.isEmpty(strOptString)) {
                    com.baidu.mshield.b.c.a.a("sig sdata is empty ");
                } else {
                    String strA = com.baidu.mshield.b.f.e.a(strOptString);
                    l.c = strA;
                    bVar.n(strA);
                    String str = new String(com.baidu.mshield.b.a.c.b(Base64.decode(strOptString.getBytes(), 0)), "utf-8");
                    com.baidu.mshield.b.c.a.a("requestSigPolicy ungzSig : ".concat(str));
                    l.f18579a = str;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sgs");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("3", "");
                    l.f18580b = strOptString2;
                    com.baidu.mshield.b.c.a.a("requestSgsPolicy : " + strOptString2);
                }
            } catch (Throwable th) {
                a(th);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("drf");
                if (jSONObjectOptJSONObject2 != null) {
                    l.f18581d = jSONObjectOptJSONObject2.toString();
                    com.baidu.mshield.b.c.a.a("requestSigPolicy ungzDrf : ".concat(new String(com.baidu.mshield.b.a.c.b(Base64.decode(jSONObjectOptJSONObject2.optString("1").getBytes(), 0)), "utf-8")));
                    bVar.m(jSONObjectOptJSONObject2.optString("2"));
                } else {
                    l.f18581d = "";
                }
            } catch (Throwable th2) {
                a(th2);
            }
            bVar.a(System.currentTimeMillis(), true);
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject3 == null) {
                    l.f18582e = "";
                    return;
                }
                if (a(context, false)) {
                    bVar.x(jSONObjectOptJSONObject3.toString());
                    l.f18582e = "";
                } else {
                    l.f18582e = jSONObjectOptJSONObject3.toString();
                    bVar.O();
                }
                com.baidu.mshield.b.c.a.a("requestSigPolicy ungzRmf : ".concat(new String(com.baidu.mshield.b.a.c.b(Base64.decode(jSONObjectOptJSONObject3.optString("1").getBytes(), 0)), "utf-8")));
            } catch (Throwable th3) {
                a(th3);
            }
        } catch (Throwable th4) {
            a(th4);
        }
    }

    public static String h(Context context) {
        String strB = "";
        try {
            com.baidu.mshield.x6.a.c cVar = new com.baidu.mshield.x6.a.c(context);
            strB = cVar.b();
            if (TextUtils.isEmpty(strB)) {
                com.baidu.mshield.b.c.a.a("cloud token is empty");
                strB = cVar.a();
            }
            com.baidu.mshield.b.c.a.a("getUserHoldToken : " + strB);
            return strB;
        } catch (Throwable th) {
            a(th);
            return strB;
        }
    }

    public static boolean i(Context context) {
        try {
            return ((NfcManager) context.getSystemService("nfc")).getDefaultAdapter() != null;
        } catch (Throwable th) {
            a(th);
            return false;
        }
    }

    public static String j(Context context) {
        try {
            if (!TextUtils.isEmpty(l.f18579a)) {
                return l.f18579a;
            }
            g(context);
            return l.f18579a;
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String a(Context context) {
        try {
            return new String(h.b(Base64.decode(g.f18576b, 0), "30212102dicudiab".getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void b(Context context) {
        try {
            String strA = com.baidu.mshield.x6.b.a.a(context);
            String strB = com.baidu.mshield.x6.b.a.b(context);
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            if (!TextUtils.isEmpty(strA)) {
                bVar.d(com.baidu.mshield.b.f.e.a(strA));
            }
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            bVar.e(com.baidu.mshield.b.f.e.a(strB));
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String d() {
        return l.c;
    }

    public static JSONObject a(Context context, JSONObject jSONObject, String str, String str2, boolean z10) {
        String str3;
        String string;
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            str3 = com.baidu.mshield.b.e.c.a(context, context.getPackageName(), 0).versionName;
            try {
                string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            } catch (Throwable th) {
                th = th;
                try {
                    a(th);
                    string = "";
                } catch (Throwable th2) {
                    a(th2);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            str3 = "";
        }
        jSONObject2.put("1", string);
        jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject2.put("3", str3);
        jSONObject2.put("4", com.baidu.mshield.utility.c.a(context));
        jSONObject2.put("5", str);
        jSONObject2.put("6", jCurrentTimeMillis);
        jSONObject2.put("7", "");
        jSONObject2.put("8", a());
        String str4 = EngineImpl.sLoadVersion;
        if (TextUtils.isEmpty(str4)) {
            jSONObject2.put("9", str2);
            jSONObject2.put("10", "0");
        } else {
            String[] strArrSplit = str4.split("/");
            if (strArrSplit.length == 2) {
                jSONObject2.put("9", strArrSplit[0]);
                jSONObject2.put("10", strArrSplit[1]);
            } else if (strArrSplit.length == 1) {
                jSONObject2.put("9", str2);
                jSONObject2.put("10", strArrSplit[0]);
            } else {
                jSONObject2.put("9", str2);
                jSONObject2.put("10", "0");
            }
        }
        jSONObject2.put("11", "");
        jSONObject2.put("12", "");
        jSONObject2.put("13", 1);
        jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        if (jSONObject != null) {
            jSONObject.put("989", d(context));
            jSONObject2.put("module_section", new JSONArray().put(jSONObject));
        }
        return jSONObject2;
    }

    public static String e() {
        return l.f18580b;
    }

    public static void c(Context context) {
        try {
            b.b(context);
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jI = ((long) bVar.i()) * 60000;
            long jR = bVar.r();
            if (!bVar.h() || jCurrentTimeMillis - jR > jI) {
                com.baidu.mshield.x6.d.i.a(context).a(3);
            }
            if (!bVar.g()) {
                b(context);
                bVar.c(true);
            }
            com.baidu.mshield.x6.d.i.a(context).a(1, false);
            if (bVar.o()) {
                return;
            }
            com.baidu.mshield.x6.d.i.a(context).b();
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(com.baidu.mshield.b.f.a.a(str.getBytes(), "40235172ehcgfica".getBytes("utf-8")), 0);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String b(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            try {
                if (cause instanceof UnknownHostException) {
                    return "";
                }
            } catch (Throwable th2) {
                a(th2);
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        String string = stringWriter.toString();
        printWriter.close();
        return string.replaceAll("\t", ";").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, ";");
    }

    public static String c(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(com.baidu.mshield.b.f.a.b(Base64.decode(str, 0), "40235172ehcgfica".getBytes("utf-8")));
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static void a(Throwable th) {
        com.baidu.mshield.b.c.a.a(th);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005c A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x0009, B:8:0x0012, B:11:0x0019, B:41:0x0061, B:14:0x0022, B:33:0x0052, B:34:0x0054, B:35:0x0056, B:36:0x0058, B:37:0x005a, B:38:0x005c, B:39:0x005e, B:40:0x0060, B:42:0x0064), top: B:48:0x0009 }] */
    public static int a(String str) {
        int numericValue = -1;
        if (str != null && str != "") {
            try {
                char[] charArray = str.trim().toCharArray();
                int i3 = 0;
                while (i3 < charArray.length - 1) {
                    if (i3 == 0) {
                        numericValue = Character.getNumericValue(charArray[i3]);
                    } else {
                        char c = charArray[i3];
                        i3++;
                        int numericValue2 = Character.getNumericValue(charArray[i3]);
                        if (c == '%') {
                            numericValue %= numericValue2;
                        } else if (c == '&') {
                            numericValue &= numericValue2;
                        } else if (c == '*') {
                            numericValue *= numericValue2;
                        } else if (c == '+') {
                            numericValue += numericValue2;
                        } else if (c == '-') {
                            numericValue -= numericValue2;
                        } else if (c == '/') {
                            numericValue /= numericValue2;
                        } else if (c == '^') {
                            numericValue ^= numericValue2;
                        } else if (c != 'x') {
                            numericValue = c != '|' ? numericValue2 : numericValue | numericValue2;
                        } else {
                            numericValue *= numericValue2;
                        }
                    }
                    i3++;
                }
                com.baidu.mshield.b.c.a.a("illegalArithmetic expr：" + str + "，res：" + numericValue);
                return numericValue;
            } catch (Throwable th) {
                a(th);
                return numericValue;
            }
        }
        com.baidu.mshield.b.c.a.a("illegalArithmetic expr is empty : " + str);
        return -1;
    }

    public static JSONObject a(Context context, JSONObject jSONObject, String str, boolean z10) {
        return a(context, jSONObject, str, "mshield_x6", z10);
    }

    public static String a(String str, String str2, long j) throws UnsupportedEncodingException {
        return com.baidu.mshield.b.f.e.a(str + j + str2);
    }

    public static boolean a(Context context, String str, boolean z10) {
        try {
            String strA = new com.baidu.mshield.x6.a.a(context).a(str);
            if (TextUtils.isEmpty(strA)) {
                return z10;
            }
            return new JSONObject(strA).optInt("1") == 1;
        } catch (Throwable th) {
            a(th);
            return z10;
        }
    }

    public static boolean a(Context context, boolean z10) {
        try {
            String strA = a(context, "plc104");
            if (!TextUtils.isEmpty(strA)) {
                JSONObject jSONObject = new JSONObject(strA).getJSONObject("5");
                if (jSONObject.has("34")) {
                    return jSONObject.optInt("34") == 1;
                }
            }
            return z10;
        } catch (Throwable th) {
            a(th);
            return z10;
        }
    }

    public static String a(Context context, String str) {
        try {
            return new com.baidu.mshield.x6.a.a(context).a(str);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }
}
