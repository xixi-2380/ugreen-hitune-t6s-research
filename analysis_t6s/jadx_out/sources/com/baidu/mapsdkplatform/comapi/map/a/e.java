package com.baidu.mapsdkplatform.comapi.map.a;

import com.baidu.mapapi.map.track.TraceOverlay;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TraceOverlay f18154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f18155b;

    public e(c cVar, TraceOverlay traceOverlay) {
        this.f18155b = cVar;
        this.f18154a = traceOverlay;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f18155b.f18144a == null || this.f18155b.f18145b == null) {
            return;
        }
        this.f18155b.c(this.f18154a);
        this.f18155b.f18144a.a();
    }
}
