package com.facebook.react.runtime;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactHostImpl f20355b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReactSurfaceImpl f20356d;

    public /* synthetic */ k(ReactHostImpl reactHostImpl, String str, ReactSurfaceImpl reactSurfaceImpl, int i3) {
        this.f20354a = i3;
        this.f20355b = reactHostImpl;
        this.c = str;
        this.f20356d = reactSurfaceImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f20354a) {
            case 0:
                return ReactHostImpl.prerenderSurface$lambda$2(this.f20355b, this.c, this.f20356d, (ReactInstance) obj);
            case 1:
                return ReactHostImpl.stopSurface$lambda$4(this.f20355b, this.c, this.f20356d, (ReactInstance) obj);
            default:
                return ReactHostImpl.startSurface$lambda$3(this.f20355b, this.c, this.f20356d, (ReactInstance) obj);
        }
    }
}
