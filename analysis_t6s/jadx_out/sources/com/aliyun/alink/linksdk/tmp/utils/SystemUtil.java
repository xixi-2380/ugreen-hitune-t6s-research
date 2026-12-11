package com.aliyun.alink.linksdk.tmp.utils;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SystemUtil {
    private static final String TAG = "SystemUtil";
    private static Class<?> mClassType;
    private static Method mGetIntMethod;
    private static Method mGetMethod;

    public static String get(String str) {
        init();
        String str2 = null;
        try {
            String str3 = (String) mGetMethod.invoke(mClassType, str);
            try {
                LogCat.d(TAG, "get key:" + str + " value:" + str3);
                return str3;
            } catch (Exception e10) {
                e = e10;
                str2 = str3;
                e.printStackTrace();
                return str2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static int getInt(String str, int i3) {
        init();
        try {
            Integer num = (Integer) mGetIntMethod.invoke(mClassType, str, Integer.valueOf(i3));
            i3 = num.intValue();
            LogCat.d(TAG, "getInt key:" + str + " value:" + num);
            return i3;
        } catch (Exception e10) {
            e10.printStackTrace();
            return i3;
        }
    }

    private static void init() {
        try {
            if (mClassType == null) {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                mClassType = cls;
                mGetMethod = cls.getDeclaredMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class);
                mGetIntMethod = mClassType.getDeclaredMethod("getInt", String.class, Integer.TYPE);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
