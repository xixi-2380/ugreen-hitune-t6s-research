package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.common.util.concurrent.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1315c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1315c f22087d = new C1315c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f22088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f22089b;
    public C1315c c;

    public C1315c(Runnable runnable, Executor executor) {
        this.f22088a = runnable;
        this.f22089b = executor;
    }

    public C1315c() {
        this.f22088a = null;
        this.f22089b = null;
    }
}
