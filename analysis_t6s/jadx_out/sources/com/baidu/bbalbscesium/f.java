package com.baidu.bbalbscesium;

import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15879b;
    public int c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15880d = 0;

    public static f a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        f fVar = new f();
        fVar.f15878a = str;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        fVar.f15880d = length;
        if (length < 14) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            fVar.f15879b = str2;
        }
        return fVar;
    }

    public static f b(String str) {
        return c(e(str));
    }

    private static f c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            String str2 = "0";
            String strOptString = "0";
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!d("ZGV2aWNlaWQ=").equals(next) && !d("dmVy").equals(next)) {
                    strOptString = jSONObject.optString(next, "0");
                }
            }
            String string = jSONObject.getString(d("ZGV2aWNlaWQ="));
            int i3 = jSONObject.getInt(d("dmVy"));
            int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
            if (!TextUtils.isEmpty(string)) {
                f fVar = new f();
                fVar.f15878a = string;
                fVar.c = i3;
                fVar.f15880d = length;
                if (length < 14) {
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    fVar.f15879b = str2;
                }
                fVar.c();
                return fVar;
            }
        } catch (JSONException e10) {
            com.baidu.bbalbscesium.g.c.a(e10);
        }
        return null;
    }

    private static String d(String str) {
        return new String(com.baidu.bbalbscesium.e.a.a(str.getBytes()));
    }

    private static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrA = com.baidu.bbalbscesium.c.a.g.a();
            return new String(com.baidu.bbalbscesium.c.a.c.a(bArrA, bArrA, com.baidu.bbalbscesium.e.a.a(str.getBytes())));
        } catch (Exception e10) {
            com.baidu.bbalbscesium.g.c.a(e10);
            return "";
        }
    }

    public boolean a() {
        return a(this.f15879b);
    }

    public boolean b() {
        return a(this.f15880d);
    }

    public boolean c() {
        String str;
        if (b()) {
            str = "O";
        } else {
            if (!a()) {
                return false;
            }
            str = "0";
        }
        this.f15879b = str;
        return true;
    }

    public static boolean a(int i3) {
        return i3 >= 14;
    }

    public static boolean a(String str) {
        return TextUtils.isEmpty(str);
    }
}
