package uc;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C1993f;
import kotlin.reflect.jvm.internal.impl.load.java.v;
import p152lc.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f37845a = kotlin.reflect.jvm.internal.impl.name.h.e("message");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f37846b = kotlin.reflect.jvm.internal.impl.name.h.e("allowedTargets");
    public static final kotlin.reflect.jvm.internal.impl.name.h c = kotlin.reflect.jvm.internal.impl.name.h.e(TmpConstant.PROPERTY_VALUE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f37847d = E.O(new Pair(n.f35744t, v.c), new Pair(n.w, v.f34301d), new Pair(n.x, v.f34303f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    public static kotlin.reflect.jvm.internal.impl.load.java.descriptors.g a(kotlin.reflect.jvm.internal.impl.name.c kotlinName, yc.b annotationOwner, U2.a c10) {
        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e eVarA;
        kotlin.jvm.internal.h.g(kotlinName, "kotlinName");
        kotlin.jvm.internal.h.g(annotationOwner, "annotationOwner");
        kotlin.jvm.internal.h.g(c10, "c");
        if (kotlinName.equals(n.f35737m)) {
            kotlin.reflect.jvm.internal.impl.name.c DEPRECATED_ANNOTATION = v.f34302e;
            kotlin.jvm.internal.h.f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e eVarA2 = annotationOwner.a(DEPRECATED_ANNOTATION);
            if (eVarA2 != null) {
                return new g(eVarA2, c10);
            }
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) f37847d.get(kotlinName);
        if (cVar == null || (eVarA = annotationOwner.a(cVar)) == null) {
            return null;
        }
        return b(c10, eVarA, false);
    }

    public static kotlin.reflect.jvm.internal.impl.load.java.descriptors.g b(U2.a c10, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e annotation, boolean z10) {
        kotlin.jvm.internal.h.g(annotation, "annotation");
        kotlin.jvm.internal.h.g(c10, "c");
        kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(ve.a.C(ve.a.A(annotation.f34104a)));
        kotlin.reflect.jvm.internal.impl.name.c TARGET_ANNOTATION = v.c;
        kotlin.jvm.internal.h.f(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (bVarA.equals(kotlin.reflect.jvm.internal.impl.name.g.j(TARGET_ANNOTATION))) {
            return new j(annotation, c10);
        }
        kotlin.reflect.jvm.internal.impl.name.c RETENTION_ANNOTATION = v.f34301d;
        kotlin.jvm.internal.h.f(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (bVarA.equals(kotlin.reflect.jvm.internal.impl.name.g.j(RETENTION_ANNOTATION))) {
            return new i(annotation, c10);
        }
        kotlin.reflect.jvm.internal.impl.name.c DOCUMENTED_ANNOTATION = v.f34303f;
        kotlin.jvm.internal.h.f(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (bVarA.equals(kotlin.reflect.jvm.internal.impl.name.g.j(DOCUMENTED_ANNOTATION))) {
            return new b(c10, annotation, n.x);
        }
        kotlin.reflect.jvm.internal.impl.name.c DEPRECATED_ANNOTATION = v.f34302e;
        kotlin.jvm.internal.h.f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (bVarA.equals(kotlin.reflect.jvm.internal.impl.name.g.j(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C1993f(c10, annotation, z10);
    }
}
