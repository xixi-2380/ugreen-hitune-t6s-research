package androidx.compose.ui.text;

import B4.C0165e;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.V;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X1.b f12427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final X1.b f12428b;
    public static final X1.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X1.b f12429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final X1.b f12430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final X1.b f12431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final X1.b f12432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final X1.b f12433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final X1.b f12434i;
    public static final X1.b j;
    public static final X1.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final X1.b f12435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final X1.b f12436m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final X1.b f12437n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final X1.b f12438o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final X1.b f12439p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final X1.b f12440q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final X1.b f12441r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final X1.b f12442s;

    static {
        SaversKt$AnnotatedStringSaver$1 saversKt$AnnotatedStringSaver$1 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, f fVar) {
                String str = fVar.f12237a;
                X1.b bVar = u.f12427a;
                Object obj = fVar.f12238b;
                if (obj == null) {
                    obj = EmptyList.INSTANCE;
                }
                X1.b bVar2 = u.f12428b;
                Object objA = u.a(obj, bVar2, lVar);
                Object obj2 = fVar.c;
                if (obj2 == null) {
                    obj2 = EmptyList.INSTANCE;
                }
                return kotlin.collections.t.X(str, objA, u.a(obj2, bVar2, lVar), u.a(fVar.f12239d, bVar2, lVar));
            }
        };
        SaversKt$AnnotatedStringSaver$2 saversKt$AnnotatedStringSaver$2 = new Function1() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final f invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(1);
                X1.b bVar = u.f12428b;
                Boolean bool = Boolean.FALSE;
                List list2 = null;
                List list3 = (kotlin.jvm.internal.h.b(obj2, bool) || obj2 == null) ? null : (List) ((Function1) bVar.c).invoke(obj2);
                Object obj3 = list.get(2);
                List list4 = (kotlin.jvm.internal.h.b(obj3, bool) || obj3 == null) ? null : (List) ((Function1) bVar.c).invoke(obj3);
                Object obj4 = list.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                kotlin.jvm.internal.h.d(str);
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list.get(3);
                if (!kotlin.jvm.internal.h.b(obj5, bool) && obj5 != null) {
                    list2 = (List) ((Function1) bVar.c).invoke(obj5);
                }
                return new f(str, list3, list4, list2);
            }
        };
        X1.b bVar = androidx.compose.runtime.saveable.k.f10893a;
        f12427a = new X1.b(15, saversKt$AnnotatedStringSaver$1, saversKt$AnnotatedStringSaver$2);
        f12428b = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, List<? extends C0849e> list) {
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(u.a(list.get(i3), u.c, lVar));
                }
                return arrayList;
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final List<C0849e> invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj2 = list.get(i3);
                    X1.b bVar2 = u.c;
                    C0849e c0849e = null;
                    if (!kotlin.jvm.internal.h.b(obj2, Boolean.FALSE) && obj2 != null) {
                        c0849e = (C0849e) ((Function1) bVar2.c).invoke(obj2);
                    }
                    kotlin.jvm.internal.h.d(c0849e);
                    arrayList.add(c0849e);
                }
                return arrayList;
            }
        });
        c = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, C0849e c0849e) {
                AnnotationType annotationType;
                Object objA = c0849e.f12234a;
                if (objA instanceof n) {
                    annotationType = AnnotationType.Paragraph;
                } else if (objA instanceof v) {
                    annotationType = AnnotationType.Span;
                } else if (objA instanceof E) {
                    annotationType = AnnotationType.VerbatimTts;
                } else {
                    annotationType = objA instanceof D ? AnnotationType.Url : AnnotationType.String;
                }
                int i3 = s.f12401a[annotationType.ordinal()];
                if (i3 == 1) {
                    kotlin.jvm.internal.h.e(objA, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                    objA = u.a((n) objA, u.f12431f, lVar);
                } else if (i3 == 2) {
                    kotlin.jvm.internal.h.e(objA, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                    objA = u.a((v) objA, u.f12432g, lVar);
                } else if (i3 == 3) {
                    kotlin.jvm.internal.h.e(objA, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                    objA = u.a((E) objA, u.f12429d, lVar);
                } else if (i3 == 4) {
                    kotlin.jvm.internal.h.e(objA, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                    objA = u.a((D) objA, u.f12430e, lVar);
                } else {
                    if (i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    X1.b bVar2 = u.f12427a;
                }
                return kotlin.collections.t.X(annotationType, objA, Integer.valueOf(c0849e.f12235b), Integer.valueOf(c0849e.c), c0849e.f12236d);
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final C0849e invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Object obj3 = null;
                AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
                kotlin.jvm.internal.h.d(annotationType);
                Object obj4 = list.get(2);
                Integer num = obj4 != null ? (Integer) obj4 : null;
                kotlin.jvm.internal.h.d(num);
                int iIntValue = num.intValue();
                Object obj5 = list.get(3);
                Integer num2 = obj5 != null ? (Integer) obj5 : null;
                kotlin.jvm.internal.h.d(num2);
                int iIntValue2 = num2.intValue();
                Object obj6 = list.get(4);
                String str = obj6 != null ? (String) obj6 : null;
                kotlin.jvm.internal.h.d(str);
                int i3 = t.f12426a[annotationType.ordinal()];
                if (i3 == 1) {
                    Object obj7 = list.get(1);
                    X1.b bVar2 = u.f12431f;
                    if (!kotlin.jvm.internal.h.b(obj7, Boolean.FALSE) && obj7 != null) {
                        obj3 = (n) ((Function1) bVar2.c).invoke(obj7);
                    }
                    kotlin.jvm.internal.h.d(obj3);
                    return new C0849e(iIntValue, iIntValue2, str, obj3);
                }
                if (i3 == 2) {
                    Object obj8 = list.get(1);
                    X1.b bVar3 = u.f12432g;
                    if (!kotlin.jvm.internal.h.b(obj8, Boolean.FALSE) && obj8 != null) {
                        obj3 = (v) ((Function1) bVar3.c).invoke(obj8);
                    }
                    kotlin.jvm.internal.h.d(obj3);
                    return new C0849e(iIntValue, iIntValue2, str, obj3);
                }
                if (i3 == 3) {
                    Object obj9 = list.get(1);
                    X1.b bVar4 = u.f12429d;
                    if (!kotlin.jvm.internal.h.b(obj9, Boolean.FALSE) && obj9 != null) {
                        obj3 = (E) ((Function1) bVar4.c).invoke(obj9);
                    }
                    kotlin.jvm.internal.h.d(obj3);
                    return new C0849e(iIntValue, iIntValue2, str, obj3);
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Object obj10 = list.get(1);
                    obj3 = obj10 != null ? (String) obj10 : null;
                    kotlin.jvm.internal.h.d(obj3);
                    return new C0849e(iIntValue, iIntValue2, str, obj3);
                }
                Object obj11 = list.get(1);
                X1.b bVar5 = u.f12430e;
                if (!kotlin.jvm.internal.h.b(obj11, Boolean.FALSE) && obj11 != null) {
                    obj3 = (D) ((Function1) bVar5.c).invoke(obj11);
                }
                kotlin.jvm.internal.h.d(obj3);
                return new C0849e(iIntValue, iIntValue2, str, obj3);
            }
        });
        f12429d = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, E e10) {
                String str = e10.f12174a;
                X1.b bVar2 = u.f12427a;
                return str;
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final E invoke(Object obj) {
                String str = obj != null ? (String) obj : null;
                kotlin.jvm.internal.h.d(str);
                return new E(str);
            }
        });
        f12430e = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, D d10) {
                String str = d10.f12173a;
                X1.b bVar2 = u.f12427a;
                return str;
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final D invoke(Object obj) {
                String str = obj != null ? (String) obj : null;
                kotlin.jvm.internal.h.d(str);
                return new D(str);
            }
        });
        f12431f = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, n nVar) {
                androidx.compose.ui.text.style.h hVar = new androidx.compose.ui.text.style.h(nVar.f12362a);
                X1.b bVar2 = u.f12427a;
                androidx.compose.ui.text.style.j jVar = new androidx.compose.ui.text.style.j(nVar.f12363b);
                Object objA = u.a(new T.m(nVar.c), u.f12439p, lVar);
                androidx.compose.ui.text.style.o oVar = nVar.f12364d;
                androidx.compose.ui.text.style.o oVar2 = androidx.compose.ui.text.style.o.c;
                return kotlin.collections.t.X(hVar, jVar, objA, u.a(oVar, u.j, lVar));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final n invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                androidx.compose.ui.text.style.o oVar = null;
                androidx.compose.ui.text.style.h hVar = obj2 != null ? (androidx.compose.ui.text.style.h) obj2 : null;
                kotlin.jvm.internal.h.d(hVar);
                int i3 = hVar.f12413a;
                Object obj3 = list.get(1);
                androidx.compose.ui.text.style.j jVar = obj3 != null ? (androidx.compose.ui.text.style.j) obj3 : null;
                kotlin.jvm.internal.h.d(jVar);
                int i10 = jVar.f12417a;
                Object obj4 = list.get(2);
                T.n[] nVarArr = T.m.f4798b;
                X1.b bVar2 = u.f12439p;
                Boolean bool = Boolean.FALSE;
                T.m mVar = (kotlin.jvm.internal.h.b(obj4, bool) || obj4 == null) ? null : (T.m) ((Function1) bVar2.c).invoke(obj4);
                kotlin.jvm.internal.h.d(mVar);
                long j2 = mVar.f4799a;
                Object obj5 = list.get(3);
                androidx.compose.ui.text.style.o oVar2 = androidx.compose.ui.text.style.o.c;
                X1.b bVar3 = u.j;
                if (!kotlin.jvm.internal.h.b(obj5, bool) && obj5 != null) {
                    oVar = (androidx.compose.ui.text.style.o) ((Function1) bVar3.c).invoke(obj5);
                }
                return new n(i3, i10, j2, oVar, null, null, 0, Integer.MIN_VALUE, null);
            }
        });
        f12432g = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, v vVar) {
                C0737u c0737u = new C0737u(vVar.f12443a.b());
                X1.b bVar2 = u.f12438o;
                Object objA = u.a(c0737u, bVar2, lVar);
                T.m mVar = new T.m(vVar.f12444b);
                X1.b bVar3 = u.f12439p;
                Object objA2 = u.a(mVar, bVar3, lVar);
                androidx.compose.ui.text.font.s sVar = vVar.c;
                androidx.compose.ui.text.font.s sVar2 = androidx.compose.ui.text.font.s.f12265b;
                Object objA3 = u.a(sVar, u.k, lVar);
                androidx.compose.ui.text.font.p pVar = vVar.f12445d;
                androidx.compose.ui.text.font.q qVar = vVar.f12446e;
                String str = vVar.f12448g;
                Object objA4 = u.a(new T.m(vVar.f12449h), bVar3, lVar);
                Object objA5 = u.a(vVar.f12450i, u.f12435l, lVar);
                Object objA6 = u.a(vVar.j, u.f12434i, lVar);
                Object objA7 = u.a(vVar.k, u.f12441r, lVar);
                Object objA8 = u.a(new C0737u(vVar.f12451l), bVar2, lVar);
                Object objA9 = u.a(vVar.f12452m, u.f12433h, lVar);
                V v3 = vVar.f12453n;
                V v8 = V.f11146d;
                return kotlin.collections.t.X(objA, objA2, objA3, pVar, qVar, -1, str, objA4, objA5, objA6, objA7, objA8, objA9, u.a(v3, u.f12437n, lVar));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final v invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                int i3 = C0737u.f11264g;
                X1.b bVar2 = u.f12438o;
                Boolean bool = Boolean.FALSE;
                C0737u c0737u = (kotlin.jvm.internal.h.b(obj2, bool) || obj2 == null) ? null : (C0737u) ((Function1) bVar2.c).invoke(obj2);
                kotlin.jvm.internal.h.d(c0737u);
                long j2 = c0737u.f11265a;
                Object obj3 = list.get(1);
                T.n[] nVarArr = T.m.f4798b;
                X1.b bVar3 = u.f12439p;
                T.m mVar = (kotlin.jvm.internal.h.b(obj3, bool) || obj3 == null) ? null : (T.m) ((Function1) bVar3.c).invoke(obj3);
                kotlin.jvm.internal.h.d(mVar);
                long j3 = mVar.f4799a;
                Object obj4 = list.get(2);
                androidx.compose.ui.text.font.s sVar = androidx.compose.ui.text.font.s.f12265b;
                androidx.compose.ui.text.font.s sVar2 = (kotlin.jvm.internal.h.b(obj4, bool) || obj4 == null) ? null : (androidx.compose.ui.text.font.s) ((Function1) u.k.c).invoke(obj4);
                Object obj5 = list.get(3);
                androidx.compose.ui.text.font.p pVar = obj5 != null ? (androidx.compose.ui.text.font.p) obj5 : null;
                Object obj6 = list.get(4);
                androidx.compose.ui.text.font.q qVar = obj6 != null ? (androidx.compose.ui.text.font.q) obj6 : null;
                Object obj7 = list.get(6);
                String str = obj7 != null ? (String) obj7 : null;
                Object obj8 = list.get(7);
                T.m mVar2 = (kotlin.jvm.internal.h.b(obj8, bool) || obj8 == null) ? null : (T.m) ((Function1) bVar3.c).invoke(obj8);
                kotlin.jvm.internal.h.d(mVar2);
                long j9 = mVar2.f4799a;
                Object obj9 = list.get(8);
                androidx.compose.ui.text.style.a aVar = (kotlin.jvm.internal.h.b(obj9, bool) || obj9 == null) ? null : (androidx.compose.ui.text.style.a) ((Function1) u.f12435l.c).invoke(obj9);
                Object obj10 = list.get(9);
                androidx.compose.ui.text.style.n nVar = (kotlin.jvm.internal.h.b(obj10, bool) || obj10 == null) ? null : (androidx.compose.ui.text.style.n) ((Function1) u.f12434i.c).invoke(obj10);
                Object obj11 = list.get(10);
                androidx.compose.ui.text.style.n nVar2 = nVar;
                S.b bVar4 = (kotlin.jvm.internal.h.b(obj11, bool) || obj11 == null) ? null : (S.b) ((Function1) u.f12441r.c).invoke(obj11);
                Object obj12 = list.get(11);
                C0737u c0737u2 = (kotlin.jvm.internal.h.b(obj12, bool) || obj12 == null) ? null : (C0737u) ((Function1) bVar2.c).invoke(obj12);
                kotlin.jvm.internal.h.d(c0737u2);
                S.b bVar5 = bVar4;
                androidx.compose.ui.text.font.s sVar3 = sVar2;
                long j10 = c0737u2.f11265a;
                Object obj13 = list.get(12);
                androidx.compose.ui.text.style.i iVar = (kotlin.jvm.internal.h.b(obj13, bool) || obj13 == null) ? null : (androidx.compose.ui.text.style.i) ((Function1) u.f12433h.c).invoke(obj13);
                Object obj14 = list.get(13);
                V v3 = V.f11146d;
                return new v(j2, j3, sVar3, pVar, qVar, (androidx.compose.ui.text.font.k) null, str, j9, aVar, nVar2, bVar5, j10, iVar, (kotlin.jvm.internal.h.b(obj14, bool) || obj14 == null) ? null : (V) ((Function1) u.f12437n.c).invoke(obj14), 49184);
            }
        });
        f12433h = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, androidx.compose.ui.text.style.i iVar) {
                return Integer.valueOf(iVar.f12416a);
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.style.i invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new androidx.compose.ui.text.style.i(((Integer) obj).intValue());
            }
        });
        f12434i = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, androidx.compose.ui.text.style.n nVar) {
                return kotlin.collections.t.X(Float.valueOf(nVar.f12419a), Float.valueOf(nVar.f12420b));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.style.n invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list = (List) obj;
                return new androidx.compose.ui.text.style.n(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
            }
        });
        j = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, androidx.compose.ui.text.style.o oVar) {
                T.m mVar = new T.m(oVar.f12421a);
                X1.b bVar2 = u.f12439p;
                return kotlin.collections.t.X(u.a(mVar, bVar2, lVar), u.a(new T.m(oVar.f12422b), bVar2, lVar));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.style.o invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                T.n[] nVarArr = T.m.f4798b;
                X1.b bVar2 = u.f12439p;
                Boolean bool = Boolean.FALSE;
                T.m mVar = null;
                T.m mVar2 = (kotlin.jvm.internal.h.b(obj2, bool) || obj2 == null) ? null : (T.m) ((Function1) bVar2.c).invoke(obj2);
                kotlin.jvm.internal.h.d(mVar2);
                long j2 = mVar2.f4799a;
                Object obj3 = list.get(1);
                if (!kotlin.jvm.internal.h.b(obj3, bool) && obj3 != null) {
                    mVar = (T.m) ((Function1) bVar2.c).invoke(obj3);
                }
                kotlin.jvm.internal.h.d(mVar);
                return new androidx.compose.ui.text.style.o(j2, mVar.f4799a);
            }
        });
        k = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, androidx.compose.ui.text.font.s sVar) {
                return Integer.valueOf(sVar.f12268a);
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.font.s invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new androidx.compose.ui.text.font.s(((Integer) obj).intValue());
            }
        });
        f12435l = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m346invoke8a2Sb4w((androidx.compose.runtime.saveable.l) obj, ((androidx.compose.ui.text.style.a) obj2).f12402a);
            }

            /* JADX INFO: renamed from: invoke-8a2Sb4w, reason: not valid java name */
            public final Object m346invoke8a2Sb4w(androidx.compose.runtime.saveable.l lVar, float f10) {
                return Float.valueOf(f10);
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: invoke-jTk7eUs, reason: not valid java name and merged with bridge method [inline-methods] */
            public final androidx.compose.ui.text.style.a invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Float");
                return new androidx.compose.ui.text.style.a(((Float) obj).floatValue());
            }
        });
        f12436m = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m352invokeFDrldGo((androidx.compose.runtime.saveable.l) obj, ((A) obj2).f12168a);
            }

            /* JADX INFO: renamed from: invoke-FDrldGo, reason: not valid java name */
            public final Object m352invokeFDrldGo(androidx.compose.runtime.saveable.l lVar, long j2) {
                int i3 = A.c;
                Integer numValueOf = Integer.valueOf((int) (j2 >> 32));
                X1.b bVar2 = u.f12427a;
                return kotlin.collections.t.X(numValueOf, Integer.valueOf((int) (j2 & 4294967295L)));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: invoke-VqIyPBM, reason: not valid java name and merged with bridge method [inline-methods] */
            public final A invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Integer num = obj2 != null ? (Integer) obj2 : null;
                kotlin.jvm.internal.h.d(num);
                int iIntValue = num.intValue();
                Object obj3 = list.get(1);
                Integer num2 = obj3 != null ? (Integer) obj3 : null;
                kotlin.jvm.internal.h.d(num2);
                return new A(x.b(iIntValue, num2.intValue()));
            }
        });
        f12437n = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, V v3) {
                return kotlin.collections.t.X(u.a(new C0737u(v3.f11147a), u.f12438o, lVar), u.a(new F.c(v3.f11148b), u.f12440q, lVar), Float.valueOf(v3.c));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final V invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                int i3 = C0737u.f11264g;
                X1.b bVar2 = u.f12438o;
                Boolean bool = Boolean.FALSE;
                C0737u c0737u = (kotlin.jvm.internal.h.b(obj2, bool) || obj2 == null) ? null : (C0737u) ((Function1) bVar2.c).invoke(obj2);
                kotlin.jvm.internal.h.d(c0737u);
                long j2 = c0737u.f11265a;
                Object obj3 = list.get(1);
                int i10 = F.c.f1552e;
                F.c cVar = (kotlin.jvm.internal.h.b(obj3, bool) || obj3 == null) ? null : (F.c) ((Function1) u.f12440q.c).invoke(obj3);
                kotlin.jvm.internal.h.d(cVar);
                long j3 = cVar.f1553a;
                Object obj4 = list.get(2);
                Float f10 = obj4 != null ? (Float) obj4 : null;
                kotlin.jvm.internal.h.d(f10);
                return new V(j2, j3, f10.floatValue());
            }
        });
        f12438o = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m348invoke4WTKRHQ((androidx.compose.runtime.saveable.l) obj, ((C0737u) obj2).f11265a);
            }

            /* JADX INFO: renamed from: invoke-4WTKRHQ, reason: not valid java name */
            public final Object m348invoke4WTKRHQ(androidx.compose.runtime.saveable.l lVar, long j2) {
                return new kotlin.k(j2);
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: invoke-ijrfgN4, reason: not valid java name and merged with bridge method [inline-methods] */
            public final C0737u invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.ULong");
                return new C0737u(((kotlin.k) obj).f33899a);
            }
        });
        f12439p = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m354invokempE4wyQ((androidx.compose.runtime.saveable.l) obj, ((T.m) obj2).f4799a);
            }

            /* JADX INFO: renamed from: invoke-mpE4wyQ, reason: not valid java name */
            public final Object m354invokempE4wyQ(androidx.compose.runtime.saveable.l lVar, long j2) {
                Float fValueOf = Float.valueOf(T.m.c(j2));
                X1.b bVar2 = u.f12427a;
                return kotlin.collections.t.X(fValueOf, new T.n(T.m.b(j2)));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: invoke-XNhUCwk, reason: not valid java name and merged with bridge method [inline-methods] */
            public final T.m invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f10 = obj2 != null ? (Float) obj2 : null;
                kotlin.jvm.internal.h.d(f10);
                float fFloatValue = f10.floatValue();
                Object obj3 = list.get(1);
                T.n nVar = obj3 != null ? (T.n) obj3 : null;
                kotlin.jvm.internal.h.d(nVar);
                return new T.m(G2.a.F(fFloatValue, nVar.f4800a));
            }
        });
        f12440q = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m350invokeUv8p0NA((androidx.compose.runtime.saveable.l) obj, ((F.c) obj2).f1553a);
            }

            /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
            public final Object m350invokeUv8p0NA(androidx.compose.runtime.saveable.l lVar, long j2) {
                int i3 = F.c.f1552e;
                if (F.c.b(j2, F.c.f1551d)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(F.c.d(j2));
                X1.b bVar2 = u.f12427a;
                return kotlin.collections.t.X(fValueOf, Float.valueOf(F.c.e(j2)));
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: invoke-x-9fifI, reason: not valid java name and merged with bridge method [inline-methods] */
            public final F.c invoke(Object obj) {
                if (kotlin.jvm.internal.h.b(obj, Boolean.FALSE)) {
                    int i3 = F.c.f1552e;
                    return new F.c(F.c.f1551d);
                }
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f10 = obj2 != null ? (Float) obj2 : null;
                kotlin.jvm.internal.h.d(f10);
                float fFloatValue = f10.floatValue();
                Object obj3 = list.get(1);
                Float f11 = obj3 != null ? (Float) obj3 : null;
                kotlin.jvm.internal.h.d(f11);
                return new F.c(p000a.a.b(fFloatValue, f11.floatValue()));
            }
        });
        f12441r = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, S.b bVar2) {
                List list = bVar2.f4608a;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(u.a((S.a) list.get(i3), u.f12442s, lVar));
                }
                return arrayList;
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final S.b invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj2 = list.get(i3);
                    X1.b bVar2 = u.f12442s;
                    S.a aVar = null;
                    if (!kotlin.jvm.internal.h.b(obj2, Boolean.FALSE) && obj2 != null) {
                        aVar = (S.a) ((Function1) bVar2.c).invoke(obj2);
                    }
                    kotlin.jvm.internal.h.d(aVar);
                    arrayList.add(aVar);
                }
                return new S.b(arrayList);
            }
        });
        f12442s = new X1.b(15, new Function2() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, S.a aVar) {
                return ((Locale) aVar.f4607a.f234b).toLanguageTag();
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$2
            @Override // kotlin.jvm.functions.Function1
            public final S.a invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.String");
                S.c.f4610a.getClass();
                return new S.a(new C0165e(Locale.forLanguageTag((String) obj), 13));
            }
        });
    }

    public static final Object a(Object obj, androidx.compose.runtime.saveable.j jVar, androidx.compose.runtime.saveable.l lVar) {
        Object objE;
        return (obj == null || (objE = jVar.e(lVar, obj)) == null) ? Boolean.FALSE : objE;
    }
}
