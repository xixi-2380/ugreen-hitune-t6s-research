package com.facebook.react.runtime;

import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements BridgelessAtomicRef.Provider, QueueThreadExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactHostImpl f20325b;

    public /* synthetic */ c(ReactHostImpl reactHostImpl, int i3) {
        this.f20324a = i3;
        this.f20325b = reactHostImpl;
    }

    @Override // com.facebook.react.runtime.BridgelessAtomicRef.Provider
    public Object get() {
        switch (this.f20324a) {
            case 0:
                return ReactHostImpl.getOrCreateReactContext$lambda$31(this.f20325b, "getOrCreateReactContext()");
            default:
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$42(this.f20325b, "getOrCreateReactInstanceTask()");
        }
    }

    @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
    public void handleException(Exception exc) {
        ReactHostImpl.getOrCreateReactInstanceTask$lambda$42$lambda$38$lambda$36(this.f20325b, exc);
    }
}
