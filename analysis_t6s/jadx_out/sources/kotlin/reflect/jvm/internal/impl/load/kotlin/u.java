package kotlin.reflect.jvm.internal.impl.load.kotlin;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34364a;

    public u(String str) {
        this.f34364a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && kotlin.jvm.internal.h.b(this.f34364a, ((u) obj).f34364a);
    }

    public final int hashCode() {
        return this.f34364a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("MemberSignature(signature="), this.f34364a, ')');
    }
}
