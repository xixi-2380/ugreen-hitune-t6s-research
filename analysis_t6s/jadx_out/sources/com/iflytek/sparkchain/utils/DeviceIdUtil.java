package com.iflytek.sparkchain.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.iflytek.sparkchain.core.Auth;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceIdUtil {
    public static String fa() {
        return "";
    }

    @SuppressLint({"HardwareIds"})
    public static String fb() {
        try {
            return Settings.Secure.getString(getContext().getContentResolver(), "android_id");
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @SuppressLint({"HardwareIds"})
    public static String fc() {
        return "";
    }

    public static String fd() {
        return "";
    }

    public static String fe() {
        return "";
    }

    public static boolean ff() {
        return false;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public static String fg() {
        return "";
    }

    public static String fh() {
        return "";
    }

    public static Context getContext() {
        return Auth.c().a();
    }

    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }
}
