package coil.p039size;

import kotlin.jvm.internal.h;
import p000a.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final f c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14450b;

    static {
        b bVar = b.f14445e;
        c = new f(bVar, bVar);
    }

    public f(a aVar, a aVar2) {
        this.f14449a = aVar;
        this.f14450b = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return h.b(this.f14449a, fVar.f14449a) && h.b(this.f14450b, fVar.f14450b);
    }

    public final int hashCode() {
        return this.f14450b.hashCode() + (this.f14449a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f14449a + ", height=" + this.f14450b + ')';
    }
}
