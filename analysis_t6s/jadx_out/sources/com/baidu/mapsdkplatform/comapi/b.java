package com.baidu.mapsdkplatform.comapi;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.platform.comapi.util.SysOSUtil;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f18066a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.baidu.mapapi.a f18067b = null;
    private static boolean c = false;

    public static void a(Context context, boolean z10, String str, String str2, String str3) {
        if (f18066a) {
            return;
        }
        if (context == null) {
            throw new IllegalArgumentException("BDMapSDKException: context can not be null");
        }
        if (!(context instanceof Application)) {
            throw new RuntimeException("BDMapSDKException: context must be an ApplicationContext");
        }
        NativeLoader.setContext(context);
        NativeLoader.a(z10, str);
        JNIInitializer.setContext((Application) context);
        SysOSUtil.getInstance().init(new com.baidu.platform.comapi.util.a.b(), new com.baidu.platform.comapi.util.a.a());
        if (a(str2)) {
            EnvironmentUtilities.setSDCardPath(str2);
        }
        EnvironmentUtilities.initAppDirectory(context);
        a.a().a(context);
        a.a().c();
        if (OpenLogUtil.isNativeLogAnalysisEnable()) {
            com.baidu.mapsdkplatform.comapi.b.a.c.a().a(context);
        }
        f18066a = true;
    }

    public static com.baidu.mapapi.a b() {
        return f18067b;
    }

    public static boolean c() {
        return c;
    }

    public static boolean a() {
        return f18066a;
    }

    public static void a(com.baidu.mapapi.a aVar) {
        f18067b = aVar;
    }

    public static void a(Context context, boolean z10) {
        if (context != null) {
            if (context instanceof Application) {
                c = z10;
                PermissionCheck.setPrivacyMode(z10);
                LBSAuthManager.getInstance(context).setPrivacyMode(z10);
                return;
            }
            throw new RuntimeException("BDMapSDKException: context must be an ApplicationContext");
        }
        throw new IllegalArgumentException("BDMapSDKException: context can not be null");
    }

    private static boolean a(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            File file = new File(str.concat("/check.0"));
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            if (!file.exists()) {
                return true;
            }
            file.delete();
            return true;
        } catch (IOException e10) {
            Log.e("SDKInitializer", "SDCard cache path invalid", e10);
            throw new IllegalArgumentException("BDMapSDKException: Provided sdcard cache path invalid can not used.");
        }
    }
}
