package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34773b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.f f34774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f34776f;

    public q(Object obj, Object obj2, Fc.f fVar, Fc.f fVar2, String filePath, kotlin.reflect.jvm.internal.impl.name.b bVar) {
        kotlin.jvm.internal.h.g(filePath, "filePath");
        this.f34772a = obj;
        this.f34773b = obj2;
        this.c = fVar;
        this.f34774d = fVar2;
        this.f34775e = filePath;
        this.f34776f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f34772a.equals(qVar.f34772a) && kotlin.jvm.internal.h.b(this.f34773b, qVar.f34773b) && kotlin.jvm.internal.h.b(this.c, qVar.c) && this.f34774d.equals(qVar.f34774d) && kotlin.jvm.internal.h.b(this.f34775e, qVar.f34775e) && this.f34776f.equals(qVar.f34776f);
    }

    public final int hashCode() {
        int iHashCode = this.f34772a.hashCode() * 31;
        Object obj = this.f34773b;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.c;
        return this.f34776f.hashCode() + androidx.compose.foundation.text.o.d((this.f34774d.hashCode() + ((iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31)) * 31, 31, this.f34775e);
    }

    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f34772a + ", compilerVersion=" + this.f34773b + ", languageVersion=" + this.c + ", expectedVersion=" + this.f34774d + ", filePath=" + this.f34775e + ", classId=" + this.f34776f + ')';
    }
}
