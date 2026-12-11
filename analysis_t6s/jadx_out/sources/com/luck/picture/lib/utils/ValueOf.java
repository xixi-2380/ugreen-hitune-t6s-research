package com.luck.picture.lib.utils;

import com.facebook.hermes.intl.Constants;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ValueOf {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T to(Object obj, T t3) {
        return obj == 0 ? t3 : obj;
    }

    public static boolean toBoolean(Object obj) {
        return toBoolean(obj, false);
    }

    public static double toDouble(Object obj) {
        return toDouble(obj, 0);
    }

    public static float toFloat(Object obj, long j) {
        if (obj == null) {
            return j;
        }
        try {
            return Float.parseFloat(obj.toString().trim());
        } catch (Exception unused) {
            return j;
        }
    }

    public static int toInt(Object obj, int i3) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(".") ? Integer.parseInt(strTrim.substring(0, strTrim.lastIndexOf("."))) : Integer.parseInt(strTrim);
            } catch (Exception unused) {
            }
        }
        return i3;
    }

    public static long toLong(Object obj, long j) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(".") ? Long.parseLong(strTrim.substring(0, strTrim.lastIndexOf("."))) : Long.parseLong(strTrim);
            } catch (Exception unused) {
            }
        }
        return j;
    }

    public static String toString(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean toBoolean(Object obj, boolean z10) {
        if (obj == null) {
            return false;
        }
        try {
            return !Constants.CASEFIRST_FALSE.equals(obj.toString().trim().trim());
        } catch (Exception unused) {
            return z10;
        }
    }

    public static double toDouble(Object obj, int i3) {
        if (obj == null) {
            return i3;
        }
        try {
            return Double.parseDouble(obj.toString().trim());
        } catch (Exception unused) {
            return i3;
        }
    }

    public static float toFloat(Object obj) {
        return toFloat(obj, 0L);
    }

    public static int toInt(Object obj) {
        return toInt(obj, 0);
    }

    public static long toLong(Object obj) {
        return toLong(obj, 0L);
    }
}
