package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f34289d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f34290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f34291b;
    public final boolean c;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = p.f34283a;
        kotlin.b configuredKotlinVersion = kotlin.b.f33821e;
        kotlin.jvm.internal.h.g(configuredKotlinVersion, "configuredKotlinVersion");
        q qVar = p.f34285d;
        kotlin.b bVar = qVar.f34288b;
        ReportLevel globalReportLevel = (bVar == null || bVar.f33824d - configuredKotlinVersion.f33824d > 0) ? qVar.f34287a : qVar.c;
        kotlin.jvm.internal.h.g(globalReportLevel, "globalReportLevel");
        f34289d = new r(new t(globalReportLevel, globalReportLevel == ReportLevel.WARN ? null : globalReportLevel), JavaTypeEnhancementState$Companion$DEFAULT$1.INSTANCE);
    }

    public r(t tVar, Function1 getReportLevelForAnnotation) {
        kotlin.jvm.internal.h.g(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f34290a = tVar;
        this.f34291b = getReportLevelForAnnotation;
        this.c = tVar.f34296e || getReportLevelForAnnotation.invoke(p.f34283a) == ReportLevel.IGNORE;
    }

    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f34290a + ", getReportLevelForAnnotation=" + this.f34291b + ')';
    }
}
