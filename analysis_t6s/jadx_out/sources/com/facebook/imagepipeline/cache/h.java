package com.facebook.imagepipeline.cache;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p242t2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f20051a = TimeUnit.MINUTES.toMillis(5);

    @Override // p242t2.f
    public final Object get() {
        int i3;
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            i3 = 1048576;
        } else {
            i3 = iMin < 33554432 ? 2097152 : 4194304;
        }
        int i10 = i3;
        return new k(i10, Integer.MAX_VALUE, i10, i10 / 8, f20051a);
    }
}
