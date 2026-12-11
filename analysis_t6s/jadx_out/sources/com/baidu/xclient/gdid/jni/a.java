package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.xclient.gdid.e.d;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static Pair<Integer, Integer> a(int i3, int i10, int i11) {
        if (i10 <= i3 || i3 == 0) {
            i3 = 1;
        }
        return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i11));
    }

    public static boolean a(int i3, int i10) {
        String binaryString = Integer.toBinaryString(i10);
        return i3 <= binaryString.length() && binaryString.charAt(i3 - 1) == '1';
    }

    public static boolean a(Context context, JSONObject jSONObject, String str, int i3, int i10, int i11) {
        if (com.baidu.sec.privacy.a.b.a(context).a() || a(i10, i11)) {
            return TextUtils.isEmpty(str) || jSONObject.optInt(str, i3) == 1;
        }
        return false;
    }

    public static String[] a(String str) {
        String[] strArrSplit;
        String str2;
        String[] strArr = new String[2];
        try {
            String[] strArrSplit2 = str.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            if (strArrSplit2 != null) {
                for (String str3 : strArrSplit2) {
                    if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.trim().split(":")) != null && strArrSplit.length == 2 && (str2 = strArrSplit[0]) != null && strArrSplit[1] != null) {
                        String strTrim = str2.trim();
                        if (strTrim.equals("Hardware") || strTrim.equals("model name")) {
                            strArr[0] = strArrSplit[1].trim();
                        } else if (strTrim.equals("vendor_id") || strTrim.equals("Processor")) {
                            strArr[1] = strArrSplit[1].trim();
                        }
                    }
                }
            }
            return strArr;
        } catch (Throwable th) {
            d.a(th);
            return strArr;
        }
    }
}
