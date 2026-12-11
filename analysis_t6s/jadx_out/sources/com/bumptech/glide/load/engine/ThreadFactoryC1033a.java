package com.bumptech.glide.load.engine;

import com.tencent.bugly.proguard.ak;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1033a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19357a;

    public /* synthetic */ ThreadFactoryC1033a(int i3) {
        this.f19357a = i3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f19357a) {
            case 0:
                return new Thread(new B4.z(runnable, 21), "glide-active-resources");
            case 1:
                Thread thread = new Thread(runnable);
                thread.setName("BuglyThread-" + ak.f26463a.getAndIncrement());
                return thread;
            default:
                return new p143l0.i(runnable);
        }
    }
}
