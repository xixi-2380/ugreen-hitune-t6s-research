package io.reactivex.rxjava3.internal.util;

import Ob.g;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends CountDownLatch implements g, Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f33080a;

    @Override // Ob.g
    public final void accept(Object obj) {
        this.f33080a = (Throwable) obj;
        countDown();
    }

    @Override // Ob.a
    public final void run() {
        countDown();
    }
}
