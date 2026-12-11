package com.http.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LogUtils {
    private static final String LOG_PREFIX = "LK-NC-";
    private static SimpleDateFormat fm = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS");
    private static boolean showLog = true;

    public static void error(String str, String str2, String str3) {
        String str4;
        if (ALogUtils.getHasALog()) {
            ALogUtils.print(6, str + str2, str3);
            return;
        }
        if (showLog) {
            try {
                StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[2];
                str4 = "[" + stackTraceElement.getFileName() + "] - " + stackTraceElement.getMethodName() + "(" + stackTraceElement.getLineNumber() + ")";
            } catch (Exception unused) {
                str4 = null;
            }
            System.err.println(fm.format(new Date()) + " - " + str4 + ":" + str2 + ":" + str3);
        }
    }

    public static void print(String str, String str2, String str3) {
        String str4;
        if (ALogUtils.getHasALog()) {
            ALogUtils.print(3, str + str2, str3);
            return;
        }
        if (showLog) {
            try {
                StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[2];
                str4 = "[" + stackTraceElement.getFileName() + "] - " + stackTraceElement.getMethodName() + "(" + stackTraceElement.getLineNumber() + ")";
            } catch (Exception unused) {
                str4 = null;
            }
            System.out.println(fm.format(new Date()) + " - " + str4 + ":" + str2 + ":" + str3);
        }
    }

    public static void setShowLog(boolean z10) {
        showLog = z10;
    }

    public static void error(String str, String str2) {
        error(LOG_PREFIX, str, str2);
    }

    public static void print(String str, String str2) {
        print(LOG_PREFIX, str, str2);
    }
}
