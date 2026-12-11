package kotlin.reflect.jvm.internal;

import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class G extends j0 implements kotlin.reflect.i {
    public final H j;

    public G(H h10) {
        this.j = h10;
    }

    @Override // kotlin.reflect.q
    public final kotlin.reflect.y a() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IllegalCallableAccessException {
        ((G) this.j.f33933p.getValue()).call(obj);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.reflect.jvm.internal.f0
    public final k0 l() {
        return this.j;
    }
}
