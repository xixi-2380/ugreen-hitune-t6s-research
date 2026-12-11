package kotlin.reflect.jvm.internal.impl.name;

import com.quick.qt.commonsdk.framework.UMModuleRegister;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.E;
import kotlin.collections.J;
import kotlin.collections.p;
import kotlin.collections.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f34462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f34463b;
    public static final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f34464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f34465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f34466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f34467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set f34468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Set f34469i;
    public static final b j;
    public static final b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f34470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f34471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f34472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f34473o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f34474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f34475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f34476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f34477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Set f34478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Set f34479u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Set f34480v;
    public static final b w;
    public static final b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f34481y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f34482z;

    static {
        c cVar = new c("kotlin");
        f34462a = cVar;
        c cVarC = cVar.c(h.e("reflect"));
        f34463b = cVarC;
        c cVarC2 = cVar.c(h.e("collections"));
        c = cVarC2;
        c cVarC3 = cVar.c(h.e("ranges"));
        f34464d = cVarC3;
        c cVarC4 = cVar.c(h.e("jvm"));
        cVarC4.c(h.e(UMModuleRegister.INNER));
        cVarC4.c(h.e("functions"));
        c cVarC5 = cVar.c(h.e("annotation"));
        f34465e = cVarC5;
        c cVarC6 = cVar.c(h.e(UMModuleRegister.INNER));
        cVarC6.c(h.e("ir"));
        c cVarC7 = cVar.c(h.e("coroutines"));
        f34466f = cVarC7;
        f34467g = cVar.c(h.e("enums"));
        cVar.c(h.e("contracts"));
        cVar.c(h.e("concurrent"));
        cVar.c(h.e("test"));
        f34468h = p.U0(new c[]{cVar, cVarC2, cVarC3, cVarC5});
        f34469i = p.U0(new c[]{cVar, cVarC2, cVarC3, cVarC5, cVarC, cVarC6, cVarC7});
        g.a("Nothing");
        j = g.a("Unit");
        k = g.a("Any");
        f34470l = g.a("Enum");
        g.a("Annotation");
        f34471m = g.a("Array");
        b bVarA = g.a("Boolean");
        b bVarA2 = g.a("Char");
        b bVarA3 = g.a("Byte");
        b bVarA4 = g.a("Short");
        b bVarA5 = g.a("Int");
        b bVarA6 = g.a("Long");
        b bVarA7 = g.a("Float");
        b bVarA8 = g.a("Double");
        f34472n = g.f(bVarA3);
        f34473o = g.f(bVarA4);
        f34474p = g.f(bVarA5);
        f34475q = g.f(bVarA6);
        g.a("CharSequence");
        f34476r = g.a("String");
        g.a("Throwable");
        g.a("Cloneable");
        g.e("KProperty");
        g.e("KMutableProperty");
        g.e("KProperty0");
        g.e("KMutableProperty0");
        g.e("KProperty1");
        g.e("KMutableProperty1");
        g.e("KProperty2");
        g.e("KMutableProperty2");
        f34477s = g.e("KFunction");
        g.e("KClass");
        g.e("KCallable");
        g.e("KType");
        g.a("Comparable");
        g.a("Number");
        g.a("Function");
        Set setU0 = p.U0(new b[]{bVarA, bVarA2, bVarA3, bVarA4, bVarA5, bVarA6, bVarA7, bVarA8});
        f34478t = setU0;
        f34479u = p.U0(new b[]{bVarA3, bVarA4, bVarA5, bVarA6});
        Set set = setU0;
        int iM = E.M(u.h0(set));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        for (Object obj : set) {
            linkedHashMap.put(obj, g.d(((b) obj).f()));
        }
        g.c(linkedHashMap);
        Set setU1 = p.U0(new b[]{f34472n, f34473o, f34474p, f34475q});
        f34480v = setU1;
        Set set2 = setU1;
        int iM2 = E.M(u.h0(set2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM2 >= 16 ? iM2 : 16);
        for (Object obj2 : set2) {
            linkedHashMap2.put(obj2, g.d(((b) obj2).f()));
        }
        g.c(linkedHashMap2);
        Set set3 = f34478t;
        Set set4 = f34480v;
        LinkedHashSet linkedHashSetV = J.V(set3, set4);
        b bVar = f34476r;
        J.W(linkedHashSetV, bVar);
        c packageFqName = f34466f;
        h hVarE = h.e("Continuation");
        kotlin.jvm.internal.h.g(packageFqName, "packageFqName");
        c.j(hVarE).d();
        g.b("Iterator");
        g.b("Iterable");
        g.b("Collection");
        g.b("List");
        g.b("ListIterator");
        g.b("Set");
        b bVarB = g.b("Map");
        g.b("MutableIterator");
        g.b("CharIterator");
        g.b("MutableIterable");
        g.b("MutableCollection");
        w = g.b("MutableList");
        g.b("MutableListIterator");
        x = g.b("MutableSet");
        b bVarB2 = g.b("MutableMap");
        f34481y = bVarB2;
        bVarB.d(h.e("Entry"));
        bVarB2.d(h.e("MutableEntry"));
        g.a("Result");
        c packageFqName2 = f34464d;
        h hVarE2 = h.e("IntRange");
        kotlin.jvm.internal.h.g(packageFqName2, "packageFqName");
        c.j(hVarE2).d();
        h hVarE3 = h.e("LongRange");
        kotlin.jvm.internal.h.g(packageFqName2, "packageFqName");
        c.j(hVarE3).d();
        h hVarE4 = h.e("CharRange");
        kotlin.jvm.internal.h.g(packageFqName2, "packageFqName");
        c.j(hVarE4).d();
        c packageFqName3 = f34465e;
        h hVarE5 = h.e("AnnotationRetention");
        kotlin.jvm.internal.h.g(packageFqName3, "packageFqName");
        c.j(hVarE5).d();
        h hVarE6 = h.e("AnnotationTarget");
        kotlin.jvm.internal.h.g(packageFqName3, "packageFqName");
        c.j(hVarE6).d();
        g.a("DeprecationLevel");
        f34482z = new b(f34467g, h.e("EnumEntries"));
        J.W(J.W(J.W(J.W(J.V(set3, set4), bVar), j), k), f34470l);
    }
}
