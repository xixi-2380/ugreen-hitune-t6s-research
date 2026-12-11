package com.baidu.platform.comapi.d;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import com.jieli.component.utils.Constants;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f18621a = 621133959;

    public static boolean a(Context context) {
        return c(context);
    }

    private static int b(Context context) {
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                apkContentsSigners = context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 134217728).signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 134217728).signingInfo.getSigningCertificateHistory();
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 64).signatures;
            }
            return apkContentsSigners[0].hashCode();
        } catch (Exception unused) {
            return 0;
        }
    }

    private static boolean c(Context context) {
        return b(context) == f18621a;
    }
}
