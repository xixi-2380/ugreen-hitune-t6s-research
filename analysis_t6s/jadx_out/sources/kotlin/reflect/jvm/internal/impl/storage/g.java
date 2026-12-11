package kotlin.reflect.jvm.internal.impl.storage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f34808b;

    public g(p051dc.a aVar, Object obj) {
        this.f34807a = obj;
        this.f34808b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && g.class == obj.getClass() && this.f34807a.equals(((g) obj).f34807a);
    }

    public final int hashCode() {
        return this.f34807a.hashCode();
    }
}
