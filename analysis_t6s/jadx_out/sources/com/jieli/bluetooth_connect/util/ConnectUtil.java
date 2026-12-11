package com.jieli.bluetooth_connect.util;

import T4.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ConnectUtil {
    public static final boolean isSupportAndroid12 = true;

    @SuppressLint({"StaticFieldLeak"})
    private static WeakReference<Context> sContextWeak;

    public static void checkAllNotNull(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    public static <T> T checkNotNull(T t3) {
        t3.getClass();
        return t3;
    }

    public static String formatString(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static Context getContext() {
        WeakReference<Context> weakReference = sContextWeak;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static long getCurrentTime() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static boolean isHasConnectPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, "android.permission.BLUETOOTH_CONNECT");
        }
        return true;
    }

    public static boolean isHasLocationPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return true;
        }
        return isHasPermission(context, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static boolean isHasPermission(Context context, String str) {
        return context != null && c.a(context, str) == 0;
    }

    public static boolean isHasScanPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, "android.permission.BLUETOOTH_SCAN");
        }
        return true;
    }

    public static boolean isHasStoragePermission(Context context) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28) {
            return isHasPermission(context, PermissionConfig.READ_EXTERNAL_STORAGE) && isHasPermission(context, PermissionConfig.WRITE_EXTERNAL_STORAGE);
        }
        if (i3 >= 33) {
            return isHasPermission(context, PermissionConfig.READ_MEDIA_IMAGES) || isHasPermission(context, PermissionConfig.READ_MEDIA_AUDIO) || isHasPermission(context, PermissionConfig.READ_MEDIA_VIDEO) || isHasPermission(context, PermissionConfig.READ_EXTERNAL_STORAGE);
        }
        return isHasPermission(context, PermissionConfig.READ_EXTERNAL_STORAGE);
    }

    public static void setContext(Context context) {
        sContextWeak = new WeakReference<>(context);
    }

    public static <T> T checkNotNull(T t3, String str) {
        if (t3 != null) {
            return t3;
        }
        throw new NullPointerException(str);
    }
}
