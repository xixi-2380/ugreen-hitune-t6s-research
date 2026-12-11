package com.baidu.mshield.rp;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.utility.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static String a(Context context) {
        String str = "";
        try {
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
            String strO = aVarA.o();
            try {
                if (!TextUtils.isEmpty(strO)) {
                    aVarA.e("");
                }
                return c.f(context);
            } catch (Throwable th) {
                th = th;
                str = strO;
                com.baidu.mshield.utility.a.a(th);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String b(Context context) {
        String str = "";
        try {
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
            String strP = aVarA.p();
            try {
                if (!TextUtils.isEmpty(strP)) {
                    aVarA.f("");
                }
                return c.g(context);
            } catch (Throwable th) {
                th = th;
                str = strP;
                com.baidu.mshield.utility.a.a(th);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String c(Context context) {
        String str = "";
        try {
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
            String strQ = aVarA.q();
            try {
                if (!TextUtils.isEmpty(strQ)) {
                    aVarA.g("");
                }
                return c.o(context);
            } catch (Throwable th) {
                th = th;
                str = strQ;
                com.baidu.mshield.utility.a.a(th);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
