package kotlin.reflect.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class I extends j0 implements kotlin.reflect.k {
    public final J j;

    public I(J j) {
        this.j = j;
    }

    @Override // kotlin.reflect.q
    public final kotlin.reflect.y a() {
        return this.j;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        this.j.set(obj, obj2);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.reflect.jvm.internal.f0
    public final k0 l() {
        return this.j;
    }
}
