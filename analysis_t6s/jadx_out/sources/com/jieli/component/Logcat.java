package com.jieli.component;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Logcat {
    public static final int DEBUG = 1;
    public static final int ERROR = 4;
    public static final int INFO = 2;
    public static final int VERBOSE = 0;
    public static final int WARRING = 3;
    private static boolean isLog = false;
    private static int level = 4;
    private static AbsLogcat mAbsLogcat = new DefaultLogcat();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface AbsLogcat {
        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void v(String str, String str2);

        void w(String str, String str2);
    }

    public static void d(String str, String str2) {
        if (!isLog || level < 1) {
            return;
        }
        mAbsLogcat.d(str, str2);
    }

    public static void e(String str, String str2) {
        if (!isLog || level < 4) {
            return;
        }
        mAbsLogcat.e(str, str2);
    }

    public static void i(String str, String str2) {
        if (!isLog || level < 2) {
            return;
        }
        mAbsLogcat.i(str, str2);
    }

    public static void setIsLog(boolean z10) {
        isLog = z10;
    }

    public static void setLevel(int i3) {
        level = i3;
    }

    public static void setLogcatImpl(AbsLogcat absLogcat) {
        mAbsLogcat = absLogcat;
    }

    public static void v(String str, String str2) {
        if (!isLog || level < 0) {
            return;
        }
        mAbsLogcat.v(str, str2);
    }

    public static void w(String str, String str2) {
        if (!isLog || level < 3) {
            return;
        }
        mAbsLogcat.w(str, str2);
    }
}
