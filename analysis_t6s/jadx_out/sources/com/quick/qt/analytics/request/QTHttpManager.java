package com.quick.qt.analytics.request;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class QTHttpManager {
    private static final int POOL_SIZE = 2;
    private static final String TAG = "QTHttpManager";
    private static volatile ExecutorService executor;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class QTThreadFactory implements ThreadFactory {
        private final String name;

        public QTThreadFactory(String str) {
            this.name = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.name);
        }
    }

    private QTHttpManager() {
    }

    public static void execute(Runnable runnable) {
        getInstance().execute(runnable);
    }

    private static ExecutorService getInstance() {
        if (executor == null) {
            synchronized (QTHttpManager.class) {
                try {
                    if (executor == null) {
                        executor = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new QTThreadFactory("qt.newwork"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return executor;
    }
}
