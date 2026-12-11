package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f34276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f34277b;
    public static final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f34278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedHashMap f34279e;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
        List listB0 = kotlin.collections.t.b0(annotationQualifierApplicabilityType, annotationQualifierApplicabilityType2, annotationQualifierApplicabilityType3, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE);
        f34276a = listB0;
        List listH = kotlin.reflect.full.a.H(annotationQualifierApplicabilityType3);
        f34277b = listH;
        kotlin.reflect.jvm.internal.impl.name.c cVar = w.f34313a;
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        Map mapO = E.O(new Pair(cVar, new l(new p307zc.f(nullabilityQualifier, false), listB0, false)), new Pair(w.f34314b, new l(new p307zc.f(nullabilityQualifier, false), listB0, false)), new Pair(w.c, new l(new p307zc.f(NullabilityQualifier.FORCE_FLEXIBILITY, false), listB0)));
        c = mapO;
        Map mapO2 = E.O(new Pair(w.f34319h, new l(new p307zc.f(nullabilityQualifier, false), listH)), new Pair(w.f34320i, new l(new p307zc.f(NullabilityQualifier.NULLABLE, false), listH)));
        f34278d = mapO2;
        f34279e = E.Q(mapO, mapO2);
    }
}
