package p307zc;

import androidx.appcompat.widget.d1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f39613e = new d(null, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NullabilityQualifier f39614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutabilityQualifier f39615b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39616d;

    public d(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z10, boolean z11) {
        this.f39614a = nullabilityQualifier;
        this.f39615b = mutabilityQualifier;
        this.c = z10;
        this.f39616d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f39614a == dVar.f39614a && this.f39615b == dVar.f39615b && this.c == dVar.c && this.f39616d == dVar.f39616d;
    }

    public final int hashCode() {
        NullabilityQualifier nullabilityQualifier = this.f39614a;
        int iHashCode = (nullabilityQualifier == null ? 0 : nullabilityQualifier.hashCode()) * 31;
        MutabilityQualifier mutabilityQualifier = this.f39615b;
        return Boolean.hashCode(this.f39616d) + d1.e((iHashCode + (mutabilityQualifier != null ? mutabilityQualifier.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb2.append(this.f39614a);
        sb2.append(", mutability=");
        sb2.append(this.f39615b);
        sb2.append(", definitelyNotNull=");
        sb2.append(this.c);
        sb2.append(", isNullabilityQualifierForWarning=");
        return d1.u(sb2, this.f39616d, ')');
    }

    public /* synthetic */ d(NullabilityQualifier nullabilityQualifier, boolean z10) {
        this(nullabilityQualifier, null, z10, false);
    }
}
