package com.quick.qt.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23998a = "ro.build.version.emui";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f23999b = "hw_sc.build.platform.version";

    public static al a(Context context) {
        String str = Build.BRAND;
        ay.a("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (ax.d()) {
            return new ao();
        }
        if (ax.e()) {
            return new ap();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase("blackshark")) {
            return new aw();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new av();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new at();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new aq();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new as();
        }
        if (str.equalsIgnoreCase("samsung")) {
            return new au();
        }
        if (a()) {
            return new ap();
        }
        if (str.equalsIgnoreCase("meizu") || str.equalsIgnoreCase("mblu") || b()) {
            return new ar();
        }
        return null;
    }

    private static boolean b() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return !TextUtils.isEmpty((String) cls.getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class, String.class).invoke(cls, "ro.build.flyme.version", ""));
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean a() {
        return (TextUtils.isEmpty(a(f23998a)) && TextUtils.isEmpty(a(f23999b))) ? false : true;
    }

    private static String a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }
}
