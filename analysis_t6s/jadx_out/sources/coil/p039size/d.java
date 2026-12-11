package coil.p039size;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f14447a;

    public d(f fVar) {
        this.f14447a = fVar;
    }

    @Override // coil.p039size.g
    public final Object b(Continuation continuation) {
        return this.f14447a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return h.b(this.f14447a, ((d) obj).f14447a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14447a.hashCode();
    }
}
