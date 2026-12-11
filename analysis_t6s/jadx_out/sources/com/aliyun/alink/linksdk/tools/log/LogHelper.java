package com.aliyun.alink.linksdk.tools.log;

import android.util.Log;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LogHelper {
    public static String getLogLevel(int i3) {
        if (i3 <= 3) {
            return LogLevel.DEBUG.getTag();
        }
        if (i3 == 4) {
            return LogLevel.INFO.getTag();
        }
        return i3 == 5 ? LogLevel.WRAN.getTag() : LogLevel.ERROR.getTag();
    }

    private static StackTraceElement getTargetStackTraceElement() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int length = stackTrace.length;
        int i3 = 0;
        boolean z10 = false;
        while (i3 < length) {
            StackTraceElement stackTraceElement = stackTrace[i3];
            boolean zEquals = stackTraceElement.getClassName().equals(ALog.class.getName());
            if (z10 && !zEquals) {
                return stackTraceElement;
            }
            i3++;
            z10 = zEquals;
        }
        return null;
    }

    public static void print(int i3, String str, String str2) {
        Log.println(i3, str, str2);
    }

    public static String targetStackTraceMSg() {
        try {
            StackTraceElement targetStackTraceElement = getTargetStackTraceElement();
            if (targetStackTraceElement == null) {
                return "";
            }
            return ":" + targetStackTraceElement.getLineNumber();
        } catch (Exception unused) {
            return "";
        }
    }
}
