package com.baidu.mapapi.common;

import android.content.Context;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.MemoryLruHelper;
import com.baidu.mapsdkplatform.comapi.util.h;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EnvironmentUtilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f17270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f17271b;
    static String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static int f17272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static int f17273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static int f17274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f17275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static h f17276h;

    public static String getAppCachePath() {
        return f17271b;
    }

    public static String getAppSDCardPath() {
        String strM = o.m(f17270a, "/BaiduMapSDKNew");
        if (strM.length() != 0) {
            File file = new File(strM);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return strM;
    }

    public static String getAppSecondCachePath() {
        return c;
    }

    public static int getDomTmpStgMax() {
        return f17273e;
    }

    public static int getItsTmpStgMax() {
        return f17274f;
    }

    public static int getMapTmpStgMax() {
        return f17272d;
    }

    public static String getSDCardPath() {
        return f17270a;
    }

    public static int getSsgTmpStgMax() {
        return f17275g;
    }

    public static void initAppDirectory(Context context) {
        if (f17276h == null) {
            h hVarA = h.a();
            f17276h = hVarA;
            hVarA.a(context);
        }
        String str = f17270a;
        if (str == null || str.length() <= 0) {
            f17270a = f17276h.b().a();
            f17271b = f17276h.b().c();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f17270a);
            String str2 = File.separator;
            f17271b = d.k(sb2, str2, "BaiduMapSDKNew", str2, "cache");
        }
        c = f17276h.b().d();
        f17272d = 52428800;
        f17273e = 52428800;
        f17274f = MemoryLruHelper.MAX_LRU_SIZE;
        f17275g = 52428800;
    }

    public static void setSDCardPath(String str) {
        f17270a = str;
    }
}
