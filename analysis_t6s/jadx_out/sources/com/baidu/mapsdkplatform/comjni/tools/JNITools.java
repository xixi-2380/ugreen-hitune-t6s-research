package com.baidu.mapsdkplatform.comjni.tools;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class JNITools {
    public static native boolean CoordinateEncryptEx(float f10, float f11, String str, Object obj);

    public static native boolean CoordinateEncryptMc(float f10, float f11, Object obj);

    public static native void GetDistanceByMC(Object obj);

    public static native String GetToken();

    public static native boolean TransGeoStr2ComplexPt(Object obj);

    public static native boolean TransGeoStr2Pt(Object obj);

    public static native void TransNodeStr2Pt(Object obj);

    public static native double[] baiduToGcj(double d10, double d11);

    public static native double[] gcjToBaidu(double d10, double d11);

    public static native String getAESSaltKey(String str);

    public static native String getAESViKey(String str);

    public static native int initClass(Object obj, int i3);

    public static native void openLogEnable(boolean z10, int i3);

    public static native double[] wgsToBaidu(double d10, double d11);
}
