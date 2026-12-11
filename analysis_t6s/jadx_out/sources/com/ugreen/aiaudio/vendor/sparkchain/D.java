package com.ugreen.aiaudio.vendor.sparkchain;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f27373b;

    public /* synthetic */ D(AtomicReference atomicReference, int i3) {
        this.f27372a = i3;
        this.f27373b = atomicReference;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f27372a) {
            case 0:
                p pVar = (p) this.f27373b.getAndSet(null);
                if (pVar != null) {
                    pVar.cancel();
                }
                break;
            default:
                p pVar2 = (p) this.f27373b.getAndSet(null);
                if (pVar2 != null) {
                    pVar2.cancel();
                }
                break;
        }
        return kotlin.m.f33901a;
    }
}
