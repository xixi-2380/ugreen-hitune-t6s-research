package androidx.compose.foundation.pager;

import Y0.v;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.AbstractC0532w;
import androidx.compose.foundation.d0;
import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.W;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.C0458i;
import androidx.compose.foundation.layout.U;
import androidx.compose.foundation.lazy.layout.G;
import androidx.compose.foundation.lazy.layout.I;
import androidx.compose.foundation.lazy.layout.x;
import androidx.compose.foundation.lazy.layout.y;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.D;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.R0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.t;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final void a(final androidx.compose.ui.p pVar, final o oVar, final U u3, final boolean z10, final Orientation orientation, final androidx.compose.foundation.gestures.snapping.c cVar, final boolean z11, int i3, float f10, final f fVar, final androidx.compose.ui.input.nestedscroll.a aVar, final Function1 function1, final androidx.compose.ui.c cVar2, final androidx.compose.ui.d dVar, final p051dc.p pVar2, InterfaceC0683j interfaceC0683j, final int i10, final int i11, final int i12) {
        boolean z12;
        Orientation orientation2;
        o oVar2;
        final float f11;
        t tVar;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-301644943);
        final int i13 = (i12 & 128) != 0 ? 0 : i3;
        float f12 = (i12 & 256) != 0 ? 0 : f10;
        if (i13 < 0) {
            throw new IllegalArgumentException(B.b(i13, "beyondBoundsPageCount should be greater than or equal to 0, you selected ").toString());
        }
        d0 d0VarN = AbstractC0424e.n(c0691n);
        c0691n.U(-735094232);
        boolean zF = c0691n.f(oVar);
        Object objJ = c0691n.J();
        T t3 = C0681i.f10754a;
        if (zF || objJ == t3) {
            objJ = new p051dc.a() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$pagerItemProvider$1$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Integer invoke() {
                    return Integer.valueOf(oVar.j());
                }
            };
            c0691n.d0(objJ);
        }
        final p051dc.a aVar2 = (p051dc.a) objJ;
        c0691n.q(false);
        c0691n.U(-1372505274);
        final InterfaceC0662b0 interfaceC0662b0N = C0663c.N(pVar2, c0691n);
        final InterfaceC0662b0 interfaceC0662b0N2 = C0663c.N(function1, c0691n);
        Object[] objArr = {oVar, interfaceC0662b0N, interfaceC0662b0N2, aVar2};
        c0691n.U(-568225417);
        boolean zF2 = false;
        for (int i14 = 0; i14 < 4; i14++) {
            zF2 |= c0691n.f(objArr[i14]);
        }
        Object objJ2 = c0691n.J();
        if (zF2 || objJ2 == t3) {
            T t8 = T.f10669d;
            final D dZ = C0663c.z(t8, new p051dc.a() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$intervalContentState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final k invoke() {
                    return new k((p051dc.p) interfaceC0662b0N.getValue(), (Function1) interfaceC0662b0N2.getValue(), ((Number) aVar2.invoke()).intValue());
                }
            });
            final D dZ2 = C0663c.z(t8, new p051dc.a() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$itemProviderState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final l invoke() {
                    k kVar = (k) dZ.getValue();
                    return new l(oVar, kVar, new I((p119ic.i) ((z) oVar.f9129e.f3958f).getValue(), kVar));
                }
            });
            objJ2 = new PropertyReference0Impl(dZ2) { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0
                public Object get() {
                    return ((Q0) this.receiver).getValue();
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        final t tVar2 = (t) objJ2;
        c0691n.q(false);
        final v vVar = r.f9150d;
        c0691n.U(-735093678);
        boolean zF3 = c0691n.f(oVar);
        Object objJ3 = c0691n.J();
        if (zF3 || objJ3 == t3) {
            objJ3 = new p051dc.a() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$measurePolicy$1$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Integer invoke() {
                    return Integer.valueOf(oVar.j());
                }
            };
            c0691n.d0(objJ3);
        }
        final p051dc.a aVar3 = (p051dc.a) objJ3;
        c0691n.q(false);
        c0691n.U(-1615726010);
        Object[] objArr2 = {oVar, u3, Boolean.valueOf(z10), orientation, cVar2, dVar, new T.e(f12), fVar, vVar, aVar3};
        c0691n.U(-568225417);
        boolean zF4 = false;
        for (int i15 = 0; i15 < 10; i15++) {
            zF4 |= c0691n.f(objArr2[i15]);
        }
        Object objJ4 = c0691n.J();
        if (zF4 || objJ4 == t3) {
            final float f13 = f12;
            z12 = false;
            objJ4 = new Function2() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m112invoke0kLqBqw((x) obj, ((T.a) obj2).f4778a);
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final m m112invoke0kLqBqw(final x xVar, final long j) {
                    int iL;
                    int iL2;
                    int i16;
                    long jK;
                    int i17;
                    final long j2;
                    int i18;
                    int i19;
                    int i20;
                    int i21;
                    int i22;
                    int i23;
                    l lVar;
                    List arrayList;
                    kotlin.collections.o oVar3;
                    int i24;
                    int i25;
                    final ArrayList arrayList2;
                    ArrayList arrayList3;
                    Object obj;
                    m mVar;
                    int i26;
                    int i27;
                    Orientation orientation3 = orientation;
                    Orientation orientation4 = Orientation.Vertical;
                    boolean z13 = orientation3 == orientation4;
                    AbstractC0446i.d(j, z13 ? orientation4 : Orientation.Horizontal);
                    if (z13) {
                        y yVar = (y) xVar;
                        iL = yVar.f8965b.L(u3.b(yVar.f8965b.getLayoutDirection()));
                    } else {
                        y yVar2 = (y) xVar;
                        iL = yVar2.f8965b.L(AbstractC0451b.h(u3, yVar2.f8965b.getLayoutDirection()));
                    }
                    if (z13) {
                        y yVar3 = (y) xVar;
                        iL2 = yVar3.f8965b.L(u3.c(yVar3.f8965b.getLayoutDirection()));
                    } else {
                        y yVar4 = (y) xVar;
                        iL2 = yVar4.f8965b.L(AbstractC0451b.g(u3, yVar4.f8965b.getLayoutDirection()));
                    }
                    y yVar5 = (y) xVar;
                    int iL3 = yVar5.f8965b.L(u3.d());
                    float fA = u3.a();
                    c0 c0Var = yVar5.f8965b;
                    int iL4 = c0Var.L(fA);
                    final int i28 = iL3 + iL4;
                    int i29 = iL2;
                    final int i30 = iL + i29;
                    int i31 = z13 ? i28 : i30;
                    if (z13 && !z10) {
                        i16 = iL3;
                    } else if (z13 && z10) {
                        i16 = iL4;
                    } else {
                        i16 = (z13 || z10) ? i29 : iL;
                    }
                    int i32 = i31 - i16;
                    long jM = kotlin.reflect.full.a.M(-i30, -i28, j);
                    oVar.f9139q = xVar;
                    int iL5 = c0Var.L(f13);
                    final int iH = z13 ? T.a.h(j) - i28 : T.a.i(j) - i30;
                    if (!z10 || iH > 0) {
                        jK = ve.a.k(iL, iL3);
                    } else {
                        if (!z13) {
                            iL += iH;
                        }
                        if (z13) {
                            iL3 += iH;
                        }
                        jK = ve.a.k(iL, iL3);
                    }
                    ((e) fVar).getClass();
                    oVar.f9146z = kotlin.reflect.full.a.b(orientation == orientation4 ? T.a.i(jM) : iH, orientation != orientation4 ? T.a.h(jM) : iH, 5);
                    l lVar2 = (l) tVar2.invoke();
                    int i33 = iH + iL5;
                    o oVar4 = oVar;
                    androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
                    try {
                        androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
                        try {
                            int iK = ((C0676f0) oVar4.f9129e.c).k();
                            Oe.b bVar = oVar4.f9129e;
                            int iK2 = androidx.compose.foundation.lazy.layout.t.k(lVar2, iK, bVar.f3957e);
                            if (iK != iK2) {
                                ((C0676f0) bVar.c).l(iK2);
                                ((z) bVar.f3958f).b(iK);
                            }
                            int iB = b.b(oVar4, i33);
                            androidx.compose.runtime.snapshots.g.p(gVarJ);
                            gVarH.c();
                            o oVar5 = oVar;
                            List listI = androidx.compose.foundation.lazy.layout.t.i(lVar2, oVar5.f9122A, oVar5.f9144v);
                            int iIntValue = ((Number) aVar3.invoke()).intValue();
                            final InterfaceC0662b0 interfaceC0662b0 = oVar.f9123B;
                            final Orientation orientation5 = orientation;
                            final androidx.compose.ui.d dVar2 = dVar;
                            int i34 = iB;
                            final androidx.compose.ui.c cVar3 = cVar2;
                            final boolean z14 = z10;
                            int i35 = i13;
                            androidx.compose.foundation.gestures.snapping.e eVar = vVar;
                            int i36 = iK2;
                            p051dc.o oVar6 = new p051dc.o() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // p051dc.o
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return invoke(((Number) obj2).intValue(), ((Number) obj3).intValue(), (Function1) obj4);
                                }

                                public final androidx.compose.ui.layout.I invoke(int i37, int i38, Function1 function2) {
                                    x xVar2 = xVar;
                                    return ((y) xVar2).f8965b.S(kotlin.reflect.full.a.n(i37 + i30, j), kotlin.reflect.full.a.m(i38 + i28, j), E.J(), function2);
                                }
                            };
                            if (i16 < 0) {
                                throw new IllegalArgumentException("negative beforeContentPadding");
                            }
                            if (i32 < 0) {
                                throw new IllegalArgumentException("negative afterContentPadding");
                            }
                            int i37 = i33 < 0 ? 0 : i33;
                            if (iIntValue <= 0) {
                                mVar = new m(EmptyList.INSTANCE, iH, iL5, i32, orientation5, -i16, iH + i32, i35, null, null, CropImageView.DEFAULT_ASPECT_RATIO, 0, false, (androidx.compose.ui.layout.I) oVar6.invoke(Integer.valueOf(T.a.k(jM)), Integer.valueOf(T.a.j(jM)), new Function1() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$4
                                    public final void invoke(androidx.compose.ui.layout.U u5) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke((androidx.compose.ui.layout.U) obj2);
                                        return kotlin.m.f33901a;
                                    }
                                }), false);
                            } else {
                                long jB = kotlin.reflect.full.a.b(orientation5 == orientation4 ? T.a.i(jM) : iH, orientation5 != orientation4 ? T.a.h(jM) : iH, 5);
                                while (i36 > 0 && i34 > 0) {
                                    i36--;
                                    i34 -= i37;
                                }
                                int i38 = i34 * (-1);
                                if (i36 >= iIntValue) {
                                    i36 = iIntValue - 1;
                                    i38 = 0;
                                }
                                kotlin.collections.o oVar7 = new kotlin.collections.o();
                                int i39 = -i16;
                                androidx.compose.foundation.gestures.snapping.e eVar2 = eVar;
                                int i40 = i39 + (iL5 < 0 ? iL5 : 0);
                                int i41 = i16;
                                int i42 = i38 + i40;
                                int iMax = 0;
                                while (i42 < 0 && i36 > 0) {
                                    int i43 = i36 - 1;
                                    int i44 = i37;
                                    long j3 = jB;
                                    int i45 = i42;
                                    kotlin.collections.o oVar8 = oVar7;
                                    long j9 = jK;
                                    d dVarC = b.c(xVar, i43, j3, lVar2, j9, orientation5, cVar3, dVar2, c0Var.getLayoutDirection(), z14, iH);
                                    oVar8.add(0, dVarC);
                                    iMax = Math.max(iMax, dVarC.k);
                                    eVar2 = eVar2;
                                    jK = j9;
                                    i39 = i39;
                                    i40 = i40;
                                    i36 = i43;
                                    oVar7 = oVar8;
                                    i37 = i44;
                                    i42 = i45 + i44;
                                    jB = j3;
                                    oVar6 = oVar6;
                                }
                                int i46 = i40;
                                p051dc.o oVar9 = oVar6;
                                int i47 = i37;
                                long j10 = jB;
                                int i48 = i42;
                                final l lVar3 = lVar2;
                                kotlin.collections.o oVar10 = oVar7;
                                androidx.compose.foundation.gestures.snapping.e eVar3 = eVar2;
                                int i49 = i39;
                                final long j11 = jK;
                                int i50 = i48;
                                if (i50 < i46) {
                                    i50 = i46;
                                }
                                int i51 = i50 - i46;
                                List list = listI;
                                int i52 = iH + i32;
                                int i53 = i52 >= 0 ? i52 : 0;
                                int i54 = iMax;
                                int i55 = -i51;
                                int i56 = i46;
                                int i57 = i36;
                                int i58 = 0;
                                boolean z15 = false;
                                while (i58 < oVar10.size()) {
                                    if (i55 >= i53) {
                                        oVar10.remove(i58);
                                        z15 = true;
                                    } else {
                                        i57++;
                                        i55 += i47;
                                        i58++;
                                    }
                                }
                                int i59 = iIntValue;
                                int i60 = i57;
                                int i61 = i47;
                                int i62 = i51;
                                boolean z16 = z15;
                                int i63 = i36;
                                while (i60 < i59 && (i55 < i53 || i55 <= 0 || oVar10.isEmpty())) {
                                    int i64 = i53;
                                    int iMax2 = i54;
                                    int i65 = i55;
                                    int i66 = i56;
                                    int i67 = i59;
                                    d dVarC2 = b.c(xVar, i60, j10, lVar3, j11, orientation5, cVar3, dVar2, c0Var.getLayoutDirection(), z14, iH);
                                    int i68 = i60;
                                    int i69 = i67 - 1;
                                    long j12 = j10;
                                    int i70 = i65 + (i68 == i69 ? iH : i61);
                                    if (i70 > i66 || i68 == i69) {
                                        iMax2 = Math.max(iMax2, dVarC2.k);
                                        oVar10.addLast(dVarC2);
                                    } else {
                                        i62 -= i61;
                                        i63 = i68 + 1;
                                        z16 = true;
                                    }
                                    i54 = iMax2;
                                    i60 = i68 + 1;
                                    i59 = i67;
                                    i56 = i66;
                                    i55 = i70;
                                    i53 = i64;
                                    j10 = j12;
                                }
                                int i71 = i59;
                                int i72 = i60;
                                long j13 = j10;
                                int i73 = i54;
                                if (i55 < iH) {
                                    int i74 = iH - i55;
                                    int i75 = i55 + i74;
                                    int iMax3 = i73;
                                    int i76 = i62 - i74;
                                    while (true) {
                                        i27 = i41;
                                        if (i76 >= i27 || i63 <= 0) {
                                            break;
                                        }
                                        i63--;
                                        int i77 = i75;
                                        i41 = i27;
                                        d dVarC3 = b.c(xVar, i63, j13, lVar3, j11, orientation5, cVar3, dVar2, c0Var.getLayoutDirection(), z14, iH);
                                        oVar10.add(0, dVarC3);
                                        iMax3 = Math.max(iMax3, dVarC3.k);
                                        i76 += i61;
                                        i72 = i72;
                                        i75 = i77;
                                    }
                                    int i78 = iMax3;
                                    int i79 = i76;
                                    int i80 = i75;
                                    i17 = i72;
                                    i41 = i27;
                                    j2 = j13;
                                    if (i79 < 0) {
                                        int i81 = i80 + i79;
                                        i18 = i78;
                                        i19 = i81;
                                        i20 = 0;
                                    } else {
                                        i20 = i79;
                                        i18 = i78;
                                        i19 = i80;
                                    }
                                } else {
                                    int i82 = i55;
                                    i17 = i72;
                                    j2 = j13;
                                    i18 = i73;
                                    i19 = i82;
                                    i20 = i62;
                                }
                                if (i20 < 0) {
                                    throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
                                }
                                int i83 = -i20;
                                d dVar3 = (d) oVar10.first();
                                int i84 = iL5;
                                if (i41 > 0 || i84 < 0) {
                                    int i85 = i20;
                                    int size = oVar10.size();
                                    d dVar4 = dVar3;
                                    int i86 = i85;
                                    int i87 = 0;
                                    while (true) {
                                        if (i87 >= size || i86 == 0) {
                                            i21 = i17;
                                            i22 = i61;
                                            break;
                                        }
                                        i21 = i17;
                                        i22 = i61;
                                        if (i22 > i86) {
                                            break;
                                        }
                                        int i88 = size;
                                        if (i87 == kotlin.collections.t.a0(oVar10)) {
                                            break;
                                        }
                                        i86 -= i22;
                                        i87++;
                                        dVar4 = (d) oVar10.get(i87);
                                        size = i88;
                                        i61 = i22;
                                        i17 = i21;
                                    }
                                    d dVar5 = dVar4;
                                    i23 = i86;
                                    dVar3 = dVar5;
                                } else {
                                    i21 = i17;
                                    i23 = i20;
                                    i22 = i61;
                                }
                                int i89 = i22;
                                kotlin.collections.o oVar11 = oVar10;
                                d dVar6 = dVar3;
                                Function1 function2 = new Function1() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        return invoke(((Number) obj2).intValue());
                                    }

                                    public final d invoke(int i90) {
                                        x xVar2 = xVar;
                                        return b.c(xVar2, i90, j2, lVar3, j11, orientation5, cVar3, dVar2, ((y) xVar2).f8965b.getLayoutDirection(), z14, iH);
                                    }
                                };
                                final long j14 = j2;
                                int iMax4 = Math.max(0, i63 - i35);
                                int i90 = i63 - 1;
                                if (iMax4 <= i90) {
                                    arrayList = null;
                                    while (true) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        lVar = lVar3;
                                        arrayList.add(function2.invoke(Integer.valueOf(i90)));
                                        if (i90 == iMax4) {
                                            break;
                                        }
                                        i90--;
                                        lVar3 = lVar;
                                    }
                                } else {
                                    lVar = lVar3;
                                    arrayList = null;
                                }
                                int size2 = list.size();
                                int i91 = 0;
                                while (i91 < size2) {
                                    int i92 = i84;
                                    List list2 = list;
                                    int i93 = size2;
                                    int iIntValue2 = ((Number) list2.get(i91)).intValue();
                                    if (iIntValue2 < iMax4) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(function2.invoke(Integer.valueOf(iIntValue2)));
                                    }
                                    i91++;
                                    list = list2;
                                    size2 = i93;
                                    i84 = i92;
                                }
                                int i94 = i84;
                                List list3 = list;
                                if (arrayList == null) {
                                    arrayList = EmptyList.INSTANCE;
                                }
                                List list4 = arrayList;
                                int size3 = list4.size();
                                int iMax5 = i18;
                                for (int i95 = 0; i95 < size3; i95++) {
                                    iMax5 = Math.max(iMax5, ((d) list4.get(i95)).k);
                                }
                                int i96 = ((d) oVar11.last()).f9086a;
                                final l lVar4 = lVar;
                                int i97 = iMax5;
                                Function1 function3 = new Function1() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        return invoke(((Number) obj2).intValue());
                                    }

                                    public final d invoke(int i98) {
                                        x xVar2 = xVar;
                                        return b.c(xVar2, i98, j14, lVar4, j11, orientation5, cVar3, dVar2, ((y) xVar2).f8965b.getLayoutDirection(), z14, iH);
                                    }
                                };
                                int iMin = Math.min(i96 + i35, i71 - 1);
                                int i98 = i96 + 1;
                                List arrayList4 = null;
                                if (i98 <= iMin) {
                                    while (true) {
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                        }
                                        arrayList4.add(function3.invoke(Integer.valueOf(i98)));
                                        if (i98 == iMin) {
                                            break;
                                        }
                                        i98++;
                                    }
                                }
                                int size4 = list3.size();
                                int i99 = 0;
                                while (i99 < size4) {
                                    int iIntValue3 = ((Number) list3.get(i99)).intValue();
                                    if (iMin + 1 <= iIntValue3) {
                                        i26 = i71;
                                        if (iIntValue3 < i26) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(function3.invoke(Integer.valueOf(iIntValue3)));
                                        }
                                    } else {
                                        i26 = i71;
                                    }
                                    i99++;
                                    i71 = i26;
                                }
                                int i100 = i71;
                                if (arrayList4 == null) {
                                    arrayList4 = EmptyList.INSTANCE;
                                }
                                int size5 = arrayList4.size();
                                int iMax6 = i97;
                                for (int i101 = 0; i101 < size5; i101++) {
                                    iMax6 = Math.max(iMax6, ((d) arrayList4.get(i101)).k);
                                }
                                boolean z17 = kotlin.jvm.internal.h.b(dVar6, oVar11.first()) && list4.isEmpty() && arrayList4.isEmpty();
                                Orientation orientation6 = Orientation.Vertical;
                                int iN = kotlin.reflect.full.a.n(orientation5 == orientation6 ? iMax6 : i19, jM);
                                if (orientation5 == orientation6) {
                                    iMax6 = i19;
                                }
                                int iM = kotlin.reflect.full.a.m(iMax6, jM);
                                if (orientation5 != orientation6) {
                                    iM = iN;
                                }
                                boolean z18 = i19 < Math.min(iM, iH);
                                if (z18 && i83 != 0) {
                                    throw new IllegalStateException(B.b(i83, "non-zero pagesScrollOffset=").toString());
                                }
                                ArrayList arrayList5 = new ArrayList(arrayList4.size() + list4.size() + oVar11.size());
                                if (!z18) {
                                    oVar3 = oVar11;
                                    i24 = i94;
                                    i25 = iM;
                                    arrayList2 = arrayList5;
                                    int size6 = list4.size();
                                    int i102 = i83;
                                    for (int i103 = 0; i103 < size6; i103++) {
                                        d dVar7 = (d) list4.get(i103);
                                        i102 -= i33;
                                        dVar7.a(i102, iN, i25);
                                        arrayList2.add(dVar7);
                                    }
                                    int size7 = oVar3.size();
                                    int i104 = i83;
                                    for (int i105 = 0; i105 < size7; i105++) {
                                        d dVar8 = (d) oVar3.get(i105);
                                        dVar8.a(i104, iN, i25);
                                        arrayList2.add(dVar8);
                                        i104 += i33;
                                    }
                                    int size8 = arrayList4.size();
                                    for (int i106 = 0; i106 < size8; i106++) {
                                        d dVar9 = (d) arrayList4.get(i106);
                                        dVar9.a(i104, iN, i25);
                                        arrayList2.add(dVar9);
                                        i104 += i33;
                                    }
                                } else {
                                    if (!list4.isEmpty() || !arrayList4.isEmpty()) {
                                        throw new IllegalArgumentException("No extra pages");
                                    }
                                    int size9 = oVar11.size();
                                    int[] iArr = new int[size9];
                                    for (int i107 = 0; i107 < size9; i107++) {
                                        iArr[i107] = iH;
                                    }
                                    int[] iArr2 = new int[size9];
                                    int i108 = 0;
                                    while (i108 < size9) {
                                        iArr2[i108] = 0;
                                        i108++;
                                        size9 = size9;
                                    }
                                    int i109 = size9;
                                    i25 = iM;
                                    i24 = i94;
                                    C0458i c0458i = new C0458i(c0Var.b0(i94), false, null);
                                    if (orientation5 == Orientation.Vertical) {
                                        c0458i.c(xVar, iM, iArr, iArr2);
                                    } else {
                                        c0458i.b(xVar, iM, iArr, LayoutDirection.Ltr, iArr2);
                                    }
                                    p119ic.i iVarW0 = kotlin.collections.p.w0(iArr2);
                                    p119ic.g gVarQ0 = iVarW0;
                                    if (z14) {
                                        gVarQ0 = p000a.a.q0(iVarW0);
                                    }
                                    int i110 = gVarQ0.f31153a;
                                    int i111 = gVarQ0.f31154b;
                                    int i112 = gVarQ0.c;
                                    if ((i112 > 0 && i110 <= i111) || (i112 < 0 && i111 <= i110)) {
                                        while (true) {
                                            int i113 = iArr2[i110];
                                            int i114 = iM;
                                            oVar3 = oVar11;
                                            d dVar10 = (d) oVar3.get(!z14 ? i110 : (i109 - i110) - 1);
                                            if (z14) {
                                                i113 = (i114 - i113) - dVar10.f9087b;
                                            }
                                            dVar10.a(i113, iN, i25);
                                            arrayList5.add(dVar10);
                                            if (i110 == i111) {
                                                break;
                                            }
                                            i110 += i112;
                                            oVar11 = oVar3;
                                            i112 = i112;
                                            iM = i114;
                                        }
                                    } else {
                                        oVar3 = oVar11;
                                    }
                                    arrayList2 = r27;
                                }
                                if (z17) {
                                    arrayList3 = arrayList2;
                                } else {
                                    arrayList3 = new ArrayList(arrayList2.size());
                                    int size10 = arrayList2.size();
                                    for (int i115 = 0; i115 < size10; i115++) {
                                        Object obj2 = arrayList2.get(i115);
                                        d dVar11 = (d) obj2;
                                        if (dVar11.f9086a >= ((d) oVar3.first()).f9086a && dVar11.f9086a <= ((d) oVar3.last()).f9086a) {
                                            arrayList3.add(obj2);
                                        }
                                    }
                                }
                                Orientation orientation7 = Orientation.Vertical;
                                if (arrayList3.isEmpty()) {
                                    obj = null;
                                } else {
                                    Object obj3 = arrayList3.get(0);
                                    float f14 = -Math.abs(com.bumptech.glide.c.e(((d) obj3).f9095m, eVar3));
                                    int iA0 = kotlin.collections.t.a0(arrayList3);
                                    if (1 <= iA0) {
                                        int i116 = 1;
                                        while (true) {
                                            Object obj4 = arrayList3.get(i116);
                                            float f15 = -Math.abs(com.bumptech.glide.c.e(((d) obj4).f9095m, eVar3));
                                            if (Float.compare(f14, f15) < 0) {
                                                f14 = f15;
                                                obj3 = obj4;
                                            }
                                            if (i116 == iA0) {
                                                break;
                                            }
                                            i116++;
                                        }
                                    }
                                    obj = obj3;
                                }
                                d dVar12 = (d) obj;
                                mVar = new m(arrayList3, iH, i24, i32, orientation5, i49, i52, i35, dVar6, dVar12, i89 == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : p000a.a.o((-(dVar12 != null ? dVar12.f9095m : 0)) / i89, -0.5f, 0.5f), i23, i21 < i100 || i19 > iH, (androidx.compose.ui.layout.I) oVar9.invoke(Integer.valueOf(iN), Integer.valueOf(i25), new Function1() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$9
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                        invoke((androidx.compose.ui.layout.U) obj5);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.layout.U u5) {
                                        int i117;
                                        int i118;
                                        List<d> list5 = arrayList2;
                                        int size11 = list5.size();
                                        int i119 = 0;
                                        while (i119 < size11) {
                                            d dVar13 = list5.get(i119);
                                            List list6 = dVar13.c;
                                            boolean z19 = dVar13.j;
                                            if (dVar13.f9096n == Integer.MIN_VALUE) {
                                                throw new IllegalArgumentException("position() should be called first");
                                            }
                                            int size12 = list6.size();
                                            int i120 = 0;
                                            while (i120 < size12) {
                                                V v3 = (V) list6.get(i120);
                                                int[] iArr3 = dVar13.f9094l;
                                                int i121 = i120 * 2;
                                                long jK2 = ve.a.k(iArr3[i121], iArr3[i121 + 1]);
                                                if (dVar13.f9093i) {
                                                    if (z19) {
                                                        int i122 = T.i.c;
                                                        i117 = (int) (jK2 >> 32);
                                                    } else {
                                                        int i123 = T.i.c;
                                                        i117 = (dVar13.f9096n - ((int) (jK2 >> 32))) - (z19 ? v3.f11484b : v3.f11483a);
                                                    }
                                                    if (z19) {
                                                        i118 = (dVar13.f9096n - ((int) (jK2 & 4294967295L))) - (z19 ? v3.f11484b : v3.f11483a);
                                                    } else {
                                                        i118 = (int) (jK2 & 4294967295L);
                                                    }
                                                    jK2 = ve.a.k(i117, i118);
                                                } else {
                                                    i119 = i119;
                                                }
                                                long j15 = dVar13.f9088d;
                                                int i124 = T.i.c;
                                                long jK3 = ve.a.k(((int) (jK2 >> 32)) + ((int) (j15 >> 32)), ((int) (jK2 & 4294967295L)) + ((int) (j15 & 4294967295L)));
                                                if (z19) {
                                                    androidx.compose.ui.layout.U.m(u5, v3, jK3, null, 6);
                                                } else {
                                                    androidx.compose.ui.layout.U.i(u5, v3, jK3, null, 6);
                                                }
                                                i120++;
                                                i119 = i119;
                                            }
                                            i119++;
                                        }
                                        interfaceC0662b0.getValue();
                                    }
                                }), z16);
                            }
                            m mVar2 = mVar;
                            oVar.g(mVar2, false);
                            return mVar2;
                        } catch (Throwable th) {
                            androidx.compose.runtime.snapshots.g.p(gVarJ);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        gVarH.c();
                        throw th2;
                    }
                }
            };
            orientation2 = orientation;
            oVar2 = oVar;
            f11 = f13;
            tVar = tVar2;
            c0691n.d0(objJ4);
        } else {
            oVar2 = oVar;
            orientation2 = orientation;
            f11 = f12;
            tVar = tVar2;
            z12 = false;
        }
        c0691n.q(z12);
        Function2 function2 = (Function2) objJ4;
        c0691n.q(z12);
        c0691n.U(511388516);
        boolean zF5 = c0691n.f(cVar) | c0691n.f(oVar2);
        Object objJ5 = c0691n.J();
        if (zF5 || objJ5 == t3) {
            objJ5 = new s(cVar, oVar2);
            c0691n.d0(objJ5);
        }
        c0691n.q(z12);
        s sVar = (s) objJ5;
        Orientation orientation3 = Orientation.Vertical;
        boolean z13 = orientation2 == orientation3 ? true : z12;
        c0691n.U(352210115);
        Boolean boolValueOf = Boolean.valueOf(z10);
        Boolean boolValueOf2 = Boolean.valueOf(z13);
        c0691n.U(1618982084);
        boolean zF6 = c0691n.f(boolValueOf) | c0691n.f(oVar2) | c0691n.f(boolValueOf2);
        Object objJ6 = c0691n.J();
        if (zF6 || objJ6 == t3) {
            objJ6 = new c(oVar2, z13);
            c0691n.d0(objJ6);
        }
        c0691n.q(z12);
        G g3 = (G) objJ6;
        c0691n.q(z12);
        c0691n.U(1157296644);
        boolean zF7 = c0691n.f(oVar2);
        Object objJ7 = c0691n.J();
        if (zF7 || objJ7 == t3) {
            objJ7 = new h(oVar2);
            c0691n.d0(objJ7);
        }
        c0691n.q(z12);
        h hVar = (h) objJ7;
        t tVar3 = tVar;
        androidx.compose.ui.p pVarA = AbstractC0532w.a(androidx.compose.foundation.lazy.layout.t.p(pVar.f0(oVar2.f9145y).f0(oVar2.w), tVar, g3, orientation2, z11, z10, c0691n), orientation2);
        c0691n.U(373558254);
        Integer numValueOf = Integer.valueOf(i13);
        c0691n.U(511388516);
        boolean zF8 = c0691n.f(numValueOf) | c0691n.f(oVar2);
        Object objJ8 = c0691n.J();
        if (zF8 || objJ8 == t3) {
            objJ8 = new g(oVar2, i13);
            c0691n.d0(objJ8);
        }
        c0691n.q(z12);
        g gVar = (g) objJ8;
        c0691n.q(z12);
        androidx.compose.foundation.lazy.layout.k kVar = oVar2.f9144v;
        R0 r3 = AbstractC0801d0.k;
        Orientation orientation4 = orientation2;
        androidx.compose.ui.p pVarF0 = androidx.compose.foundation.lazy.layout.t.o(pVarA, gVar, kVar, z10, (LayoutDirection) c0691n.k(r3), orientation4, z11, c0691n).f0(d0VarN.b());
        final o oVar3 = oVar2;
        androidx.compose.foundation.lazy.layout.t.c(tVar3, androidx.compose.ui.input.nestedscroll.c.a(W.b(pVarF0, oVar3, orientation4, d0VarN, z11, (((LayoutDirection) c0691n.k(r3)) != LayoutDirection.Rtl || orientation4 == orientation3) ? !z10 : z10, sVar, oVar2.f9140r, hVar).f0(androidx.compose.ui.input.pointer.x.a(androidx.compose.ui.m.f11532a, oVar3, new LazyLayoutPagerKt$dragDirectionDetector$1(oVar3, null))), aVar, null), oVar3.f9143u, function2, c0691n, 0, 0);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final int i16 = i13;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                    b.a(pVar, oVar3, u3, z10, orientation, cVar, z11, i16, f11, fVar, aVar, function1, cVar2, dVar, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), C0663c.V(i11), i12);
                }
            };
        }
    }

    public static final int b(o oVar, int i3) {
        Object obj;
        m mVarI = oVar.i();
        Oe.b bVar = oVar.f9129e;
        List list = mVarI.f9110a;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (((d) obj).f9086a == ((C0676f0) bVar.c).k()) {
                break;
            }
            i10++;
        }
        d dVar = (d) obj;
        int i11 = dVar != null ? dVar.f9095m : 0;
        return -p078fc.b.X(((((C0674e0) bVar.f3956d).k() - (i3 == 0 ? ((C0674e0) bVar.f3956d).k() : (-i11) / i3)) * i3) - i11);
    }

    public static final d c(x xVar, int i3, long j, l lVar, long j2, Orientation orientation, androidx.compose.ui.c cVar, androidx.compose.ui.d dVar, LayoutDirection layoutDirection, boolean z10, int i10) {
        return new d(i3, i10, ((y) xVar).a(i3, j), j2, lVar.d(i3), orientation, cVar, dVar, layoutDirection, z10);
    }

    public static final int d(m mVar) {
        long jA;
        if (mVar.f9113e == Orientation.Vertical) {
            androidx.compose.ui.layout.I i3 = mVar.f9121o;
            jA = F0.a.a(i3.e(), i3.getHeight()) & 4294967295L;
        } else {
            androidx.compose.ui.layout.I i10 = mVar.f9121o;
            jA = F0.a.a(i10.e(), i10.getHeight()) >> 32;
        }
        return (int) jA;
    }
}
