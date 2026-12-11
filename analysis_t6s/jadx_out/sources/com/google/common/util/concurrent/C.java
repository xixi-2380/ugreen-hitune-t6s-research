package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C {
    public static final M c = new M(C.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.ugreen.unisdk.h6magic.jl.operate.c f22072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22073b;

    public static void a(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }
}
