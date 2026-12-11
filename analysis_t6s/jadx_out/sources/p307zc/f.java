package p307zc;

import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NullabilityQualifier f39618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39619b;

    public f(NullabilityQualifier qualifier, boolean z10) {
        h.g(qualifier, "qualifier");
        this.f39618a = qualifier;
        this.f39619b = z10;
    }

    public static f a(f fVar, NullabilityQualifier qualifier, boolean z10, int i3) {
        if ((i3 & 1) != 0) {
            qualifier = fVar.f39618a;
        }
        if ((i3 & 2) != 0) {
            z10 = fVar.f39619b;
        }
        fVar.getClass();
        h.g(qualifier, "qualifier");
        return new f(qualifier, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f39618a == fVar.f39618a && this.f39619b == fVar.f39619b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f39619b) + (this.f39618a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f39618a);
        sb2.append(", isForWarningOnly=");
        return d1.u(sb2, this.f39619b, ')');
    }
}
