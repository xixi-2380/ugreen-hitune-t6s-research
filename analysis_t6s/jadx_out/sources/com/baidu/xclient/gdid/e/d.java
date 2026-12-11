package com.baidu.xclient.gdid.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.sec.privacy.d.i;
import java.io.File;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f19220a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f19221b = 3600000;

    public static JSONObject a(Context context, JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("1", c(context));
            jSONObject2.put("2", com.baidu.xclient.gdid.c.a().a(context));
            jSONObject2.put("3", b(context));
            jSONObject2.put("4", com.baidu.mshield.b.b.a.a(context));
            jSONObject2.put("5", str);
            jSONObject2.put("6", System.currentTimeMillis());
            jSONObject2.put("7", "");
            jSONObject2.put("8", com.baidu.xclient.gdid.c.c);
            jSONObject2.put("9", com.baidu.xclient.gdid.g.f19238b);
            jSONObject2.put("10", com.baidu.xclient.gdid.g.c);
            jSONObject2.put("11", "");
            jSONObject2.put("12", "");
            jSONObject2.put("13", 1);
            jSONObject2.put("14", com.baidu.xclient.gdid.c.a().c("ws"));
            jSONObject2.put("20", com.baidu.mshield.b.b.a.b(context));
            jSONObject2.put("21", com.baidu.mshield.b.b.a.c(context));
            jSONObject2.put("22", "");
            jSONObject2.put("23", "");
            jSONObject2.put("30", "");
            jSONObject2.put("module_section", jSONArray);
            return jSONObject2;
        } catch (Throwable th) {
            a(th);
            return null;
        }
    }

    public static String b() {
        try {
            return i.a("ro.build.fingerprint", "");
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static int c() {
        try {
            File file = new File("/sys/devices/system/cpu");
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles(new e());
                if (fileArrListFiles == null) {
                    return 0;
                }
                return fileArrListFiles.length;
            }
            return -1;
        } catch (Throwable th) {
            a(th);
            return -1;
        }
    }

    public static Pair<String, String> d(Context context) {
        Pair<String, String> pairF = com.baidu.sec.privacy.c.a.a(context).f();
        return pairF == null ? new Pair<>("", "") : pairF;
    }

    public static void a(Throwable th) {
    }

    public static String b(Context context) {
        String str = "";
        try {
            PackageInfo packageInfoA = com.baidu.mshield.b.e.c.a(context, com.baidu.xclient.gdid.c.a().a(context), 0);
            String str2 = packageInfoA != null ? packageInfoA.versionName : "";
            try {
                return TextUtils.isEmpty(str2) ? "" : str2;
            } catch (Throwable th) {
                str = str2;
                th = th;
                a(th);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String c(Context context) {
        try {
            return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static boolean a(Context context) {
        try {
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

    public static byte[] a() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f19220a.toCharArray();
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
}
