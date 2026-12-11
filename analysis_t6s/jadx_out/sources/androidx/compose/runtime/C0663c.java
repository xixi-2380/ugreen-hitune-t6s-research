package androidx.compose.runtime;

import androidx.appcompat.widget.d1;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2130t;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2117g0;
import okhttp3.internal.http.HttpStatusCodesKt;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: renamed from: androidx.compose.runtime.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0663c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0664c0 f10677a = new C0664c0(com.quick.qt.analytics.pro.j.ag);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0664c0 f10678b = new C0664c0(com.quick.qt.analytics.pro.j.ag);
    public static final C0664c0 c = new C0664c0("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0664c0 f10679d = new C0664c0("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0664c0 f10680e = new C0664c0("reference");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final A4.f f10681f = new A4.f(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f10682g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G f10683h = new G();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f10684i = new Object();
    public static final Object j = new Object();

    public static final D A(p051dc.a aVar) {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = M0.f10648a;
        return new D(null, aVar);
    }

    public static final int B(int i3, List list) {
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int i12 = kotlin.jvm.internal.h.i(((M) list.get(i11)).f10647b, i3);
            if (i12 < 0) {
                i10 = i11 + 1;
            } else {
                if (i12 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final U C(kotlin.coroutines.h hVar) {
        U u3 = (U) hVar.get(T.f10668b);
        if (u3 != null) {
            return u3;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final void D(C0691n c0691n, final Function1 function1) {
        if (c0691n.f10797O) {
            c0691n.b(kotlin.m.f33901a, new Function2() { // from class: androidx.compose.runtime.Updater$init$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(obj, (kotlin.m) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Object obj, kotlin.m mVar) {
                    function1.invoke(obj);
                }
            });
        }
    }

    public static final void E() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final void F(C0691n c0691n, Function2 function2) {
        kotlin.jvm.internal.h.e(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        kotlin.jvm.internal.n.e(2, function2);
        function2.invoke(c0691n, 1);
    }

    public static List G(B0 b10, int i3, B0 b11, boolean z10, boolean z11, boolean z12) {
        List list;
        boolean z13;
        C0661b c0661bH;
        int iQ = b10.q(i3);
        int i10 = i3 + iQ;
        int iF = b10.f(b10.p(i3), b10.f10606b);
        int iF2 = b10.f(b10.p(i10), b10.f10606b);
        int i11 = iF2 - iF;
        boolean z14 = i3 >= 0 && (b10.f10606b[(b10.p(i3) * 5) + 1] & 201326592) != 0;
        b11.r(iQ);
        b11.s(i11, b11.f10620s);
        if (b10.f10610g < i10) {
            b10.u(i10);
        }
        if (b10.k < iF2) {
            b10.v(iF2, i10);
        }
        int[] iArr = b11.f10606b;
        int i12 = b11.f10620s;
        int i13 = i12 * 5;
        kotlin.collections.p.f0(i13, i3 * 5, b10.f10606b, iArr, i10 * 5);
        Object[] objArr = b11.c;
        int i14 = b11.f10612i;
        kotlin.collections.p.i0(b10.c, i14, objArr, iF, iF2);
        int i15 = b11.f10622u;
        iArr[i13 + 2] = i15;
        int i16 = i12 - i3;
        int i17 = i12 + iQ;
        int iF3 = i14 - b11.f(i12, iArr);
        int i18 = b11.f10614m;
        int i19 = b11.f10613l;
        int length = objArr.length;
        boolean z15 = z14;
        int i20 = i18;
        int i21 = i12;
        while (i21 < i17) {
            if (i21 != i12) {
                int i22 = (i21 * 5) + 2;
                iArr[i22] = iArr[i22] + i16;
            }
            int i23 = i16;
            iArr[(i21 * 5) + 4] = B0.h(b11.f(i21, iArr) + iF3, i20 < i21 ? 0 : b11.k, i19, length);
            if (i21 == i20) {
                i20++;
            }
            i21++;
            i17 = i17;
            i16 = i23;
        }
        int i24 = i16;
        int i25 = i17;
        b11.f10614m = i20;
        int iN = n(b10.f10607d, i3, b10.n());
        int iN2 = n(b10.f10607d, i10, b10.n());
        if (iN < iN2) {
            ArrayList arrayList = b10.f10607d;
            ArrayList arrayList2 = new ArrayList(iN2 - iN);
            for (int i26 = iN; i26 < iN2; i26++) {
                C0661b c0661b = (C0661b) arrayList.get(i26);
                c0661b.f10676a += i24;
                arrayList2.add(c0661b);
            }
            b11.f10607d.addAll(n(b11.f10607d, b11.f10620s, b11.n()), arrayList2);
            arrayList.subList(iN, iN2).clear();
            list = arrayList2;
        } else {
            list = EmptyList.INSTANCE;
        }
        if (!list.isEmpty()) {
            HashMap map = b10.f10608e;
            HashMap map2 = b11.f10608e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i27 = 0; i27 < size; i27++) {
                }
            }
        }
        int i28 = b11.f10622u;
        HashMap map3 = b11.f10608e;
        if (map3 != null && (c0661bH = b11.H(i15)) != null) {
        }
        int iX = b10.x(i3, b10.f10606b);
        if (!z12) {
            z13 = false;
        } else if (z10) {
            boolean z16 = iX >= 0;
            if (z16) {
                b10.F();
                b10.a(iX - b10.f10620s);
                b10.F();
            }
            b10.a(i3 - b10.f10620s);
            boolean z17 = b10.z();
            if (z16) {
                b10.C();
                b10.i();
                b10.C();
                b10.i();
            }
            z13 = z17;
        } else {
            boolean zA = b10.A(i3, iQ);
            b10.B(iF, i11, i3 - 1);
            z13 = zA;
        }
        if (z13) {
            u("Unexpectedly removed anchors");
            throw null;
        }
        b11.f10616o += m(i12, iArr) ? 1 : o(i12, iArr);
        if (z11) {
            b11.f10620s = i25;
            b11.f10612i = i14 + i11;
        }
        if (z15) {
            b11.J(i15);
        }
        return list;
    }

    public static final C0674e0 H(float f10) {
        Lazy lazy = AbstractC0659a.f10673a;
        return new C0674e0(f10);
    }

    public static final C0676f0 I(int i3) {
        Lazy lazy = AbstractC0659a.f10673a;
        return new C0676f0(i3);
    }

    public static final C0682i0 J(Object obj, L0 l3) {
        Lazy lazy = AbstractC0659a.f10673a;
        return new C0682i0(obj, l3);
    }

    public static final InterfaceC0662b0 K(InterfaceC0683j interfaceC0683j, Object obj, Function2 function2) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        Object objJ = c0691n.J();
        T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = J(obj, T.f10671f);
            c0691n.d0(objJ);
        }
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        boolean zH = c0691n.h(function2);
        Object objJ2 = c0691n.J();
        if (zH || objJ2 == t3) {
            objJ2 = new SnapshotStateKt__ProduceStateKt$produceState$1$1(function2, interfaceC0662b0, null);
            c0691n.d0(objJ2);
        }
        e(c0691n, kotlin.m.f33901a, (Function2) objJ2);
        return interfaceC0662b0;
    }

    public static final Object L(InterfaceC0688l0 interfaceC0688l0, AbstractC0696p0 abstractC0696p0) {
        kotlin.jvm.internal.h.e(abstractC0696p0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) interfaceC0688l0;
        Object obj = fVar.get(abstractC0696p0);
        if (obj == null) {
            obj = abstractC0696p0.f10822a;
        }
        return ((T0) obj).a(fVar);
    }

    public static final C0687l M(InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.Q(HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, f10680e);
        if (c0691n.f10797O) {
            B0 b10 = c0691n.f10790H;
            int i3 = b10.f10622u;
            int iP = b10.p(i3);
            int[] iArr = b10.f10606b;
            int i10 = (iP * 5) + 1;
            int i11 = iArr[i10];
            if ((i11 & 134217728) == 0) {
                iArr[i10] = i11 | 134217728;
                if (!h(iP, iArr)) {
                    b10.J(b10.x(i3, b10.f10606b));
                }
            }
        }
        Object objC = c0691n.C();
        C0685k c0685k = objC instanceof C0685k ? (C0685k) objC : null;
        if (c0685k == null) {
            c0685k = new C0685k(new C0687l(c0691n, c0691n.f10798P, c0691n.f10811p, c0691n.f10784B, c0691n.f10804g.f10855p));
            c0691n.e0(c0685k);
        }
        C0687l c0687l = c0685k.f10768a;
        c0687l.f10778f.setValue(c0691n.m());
        c0691n.q(false);
        return c0687l;
    }

    public static final InterfaceC0662b0 N(Object obj, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        Object objJ = c0691n.J();
        if (objJ == C0681i.f10754a) {
            objJ = J(obj, T.f10671f);
            c0691n.d0(objJ);
        }
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        interfaceC0662b0.setValue(obj);
        return interfaceC0662b0;
    }

    public static final void O(B0 b10, r rVar) {
        int iO;
        int[] iArr = b10.f10606b;
        int i3 = b10.f10620s;
        int iF = b10.f(b10.p(b10.q(i3) + i3), iArr);
        for (int iF2 = b10.f(b10.p(b10.f10620s), b10.f10606b); iF2 < iF; iF2++) {
            Object obj = b10.c[b10.g(iF2)];
            int iC = -1;
            if (obj instanceof InterfaceC0679h) {
                int iO2 = b10.o() - iF2;
                InterfaceC0679h interfaceC0679h = (InterfaceC0679h) obj;
                androidx.collection.w wVar = rVar.f10833e;
                if (wVar == null) {
                    int i10 = androidx.collection.C.f8030a;
                    wVar = new androidx.collection.w();
                    rVar.f10833e = wVar;
                }
                wVar.f8028b[wVar.f(interfaceC0679h)] = interfaceC0679h;
                rVar.d(iO2, interfaceC0679h, -1, -1);
            }
            if (obj instanceof v0) {
                int iO3 = b10.o() - iF2;
                v0 v0Var = (v0) obj;
                C0661b c0661b = v0Var.f10989b;
                if (c0661b == null || !c0661b.a()) {
                    iO = -1;
                } else {
                    iC = b10.c(c0661b);
                    iO = b10.o() - b10.f(b10.p(b10.q(iC) + iC), b10.f10606b);
                }
                rVar.d(iO3, v0Var.f10988a, iC, iO);
            }
            if (obj instanceof C0699r0) {
                ((C0699r0) obj).d();
            }
        }
        b10.z();
    }

    public static final void P(boolean z10) {
        if (z10) {
            return;
        }
        u("Check failed");
        throw null;
    }

    public static final int Q(ArrayList arrayList, int i3, int i10) {
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int i13 = ((C0661b) arrayList.get(i12)).f10676a;
            if (i13 < 0) {
                i13 += i10;
            }
            int i14 = kotlin.jvm.internal.h.i(i13, i3);
            if (i14 < 0) {
                i11 = i12 + 1;
            } else {
                if (i14 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final void R(InterfaceC0683j interfaceC0683j, Object obj, Function2 function2) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), obj)) {
            c0691n.d0(obj);
            c0691n.b(obj, function2);
        }
    }

    public static final kotlinx.coroutines.flow.H0 S(p051dc.a aVar) {
        return new kotlinx.coroutines.flow.H0(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(aVar, null));
    }

    public static final void T(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void U(String str) {
        throw new IllegalStateException(str);
    }

    public static final int V(int i3) {
        int i10 = 306783378 & i3;
        int i11 = 613566756 & i3;
        return (i3 & (-920350135)) | (i11 >> 1) | i10 | ((i10 << 1) & i11);
    }

    public static final androidx.compose.runtime.internal.f W(C0698q0[] c0698q0Arr, InterfaceC0688l0 interfaceC0688l0, InterfaceC0688l0 interfaceC0688l1) {
        androidx.compose.runtime.internal.f fVar = androidx.compose.runtime.internal.f.f10763f;
        androidx.compose.runtime.internal.e eVar = new androidx.compose.runtime.internal.e(fVar);
        eVar.f10762g = fVar;
        for (C0698q0 c0698q0 : c0698q0Arr) {
            AbstractC0696p0 abstractC0696p0 = c0698q0.f10824a;
            if (c0698q0.f10829g || !((androidx.compose.runtime.internal.f) interfaceC0688l0).containsKey(abstractC0696p0)) {
                eVar.put(abstractC0696p0, abstractC0696p0.a(c0698q0, (T0) ((androidx.compose.runtime.internal.f) interfaceC0688l1).get(abstractC0696p0)));
            }
        }
        return eVar.build();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final C0698q0 c0698q0, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        T0 t3;
        InterfaceC0688l0 fVar;
        boolean z10;
        InterfaceC0688l0 interfaceC0688l0;
        C0699r0 c0699r0S;
        InterfaceC0688l0 interfaceC0688l1;
        InterfaceC0688l0 fVar2;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1350970552);
        androidx.compose.foundation.text2.input.internal.k kVar = c0691n.w;
        InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
        c0691n.Q(HttpStatusCodesKt.HTTP_CREATED, f10678b);
        Object objJ = c0691n.J();
        if (kotlin.jvm.internal.h.b(objJ, C0681i.f10754a)) {
            t3 = null;
        } else {
            kotlin.jvm.internal.h.e(objJ, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            t3 = (T0) objJ;
        }
        AbstractC0696p0 abstractC0696p0 = c0698q0.f10824a;
        T0 t0A = abstractC0696p0.a(c0698q0, t3);
        boolean zEquals = t0A.equals(t3);
        if (!zEquals) {
            c0691n.d0(t0A);
        }
        if (!c0691n.f10797O) {
            y0 y0Var = c0691n.f10788F;
            Object objB = y0Var.b(y0Var.f10999g, y0Var.f10995b);
            kotlin.jvm.internal.h.e(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0688l0 interfaceC0688l2 = (InterfaceC0688l0) objB;
            if (!(c0691n.z() && zEquals) && (c0698q0.f10829g || !((androidx.compose.runtime.internal.f) interfaceC0688l0M).containsKey(abstractC0696p0))) {
                androidx.compose.runtime.internal.f fVar3 = (androidx.compose.runtime.internal.f) interfaceC0688l0M;
                A.n nVarU = fVar3.c.u(abstractC0696p0.hashCode(), 0, abstractC0696p0, t0A);
                fVar = fVar3;
                if (nVarU != null) {
                    fVar = new androidx.compose.runtime.internal.f((A.o) nVarU.c, fVar3.f10d + nVarU.f32b);
                }
            } else {
                fVar = interfaceC0688l2;
            }
            interfaceC0688l1 = fVar;
            if (c0691n.x || interfaceC0688l2 != fVar) {
                z10 = true;
                interfaceC0688l0 = fVar;
            }
            if (z10 && !c0691n.f10797O) {
                c0691n.H(interfaceC0688l0);
            }
            kVar.d(c0691n.f10817v ? 1 : 0);
            c0691n.f10817v = z10;
            c0691n.f10792J = interfaceC0688l0;
            c0691n.O(HttpStatusCodesKt.HTTP_ACCEPTED, 0, c, interfaceC0688l0);
            d1.x((i3 >> 3) & 14, function2, c0691n, false, false);
            c0691n.f10817v = kVar.c() != 0;
            c0691n.f10792J = null;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                        C0663c.a(c0698q0, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                    }
                };
            }
        }
        if (c0698q0.f10829g || !((androidx.compose.runtime.internal.f) interfaceC0688l0M).containsKey(abstractC0696p0)) {
            fVar2 = interfaceC0688l0M;
            androidx.compose.runtime.internal.f fVar4 = (androidx.compose.runtime.internal.f) interfaceC0688l0M;
            A.n nVarU2 = fVar4.c.u(abstractC0696p0.hashCode(), 0, abstractC0696p0, t0A);
            fVar2 = fVar4;
            if (nVarU2 != null) {
                fVar2 = new androidx.compose.runtime.internal.f((A.o) nVarU2.c, fVar4.f10d + nVarU2.f32b);
            }
        }
        fVar2 = interfaceC0688l0M;
        c0691n.f10791I = true;
        interfaceC0688l1 = fVar2;
        z10 = false;
        interfaceC0688l0 = interfaceC0688l1;
        if (z10) {
            c0691n.H(interfaceC0688l0);
        }
        kVar.d(c0691n.f10817v ? 1 : 0);
        c0691n.f10817v = z10;
        c0691n.f10792J = interfaceC0688l0;
        c0691n.O(HttpStatusCodesKt.HTTP_ACCEPTED, 0, c, interfaceC0688l0);
        d1.x((i3 >> 3) & 14, function2, c0691n, false, false);
        c0691n.f10817v = kVar.c() != 0;
        c0691n.f10792J = null;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                    C0663c.a(c0698q0, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(final C0698q0[] c0698q0Arr, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        InterfaceC0688l0 interfaceC0688l0C0;
        boolean z10;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1390796515);
        androidx.compose.foundation.text2.input.internal.k kVar = c0691n.w;
        InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
        c0691n.Q(HttpStatusCodesKt.HTTP_CREATED, f10678b);
        if (c0691n.f10797O) {
            interfaceC0688l0C0 = c0691n.c0(interfaceC0688l0M, W(c0698q0Arr, interfaceC0688l0M, androidx.compose.runtime.internal.f.f10763f));
            c0691n.f10791I = true;
        } else {
            y0 y0Var = c0691n.f10788F;
            Object objG = y0Var.g(y0Var.f10999g, 0);
            kotlin.jvm.internal.h.e(objG, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0688l0 interfaceC0688l0 = (InterfaceC0688l0) objG;
            y0 y0Var2 = c0691n.f10788F;
            Object objG2 = y0Var2.g(y0Var2.f10999g, 1);
            kotlin.jvm.internal.h.e(objG2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0688l0 interfaceC0688l1 = (InterfaceC0688l0) objG2;
            androidx.compose.runtime.internal.f fVarW = W(c0698q0Arr, interfaceC0688l0M, interfaceC0688l1);
            if (!c0691n.z() || c0691n.x || !interfaceC0688l1.equals(fVarW)) {
                interfaceC0688l0C0 = c0691n.c0(interfaceC0688l0M, fVarW);
                if (c0691n.x || !kotlin.jvm.internal.h.b(interfaceC0688l0C0, interfaceC0688l0)) {
                    z10 = true;
                }
                if (z10 && !c0691n.f10797O) {
                    c0691n.H(interfaceC0688l0C0);
                }
                kVar.d(c0691n.f10817v ? 1 : 0);
                c0691n.f10817v = z10;
                c0691n.f10792J = interfaceC0688l0C0;
                c0691n.O(HttpStatusCodesKt.HTTP_ACCEPTED, 0, c, interfaceC0688l0C0);
                d1.x((i3 >> 3) & 14, function2, c0691n, false, false);
                c0691n.f10817v = kVar.c() != 0;
                c0691n.f10792J = null;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                            C0698q0[] c0698q0Arr2 = c0698q0Arr;
                            C0663c.b((C0698q0[]) Arrays.copyOf(c0698q0Arr2, c0698q0Arr2.length), function2, interfaceC0683j2, C0663c.V(i3 | 1));
                        }
                    };
                }
            }
            c0691n.k = c0691n.f10788F.l() + c0691n.k;
            interfaceC0688l0C0 = interfaceC0688l0;
        }
        z10 = false;
        if (z10) {
            c0691n.H(interfaceC0688l0C0);
        }
        kVar.d(c0691n.f10817v ? 1 : 0);
        c0691n.f10817v = z10;
        c0691n.f10792J = interfaceC0688l0C0;
        c0691n.O(HttpStatusCodesKt.HTTP_ACCEPTED, 0, c, interfaceC0688l0C0);
        d1.x((i3 >> 3) & 14, function2, c0691n, false, false);
        c0691n.f10817v = kVar.c() != 0;
        c0691n.f10792J = null;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                    C0698q0[] c0698q0Arr2 = c0698q0Arr;
                    C0663c.b((C0698q0[]) Arrays.copyOf(c0698q0Arr2, c0698q0Arr2.length), function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void c(Object obj, Object obj2, Function1 function1, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        boolean zF = c0691n.f(obj) | c0691n.f(obj2);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new E(function1);
            c0691n.d0(objJ);
        }
    }

    public static final void d(Object obj, Function1 function1, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        boolean zF = c0691n.f(obj);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new E(function1);
            c0691n.d0(objJ);
        }
    }

    public static final void e(InterfaceC0683j interfaceC0683j, Object obj, Function2 function2) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        kotlin.coroutines.h hVarH = c0691n.f10800b.h();
        boolean zF = c0691n.f(obj);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new Q(hVarH, function2);
            c0691n.d0(objJ);
        }
    }

    public static final void f(Object obj, Object obj2, Function2 function2, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        kotlin.coroutines.h hVarH = c0691n.f10800b.h();
        boolean zF = c0691n.f(obj) | c0691n.f(obj2);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new Q(hVarH, function2);
            c0691n.d0(objJ);
        }
    }

    public static final void g(p051dc.a aVar, InterfaceC0683j interfaceC0683j) {
        androidx.compose.runtime.changelist.E e10 = ((C0691n) interfaceC0683j).f10794L.f10700b.f10698a;
        androidx.compose.runtime.changelist.v vVar = androidx.compose.runtime.changelist.v.c;
        int i3 = vVar.f10687b;
        e10.j(vVar);
        p058e3.a.C(e10, 0, aVar);
        int i10 = e10.f10696g;
        int i11 = vVar.f10686a;
        if (i10 == androidx.compose.runtime.changelist.E.b(e10, i11) && e10.f10697h == androidx.compose.runtime.changelist.E.b(e10, i3)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (((1 << i13) & e10.f10696g) != 0) {
                if (i12 > 0) {
                    sb2.append(", ");
                }
                sb2.append(vVar.b(i13));
                i12++;
            }
        }
        String string = sb2.toString();
        StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
        int i14 = 0;
        for (int i15 = 0; i15 < i3; i15++) {
            if (((1 << i15) & e10.f10697h) != 0) {
                if (i12 > 0) {
                    sbX.append(", ");
                }
                sbX.append(vVar.c(i15));
                i14++;
            }
        }
        String string2 = sbX.toString();
        kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(vVar);
        sb3.append(". Not all arguments were provided. Missing ");
        androidx.compose.foundation.text.o.z(i12, " int arguments (", string, ") and ", sb3);
        androidx.compose.foundation.text.o.D(i14, " object arguments (", string2, ").", sb3);
        throw null;
    }

    public static final boolean h(int i3, int[] iArr) {
        return (iArr[(i3 * 5) + 1] & 67108864) != 0;
    }

    public static final int i(int i3, int[] iArr) {
        return iArr[(i3 * 5) + 4];
    }

    public static final int j(int i3, int[] iArr) {
        return iArr[(i3 * 5) + 3];
    }

    public static final boolean k(int i3, int[] iArr) {
        return (iArr[(i3 * 5) + 1] & ClientDefaults.MAX_MSG_SIZE) != 0;
    }

    public static final boolean l(int i3, int[] iArr) {
        return (iArr[(i3 * 5) + 1] & 536870912) != 0;
    }

    public static final boolean m(int i3, int[] iArr) {
        return (iArr[(i3 * 5) + 1] & Pow2.MAX_POW2) != 0;
    }

    public static final int n(ArrayList arrayList, int i3, int i10) {
        int iQ = Q(arrayList, i3, i10);
        return iQ >= 0 ? iQ : -(iQ + 1);
    }

    public static final int o(int i3, int[] iArr) {
        return iArr[(i3 * 5) + 1] & 67108863;
    }

    public static final int p(int i3, int[] iArr) {
        return iArr[(i3 * 5) + 2];
    }

    public static final void q(ArrayList arrayList, int i3, int i10) {
        int iB = B(i3, arrayList);
        if (iB < 0) {
            iB = -(iB + 1);
        }
        while (iB < arrayList.size() && ((M) arrayList.get(iB)).f10647b < i10) {
            arrayList.remove(iB);
        }
    }

    public static final int r(int i3, int[] iArr) {
        int i10 = i3 * 5;
        int i11 = iArr[i10 + 4];
        int i12 = 1;
        switch (iArr[i10 + 1] >> 28) {
            case 0:
                i12 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        return i12 + i11;
    }

    public static final void s(int i3, int i10, int[] iArr) {
        P(i10 >= 0);
        iArr[(i3 * 5) + 3] = i10;
    }

    public static final void t(int i3, int i10, int[] iArr) {
        P(i10 >= 0 && i10 < 67108863);
        int i11 = (i3 * 5) + 1;
        iArr[i11] = i10 | (iArr[i11] & (-67108864));
    }

    public static final void u(String str) {
        throw new ComposeRuntimeError(androidx.compose.foundation.text.o.C("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void v(String str) {
        throw new ComposeRuntimeError(androidx.compose.foundation.text.o.C("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final kotlinx.coroutines.internal.e w(EmptyCoroutineContext emptyCoroutineContext, InterfaceC0683j interfaceC0683j) {
        C2134x c2134x = C2134x.f35418b;
        if (emptyCoroutineContext.get(c2134x) == null) {
            kotlin.coroutines.h hVarH = ((C0691n) interfaceC0683j).f10800b.h();
            return kotlinx.coroutines.D.c(hVarH.plus(new kotlinx.coroutines.i0((InterfaceC2117g0) hVarH.get(c2134x))).plus(emptyCoroutineContext));
        }
        kotlinx.coroutines.i0 i0VarD = kotlinx.coroutines.D.d();
        i0VarD.Y(new C2130t(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"), false));
        return kotlinx.coroutines.D.c(i0VarD);
    }

    public static final void x(B0 b10, r rVar) {
        int i3;
        int iC;
        int iO;
        int i10 = b10.f10620s;
        int i11 = b10.f10621t;
        while (i10 < i11) {
            Object objW = b10.w(i10);
            if (objW instanceof InterfaceC0679h) {
                rVar.d(b10.o() - b10.D(b10.p(i10), b10.f10606b), (InterfaceC0679h) objW, -1, -1);
            }
            int iD = b10.D(b10.p(i10), b10.f10606b);
            int i12 = i10 + 1;
            int iF = b10.f(b10.p(i12), b10.f10606b);
            int i13 = iD;
            while (i13 < iF) {
                int i14 = i13 - iD;
                Object obj = b10.c[b10.g(i13)];
                boolean z10 = obj instanceof v0;
                T t3 = C0681i.f10754a;
                if (z10) {
                    v0 v0Var = (v0) obj;
                    InterfaceC0710u0 interfaceC0710u0 = v0Var.f10988a;
                    if (interfaceC0710u0 instanceof C0685k) {
                        i3 = i11;
                    } else {
                        int iG = b10.g(b10.E(i10, i14));
                        Object[] objArr = b10.c;
                        i3 = i11;
                        Object obj2 = objArr[iG];
                        objArr[iG] = t3;
                        if (obj != obj2) {
                            u("Slot table is out of sync");
                            throw null;
                        }
                        int iO2 = b10.o() - i14;
                        C0661b c0661b = v0Var.f10989b;
                        if (c0661b == null || !c0661b.a()) {
                            iC = -1;
                            iO = -1;
                        } else {
                            iC = b10.c(c0661b);
                            iO = b10.o() - b10.f(b10.p(b10.q(iC) + iC), b10.f10606b);
                        }
                        rVar.d(iO2, interfaceC0710u0, iC, iO);
                    }
                } else {
                    i3 = i11;
                    if (obj instanceof C0699r0) {
                        int iG2 = b10.g(b10.E(i10, i14));
                        Object[] objArr2 = b10.c;
                        Object obj3 = objArr2[iG2];
                        objArr2[iG2] = t3;
                        if (obj != obj3) {
                            u("Slot table is out of sync");
                            throw null;
                        }
                        ((C0699r0) obj).d();
                    } else {
                        continue;
                    }
                }
                i13++;
                i11 = i3;
            }
            i10 = i12;
        }
    }

    public static final androidx.compose.runtime.collection.d y() {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = M0.f10649b;
        androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) cVar.get();
        if (dVar != null) {
            return dVar;
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new C0689m[0]);
        cVar.w(dVar2);
        return dVar2;
    }

    public static final D z(L0 l3, p051dc.a aVar) {
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = M0.f10648a;
        return new D(l3, aVar);
    }
}
