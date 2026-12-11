package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class X extends k0 implements kotlin.reflect.t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f33958n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f33959o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(D d10, kotlin.reflect.jvm.internal.impl.descriptors.J descriptor) {
        super(d10, descriptor);
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f33958n = kotlin.d.c(lazyThreadSafetyMode, new V(this, 0));
        this.f33959o = kotlin.d.c(lazyThreadSafetyMode, new V(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.t
    public final Object getDelegate() {
        return this.f33959o.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.y
    public final kotlin.reflect.r getGetter() {
        return (W) this.f33958n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p051dc.a
    public final Object invoke() {
        return ((W) this.f33958n.getValue()).call(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.k0
    public final h0 n() {
        return (W) this.f33958n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.y
    public final kotlin.reflect.s getGetter() {
        return (W) this.f33958n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(D d10, String name, String signature, Object obj) {
        super(d10, name, signature, obj);
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f33958n = kotlin.d.c(lazyThreadSafetyMode, new V(this, 0));
        this.f33959o = kotlin.d.c(lazyThreadSafetyMode, new V(this, 1));
    }
}
