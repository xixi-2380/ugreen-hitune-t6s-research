package com.aliyun.alink.apiclient.utils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LogUtils {
    private static final String TAG = "LK-AC-";

    public static void error(String str, String str2) {
        com.http.utils.LogUtils.error(TAG, str, str2);
    }

    public static void print(String str, String str2) {
        com.http.utils.LogUtils.print(TAG, str, str2);
    }
}
