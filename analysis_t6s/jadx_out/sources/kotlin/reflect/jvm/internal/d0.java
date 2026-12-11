package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.CallableReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class d0 extends k0 implements kotlin.reflect.x {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f33978n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f33979o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(D d10, String name, String signature) {
        super(d10, name, signature, CallableReference.NO_RECEIVER);
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f33978n = kotlin.d.c(lazyThreadSafetyMode, new C1952b0(this, 0));
        this.f33979o = kotlin.d.c(lazyThreadSafetyMode, new C1952b0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.x
    public final Object getDelegate(Object obj, Object obj2) {
        return l((Member) this.f33979o.getValue(), obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.y
    public final kotlin.reflect.r getGetter() {
        return (c0) this.f33978n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) this.f33978n.getValue()).call(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.k0
    public final h0 n() {
        return (c0) this.f33978n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.y
    public final kotlin.reflect.w getGetter() {
        return (c0) this.f33978n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(D d10, kotlin.reflect.jvm.internal.impl.descriptors.J descriptor) {
        super(d10, descriptor);
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f33978n = kotlin.d.c(lazyThreadSafetyMode, new C1952b0(this, 0));
        this.f33979o = kotlin.d.c(lazyThreadSafetyMode, new C1952b0(this, 1));
    }
}
