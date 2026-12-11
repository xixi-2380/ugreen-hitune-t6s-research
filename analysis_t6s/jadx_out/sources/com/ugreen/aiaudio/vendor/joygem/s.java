package com.ugreen.aiaudio.vendor.joygem;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f27339a;

    public s(int i3) {
        switch (i3) {
            case 1:
                this.f27339a = new AtomicBoolean(false);
                break;
            default:
                this.f27339a = new AtomicBoolean(false);
                break;
        }
    }

    public synchronized void a() {
        while (!this.f27339a.get()) {
            try {
                wait();
            } catch (InterruptedException e10) {
                if (!this.f27339a.get()) {
                    p019b6.g.e(5, e10, "Queue's awaitRelease() has been interrupted abruptly while it wasn't released by the release() method.", new Object[0]);
                }
            }
        }
    }

    public synchronized void b() {
        if (this.f27339a.compareAndSet(false, true)) {
            notify();
        }
    }
}
