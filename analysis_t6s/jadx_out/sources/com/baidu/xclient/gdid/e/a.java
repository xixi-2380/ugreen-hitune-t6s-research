package com.baidu.xclient.gdid.e;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a(Context context) {
        try {
            String strB = com.baidu.mshield.b.b.a.b(context);
            return TextUtils.isEmpty(strB) ? com.baidu.mshield.b.b.a.c(context) : strB;
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }
}
