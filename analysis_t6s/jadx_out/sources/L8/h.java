package L8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f3223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Throwable cause) {
        super(4);
        kotlin.jvm.internal.h.g(cause, "cause");
        this.f3223d = cause;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.h.b(this.f3223d, ((h) obj).f3223d);
    }

    public final int hashCode() {
        return this.f3223d.hashCode();
    }

    @Override // com.bumptech.glide.e
    public final String toString() {
        return "ErrorUnknown(cause=" + this.f3223d + ')';
    }
}
