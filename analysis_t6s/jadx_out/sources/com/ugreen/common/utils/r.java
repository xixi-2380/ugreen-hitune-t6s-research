package com.ugreen.common.utils;

import com.google.common.collect.A1;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f27703a = new ConcurrentHashMap();

    public static void a(String key, long j, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objComputeIfAbsent = f27703a.computeIfAbsent(key, new A1(new com.ugreen.common.dbmigr.e(2), 2));
        kotlin.jvm.internal.h.f(objComputeIfAbsent, "computeIfAbsent(...)");
        AtomicLong atomicLong = (AtomicLong) objComputeIfAbsent;
        if (jCurrentTimeMillis - atomicLong.get() < j || !atomicLong.compareAndSet(atomicLong.get(), jCurrentTimeMillis)) {
            return;
        }
        aVar.invoke();
    }
}
