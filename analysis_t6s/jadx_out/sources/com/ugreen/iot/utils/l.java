package com.ugreen.iot.utils;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f29086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f29087b = System.currentTimeMillis();

    public static void a(Function1 function1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f29087b > 3000) {
            f29086a = 0;
            f29087b = jCurrentTimeMillis;
        }
        int i3 = f29086a + 1;
        f29086a = i3;
        if (i3 >= 8) {
            f29086a = 0;
            function1.invoke(Boolean.TRUE);
        }
    }
}
