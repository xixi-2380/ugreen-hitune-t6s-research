package com.aliyun.alink.h2.b;

import com.aliyun.alink.linksdk.tools.ALog;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f14991a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f14992b = false;

    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException | Exception unused) {
            return false;
        }
    }

    public static boolean a() {
        if (f14991a.compareAndSet(false, true)) {
            f14992b = a("com.aliyun.alink.linksdk.tools.ALog");
        }
        return f14992b;
    }

    public static void a(int i3, String str, String str2) {
        if (!f14992b || i3 < 2 || i3 > 7) {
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
