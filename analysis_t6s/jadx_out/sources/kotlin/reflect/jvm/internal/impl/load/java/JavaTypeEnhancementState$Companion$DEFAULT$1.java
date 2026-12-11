package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.reflect.InterfaceC1946f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class JavaTypeEnhancementState$Companion$DEFAULT$1 extends FunctionReference implements Function1 {
    public static final JavaTypeEnhancementState$Companion$DEFAULT$1 INSTANCE = new JavaTypeEnhancementState$Companion$DEFAULT$1();

    public JavaTypeEnhancementState$Companion$DEFAULT$1() {
        super(1);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC1943c
    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1946f getOwner() {
        return kotlin.jvm.internal.k.f33897a.c(p.class, "compiler.common.jvm");
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    @Override // kotlin.jvm.functions.Function1
    public final ReportLevel invoke(kotlin.reflect.jvm.internal.impl.name.c p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        kotlin.reflect.jvm.internal.impl.name.c cVar = p.f34283a;
        y.f34329r1.getClass();
        z configuredReportLevels = x.f34328b;
        kotlin.b bVar = new kotlin.b(1, 7, 20);
        kotlin.jvm.internal.h.g(configuredReportLevels, "configuredReportLevels");
        ReportLevel reportLevel = (ReportLevel) ((kotlin.reflect.jvm.internal.impl.storage.j) configuredReportLevels.c).invoke(p3);
        if (reportLevel != null) {
            return reportLevel;
        }
        q qVar = (q) ((kotlin.reflect.jvm.internal.impl.storage.j) p.c.c).invoke(p3);
        if (qVar == null) {
            return ReportLevel.IGNORE;
        }
        kotlin.b bVar2 = qVar.f34288b;
        return (bVar2 == null || bVar2.f33824d - bVar.f33824d > 0) ? qVar.f34287a : qVar.c;
    }
}
