package kotlin.reflect.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class W extends h0 implements kotlin.reflect.s {
    public final X j;

    public W(X x) {
        this.j = x;
    }

    @Override // kotlin.reflect.q
    public final kotlin.reflect.y a() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p051dc.a
    public final Object invoke() {
        return ((W) this.j.f33958n.getValue()).call(new Object[0]);
    }

    @Override // kotlin.reflect.jvm.internal.f0
    public final k0 l() {
        return this.j;
    }
}
