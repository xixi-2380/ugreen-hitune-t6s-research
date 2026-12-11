package com.aliyun.alink.dm.o;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f14902a = new AtomicInteger();

    public static int a() {
        return f14902a.incrementAndGet();
    }
}
