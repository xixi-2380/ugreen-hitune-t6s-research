package kotlin.reflect.jvm.internal.impl.load.java;

import androidx.appcompat.widget.d1;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReportLevel f34293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReportLevel f34294b;
    public final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f34295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34296e;

    public t(ReportLevel reportLevel, ReportLevel reportLevel2) {
        Map mapJ = E.J();
        this.f34293a = reportLevel;
        this.f34294b = reportLevel2;
        this.c = mapJ;
        this.f34295d = kotlin.d.b(new Hc.d(this, 13));
        ReportLevel reportLevel3 = ReportLevel.IGNORE;
        this.f34296e = reportLevel == reportLevel3 && reportLevel2 == reportLevel3 && mapJ.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f34293a == tVar.f34293a && this.f34294b == tVar.f34294b && kotlin.jvm.internal.h.b(this.c, tVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.f34293a.hashCode() * 31;
        ReportLevel reportLevel = this.f34294b;
        return this.c.hashCode() + ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Jsr305Settings(globalLevel=");
        sb2.append(this.f34293a);
        sb2.append(", migrationLevel=");
        sb2.append(this.f34294b);
        sb2.append(", userDefinedLevelForSpecificAnnotation=");
        return d1.t(sb2, this.c, ')');
    }
}
