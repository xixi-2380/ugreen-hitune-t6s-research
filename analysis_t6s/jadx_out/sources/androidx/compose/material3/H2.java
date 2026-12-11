package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p249u.e f9893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p249u.e f9894b;
    public final p249u.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p249u.e f9895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p249u.e f9896e;

    public H2() {
        p249u.e eVar = G2.f9873a;
        p249u.e eVar2 = G2.f9874b;
        p249u.e eVar3 = G2.c;
        p249u.e eVar4 = G2.f9875d;
        p249u.e eVar5 = G2.f9876e;
        this.f9893a = eVar;
        this.f9894b = eVar2;
        this.c = eVar3;
        this.f9895d = eVar4;
        this.f9896e = eVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H2)) {
            return false;
        }
        H2 h10 = (H2) obj;
        return kotlin.jvm.internal.h.b(this.f9893a, h10.f9893a) && kotlin.jvm.internal.h.b(this.f9894b, h10.f9894b) && kotlin.jvm.internal.h.b(this.c, h10.c) && kotlin.jvm.internal.h.b(this.f9895d, h10.f9895d) && kotlin.jvm.internal.h.b(this.f9896e, h10.f9896e);
    }

    public final int hashCode() {
        return this.f9896e.hashCode() + ((this.f9895d.hashCode() + ((this.c.hashCode() + ((this.f9894b.hashCode() + (this.f9893a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f9893a + ", small=" + this.f9894b + ", medium=" + this.c + ", large=" + this.f9895d + ", extraLarge=" + this.f9896e + ')';
    }
}
