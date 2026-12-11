package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.material3.C3;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0825p0;
import androidx.compose.ui.platform.AbstractC0827q0;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0451b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f8682a = 9;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8683b = 6;
    public static final int c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8684d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8685e = 15;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8686f = 48;

    public static final void a(androidx.compose.ui.p pVar, androidx.compose.ui.e eVar, boolean z10, final p051dc.o oVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1781813501);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i13 = i10 & 2;
        if (i13 != 0) {
            i11 |= 48;
        } else if ((i3 & 112) == 0) {
            i11 |= c0691n.f(eVar) ? 32 : 16;
        }
        int i14 = i10 & 4;
        if (i14 != 0) {
            i11 |= 384;
        } else if ((i3 & 896) == 0) {
            i11 |= c0691n.g(z10) ? 256 : 128;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 7168) == 0) {
            i11 |= c0691n.h(oVar) ? 2048 : 1024;
        }
        if ((i11 & 5851) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            if (i13 != 0) {
                eVar = androidx.compose.ui.b.f11017a;
            }
            if (i14 != 0) {
                z10 = false;
            }
            final androidx.compose.ui.layout.H hC = AbstractC0463n.c(eVar, z10, c0691n);
            c0691n.U(1021372304);
            boolean zH = c0691n.h(oVar) | c0691n.f(hC);
            Object objJ = c0691n.J();
            if (zH || objJ == C0681i.f10754a) {
                objJ = new Function2() { // from class: androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m94invoke0kLqBqw((androidx.compose.ui.layout.c0) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final androidx.compose.ui.layout.I m94invoke0kLqBqw(androidx.compose.ui.layout.c0 c0Var, long j) {
                        final C0467s c0467s = new C0467s(c0Var, j);
                        final p051dc.o oVar2 = oVar;
                        return hC.a(c0Var, c0Var.f(kotlin.m.f33901a, new androidx.compose.runtime.internal.a(-1945019079, new Function2() { // from class: androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                                if ((i15 & 11) == 2) {
                                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                    if (c0691n2.z()) {
                                        c0691n2.N();
                                        return;
                                    }
                                }
                                oVar2.invoke(c0467s, interfaceC0683j2, 0);
                            }
                        }, true)), j);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0760q.b(pVar, (Function2) objJ, c0691n, i11 & 14, 0);
        }
        final androidx.compose.ui.p pVar2 = pVar;
        final androidx.compose.ui.e eVar2 = eVar;
        final boolean z11 = z10;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    AbstractC0451b.a(pVar2, eVar2, z11, oVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static W b(float f10, int i3) {
        if ((i3 & 1) != 0) {
            f10 = 0;
        }
        float f11 = 0;
        return new W(f10, f11, f10, f11);
    }

    public static W c(float f10, float f11, float f12, float f13, int i3) {
        if ((i3 & 1) != 0) {
            f10 = 0;
        }
        if ((i3 & 2) != 0) {
            f11 = 0;
        }
        if ((i3 & 4) != 0) {
            f12 = 0;
        }
        if ((i3 & 8) != 0) {
            f13 = 0;
        }
        return new W(f10, f11, f12, f13);
    }

    public static final void d(InterfaceC0683j interfaceC0683j, androidx.compose.ui.p pVar) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-72882467);
        C0462m c0462m = C0462m.c;
        c0691n.U(544976794);
        int i3 = c0691n.f10798P;
        androidx.compose.ui.p pVarC = androidx.compose.ui.a.c(c0691n, pVar);
        InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
        InterfaceC0776h.f11724n1.getClass();
        final p051dc.a aVar = C0775g.f11719b;
        c0691n.U(1405779621);
        c0691n.X();
        if (c0691n.f10797O) {
            c0691n.l(new p051dc.a() { // from class: androidx.compose.foundation.layout.SpacerKt$Spacer$$inlined$Layout$1
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.h, java.lang.Object] */
                @Override // p051dc.a
                public final InterfaceC0776h invoke() {
                    return aVar.invoke();
                }
            });
        } else {
            c0691n.g0();
        }
        C0663c.R(c0691n, c0462m, C0775g.f11722f);
        C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
        C0663c.R(c0691n, pVarC, C0775g.f11720d);
        Function2 function2 = C0775g.f11723g;
        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i3))) {
            d1.v(i3, c0691n, i3, function2);
        }
        d1.A(c0691n, true, false, false, false);
    }

    public static final int e(List list, Function2 function2, Function2 function3, int i3, int i10, LayoutOrientation layoutOrientation, LayoutOrientation layoutOrientation2) {
        int i11 = 0;
        if (layoutOrientation == layoutOrientation2) {
            if (!list.isEmpty()) {
                int size = list.size();
                int iMax = 0;
                int i12 = 0;
                float f10 = 0.0f;
                while (i11 < size) {
                    InterfaceC0755l interfaceC0755l = (InterfaceC0755l) list.get(i11);
                    Object objQ = interfaceC0755l.q();
                    float fI = i(objQ instanceof c0 ? (c0) objQ : null);
                    int iIntValue = ((Number) function2.invoke(interfaceC0755l, Integer.valueOf(i3))).intValue();
                    if (fI == CropImageView.DEFAULT_ASPECT_RATIO) {
                        i12 += iIntValue;
                    } else if (fI > CropImageView.DEFAULT_ASPECT_RATIO) {
                        f10 += fI;
                        iMax = Math.max(iMax, p078fc.b.X(iIntValue / fI));
                    }
                    i11++;
                }
                return ((list.size() - 1) * i10) + p078fc.b.X(iMax * f10) + i12;
            }
        } else if (!list.isEmpty()) {
            int iMin = Math.min((list.size() - 1) * i10, i3);
            int size2 = list.size();
            int iMax2 = 0;
            float f11 = 0.0f;
            for (int i13 = 0; i13 < size2; i13++) {
                InterfaceC0755l interfaceC0755l2 = (InterfaceC0755l) list.get(i13);
                Object objQ2 = interfaceC0755l2.q();
                float fI2 = i(objQ2 instanceof c0 ? (c0) objQ2 : null);
                if (fI2 == CropImageView.DEFAULT_ASPECT_RATIO) {
                    int iMin2 = Math.min(((Number) function3.invoke(interfaceC0755l2, Integer.MAX_VALUE)).intValue(), i3 - iMin);
                    iMin += iMin2;
                    iMax2 = Math.max(iMax2, ((Number) function2.invoke(interfaceC0755l2, Integer.valueOf(iMin2))).intValue());
                } else if (fI2 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    f11 += fI2;
                }
            }
            int iX = f11 == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : p078fc.b.X(Math.max(i3 - iMin, 0) / f11);
            int size3 = list.size();
            while (i11 < size3) {
                InterfaceC0755l interfaceC0755l3 = (InterfaceC0755l) list.get(i11);
                Object objQ3 = interfaceC0755l3.q();
                float fI3 = i(objQ3 instanceof c0 ? (c0) objQ3 : null);
                if (fI3 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    iMax2 = Math.max(iMax2, ((Number) function2.invoke(interfaceC0755l3, Integer.valueOf(iX != Integer.MAX_VALUE ? p078fc.b.X(iX * fI3) : Integer.MAX_VALUE))).intValue());
                }
                i11++;
            }
            return iMax2;
        }
        return 0;
    }

    public static final float g(U u3, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? u3.c(layoutDirection) : u3.b(layoutDirection);
    }

    public static final float h(U u3, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? u3.b(layoutDirection) : u3.c(layoutDirection);
    }

    public static final float i(c0 c0Var) {
        return c0Var != null ? c0Var.f8697a : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public static final androidx.compose.ui.p j(IntrinsicSize intrinsicSize) {
        return new IntrinsicHeightElement(intrinsicSize, AbstractC0825p0.f11982a);
    }

    public static final androidx.compose.ui.p k(androidx.compose.ui.p pVar, final Function1 function1) {
        return pVar.f0(new OffsetPxElement(function1, new Function1() { // from class: androidx.compose.foundation.layout.OffsetKt$offset$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                invoke((AbstractC0827q0) null);
                return kotlin.m.f33901a;
            }

            public final void invoke(AbstractC0827q0 abstractC0827q0) {
                throw null;
            }
        }));
    }

    public static androidx.compose.ui.p l(androidx.compose.ui.p pVar, final float f10, int i3) {
        final float f11 = C3.f9828f;
        if ((i3 & 1) != 0) {
            f10 = 0;
        }
        if ((i3 & 2) != 0) {
            f11 = 0;
        }
        return pVar.f0(new OffsetElement(f10, f11, new Function1() { // from class: androidx.compose.foundation.layout.OffsetKt$offset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                invoke((AbstractC0827q0) null);
                return kotlin.m.f33901a;
            }

            public final void invoke(AbstractC0827q0 abstractC0827q0) {
                throw null;
            }
        }));
    }

    public static final androidx.compose.ui.p m(androidx.compose.ui.p pVar, final U u3) {
        return pVar.f0(new PaddingValuesElement(u3, new Function1() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                invoke((AbstractC0827q0) null);
                return kotlin.m.f33901a;
            }

            public final void invoke(AbstractC0827q0 abstractC0827q0) {
                throw null;
            }
        }));
    }

    public static final androidx.compose.ui.p n(androidx.compose.ui.p pVar, final float f10) {
        return pVar.f0(new PaddingElement(f10, f10, f10, f10, new Function1() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                invoke((AbstractC0827q0) null);
                return kotlin.m.f33901a;
            }

            public final void invoke(AbstractC0827q0 abstractC0827q0) {
                throw null;
            }
        }));
    }

    public static final androidx.compose.ui.p o(androidx.compose.ui.p pVar, final float f10, final float f11) {
        return pVar.f0(new PaddingElement(f10, f11, f10, f11, new Function1() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                invoke((AbstractC0827q0) null);
                return kotlin.m.f33901a;
            }

            public final void invoke(AbstractC0827q0 abstractC0827q0) {
                throw null;
            }
        }));
    }

    public static androidx.compose.ui.p p(androidx.compose.ui.p pVar, float f10, float f11, int i3) {
        if ((i3 & 1) != 0) {
            f10 = 0;
        }
        if ((i3 & 2) != 0) {
            f11 = 0;
        }
        return o(pVar, f10, f11);
    }

    public static androidx.compose.ui.p q(androidx.compose.ui.p pVar, float f10, float f11, float f12, float f13, int i3) {
        if ((i3 & 1) != 0) {
            f10 = 0;
        }
        final float f14 = f10;
        if ((i3 & 2) != 0) {
            f11 = 0;
        }
        final float f15 = f11;
        if ((i3 & 4) != 0) {
            f12 = 0;
        }
        final float f16 = f12;
        if ((i3 & 8) != 0) {
            f13 = 0;
        }
        final float f17 = f13;
        return pVar.f0(new PaddingElement(f14, f15, f16, f17, new Function1() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                invoke((AbstractC0827q0) null);
                return kotlin.m.f33901a;
            }

            public final void invoke(AbstractC0827q0 abstractC0827q0) {
                throw null;
            }
        }));
    }

    public static final androidx.compose.ui.p r(float f10, float f11) {
        boolean zA = T.e.a(f10, Float.NaN);
        androidx.compose.ui.p alignmentLineOffsetDpElement = androidx.compose.ui.m.f11532a;
        androidx.compose.ui.p alignmentLineOffsetDpElement2 = !zA ? new AlignmentLineOffsetDpElement(AbstractC0745b.f11493a, f10, Float.NaN, AbstractC0825p0.f11982a) : alignmentLineOffsetDpElement;
        if (!T.e.a(f11, Float.NaN)) {
            alignmentLineOffsetDpElement = new AlignmentLineOffsetDpElement(AbstractC0745b.f11494b, Float.NaN, f11, AbstractC0825p0.f11982a);
        }
        return alignmentLineOffsetDpElement2.f0(alignmentLineOffsetDpElement);
    }

    public static final long s(long j, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? kotlin.reflect.full.a.a(T.a.k(j), T.a.i(j), T.a.j(j), T.a.h(j)) : kotlin.reflect.full.a.a(T.a.j(j), T.a.h(j), T.a.k(j), T.a.i(j));
    }

    public static final J t(p093h0.c cVar) {
        return new J(cVar.f30715a, cVar.f30716b, cVar.c, cVar.f30717d);
    }

    public static final void u(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    public static final androidx.compose.ui.p v(androidx.compose.ui.p pVar, IntrinsicSize intrinsicSize) {
        return pVar.f0(new IntrinsicWidthElement(intrinsicSize, AbstractC0825p0.f11982a));
    }

    public abstract int f(int i3, LayoutDirection layoutDirection);
}
