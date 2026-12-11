package Fc;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2077e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String name, String desc) {
        super(2);
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(desc, "desc");
        this.f2076d = name;
        this.f2077e = desc;
    }

    @Override // com.bumptech.glide.e
    public final String c() {
        return this.f2076d + this.f2077e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f2076d, eVar.f2076d) && kotlin.jvm.internal.h.b(this.f2077e, eVar.f2077e);
    }

    public final int hashCode() {
        return this.f2077e.hashCode() + (this.f2076d.hashCode() * 31);
    }
}
