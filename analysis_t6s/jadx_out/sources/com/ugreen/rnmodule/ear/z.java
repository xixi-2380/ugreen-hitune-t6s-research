package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements kotlinx.coroutines.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Promise f29617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.B f29618b;

    public z(Promise promise, kotlinx.coroutines.B b10) {
        this.f29617a = promise;
        this.f29618b = b10;
    }

    @Override // kotlinx.coroutines.B
    public final kotlin.coroutines.h J() {
        return this.f29618b.J();
    }

    public final void a(Map map) {
        this.f29617a.resolve(new UGRNDataManagerModule.Result(0, null, map, 3, null).toMap());
    }
}
