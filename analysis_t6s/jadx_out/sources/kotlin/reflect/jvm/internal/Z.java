package kotlin.reflect.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Z extends h0 implements kotlin.reflect.u {
    public final C1950a0 j;

    public Z(C1950a0 c1950a0) {
        this.j = c1950a0;
    }

    @Override // kotlin.reflect.q
    public final kotlin.reflect.y a() {
        return this.j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.j.get(obj);
    }

    @Override // kotlin.reflect.jvm.internal.f0
    public final k0 l() {
        return this.j;
    }
}
