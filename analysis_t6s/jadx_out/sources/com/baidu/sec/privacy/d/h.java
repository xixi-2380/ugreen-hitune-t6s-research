package com.baidu.sec.privacy.d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h {
    public static boolean a(Context context, int i3) {
        if (com.baidu.sec.privacy.b.a.a(i3)) {
            return b(context, i3);
        }
        return false;
    }

    public static boolean b(Context context, int i3) {
        if (com.baidu.sec.privacy.b.a.b(i3)) {
            return true;
        }
        return c.a(context);
    }

    public static int a(Context context, int i3, String str, int i10, boolean z10, com.baidu.sec.privacy.c.a.a<Integer> aVar, Object... objArr) {
        int iA;
        try {
            if (com.baidu.sec.privacy.b.a.a(i3)) {
                String str2 = i3 + "";
                if (!TextUtils.isEmpty(str)) {
                    str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
                }
                if (!a(str2)) {
                    if (com.baidu.sec.privacy.b.a.c(str2) && (iA = com.baidu.sec.privacy.b.a.a(str2, i10)) != i10) {
                        return iA;
                    }
                    if (b(context, i3)) {
                        int iIntValue = aVar.b(str, objArr).intValue();
                        if (iIntValue != i10) {
                            com.baidu.sec.privacy.b.a.b(str2, iIntValue);
                        }
                        return iIntValue;
                    }
                    return a(context, i10, z10);
                }
                if (b(context, i3)) {
                    int iIntValue2 = aVar.b(str, objArr).intValue();
                    if (iIntValue2 == i10) {
                        if (com.baidu.sec.privacy.b.a.c(str2)) {
                            return com.baidu.sec.privacy.b.a.a(str2, i10);
                        }
                    } else {
                        com.baidu.sec.privacy.b.a.b(str2, iIntValue2);
                        return iIntValue2;
                    }
                } else {
                    if (com.baidu.sec.privacy.b.a.c(str2)) {
                        int iA2 = com.baidu.sec.privacy.b.a.a(str2, i10);
                        return iA2 == i10 ? a(context, i10, z10) : iA2;
                    }
                    return a(context, i10, z10);
                }
            }
            return i10;
        } catch (Throwable th) {
            c.a(th);
            return i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public static String a(Context context, int i3, String str, boolean z10, com.baidu.sec.privacy.c.a.a<String> aVar, Object... objArr) {
        boolean z11;
        if (i3 == 64) {
            try {
                if (com.baidu.sec.privacy.b.a.c()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            } catch (Throwable th) {
                c.a(th);
                return "";
            }
        } else {
            z11 = true;
        }
        if (z11 && !com.baidu.sec.privacy.b.a.a(i3)) {
            return "";
        }
        String str2 = i3 + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
        }
        if (!a(str2)) {
            if (com.baidu.sec.privacy.b.a.c(str2)) {
                String strA = com.baidu.sec.privacy.b.a.a(str2, "");
                if (!TextUtils.isEmpty(strA)) {
                    return strA;
                }
            }
            if (z11 ? b(context, i3) : true) {
                String strB = aVar.b(str, objArr);
                if (!TextUtils.isEmpty(strB)) {
                    com.baidu.sec.privacy.b.a.b(str2, strB);
                }
                return strB;
            }
            return a(context, z10);
        }
        if (z11 ? b(context, i3) : true) {
            String strB2 = aVar.b(str, objArr);
            if (TextUtils.isEmpty(strB2)) {
                return com.baidu.sec.privacy.b.a.c(str2) ? com.baidu.sec.privacy.b.a.a(str2, "") : "";
            }
            com.baidu.sec.privacy.b.a.b(str2, strB2);
            return strB2;
        }
        if (com.baidu.sec.privacy.b.a.c(str2)) {
            String strA2 = com.baidu.sec.privacy.b.a.a(str2, "");
            return TextUtils.isEmpty(strA2) ? a(context, z10) : strA2;
        }
        return a(context, z10);
    }

    public static String a(Context context, int i3, boolean z10, com.baidu.sec.privacy.c.a.a<String> aVar, Object... objArr) {
        return a(context, i3, null, z10, aVar, objArr);
    }

    public static boolean a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("la_in");
        return System.currentTimeMillis() - com.baidu.sec.privacy.b.a.a(sb2.toString(), 0L) >= 86400000;
    }

    public static String a(Context context, boolean z10) {
        if (z10) {
            return !c.b(context) ? "-1000" : "-1001";
        }
        return "";
    }

    public static int a(Context context, int i3, boolean z10) {
        if (z10) {
            return !c.b(context) ? -1000 : -1001;
        }
        return i3;
    }
}
