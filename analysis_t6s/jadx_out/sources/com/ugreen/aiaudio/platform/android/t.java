package com.ugreen.aiaudio.platform.android;

import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f27274b;
    public final AtomicBoolean c;

    public t(String str, z handle) {
        kotlin.jvm.internal.h.g(handle, "handle");
        this.f27273a = str;
        this.f27274b = handle;
        this.c = new AtomicBoolean(false);
    }

    public final G a() {
        return this.c.compareAndSet(false, true) ? this.f27274b.a() : new F(kotlin.m.f33901a);
    }
}
