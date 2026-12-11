package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.R0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.S;
import androidx.compose.ui.layout.b0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.platform.N;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3, kotlin.jvm.internal.Lambda] */
    public static final void c(final p051dc.a aVar, final androidx.compose.ui.p pVar, final D d10, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2002163445);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.h(aVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 48;
        } else if ((i3 & 112) == 0) {
            i11 |= c0691n.f(pVar) ? 32 : 16;
        }
        int i13 = i10 & 4;
        if (i13 != 0) {
            i11 |= 384;
        } else if ((i3 & 896) == 0) {
            i11 |= c0691n.f(d10) ? 256 : 128;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 7168) == 0) {
            i11 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i11 & 5851) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            if (i13 != 0) {
                d10 = null;
            }
            final InterfaceC0662b0 interfaceC0662b0N = C0663c.N(aVar, c0691n);
            f(androidx.compose.runtime.internal.b.b(c0691n, -1488997347, new p051dc.o() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((androidx.compose.runtime.saveable.c) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.runtime.saveable.c cVar, InterfaceC0683j interfaceC0683j2, int i14) {
                    final Q0 q3 = interfaceC0662b0N;
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-492369756);
                    Object objJ = c0691n2.J();
                    T t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = new s(cVar, new p051dc.a() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3$itemContentFactory$1$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final u invoke() {
                                return (u) ((p051dc.a) q3.getValue()).invoke();
                            }
                        });
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    final s sVar = (s) objJ;
                    c0691n2.U(-492369756);
                    Object objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        objJ2 = new b0(new X1.b(sVar));
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    b0 b0Var = (b0) objJ2;
                    D d11 = d10;
                    c0691n2.U(-1523807258);
                    if (d11 != null) {
                        t.e(d10, sVar, b0Var, c0691n2, 576);
                    }
                    c0691n2.q(false);
                    androidx.compose.ui.p pVar2 = pVar;
                    final Function2 function3 = function2;
                    c0691n2.U(511388516);
                    boolean zF = c0691n2.f(sVar) | c0691n2.f(function3);
                    Object objJ3 = c0691n2.J();
                    if (zF || objJ3 == t3) {
                        objJ3 = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m108invoke0kLqBqw((c0) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final androidx.compose.ui.layout.I m108invoke0kLqBqw(c0 c0Var, long j) {
                                return (androidx.compose.ui.layout.I) function3.invoke(new y(sVar, c0Var), new T.a(j));
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    AbstractC0760q.c(b0Var, pVar2, (Function2) objJ3, c0691n2, 8, 0);
                }
            }), c0691n, 6);
        }
        final androidx.compose.ui.p pVar2 = pVar;
        final D d11 = d10;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    t.c(aVar, pVar2, d11, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void d(final Object obj, final int i3, final B b10, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2079116560);
        c0691n.U(511388516);
        boolean zF = c0691n.f(obj) | c0691n.f(b10);
        Object objJ = c0691n.J();
        T t3 = C0681i.f10754a;
        if (zF || objJ == t3) {
            objJ = new A(obj, b10);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final A a2 = (A) objJ;
        C0676f0 c0676f0 = a2.c;
        C0682i0 c0682i0 = a2.f8917e;
        C0682i0 c0682i1 = a2.f8918f;
        c0676f0.l(i3);
        androidx.compose.runtime.H h10 = androidx.compose.ui.layout.T.f11482a;
        S s10 = (S) c0691n.k(h10);
        A a10 = null;
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                if (s10 != ((S) c0682i1.getValue())) {
                    c0682i1.setValue(s10);
                    if (a2.f8916d.k() > 0) {
                        A a11 = (A) c0682i0.getValue();
                        if (a11 != null) {
                            a11.b();
                        }
                        if (s10 != null) {
                            a10 = (A) s10;
                            a10.a();
                        }
                        c0682i0.setValue(a10);
                    }
                }
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
                c0691n.U(-913235405);
                boolean zF2 = c0691n.f(a2);
                Object objJ2 = c0691n.J();
                if (zF2 || objJ2 == t3) {
                    objJ2 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                            return new androidx.activity.compose.c(a2, 5);
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                C0663c.d(a2, (Function1) objJ2, c0691n);
                C0663c.a(h10.b(a2), function2, c0691n, ((i10 >> 6) & 112) | 8);
                C0699r0 c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                            t.d(obj, i3, b10, function2, interfaceC0683j2, C0663c.V(i10 | 1));
                        }
                    };
                }
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }

    public static final void e(final D d10, final s sVar, final b0 b0Var, InterfaceC0683j interfaceC0683j, final int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1113453182);
        View view = (View) c0691n.k(N.f11855f);
        c0691n.U(1618982084);
        boolean zF = c0691n.f(b0Var) | c0691n.f(d10) | c0691n.f(view);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            c0691n.d0(new F(d10, b0Var, sVar, view));
        }
        c0691n.q(false);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher_androidKt$LazyLayoutPrefetcher$2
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
                    t.e(d10, sVar, b0Var, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$LazySaveableStateHolderProvider$1, kotlin.jvm.internal.Lambda] */
    public static final void f(final p051dc.o oVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(674185128);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.h(oVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 11) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            R0 r3 = androidx.compose.runtime.saveable.i.f10892a;
            final androidx.compose.runtime.saveable.g gVar = (androidx.compose.runtime.saveable.g) c0691n.k(r3);
            LazySaveableStateHolder$Companion$saver$1 lazySaveableStateHolder$Companion$saver$1 = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$1
                @Override // kotlin.jvm.functions.Function2
                public final Map<String, List<Object>> invoke(androidx.compose.runtime.saveable.l lVar, H h10) {
                    androidx.compose.runtime.saveable.c cVar = (androidx.compose.runtime.saveable.c) h10.f8933b.getValue();
                    if (cVar != null) {
                        Iterator it = h10.c.iterator();
                        while (it.hasNext()) {
                            cVar.a(it.next());
                        }
                    }
                    Map<String, List<Object>> mapA = h10.f8932a.a();
                    if (mapA.isEmpty()) {
                        return null;
                    }
                    return mapA;
                }
            };
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final H invoke(Map<String, ? extends List<? extends Object>> map) {
                    return new H(gVar, map);
                }
            };
            X1.b bVar = androidx.compose.runtime.saveable.k.f10893a;
            final H h10 = (H) androidx.compose.runtime.saveable.a.d(new Object[]{gVar}, new X1.b(15, lazySaveableStateHolder$Companion$saver$1, function1), new p051dc.a() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$LazySaveableStateHolderProvider$holder$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final H invoke() {
                    return new H(gVar, kotlin.collections.E.J());
                }
            }, c0691n, 72, 4);
            C0663c.a(r3.b(h10), androidx.compose.runtime.internal.b.b(c0691n, 1863926504, new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$LazySaveableStateHolderProvider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) throws Throwable {
                    if ((i11 & 11) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    H h11 = h10;
                    h11.f8933b.setValue(androidx.compose.runtime.saveable.a.e(interfaceC0683j2));
                    oVar.invoke(h10, interfaceC0683j2, 8);
                }
            }), c0691n, 56);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$LazySaveableStateHolderProvider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    t.f(oVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt$SkippableItem$1, kotlin.jvm.internal.Lambda] */
    public static final void g(final u uVar, final Object obj, final int i3, final Object obj2, InterfaceC0683j interfaceC0683j, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1439843069);
        if ((i10 & 14) == 0) {
            i11 = (c0691n.f(uVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= c0691n.f(obj) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i11 |= c0691n.d(i3) ? 256 : 128;
        }
        if ((i10 & 7168) == 0) {
            i11 |= c0691n.f(obj2) ? 2048 : 1024;
        }
        if ((i11 & 5851) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            ((androidx.compose.runtime.saveable.c) obj).b(obj2, androidx.compose.runtime.internal.b.b(c0691n, 980966366, new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt$SkippableItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    if ((i12 & 11) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    uVar.e(i3, obj2, interfaceC0683j2, 64);
                }
            }), c0691n, 568);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt$SkippableItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    t.g(uVar, obj, i3, obj2, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }

    public static final int h(int i3, androidx.compose.runtime.collection.d dVar) {
        int i10 = dVar.c - 1;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = ((i10 - i11) / 2) + i11;
            Object[] objArr = dVar.f10719a;
            int i13 = ((C0482e) objArr[i12]).f8940a;
            if (i13 != i3) {
                if (i13 < i3) {
                    i11 = i12 + 1;
                    if (i3 < ((C0482e) objArr[i11]).f8940a) {
                    }
                } else {
                    i10 = i12 - 1;
                }
            }
            return i12;
        }
        return i11;
    }

    public static final List i(u uVar, B b10, k kVar) {
        p119ic.i iVar;
        androidx.compose.runtime.collection.d dVar = kVar.f8948a;
        if (!dVar.k() && b10.f8919a.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        if (!dVar.k()) {
            iVar = p119ic.i.f31158d;
        } else {
            if (dVar.j()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = dVar.f10719a;
            int i3 = ((j) objArr[0]).f8946a;
            int i10 = dVar.c;
            if (i10 > 0) {
                int i11 = 0;
                do {
                    int i12 = ((j) objArr[i11]).f8946a;
                    if (i12 < i3) {
                        i3 = i12;
                    }
                    i11++;
                } while (i11 < i10);
            }
            if (i3 < 0) {
                throw new IllegalArgumentException("negative minIndex");
            }
            if (dVar.j()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = dVar.f10719a;
            int i13 = ((j) objArr2[0]).f8947b;
            int i14 = dVar.c;
            if (i14 > 0) {
                int i15 = 0;
                do {
                    int i16 = ((j) objArr2[i15]).f8947b;
                    if (i16 > i13) {
                        i13 = i16;
                    }
                    i15++;
                } while (i15 < i14);
            }
            iVar = new p119ic.i(i3, Math.min(i13, uVar.a() - 1), 1);
        }
        int size = b10.f8919a.size();
        for (int i17 = 0; i17 < size; i17++) {
            A a2 = (A) b10.get(i17);
            int iK = k(uVar, a2.c.k(), a2.f8914a);
            int i18 = iVar.f31153a;
            if ((iK > iVar.f31154b || i18 > iK) && iK >= 0 && iK < uVar.a()) {
                arrayList.add(Integer.valueOf(iK));
            }
        }
        int i19 = iVar.f31153a;
        int i20 = iVar.f31154b;
        if (i19 <= i20) {
            while (true) {
                arrayList.add(Integer.valueOf(i19));
                if (i19 == i20) {
                    break;
                }
                i19++;
            }
        }
        return arrayList;
    }

    public static InterfaceC0662b0 j() {
        return C0663c.J(kotlin.m.f33901a, T.c);
    }

    public static final int k(u uVar, int i3, Object obj) {
        int iB;
        return (obj == null || uVar.a() == 0 || (i3 < uVar.a() && obj.equals(uVar.d(i3))) || (iB = uVar.b(obj)) == -1) ? i3 : iB;
    }

    public static final androidx.compose.ui.p o(androidx.compose.ui.p pVar, p pVar2, k kVar, boolean z10, LayoutDirection layoutDirection, Orientation orientation, boolean z11, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1331498025);
        if (z11) {
            Object[] objArr = {pVar2, kVar, Boolean.valueOf(z10), layoutDirection, orientation};
            c0691n.U(-568225417);
            boolean zF = false;
            for (int i3 = 0; i3 < 5; i3++) {
                zF |= c0691n.f(objArr[i3]);
            }
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                o oVar = new o(pVar2, kVar, z10, layoutDirection, orientation);
                c0691n.d0(oVar);
                objJ = oVar;
            }
            c0691n.q(false);
            pVar = pVar.f0((androidx.compose.ui.p) objJ);
        }
        c0691n.q(false);
        return pVar;
    }

    public static final androidx.compose.ui.p p(androidx.compose.ui.p pVar, final kotlin.reflect.t tVar, final G g3, Orientation orientation, boolean z10, boolean z11, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1070136913);
        c0691n.U(773894976);
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
        }
        c0691n.q(false);
        final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
        c0691n.q(false);
        Object[] objArr = {tVar, g3, orientation, Boolean.valueOf(z10)};
        c0691n.U(-568225417);
        boolean zF = false;
        for (int i3 = 0; i3 < 4; i3++) {
            zF |= c0691n.f(objArr[i3]);
        }
        Object objJ2 = c0691n.J();
        if (zF || objJ2 == t3) {
            final boolean z12 = orientation == Orientation.Vertical;
            final Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$indexForKeyMapping$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Integer invoke(Object obj) {
                    u uVar = (u) tVar.invoke();
                    int iA = uVar.a();
                    int i10 = 0;
                    while (i10 < iA) {
                        if (uVar.d(i10).equals(obj)) {
                            return Integer.valueOf(i10);
                        }
                        i10++;
                    }
                    i10 = -1;
                    return Integer.valueOf(i10);
                }
            };
            final androidx.compose.ui.semantics.i iVar = new androidx.compose.ui.semantics.i(new p051dc.a() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$accessibilityScrollState$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Float invoke() {
                    G g10 = g3;
                    return Float.valueOf((g10.e() * 500) + g10.d());
                }
            }, new p051dc.a() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$accessibilityScrollState$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Float invoke() {
                    float fE;
                    G g10 = g3;
                    if (g10.a()) {
                        fE = (g10.e() * 500) + g10.d() + 100;
                    } else {
                        fE = (g10.e() * 500) + g10.d();
                    }
                    return Float.valueOf(fE);
                }
            }, z11);
            final Function2 function2 = z10 ? new Function2() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1

                /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                @Wb.c(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollByAction$1$1", f = "LazyLayoutSemantics.kt", l = {83}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                    final /* synthetic */ float $delta;
                    final /* synthetic */ G $state;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(G g3, float f10, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$state = g3;
                        this.$delta = f10;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$state, this.$delta, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = this.label;
                        if (i3 == 0) {
                            kotlin.f.b(obj);
                            G g3 = this.$state;
                            float f10 = this.$delta;
                            this.label = 1;
                            if (g3.c(f10, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.f.b(obj);
                        }
                        return kotlin.m.f33901a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                        return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                }

                public final Boolean invoke(float f10, float f11) {
                    if (z12) {
                        f10 = f11;
                    }
                    kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(g3, f10, null), 3);
                    return Boolean.TRUE;
                }
            } : null;
            final Function1 function3 = z10 ? new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1

                /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                @Wb.c(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$scrollToIndexAction$1$2", f = "LazyLayoutSemantics.kt", l = {100}, m = "invokeSuspend")
                public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
                    final /* synthetic */ int $index;
                    final /* synthetic */ G $state;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(G g3, int i3, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$state = g3;
                        this.$index = i3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(this.$state, this.$index, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = this.label;
                        if (i3 == 0) {
                            kotlin.f.b(obj);
                            G g3 = this.$state;
                            int i10 = this.$index;
                            this.label = 1;
                            if (g3.b(i10, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.f.b(obj);
                        }
                        return kotlin.m.f33901a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                        return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }

                public final Boolean invoke(int i10) {
                    u uVar = (u) tVar.invoke();
                    if (i10 >= 0 && i10 < uVar.a()) {
                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass2(g3, i10, null), 3);
                        return Boolean.TRUE;
                    }
                    StringBuilder sbP = D0.c.p(i10, "Can't scroll to index ", ", it is out of bounds [0, ");
                    sbP.append(uVar.a());
                    sbP.append(')');
                    throw new IllegalArgumentException(sbP.toString().toString());
                }
            } : null;
            final androidx.compose.ui.semantics.b bVarF = g3.f();
            objJ2 = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt$lazyLayoutSemantics$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.s(vVar);
                    androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                    kVar.d(androidx.compose.ui.semantics.r.f12141E, function1);
                    if (z12) {
                        androidx.compose.ui.semantics.t.t(vVar, iVar);
                    } else {
                        androidx.compose.ui.semantics.i iVar2 = iVar;
                        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12153o;
                        kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[8];
                        uVar.a(vVar, iVar2);
                    }
                    Function2 function4 = function2;
                    if (function4 != null) {
                        kVar.d(androidx.compose.ui.semantics.j.f12108d, new androidx.compose.ui.semantics.a(null, function4));
                    }
                    Function1 function5 = function3;
                    if (function5 != null) {
                        kVar.d(androidx.compose.ui.semantics.j.f12109e, new androidx.compose.ui.semantics.a(null, function5));
                    }
                    androidx.compose.ui.semantics.b bVar = bVarF;
                    androidx.compose.ui.semantics.u uVar2 = androidx.compose.ui.semantics.r.f12146f;
                    kotlin.reflect.y yVar2 = androidx.compose.ui.semantics.t.f12164a[18];
                    uVar2.a(vVar, bVar);
                }
            });
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        androidx.compose.ui.p pVarF0 = pVar.f0((androidx.compose.ui.p) objJ2);
        c0691n.q(false);
        return pVarF0;
    }

    public Object l(int i3) {
        C0482e c0482eI = m().i(i3);
        return c0482eI.c.getType().invoke(Integer.valueOf(i3 - c0482eI.f8940a));
    }

    public abstract B5.b m();

    public Object n(int i3) {
        Object objInvoke;
        C0482e c0482eI = m().i(i3);
        int i10 = i3 - c0482eI.f8940a;
        Function1 key = c0482eI.c.getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(i10))) == null) ? new C0480c(i3) : objInvoke;
    }
}
