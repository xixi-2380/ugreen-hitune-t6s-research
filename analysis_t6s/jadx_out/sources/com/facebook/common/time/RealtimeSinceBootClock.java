package com.facebook.common.time;

import A2.a;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import p242t2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@c
public class RealtimeSinceBootClock implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RealtimeSinceBootClock f19916a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @c
    public static RealtimeSinceBootClock get() {
        return f19916a;
    }

    @Override // A2.a
    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // A2.a
    public final long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
    }
}
