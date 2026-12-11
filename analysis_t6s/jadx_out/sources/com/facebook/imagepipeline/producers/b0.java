package com.facebook.imagepipeline.producers;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f20140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1088l f20141b;
    public final W c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f20142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20143e;

    public b0(InterfaceC1088l consumer, W producerListener, V producerContext, String producerName) {
        kotlin.jvm.internal.h.g(consumer, "consumer");
        kotlin.jvm.internal.h.g(producerListener, "producerListener");
        kotlin.jvm.internal.h.g(producerContext, "producerContext");
        kotlin.jvm.internal.h.g(producerName, "producerName");
        this.f20140a = new AtomicInteger(0);
        this.f20141b = consumer;
        this.c = producerListener;
        this.f20142d = producerContext;
        this.f20143e = producerName;
        producerListener.c(producerContext, producerName);
    }

    public final void a() {
        if (this.f20140a.compareAndSet(0, 2)) {
            e();
        }
    }

    public abstract void b(Object obj);

    public Map c(Object obj) {
        return null;
    }

    public abstract Object d();

    public void e() {
        W w = this.c;
        V v3 = this.f20142d;
        String str = this.f20143e;
        w.e(v3, str);
        w.g(v3, str);
        ((AbstractC1079c) this.f20141b).c();
    }

    public void f(Exception exc) {
        W w = this.c;
        V v3 = this.f20142d;
        String str = this.f20143e;
        w.e(v3, str);
        w.k(v3, str, exc, null);
        ((AbstractC1079c) this.f20141b).e(exc);
    }

    public void g(Object obj) {
        W w = this.c;
        V v3 = this.f20142d;
        String str = this.f20143e;
        w.i(v3, str, w.e(v3, str) ? c(obj) : null);
        ((AbstractC1079c) this.f20141b).g(1, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.f20140a;
        if (atomicInteger.compareAndSet(0, 1)) {
            try {
                Object objD = d();
                atomicInteger.set(3);
                try {
                    g(objD);
                } finally {
                    b(objD);
                }
            } catch (Exception e10) {
                atomicInteger.set(4);
                f(e10);
            }
        }
    }
}
