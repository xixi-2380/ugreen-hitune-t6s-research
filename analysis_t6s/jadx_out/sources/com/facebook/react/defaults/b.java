package com.facebook.react.defaults;

import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f20257b;

    public /* synthetic */ b(p051dc.a aVar, int i3) {
        this.f20256a = i3;
        this.f20257b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object it) {
        switch (this.f20256a) {
            case 0:
                return DefaultTurboModuleManagerDelegate.Builder.addCxxReactPackage$lambda$1$lambda$0(this.f20257b, (ReactApplicationContext) it);
            default:
                h.g(it, "it");
                return this.f20257b.invoke();
        }
    }
}
