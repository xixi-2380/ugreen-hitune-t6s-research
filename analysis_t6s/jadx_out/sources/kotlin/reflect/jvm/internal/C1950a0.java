package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class C1950a0 extends k0 implements kotlin.reflect.v {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f33963n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f33964o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1950a0(D d10, String name, String signature, Object obj) {
        super(d10, name, signature, obj);
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(signature, "signature");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f33963n = kotlin.d.c(lazyThreadSafetyMode, new Y(this, 0));
        this.f33964o = kotlin.d.c(lazyThreadSafetyMode, new Y(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.v
    public final Object get(Object obj) {
        return ((Z) this.f33963n.getValue()).call(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.v
    public final Object getDelegate(Object obj) {
        return l((Member) this.f33964o.getValue(), obj, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.y
    public final kotlin.reflect.r getGetter() {
        return (Z) this.f33963n.getValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.k0
    public final h0 n() {
        return (Z) this.f33963n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.y
    public final kotlin.reflect.u getGetter() {
        return (Z) this.f33963n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1950a0(D d10, kotlin.reflect.jvm.internal.impl.descriptors.J descriptor) {
        super(d10, descriptor);
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f33963n = kotlin.d.c(lazyThreadSafetyMode, new Y(this, 0));
        this.f33964o = kotlin.d.c(lazyThreadSafetyMode, new Y(this, 1));
    }
}
