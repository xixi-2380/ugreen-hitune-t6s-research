package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import androidx.appcompat.widget.d1;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.t;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.x;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f33999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f34000b;
    public static final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f34001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.b f34002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f34003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.b f34004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f34005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f34006i;
    public static final HashMap j;
    public static final HashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap f34007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap f34008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List f34009n;

    static {
        StringBuilder sb2 = new StringBuilder();
        p165mc.g gVar = p165mc.g.c;
        sb2.append(gVar.f35955a);
        sb2.append('.');
        sb2.append(gVar.f35956b);
        f33999a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        p165mc.h hVar = p165mc.h.c;
        sb3.append(hVar.f35955a);
        sb3.append('.');
        sb3.append(hVar.f35956b);
        f34000b = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        p165mc.j jVar = p165mc.j.c;
        sb4.append(jVar.f35955a);
        sb4.append('.');
        sb4.append(jVar.f35956b);
        c = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        p165mc.i iVar = p165mc.i.c;
        sb5.append(iVar.f35955a);
        sb5.append('.');
        sb5.append(iVar.f35956b);
        f34001d = sb5.toString();
        kotlin.reflect.jvm.internal.impl.name.b bVarJ = kotlin.reflect.jvm.internal.impl.name.g.j(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.functions.FunctionN"));
        f34002e = bVarJ;
        f34003f = bVarJ.a();
        f34004g = kotlin.reflect.jvm.internal.impl.name.k.f34477s;
        d(Class.class);
        f34005h = new HashMap();
        f34006i = new HashMap();
        j = new HashMap();
        k = new HashMap();
        f34007l = new HashMap();
        f34008m = new HashMap();
        kotlin.reflect.jvm.internal.impl.name.b bVarJ2 = kotlin.reflect.jvm.internal.impl.name.g.j(p152lc.n.f35700B);
        kotlin.reflect.jvm.internal.impl.name.c cVar = p152lc.n.f35708J;
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = bVarJ2.f34441a;
        c cVar3 = new c(d(Iterable.class), bVarJ2, new kotlin.reflect.jvm.internal.impl.name.b(cVar2, kotlin.reflect.jvm.internal.impl.name.g.i(cVar, cVar2), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarJ3 = kotlin.reflect.jvm.internal.impl.name.g.j(p152lc.n.f35699A);
        kotlin.reflect.jvm.internal.impl.name.c cVar4 = p152lc.n.f35707I;
        kotlin.reflect.jvm.internal.impl.name.c cVar5 = bVarJ3.f34441a;
        c cVar6 = new c(d(Iterator.class), bVarJ3, new kotlin.reflect.jvm.internal.impl.name.b(cVar5, kotlin.reflect.jvm.internal.impl.name.g.i(cVar4, cVar5), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarJ4 = kotlin.reflect.jvm.internal.impl.name.g.j(p152lc.n.f35701C);
        kotlin.reflect.jvm.internal.impl.name.c cVar7 = p152lc.n.f35709K;
        kotlin.reflect.jvm.internal.impl.name.c cVar8 = bVarJ4.f34441a;
        c cVar9 = new c(d(Collection.class), bVarJ4, new kotlin.reflect.jvm.internal.impl.name.b(cVar8, kotlin.reflect.jvm.internal.impl.name.g.i(cVar7, cVar8), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarJ5 = kotlin.reflect.jvm.internal.impl.name.g.j(p152lc.n.f35702D);
        kotlin.reflect.jvm.internal.impl.name.c cVar10 = p152lc.n.f35710L;
        kotlin.reflect.jvm.internal.impl.name.c cVar11 = bVarJ5.f34441a;
        c cVar12 = new c(d(List.class), bVarJ5, new kotlin.reflect.jvm.internal.impl.name.b(cVar11, kotlin.reflect.jvm.internal.impl.name.g.i(cVar10, cVar11), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarJ6 = kotlin.reflect.jvm.internal.impl.name.g.j(p152lc.n.f35704F);
        kotlin.reflect.jvm.internal.impl.name.c cVar13 = p152lc.n.f35712N;
        kotlin.reflect.jvm.internal.impl.name.c cVar14 = bVarJ6.f34441a;
        c cVar15 = new c(d(Set.class), bVarJ6, new kotlin.reflect.jvm.internal.impl.name.b(cVar14, kotlin.reflect.jvm.internal.impl.name.g.i(cVar13, cVar14), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarJ7 = kotlin.reflect.jvm.internal.impl.name.g.j(p152lc.n.f35703E);
        kotlin.reflect.jvm.internal.impl.name.c cVar16 = p152lc.n.f35711M;
        kotlin.reflect.jvm.internal.impl.name.c cVar17 = bVarJ7.f34441a;
        c cVar18 = new c(d(ListIterator.class), bVarJ7, new kotlin.reflect.jvm.internal.impl.name.b(cVar17, kotlin.reflect.jvm.internal.impl.name.g.i(cVar16, cVar17), false));
        kotlin.reflect.jvm.internal.impl.name.c cVar19 = p152lc.n.f35705G;
        kotlin.reflect.jvm.internal.impl.name.b bVarJ8 = kotlin.reflect.jvm.internal.impl.name.g.j(cVar19);
        kotlin.reflect.jvm.internal.impl.name.c cVar20 = p152lc.n.f35713O;
        kotlin.reflect.jvm.internal.impl.name.c cVar21 = bVarJ8.f34441a;
        c cVar22 = new c(d(Map.class), bVarJ8, new kotlin.reflect.jvm.internal.impl.name.b(cVar21, kotlin.reflect.jvm.internal.impl.name.g.i(cVar20, cVar21), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarJ9 = kotlin.reflect.jvm.internal.impl.name.g.j(cVar19);
        kotlin.reflect.jvm.internal.impl.name.h hVarF = p152lc.n.f35706H.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        kotlin.reflect.jvm.internal.impl.name.b bVarD = bVarJ9.d(hVarF);
        kotlin.reflect.jvm.internal.impl.name.c cVar23 = p152lc.n.f35714P;
        kotlin.reflect.jvm.internal.impl.name.c cVar24 = bVarD.f34441a;
        List<c> listB0 = t.b0(cVar3, cVar6, cVar9, cVar12, cVar15, cVar18, cVar22, new c(d(Map.Entry.class), bVarD, new kotlin.reflect.jvm.internal.impl.name.b(cVar24, kotlin.reflect.jvm.internal.impl.name.g.i(cVar23, cVar24), false)));
        f34009n = listB0;
        c(Object.class, p152lc.n.f35724a);
        c(String.class, p152lc.n.f35732f);
        c(CharSequence.class, p152lc.n.f35731e);
        b(Throwable.class, p152lc.n.k);
        c(Cloneable.class, p152lc.n.c);
        c(Number.class, p152lc.n.f35735i);
        b(Comparable.class, p152lc.n.f35736l);
        c(Enum.class, p152lc.n.j);
        b(Annotation.class, p152lc.n.f35743s);
        for (c cVar25 : listB0) {
            kotlin.reflect.jvm.internal.impl.name.b bVar = cVar25.f33997a;
            kotlin.reflect.jvm.internal.impl.name.b bVar2 = cVar25.f33998b;
            kotlin.reflect.jvm.internal.impl.name.b bVar3 = cVar25.c;
            a(bVar, bVar2);
            f34006i.put(bVar3.a().i(), bVar);
            f34007l.put(bVar3, bVar2);
            f34008m.put(bVar2, bVar3);
            kotlin.reflect.jvm.internal.impl.name.c cVarA = bVar2.a();
            kotlin.reflect.jvm.internal.impl.name.c cVarA2 = bVar3.a();
            j.put(bVar3.a().i(), cVarA);
            k.put(cVarA.i(), cVarA2);
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            kotlin.reflect.jvm.internal.impl.name.c wrapperFqName = jvmPrimitiveType.getWrapperFqName();
            kotlin.jvm.internal.h.f(wrapperFqName, "getWrapperFqName(...)");
            kotlin.reflect.jvm.internal.impl.name.c cVarE = wrapperFqName.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF2 = wrapperFqName.f();
            kotlin.jvm.internal.h.f(hVarF2, "shortName(...)");
            kotlin.reflect.jvm.internal.impl.name.b bVar4 = new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF2);
            PrimitiveType primitiveType = jvmPrimitiveType.getPrimitiveType();
            kotlin.jvm.internal.h.f(primitiveType, "getPrimitiveType(...)");
            kotlin.reflect.jvm.internal.impl.name.c cVarC = p152lc.o.f35757l.c(primitiveType.getTypeName());
            kotlin.reflect.jvm.internal.impl.name.c cVarE2 = cVarC.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF3 = cVarC.f();
            kotlin.jvm.internal.h.f(hVarF3, "shortName(...)");
            a(bVar4, new kotlin.reflect.jvm.internal.impl.name.b(cVarE2, hVarF3));
        }
        for (kotlin.reflect.jvm.internal.impl.name.b bVar5 : p152lc.d.f35681a) {
            kotlin.reflect.jvm.internal.impl.name.c cVar26 = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal." + bVar5.f().b() + "CompanionObject");
            kotlin.reflect.jvm.internal.impl.name.c cVarE3 = cVar26.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF4 = cVar26.f();
            kotlin.jvm.internal.h.f(hVarF4, "shortName(...)");
            a(new kotlin.reflect.jvm.internal.impl.name.b(cVarE3, hVarF4), bVar5.d(kotlin.reflect.jvm.internal.impl.name.j.f34457b));
        }
        for (int i3 = 0; i3 < 23; i3++) {
            kotlin.reflect.jvm.internal.impl.name.c cVar27 = new kotlin.reflect.jvm.internal.impl.name.c(B.b(i3, "kotlin.jvm.functions.Function"));
            kotlin.reflect.jvm.internal.impl.name.c cVarE4 = cVar27.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF5 = cVar27.f();
            kotlin.jvm.internal.h.f(hVarF5, "shortName(...)");
            a(new kotlin.reflect.jvm.internal.impl.name.b(cVarE4, hVarF5), new kotlin.reflect.jvm.internal.impl.name.b(p152lc.o.f35757l, kotlin.reflect.jvm.internal.impl.name.h.e("Function" + i3)));
            f34006i.put(new kotlin.reflect.jvm.internal.impl.name.c(d1.r(new StringBuilder(), i3, f34000b)).i(), f34004g);
        }
        for (int i10 = 0; i10 < 22; i10++) {
            p165mc.i iVar2 = p165mc.i.c;
            f34006i.put(new kotlin.reflect.jvm.internal.impl.name.c((iVar2.f35955a + '.' + iVar2.f35956b) + i10).i(), f34004g);
        }
        f34006i.put(p152lc.n.f35726b.g().i(), d(Void.class));
    }

    public static void a(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.b bVar2) {
        f34005h.put(bVar.a().i(), bVar2);
        f34006i.put(bVar2.a().i(), bVar);
    }

    public static void b(Class cls, kotlin.reflect.jvm.internal.impl.name.c topLevelFqName) {
        kotlin.reflect.jvm.internal.impl.name.b bVarD = d(cls);
        kotlin.jvm.internal.h.g(topLevelFqName, "topLevelFqName");
        kotlin.reflect.jvm.internal.impl.name.c cVarE = topLevelFqName.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF = topLevelFqName.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        a(bVarD, new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF));
    }

    public static void c(Class cls, kotlin.reflect.jvm.internal.impl.name.e eVar) {
        b(cls, eVar.g());
    }

    public static kotlin.reflect.jvm.internal.impl.name.b d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return d(declaringClass).d(kotlin.reflect.jvm.internal.impl.name.h.e(cls.getSimpleName()));
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(cls.getCanonicalName());
        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        return new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF);
    }

    public static boolean e(kotlin.reflect.jvm.internal.impl.name.e eVar, String str) {
        Integer numW0;
        String str2 = eVar.f34448a;
        if (str2 == null) {
            kotlin.reflect.jvm.internal.impl.name.e.a(4);
            throw null;
        }
        if (x.v0(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
            if (!kotlin.text.q.b1(strSubstring, '0') && (numW0 = x.w0(strSubstring)) != null && numW0.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    public static kotlin.reflect.jvm.internal.impl.name.b f(kotlin.reflect.jvm.internal.impl.name.e eVar) {
        if (e(eVar, f33999a) || e(eVar, c)) {
            return f34002e;
        }
        return (e(eVar, f34000b) || e(eVar, f34001d)) ? f34004g : (kotlin.reflect.jvm.internal.impl.name.b) f34006i.get(eVar);
    }
}
