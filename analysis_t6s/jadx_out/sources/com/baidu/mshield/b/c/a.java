package com.baidu.mshield.b.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f18370a = -1;

    static {
        new ThreadLocal();
    }

    public static void a(int i3, String str) {
    }

    public static void b(String str) {
        int i3 = f18370a;
        if (i3 == -1 || i3 == 0 || i3 == 1) {
            a(1, str);
        }
    }

    public static void c(String str) {
        int i3 = f18370a;
        if (i3 == -1 || i3 == 0 || i3 == 1 || i3 == 2) {
            a(2, str);
        }
    }

    public static void a(Throwable th) {
    }

    public static void a(String str) {
        b(str);
    }
}
