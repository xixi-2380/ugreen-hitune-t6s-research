package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f22113a = new M(w.class);

    public static void a(AutoCloseable autoCloseable, Executor executor) {
        if (autoCloseable == null) {
            return;
        }
        try {
            executor.execute(new com.facebook.react.packagerconnection.a(autoCloseable, 11));
        } catch (RejectedExecutionException e10) {
            M m2 = f22113a;
            Logger loggerA = m2.a();
            Level level = Level.WARNING;
            if (loggerA.isLoggable(level)) {
                m2.a().log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e10);
            }
            a(autoCloseable, DirectExecutor.INSTANCE);
        }
    }
}
