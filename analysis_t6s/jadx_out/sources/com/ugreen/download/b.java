package com.ugreen.download;

import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f28200a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f28201b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    public static void a(String key) {
        kotlin.jvm.internal.h.g(key, "key");
        ConcurrentHashMap concurrentHashMap = f28200a;
        B b10 = (B) concurrentHashMap.get(key);
        if (b10 != null && D.x(b10)) {
            D.i(b10, null);
        }
        concurrentHashMap.remove(key);
        c.remove(key);
        f28201b.remove(key);
    }
}
