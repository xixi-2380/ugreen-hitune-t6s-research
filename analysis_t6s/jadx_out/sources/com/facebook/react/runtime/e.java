package com.facebook.react.runtime;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactHostImpl f20329b;

    public /* synthetic */ e(ReactHostImpl reactHostImpl, int i3) {
        this.f20328a = i3;
        this.f20329b = reactHostImpl;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f20328a) {
            case 0:
                return this.f20329b.waitThenCallGetOrCreateReactInstanceTask();
            default:
                return this.f20329b.getOrCreateStartTask();
        }
    }
}
