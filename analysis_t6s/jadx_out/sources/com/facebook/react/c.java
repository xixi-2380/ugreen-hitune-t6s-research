package com.facebook.react;

import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactInstanceManager f20251b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(ReactInstanceManager reactInstanceManager, Object obj, int i3) {
        this.f20250a = i3;
        this.f20251b = reactInstanceManager;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20250a) {
            case 0:
                this.f20251b.lambda$runCreateReactContextOnNewThread$2((ReactInstanceManager.ReactContextInitParams) this.c);
                break;
            default:
                this.f20251b.lambda$runCreateReactContextOnNewThread$1((ReactApplicationContext) this.c);
                break;
        }
    }
}
