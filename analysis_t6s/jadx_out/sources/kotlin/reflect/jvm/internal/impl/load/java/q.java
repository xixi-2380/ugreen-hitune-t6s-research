package kotlin.reflect.jvm.internal.impl.load.java;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f34286d = new q(ReportLevel.STRICT, 6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReportLevel f34287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.b f34288b;
    public final ReportLevel c;

    public q(ReportLevel reportLevelBefore, kotlin.b bVar, ReportLevel reportLevelAfter) {
        kotlin.jvm.internal.h.g(reportLevelBefore, "reportLevelBefore");
        kotlin.jvm.internal.h.g(reportLevelAfter, "reportLevelAfter");
        this.f34287a = reportLevelBefore;
        this.f34288b = bVar;
        this.c = reportLevelAfter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f34287a == qVar.f34287a && kotlin.jvm.internal.h.b(this.f34288b, qVar.f34288b) && this.c == qVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.f34287a.hashCode() * 31;
        kotlin.b bVar = this.f34288b;
        return this.c.hashCode() + ((iHashCode + (bVar == null ? 0 : bVar.f33824d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f34287a + ", sinceVersion=" + this.f34288b + ", reportLevelAfter=" + this.c + ')';
    }

    public q(ReportLevel reportLevel, int i3) {
        this(reportLevel, (i3 & 2) != 0 ? new kotlin.b(1, 0, 0) : null, reportLevel);
    }
}
