package L8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f3224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j cause) {
        super(4);
        kotlin.jvm.internal.h.g(cause, "cause");
        this.f3224d = cause;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && kotlin.jvm.internal.h.b(this.f3224d, ((i) obj).f3224d);
    }

    public final int hashCode() {
        return this.f3224d.hashCode();
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        return "Interrupted(cause=" + this.f3224d + ')';
    }
}
