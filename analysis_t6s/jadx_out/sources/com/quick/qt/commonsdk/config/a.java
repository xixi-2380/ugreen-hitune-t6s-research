package com.quick.qt.commonsdk.config;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static boolean a(int i3, int i10) {
        return i10 >= 0 && i10 <= 31 && (i3 & (1 << i10)) != 0;
    }

    public static int b(int i3, int i10) {
        return i3 | (1 << i10);
    }

    public static int c(int i3, int i10) {
        return i3 & (~(1 << i10));
    }

    public static boolean a(long j, int i3) {
        return i3 >= 0 && i3 <= 63 && (j & (1 << i3)) != 0;
    }

    public static long b(long j, int i3) {
        return (i3 < 0 || i3 > 63) ? j : j | (1 << i3);
    }

    public static long c(long j, int i3) {
        return (i3 < 0 || i3 > 63) ? j : j & (~(1 << i3));
    }
}
