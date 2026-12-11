package K9;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3088a;

    public c(a receipt) {
        kotlin.jvm.internal.h.g(receipt, "receipt");
        this.f3088a = receipt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.h.b(this.f3088a, ((c) obj).f3088a);
    }

    public final int hashCode() {
        return this.f3088a.hashCode();
    }

    public final String toString() {
        return "Applied(receipt=" + this.f3088a + ")";
    }
}
