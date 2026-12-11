package androidx.compose.material3;

import androidx.compose.ui.layout.AbstractC0760q;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: renamed from: androidx.compose.material3.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0539a2 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f10096b;
    public final /* synthetic */ Function2 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f10097d;

    public /* synthetic */ C0539a2(p051dc.a aVar, Function2 function2, boolean z10, int i3) {
        this.f10095a = i3;
        this.f10096b = aVar;
        this.c = function2;
        this.f10097d = z10;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, List list, long j2) {
        Object obj;
        androidx.compose.ui.layout.V vC;
        Object obj2;
        androidx.compose.ui.layout.V vC2;
        C0539a2 c0539a2 = this;
        List list2 = list;
        switch (c0539a2.f10095a) {
            case 0:
                float fFloatValue = ((Number) c0539a2.f10096b.invoke()).floatValue();
                long jB = T.a.b(0, j2, 0, 0, 0, 10);
                int size = list2.size();
                int i3 = 0;
                while (i3 < size) {
                    androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list2.get(i3);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g3), "icon")) {
                        final androidx.compose.ui.layout.V vC3 = g3.C(jB);
                        float f10 = 2;
                        int iL = j.L(AbstractC0544b2.f10113d * f10) + vC3.f11483a;
                        int iX = p078fc.b.X(iL * fFloatValue);
                        int iL2 = j.L(AbstractC0544b2.f10114e * f10) + vC3.f11484b;
                        int size2 = list2.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            final float f11 = fFloatValue;
                            androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list2.get(i10);
                            int i11 = i10;
                            float f12 = f10;
                            if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g10), "indicatorRipple")) {
                                final androidx.compose.ui.layout.V vC4 = g10.C(p192p2.d.c(iL, iL2));
                                int size3 = list2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size3) {
                                        obj = list2.get(i12);
                                        int i13 = size3;
                                        if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj), "indicator")) {
                                            i12++;
                                            size3 = i13;
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) obj;
                                final androidx.compose.ui.layout.V vC5 = g11 != null ? g11.C(p192p2.d.c(iX, iL2)) : null;
                                Function2 function2 = c0539a2.c;
                                if (function2 != null) {
                                    int size4 = list2.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 >= size4) {
                                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                        }
                                        androidx.compose.ui.layout.G g12 = (androidx.compose.ui.layout.G) list2.get(i14);
                                        if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g12), AnnotatedPrivateKey.LABEL)) {
                                            vC = g12.C(jB);
                                        } else {
                                            i14++;
                                            list2 = list;
                                        }
                                    }
                                } else {
                                    vC = null;
                                }
                                if (function2 == null) {
                                    final int i15 = T.a.i(j2);
                                    final int iM = kotlin.reflect.full.a.m(j.L(AbstractC0544b2.f10111a), j2);
                                    final int i16 = (i15 - vC3.f11483a) / 2;
                                    final int i17 = (iM - vC3.f11484b) / 2;
                                    final int i18 = (i15 - vC4.f11483a) / 2;
                                    final int i19 = (iM - vC4.f11484b) / 2;
                                    return j.S(i15, iM, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeIcon$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                            invoke((androidx.compose.ui.layout.U) obj3);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(androidx.compose.ui.layout.U u3) {
                                            androidx.compose.ui.layout.V v3 = vC5;
                                            if (v3 != null) {
                                                androidx.compose.ui.layout.U.g(u3, v3, (i15 - v3.f11483a) / 2, (iM - v3.f11484b) / 2);
                                            }
                                            androidx.compose.ui.layout.U.g(u3, vC3, i16, i17);
                                            androidx.compose.ui.layout.U.g(u3, vC4, i18, i19);
                                        }
                                    });
                                }
                                kotlin.jvm.internal.h.d(vC);
                                float f13 = vC3.f11484b;
                                float f14 = AbstractC0544b2.f10114e;
                                float fK0 = j.k0(f14) + f13;
                                float f15 = AbstractC0544b2.c;
                                float fK1 = j.k0(f15) + fK0 + vC.f11484b;
                                float fJ = (T.a.j(j2) - fK1) / f12;
                                float fK2 = j.k0(f14);
                                final float f16 = fJ < fK2 ? fK2 : fJ;
                                float f17 = (f16 * f12) + fK1;
                                final boolean z10 = c0539a2.f10097d;
                                final float f18 = ((z10 ? f16 : (f17 - vC3.f11484b) / f12) - f16) * (1 - f11);
                                final float fK3 = j.k0(f15) + j.k0(f14) + vC3.f11484b + f16;
                                final androidx.compose.ui.layout.V v3 = vC5;
                                final int i20 = T.a.i(j2);
                                final int i21 = (i20 - vC.f11483a) / 2;
                                final int i22 = (i20 - vC3.f11483a) / 2;
                                final int i23 = (i20 - vC4.f11483a) / 2;
                                final float fK4 = f16 - j.k0(f14);
                                final androidx.compose.ui.layout.V v8 = vC;
                                return j.S(i20, p078fc.b.X(f17), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                        invoke((androidx.compose.ui.layout.U) obj3);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.layout.U u3) {
                                        androidx.compose.ui.layout.V v10 = v3;
                                        if (v10 != null) {
                                            androidx.compose.ui.layout.U.g(u3, v10, (i20 - v10.f11483a) / 2, p078fc.b.X((f16 - j.L(AbstractC0544b2.f10114e)) + f18));
                                        }
                                        if (z10 || f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                                            androidx.compose.ui.layout.U.g(u3, v8, i21, p078fc.b.X(fK3 + f18));
                                        }
                                        androidx.compose.ui.layout.U.g(u3, vC3, i22, p078fc.b.X(f16 + f18));
                                        androidx.compose.ui.layout.U.g(u3, vC4, i23, p078fc.b.X(fK4 + f18));
                                    }
                                });
                            }
                            i10 = i11 + 1;
                            c0539a2 = this;
                            list2 = list;
                            fFloatValue = f11;
                            f10 = f12;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    i3++;
                    c0539a2 = this;
                    list2 = list;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                final float fFloatValue2 = ((Number) c0539a2.f10096b.invoke()).floatValue();
                long jB2 = T.a.b(0, j2, 0, 0, 0, 10);
                int size5 = list2.size();
                int i24 = 0;
                while (i24 < size5) {
                    androidx.compose.ui.layout.G g13 = (androidx.compose.ui.layout.G) list2.get(i24);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g13), "icon")) {
                        final androidx.compose.ui.layout.V vC6 = g13.C(jB2);
                        float f19 = 2;
                        int iL3 = j.L(AbstractC0569g2.f10234f * f19) + vC6.f11483a;
                        int iX2 = p078fc.b.X(iL3 * fFloatValue2);
                        Function2 function3 = c0539a2.c;
                        int iL4 = j.L((function3 == null ? AbstractC0569g2.f10236h : AbstractC0569g2.f10235g) * f19) + vC6.f11484b;
                        int size6 = list2.size();
                        int i25 = 0;
                        while (i25 < size6) {
                            int i26 = size6;
                            androidx.compose.ui.layout.G g14 = (androidx.compose.ui.layout.G) list2.get(i25);
                            int i27 = i25;
                            float f20 = f19;
                            if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g14), "indicatorRipple")) {
                                final androidx.compose.ui.layout.V vC7 = g14.C(p192p2.d.c(iL3, iL4));
                                int size7 = list2.size();
                                int i28 = 0;
                                while (true) {
                                    if (i28 < size7) {
                                        obj2 = list2.get(i28);
                                        int i29 = size7;
                                        if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj2), "indicator")) {
                                            i28++;
                                            size7 = i29;
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                androidx.compose.ui.layout.G g15 = (androidx.compose.ui.layout.G) obj2;
                                final androidx.compose.ui.layout.V vC8 = g15 != null ? g15.C(p192p2.d.c(iX2, iL4)) : null;
                                if (function3 != null) {
                                    int size8 = list2.size();
                                    int i30 = 0;
                                    while (true) {
                                        if (i30 >= size8) {
                                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                        }
                                        androidx.compose.ui.layout.G g16 = (androidx.compose.ui.layout.G) list2.get(i30);
                                        int i31 = size8;
                                        if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g16), AnnotatedPrivateKey.LABEL)) {
                                            vC2 = g16.C(jB2);
                                        } else {
                                            i30++;
                                            size8 = i31;
                                        }
                                    }
                                } else {
                                    vC2 = null;
                                }
                                if (function3 == null) {
                                    final int iN = kotlin.reflect.full.a.n(Math.max(vC6.f11483a, Math.max(vC7.f11483a, vC8 != null ? vC8.f11483a : 0)), j2);
                                    final int iM2 = kotlin.reflect.full.a.m(j.L(AbstractC0569g2.f10232d), j2);
                                    final int i32 = (iN - vC6.f11483a) / 2;
                                    final int i33 = (iM2 - vC6.f11484b) / 2;
                                    final int i34 = (iN - vC7.f11483a) / 2;
                                    final int i35 = (iM2 - vC7.f11484b) / 2;
                                    return j.S(iN, iM2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.NavigationRailKt$placeIcon$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                            invoke((androidx.compose.ui.layout.U) obj3);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(androidx.compose.ui.layout.U u3) {
                                            androidx.compose.ui.layout.V v10 = vC8;
                                            if (v10 != null) {
                                                androidx.compose.ui.layout.U.g(u3, v10, (iN - v10.f11483a) / 2, (iM2 - v10.f11484b) / 2);
                                            }
                                            androidx.compose.ui.layout.U.g(u3, vC6, i32, i33);
                                            androidx.compose.ui.layout.U.g(u3, vC7, i34, i35);
                                        }
                                    });
                                }
                                kotlin.jvm.internal.h.d(vC2);
                                float f21 = vC6.f11484b;
                                float f22 = AbstractC0569g2.f10235g;
                                float fK5 = j.k0(f22) + f21;
                                float f23 = AbstractC0569g2.f10233e;
                                float fK6 = j.k0(f23) + fK5 + vC2.f11484b;
                                float fJ2 = (T.a.j(j2) - fK6) / f20;
                                float fK7 = j.k0(f22);
                                final float f24 = fJ2 < fK7 ? fK7 : fJ2;
                                float f25 = (f24 * f20) + fK6;
                                final boolean z11 = c0539a2.f10097d;
                                final float f26 = ((z11 ? f24 : (f25 - vC6.f11484b) / f20) - f24) * (1 - fFloatValue2);
                                final float fK8 = j.k0(f23) + j.k0(f22) + vC6.f11484b + f24;
                                final int iN2 = kotlin.reflect.full.a.n(Math.max(vC6.f11483a, Math.max(vC2.f11483a, vC8 != null ? vC8.f11483a : 0)), j2);
                                final int i36 = (iN2 - vC2.f11483a) / 2;
                                final int i37 = (iN2 - vC6.f11483a) / 2;
                                final int i38 = (iN2 - vC7.f11483a) / 2;
                                final float fK9 = f24 - j.k0(f22);
                                final androidx.compose.ui.layout.V v10 = vC2;
                                final androidx.compose.ui.layout.V v11 = vC8;
                                return j.S(iN2, p078fc.b.X(f25), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.NavigationRailKt$placeLabelAndIcon$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                        invoke((androidx.compose.ui.layout.U) obj3);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.layout.U u3) {
                                        androidx.compose.ui.layout.V v12 = v11;
                                        if (v12 != null) {
                                            int i39 = iN2;
                                            float f27 = f24;
                                            androidx.compose.ui.layout.J j3 = j;
                                            androidx.compose.ui.layout.U.g(u3, v12, (i39 - v12.f11483a) / 2, p078fc.b.X((f27 - j3.k0(AbstractC0569g2.f10235g)) + f26));
                                        }
                                        if (z11 || fFloatValue2 != CropImageView.DEFAULT_ASPECT_RATIO) {
                                            androidx.compose.ui.layout.U.g(u3, v10, i36, p078fc.b.X(fK8 + f26));
                                        }
                                        androidx.compose.ui.layout.U.g(u3, vC6, i37, p078fc.b.X(f24 + f26));
                                        androidx.compose.ui.layout.U.g(u3, vC7, i38, p078fc.b.X(fK9 + f26));
                                    }
                                });
                            }
                            size6 = i26;
                            f19 = f20;
                            i25 = i27 + 1;
                            c0539a2 = this;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    i24++;
                    c0539a2 = this;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
