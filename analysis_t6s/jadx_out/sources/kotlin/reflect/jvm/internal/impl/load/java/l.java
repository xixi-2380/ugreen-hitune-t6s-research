package kotlin.reflect.jvm.internal.impl.load.java;

import androidx.appcompat.widget.d1;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p307zc.f f34175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Collection f34176b;
    public final boolean c;

    public l(p307zc.f fVar, Collection collection) {
        this(fVar, collection, fVar.f39618a == NullabilityQualifier.NOT_NULL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.h.b(this.f34175a, lVar.f34175a) && kotlin.jvm.internal.h.b(this.f34176b, lVar.f34176b) && this.c == lVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.f34176b.hashCode() + (this.f34175a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f34175a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f34176b);
        sb2.append(", definitelyNotNull=");
        return d1.u(sb2, this.c, ')');
    }

    public l(p307zc.f fVar, Collection qualifierApplicabilityTypes, boolean z10) {
        kotlin.jvm.internal.h.g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f34175a = fVar;
        this.f34176b = qualifierApplicabilityTypes;
        this.c = z10;
    }
}
