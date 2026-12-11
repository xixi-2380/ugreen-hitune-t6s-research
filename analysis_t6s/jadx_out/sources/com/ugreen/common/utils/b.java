package com.ugreen.common.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.lang.reflect.Method;
import kotlin.collections.G;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static long a(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0093 A[Catch: Exception -> 0x0099, TRY_LEAVE, TryCatch #4 {Exception -> 0x0099, blocks: (B:39:0x008b, B:41:0x0093), top: B:65:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6 A[Catch: Exception -> 0x00c6, TryCatch #5 {Exception -> 0x00c6, blocks: (B:43:0x0099, B:45:0x00a6, B:47:0x00b6), top: B:67:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String b() {
        boolean z10;
        String strC;
        String str;
        kotlin.text.m mVarFind$default;
        try {
            try {
                Method method = Class.forName("com.huawei.system.BuildEx").getMethod("getOsBrand", null);
                kotlin.jvm.internal.h.f(method, "getMethod(...)");
                Object objInvoke = method.invoke(null, null);
                String str2 = objInvoke instanceof String ? (String) objInvoke : null;
                z10 = str2 != null && str2.equalsIgnoreCase("Harmony");
            } catch (Exception unused) {
                String strC2 = c("hw_sc.build.platform.version");
                z10 = !(strC2 == null || strC2.length() == 0);
            }
        } catch (Exception unused2) {
        }
        if (!z10) {
            return D0.c.k("Android ", Build.VERSION.RELEASE);
        }
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            Method method2 = cls.getMethod("getOsBrand", null);
            kotlin.jvm.internal.h.f(method2, "getMethod(...)");
            Object objInvoke2 = method2.invoke(null, null);
            String str3 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            if (str3 == null || !str3.equalsIgnoreCase("Harmony")) {
                try {
                    strC = c("hw_sc.build.platform.version");
                    if (strC != null || strC.length() == 0) {
                        try {
                            strC = c("ro.build.version.harmonyos");
                            if (strC != null || strC.length() == 0) {
                                try {
                                    str = Build.DISPLAY;
                                    kotlin.jvm.internal.h.d(str);
                                    if (kotlin.text.q.z0(str, "HarmonyOS", true) || (mVarFind$default = Regex.find$default(new Regex("HarmonyOS[\\s_-]*(\\d+\\.\\d+\\.?\\d*)", RegexOption.IGNORE_CASE), str, 0, 2, null)) == null) {
                                        strC = "";
                                    } else {
                                        strC = (String) ((G) ((kotlin.text.n) mVarFind$default).a()).get(1);
                                    }
                                } catch (Exception unused3) {
                                }
                            }
                        } catch (Exception unused4) {
                        }
                    }
                } catch (Exception unused5) {
                }
            } else {
                Method method3 = cls.getMethod("getOsVersion", null);
                kotlin.jvm.internal.h.f(method3, "getMethod(...)");
                Object objInvoke3 = method3.invoke(null, null);
                strC = objInvoke3 instanceof String ? (String) objInvoke3 : null;
                if (strC == null || strC.length() == 0) {
                    strC = c("hw_sc.build.platform.version");
                    if (strC != null) {
                        strC = c("ro.build.version.harmonyos");
                        if (strC != null) {
                            str = Build.DISPLAY;
                            kotlin.jvm.internal.h.d(str);
                            if (kotlin.text.q.z0(str, "HarmonyOS", true)) {
                                strC = "";
                            } else {
                                strC = "";
                            }
                        } else {
                            str = Build.DISPLAY;
                            kotlin.jvm.internal.h.d(str);
                            if (kotlin.text.q.z0(str, "HarmonyOS", true)) {
                                strC = "";
                            } else {
                                strC = "";
                            }
                        }
                    } else {
                        strC = c("ro.build.version.harmonyos");
                        if (strC != null) {
                            str = Build.DISPLAY;
                            kotlin.jvm.internal.h.d(str);
                            if (kotlin.text.q.z0(str, "HarmonyOS", true)) {
                                strC = "";
                            } else {
                                strC = "";
                            }
                        } else {
                            str = Build.DISPLAY;
                            kotlin.jvm.internal.h.d(str);
                            if (kotlin.text.q.z0(str, "HarmonyOS", true)) {
                                strC = "";
                            } else {
                                strC = "";
                            }
                        }
                    }
                }
            }
        } catch (Exception unused6) {
        }
        return D0.c.k("HarmonyOS ", strC);
    }

    public static String c(String str) {
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class);
            kotlin.jvm.internal.h.f(method, "getMethod(...)");
            Object objInvoke = method.invoke(null, str);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
