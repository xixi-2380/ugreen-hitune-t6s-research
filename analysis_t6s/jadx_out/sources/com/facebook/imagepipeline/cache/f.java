package com.facebook.imagepipeline.cache;

import android.app.ActivityManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements p242t2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f20045b = TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityManager f20046a;

    public f(ActivityManager activityManager) {
        this.f20046a = activityManager;
    }

    @Override // p242t2.f
    public final Object get() {
        int i3;
        int iMin = Math.min(this.f20046a.getMemoryClass() * 1048576, Integer.MAX_VALUE);
        if (iMin < 33554432) {
            i3 = 4194304;
        } else {
            i3 = iMin < 67108864 ? 6291456 : iMin / 4;
        }
        return new k(i3, 256, Integer.MAX_VALUE, Integer.MAX_VALUE, f20045b);
    }
}
