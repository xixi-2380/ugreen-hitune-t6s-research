package com.baidu.location.b;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f16406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f16407b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static x f16408a = new x();
    }

    private x() {
        this.f16406a = null;
        this.f16407b = null;
    }

    public static x a() {
        return a.f16408a;
    }

    public synchronized ExecutorService b() {
        return this.f16406a;
    }

    public synchronized ExecutorService c() {
        return this.f16407b;
    }

    public void d() {
        ExecutorService executorService = this.f16406a;
        if (executorService != null) {
            executorService.shutdown();
        }
        ExecutorService executorService2 = this.f16407b;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
    }
}
