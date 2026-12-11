package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2037w f34636a;

    public r(AbstractC2037w abstractC2037w) {
        this.f34636a = abstractC2037w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && kotlin.jvm.internal.h.b(this.f34636a, ((r) obj).f34636a);
    }

    public final int hashCode() {
        return this.f34636a.hashCode();
    }

    public final String toString() {
        return "LocalClass(type=" + this.f34636a + ')';
    }
}
