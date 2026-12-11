package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.InterfaceC1948h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class L extends d0 implements kotlin.reflect.n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f33935p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(D d10, String name, String signature) {
        super(d10, name, signature);
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(signature, "signature");
        this.f33935p = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new Hc.d(this, 9));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.o
    public final InterfaceC1948h getSetter() {
        return (K) this.f33935p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.n, kotlin.reflect.o
    public final kotlin.reflect.m getSetter() {
        return (K) this.f33935p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(D d10, kotlin.reflect.jvm.internal.impl.descriptors.J descriptor) {
        super(d10, descriptor);
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        this.f33935p = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new Hc.d(this, 9));
    }
}
