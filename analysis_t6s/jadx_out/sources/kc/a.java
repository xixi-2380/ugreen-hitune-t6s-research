package kc;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.v;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f33816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f33817b;

    static {
        List<c> listB0 = t.b0(v.f34299a, v.f34305h, v.f34306i, v.c, v.f34301d, v.f34303f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c topLevelFqName : listB0) {
            h.g(topLevelFqName, "topLevelFqName");
            c cVarE = topLevelFqName.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF = topLevelFqName.f();
            h.f(hVarF, "shortName(...)");
            linkedHashSet.add(new b(cVarE, hVarF));
        }
        f33816a = linkedHashSet;
        c REPEATABLE_ANNOTATION = v.f34304g;
        h.f(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        c cVarE2 = REPEATABLE_ANNOTATION.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF2 = REPEATABLE_ANNOTATION.f();
        h.f(hVarF2, "shortName(...)");
        f33817b = new b(cVarE2, hVarF2);
    }
}
