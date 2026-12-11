package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
@f
class Api18TraceUtils {
    public static void a(String str, String str2, String str3) {
        String strO = androidx.compose.foundation.text.o.o(str, str2, str3);
        if (strO.length() > 127 && str2 != null) {
            int length = (127 - str.length()) - str3.length();
            StringBuilder sbW = androidx.compose.foundation.text.o.w(str);
            sbW.append(str2.substring(0, length));
            sbW.append(str3);
            strO = sbW.toString();
        }
        Trace.beginSection(strO);
    }
}
