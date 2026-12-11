package com.aliyun.alink.linksdk.tools.log;

import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TLogHelper {
    private static final String TAG = "TLogHelper";
    private static Class logClassOfTLOG = null;
    private static Method logdMethodOfTLog = null;
    private static Method logeMethodOfTLog = null;
    private static Method logiMethodOfTLog = null;
    private static Method logvMethodOfTLog = null;
    private static Method logwMethodOfTLog = null;
    private static volatile boolean mIsPrintToTlog = true;

    static {
        try {
            Class<?> cls = Class.forName("com.taobao.tao.log.TLog");
            logClassOfTLOG = cls;
            logvMethodOfTLog = cls.getDeclaredMethod("logv", String.class, String.class, String.class);
            logdMethodOfTLog = logClassOfTLOG.getDeclaredMethod("logd", String.class, String.class, String.class);
            logiMethodOfTLog = logClassOfTLOG.getDeclaredMethod("logi", String.class, String.class, String.class);
            logwMethodOfTLog = logClassOfTLOG.getDeclaredMethod("logw", String.class, String.class, String.class);
            logeMethodOfTLog = logClassOfTLOG.getDeclaredMethod("loge", String.class, String.class, String.class);
        } catch (Exception e10) {
            Log.e(TAG, "printToTLog reflect e:" + e10.toString());
        }
    }

    public static boolean isToTlogOn() {
        return mIsPrintToTlog;
    }

    public static void printToTLog(int i3, String str, String str2) {
        Method method;
        if (isToTlogOn()) {
            if (i3 <= 2) {
                Method method2 = logvMethodOfTLog;
                if (method2 == null) {
                    return;
                }
                try {
                    method2.invoke(logClassOfTLOG, "", str, str2);
                    return;
                } catch (Exception e10) {
                    Log.e(TAG, "printToTLog logvMethodOfTLog e:" + e10.toString());
                    return;
                }
            }
            if (i3 == 3) {
                Method method3 = logdMethodOfTLog;
                if (method3 == null) {
                    return;
                }
                try {
                    method3.invoke(logClassOfTLOG, "", str, str2);
                    return;
                } catch (Exception e11) {
                    Log.e(TAG, "printToTLog logvMethodOfTLog e:" + e11.toString());
                    return;
                }
            }
            if (i3 == 4) {
                Method method4 = logiMethodOfTLog;
                if (method4 == null) {
                    return;
                }
                try {
                    method4.invoke(logClassOfTLOG, "", str, str2);
                    return;
                } catch (Exception e12) {
                    Log.e(TAG, "printToTLog logvMethodOfTLog e:" + e12.toString());
                    return;
                }
            }
            if (i3 == 5) {
                Method method5 = logwMethodOfTLog;
                if (method5 == null) {
                    return;
                }
                try {
                    method5.invoke(logClassOfTLOG, "", str, str2);
                    return;
                } catch (Exception e13) {
                    Log.e(TAG, "printToTLog logvMethodOfTLog e:" + e13.toString());
                    return;
                }
            }
            if (i3 < 6 || (method = logeMethodOfTLog) == null) {
                return;
            }
            try {
                method.invoke(logClassOfTLOG, "", str, str2);
            } catch (Exception e14) {
                Log.e(TAG, "printToTLog logvMethodOfTLog e:" + e14.toString());
            }
        }
    }

    public static void setToTlogOn(boolean z10) {
        Log.d(TAG, "setToTlogOn on:" + z10);
        mIsPrintToTlog = z10;
    }
}
