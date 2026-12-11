package com.baidu.mapapi.common;

import android.text.TextUtils;
import com.baidu.mapsdkplatform.comapi.util.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SysOSUtil {
    public static float getDensity() {
        return i.f18344b;
    }

    public static int getDensityDpi() {
        return i.n();
    }

    public static String getDeviceID() {
        String strR = i.r();
        return TextUtils.isEmpty(strR) ? strR : strR.substring(0, strR.indexOf("|"));
    }

    public static String getModuleFileName() {
        return i.q();
    }

    public static String getPhoneType() {
        return i.i();
    }

    public static int getScreenSizeX() {
        return i.j();
    }

    public static int getScreenSizeY() {
        return i.l();
    }
}
