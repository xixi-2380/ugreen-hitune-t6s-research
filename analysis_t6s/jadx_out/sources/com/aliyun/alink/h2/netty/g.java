package com.aliyun.alink.h2.netty;

import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15064a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f15065b = null;
    private Integer c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f15066d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ThreadFactory f15067e = null;

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public g a(String str) {
        b(str, 0);
        this.f15064a = str;
        return this;
    }

    public g a(boolean z10) {
        this.f15065b = Boolean.valueOf(z10);
        return this;
    }

    public ThreadFactory a() {
        return a(this);
    }

    private static ThreadFactory a(g gVar) {
        final String str = gVar.f15064a;
        final Boolean bool = gVar.f15065b;
        final Integer num = gVar.c;
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = gVar.f15066d;
        ThreadFactory threadFactoryDefaultThreadFactory = gVar.f15067e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        final ThreadFactory threadFactory = threadFactoryDefaultThreadFactory;
        final AtomicLong atomicLong = str != null ? new AtomicLong(0L) : null;
        return new ThreadFactory() { // from class: com.aliyun.alink.h2.netty.g.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = threadFactory.newThread(runnable);
                String str2 = str;
                if (str2 != null) {
                    threadNewThread.setName(g.b(str2, Long.valueOf(atomicLong.getAndIncrement())));
                }
                Boolean bool2 = bool;
                if (bool2 != null) {
                    threadNewThread.setDaemon(bool2.booleanValue());
                }
                Integer num2 = num;
                if (num2 != null) {
                    threadNewThread.setPriority(num2.intValue());
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
                if (uncaughtExceptionHandler2 != null) {
                    threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler2);
                }
                return threadNewThread;
            }
        };
    }
}
