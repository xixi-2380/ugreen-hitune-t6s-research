package com.facebook.common.time;

import A2.b;
import p242t2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@c
public class AwakeTimeSinceBootClock implements b {

    @c
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @c
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // A2.b, A2.a
    @c
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // A2.b, A2.a
    @c
    public long nowNanos() {
        return System.nanoTime();
    }
}
