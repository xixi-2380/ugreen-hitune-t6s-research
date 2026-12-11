package com.http.utils;

import com.aliyun.alink.linksdk.tools.ALog;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ALogUtils {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static AtomicBoolean inited = new AtomicBoolean(false);
    private static boolean hasALog = false;

    public static boolean getHasALog() {
        if (inited.compareAndSet(false, true)) {
            hasALog = hasClass("com.aliyun.alink.linksdk.tools.ALog");
        }
        return hasALog;
    }

    public static boolean hasClass(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException | Exception unused) {
            return false;
        }
    }

    public static void print(int i3, String str, String str2) {
        if (!hasALog || i3 < 2 || i3 > 7) {
            return;
        }
        byte b10 = (byte) i3;
        try {
            byte b11 = ALog.LEVEL_DEBUG;
            ALog.class.getMethod("llog", Byte.TYPE, String.class, String.class).invoke(null, Byte.valueOf(b10), str, str2);
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (NoSuchMethodException e12) {
            e12.printStackTrace();
        } catch (InvocationTargetException e13) {
            e13.printStackTrace();
        }
    }
}
