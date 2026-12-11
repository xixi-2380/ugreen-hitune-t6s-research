package com.youth.banner.util;

import androidx.p011lifecycle.B;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BannerLifecycleObserverAdapter implements B {
    private final C mLifecycleOwner;
    private final BannerLifecycleObserver mObserver;

    public BannerLifecycleObserverAdapter(C c, BannerLifecycleObserver bannerLifecycleObserver) {
        this.mLifecycleOwner = c;
        this.mObserver = bannerLifecycleObserver;
    }

    @P(Lifecycle$Event.ON_DESTROY)
    public void onDestroy() {
        LogUtils.i("onDestroy");
        this.mObserver.onDestroy(this.mLifecycleOwner);
    }

    @P(Lifecycle$Event.ON_START)
    public void onStart() {
        LogUtils.i("onStart");
        this.mObserver.onStart(this.mLifecycleOwner);
    }

    @P(Lifecycle$Event.ON_STOP)
    public void onStop() {
        LogUtils.i("onStop");
        this.mObserver.onStop(this.mLifecycleOwner);
    }
}
