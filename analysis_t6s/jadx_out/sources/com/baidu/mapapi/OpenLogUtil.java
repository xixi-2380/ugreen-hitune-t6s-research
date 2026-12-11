package com.baidu.mapapi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class OpenLogUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ModuleName f17254a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f17255b = true;
    private static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f17256d;

    public static String getMapLogFilePath() {
        return f17256d;
    }

    public static boolean isMapLogEnable() {
        return c;
    }

    public static boolean isNativeLogAnalysisEnable() {
        return f17255b;
    }

    public static void setMapLogEnable(boolean z10) {
        c = z10;
    }

    public static void setMapLogFilePath(String str) {
        f17256d = str;
    }

    public static void setModuleLogEnable(ModuleName moduleName, boolean z10) {
        f17254a = moduleName;
        com.baidu.mapsdkplatform.comjni.tools.a.a(z10, moduleName.ordinal());
    }

    public static void setNativeLogAnalysisEnable(boolean z10) {
        f17255b = z10;
    }
}
