package Fc;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2075e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String name, String desc) {
        super(2);
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(desc, "desc");
        this.f2074d = name;
        this.f2075e = desc;
    }

    @Override // com.bumptech.glide.e
    public final String c() {
        return this.f2074d + ':' + this.f2075e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.h.b(this.f2074d, dVar.f2074d) && kotlin.jvm.internal.h.b(this.f2075e, dVar.f2075e);
    }

    public final int hashCode() {
        return this.f2075e.hashCode() + (this.f2074d.hashCode() * 31);
    }
}
