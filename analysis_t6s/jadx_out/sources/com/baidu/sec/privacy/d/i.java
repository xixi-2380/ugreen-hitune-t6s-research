package com.baidu.sec.privacy.d;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i {
    public static String a(String str, String str2) {
        try {
            Class clsA = com.baidu.sec.privacy.a.b.a(com.baidu.sec.privacy.a.b.b()).a(i.class.getClassLoader(), "android.os.SystemProperties");
            return clsA == null ? str2 : (String) clsA.getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class).invoke(clsA, str);
        } catch (Throwable th) {
            c.a(th);
            return str2;
        }
    }
}
