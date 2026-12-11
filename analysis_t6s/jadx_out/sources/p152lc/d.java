package p152lc;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f35681a;

    static {
        Set<PrimitiveType> set = PrimitiveType.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(u.h0(set));
        for (PrimitiveType primitiveType : set) {
            h.g(primitiveType, "primitiveType");
            arrayList.add(o.f35757l.c(primitiveType.getTypeName()));
        }
        ArrayList<c> arrayListR0 = s.R0(s.R0(s.R0(arrayList, n.f35732f.g()), n.f35734h.g()), n.j.g());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c topLevelFqName : arrayListR0) {
            h.g(topLevelFqName, "topLevelFqName");
            c cVarE = topLevelFqName.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF = topLevelFqName.f();
            h.f(hVarF, "shortName(...)");
            linkedHashSet.add(new b(cVarE, hVarF));
        }
        f35681a = linkedHashSet;
    }
}
