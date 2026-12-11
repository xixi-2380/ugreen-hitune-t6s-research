package com.baidu.mshield.x0.f;

import android.content.Context;
import android.os.Binder;
import android.text.TextUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static int a(Context context) {
        int callingUid;
        try {
            String strB = b(context);
            String[] strArrC = c(context);
            try {
                callingUid = Binder.getCallingUid();
            } catch (Throwable th) {
                com.baidu.mshield.x0.b.d.a(th);
                callingUid = 0;
            }
            int length = String.valueOf(callingUid).length();
            if (a(strArrC) && a(strB) && length < 6) {
                return 1;
            }
            if (!(a(strArrC) && a(strB)) && length >= 6) {
                return 2;
            }
            if (a(strArrC) && a(strB) && length >= 6) {
                return 3;
            }
        } catch (Throwable th2) {
            com.baidu.mshield.x0.b.d.a(th2);
        }
        return 0;
    }

    public static String b(Context context) {
        try {
            Class clsD = com.baidu.mshield.b.e.a.d(context);
            if (clsD != null) {
                return clsD.getMethod("getService", String.class).invoke(clsD.newInstance(), "phone").getClass().getCanonicalName();
            }
            return null;
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
            return null;
        }
    }

    public static String[] c(Context context) {
        String[] strArr = new String[2];
        try {
            if (com.baidu.mshield.x0.b.d.a(context, "plc94", false)) {
                return strArr;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            d dVar = new d(context.getMainLooper(), strArr);
            dVar.sendEmptyMessage(1);
            while (System.currentTimeMillis() - jCurrentTimeMillis < 100) {
                Thread.sleep(10L);
                if (TextUtils.isEmpty(strArr[0]) && TextUtils.isEmpty(strArr[1])) {
                    break;
                }
            }
            dVar.removeCallbacksAndMessages(null);
            com.baidu.mshield.b.c.a.b(" spend time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "");
            return strArr;
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
            return strArr;
        }
    }

    public static String d(Context context) {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = objInvoke.getClass().getDeclaredField("mPackages");
            boolean z10 = true;
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map == null || map.size() <= 0) {
                return "";
            }
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : map.keySet()) {
                String string = obj.toString();
                if (obj.toString().length() > 1 && !string.equals(context.getPackageName()) && !string.endsWith("android.webview") && !string.startsWith("com.baidu.")) {
                    context.getPackageManager().getApplicationInfo(obj.toString(), 0);
                    File file = new File("/data/data/" + obj.toString());
                    if (file.exists() && file.canWrite()) {
                        arrayList.add(obj.toString());
                    }
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : arrayList) {
                if (!z10) {
                    stringBuffer.append(";");
                }
                stringBuffer.append(str);
                z10 = false;
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
            return "";
        }
    }

    public static List<String> e(Context context) {
        try {
            List<String> listA = a(context, com.baidu.mshield.x0.b.d.f());
            if (listA != null && listA.size() > 0) {
                Iterator<String> it = listA.iterator();
                while (it.hasNext()) {
                    com.baidu.mshield.b.c.a.b("vpn app:" + it.next());
                }
            }
            return listA;
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
            return null;
        }
    }

    public static boolean a(String[] strArr) {
        if (strArr == null) {
            return false;
        }
        try {
            String str = strArr[0];
            if (str != null && !str.equals("android.app.Instrumentation")) {
                return true;
            }
            String str2 = strArr[1];
            if (str2 != null && !str2.equals("android.app.ActivityManagerProxy")) {
                return true;
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
        return false;
    }

    public static boolean a(String str) {
        try {
            return (TextUtils.isEmpty(str) || "android.os.BinderProxy".equals(str)) ? false : true;
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public static List<String> a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                String string = jSONArray.getString(i3);
                if (com.baidu.mshield.b.e.c.a(context, string, 0) != null) {
                    arrayList.add(string);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
            return null;
        }
    }
}
