package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class U implements T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8180b;

    public U(Object obj, Object obj2) {
        this.f8179a = obj;
        this.f8180b = obj2;
    }

    @Override // androidx.compose.animation.core.T
    public final Object a() {
        return this.f8180b;
    }

    @Override // androidx.compose.animation.core.T
    public final Object b() {
        return this.f8179a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof T)) {
            return false;
        }
        T t3 = (T) obj;
        return kotlin.jvm.internal.h.b(this.f8179a, t3.b()) && kotlin.jvm.internal.h.b(this.f8180b, t3.a());
    }

    public final int hashCode() {
        Object obj = this.f8179a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f8180b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
