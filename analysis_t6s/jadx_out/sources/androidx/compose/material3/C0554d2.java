package androidx.compose.material3;

import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.ui.layout.AbstractC0760q;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.material3.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0554d2 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10135b;

    public /* synthetic */ C0554d2(Object obj, int i3) {
        this.f10134a = i3;
        this.f10135b = obj;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        switch (this.f10134a) {
            case 0:
                final androidx.compose.ui.layout.V vC = ((androidx.compose.ui.layout.G) list.get(0)).C(j2);
                final androidx.compose.ui.layout.V vC2 = ((androidx.compose.ui.layout.G) list.get(1)).C(j2);
                int i3 = vC2.f11483a;
                int i10 = vC2.f11484b;
                final V0 v1 = (V0) this.f10135b;
                return j.S(i3, i10, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.layout.U) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.layout.U u3) {
                        androidx.compose.ui.layout.U.g(u3, vC2, p078fc.b.X(v1.f10039a.f()) + vC.f11483a, 0);
                        androidx.compose.ui.layout.U.g(u3, vC, p078fc.b.X(v1.f10039a.f()), 0);
                    }
                });
            case 1:
                C0619q2 c0619q2 = (C0619q2) this.f10135b;
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list.get(i11);
                    if (AbstractC0760q.h(g3) == RangeSliderComponents.STARTTHUMB) {
                        final androidx.compose.ui.layout.V vC3 = g3.C(j2);
                        int size2 = list.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list.get(i12);
                            if (AbstractC0760q.h(g10) == RangeSliderComponents.ENDTHUMB) {
                                final androidx.compose.ui.layout.V vC4 = g10.C(j2);
                                int size3 = list.size();
                                for (int i13 = 0; i13 < size3; i13++) {
                                    androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) list.get(i13);
                                    if (AbstractC0760q.h(g11) == RangeSliderComponents.TRACK) {
                                        final androidx.compose.ui.layout.V vC5 = g11.C(T.a.b(0, kotlin.reflect.full.a.N((-(vC3.f11483a + vC4.f11483a)) / 2, 0, 2, j2), 0, 0, 0, 11));
                                        int i14 = ((vC3.f11483a + vC4.f11483a) / 2) + vC5.f11483a;
                                        int iMax = Math.max(vC5.f11484b, Math.max(vC3.f11484b, vC4.f11484b));
                                        float f10 = vC3.f11483a;
                                        C0674e0 c0674e0 = c0619q2.f10421h;
                                        C0676f0 c0676f0 = c0619q2.j;
                                        C0674e0 c0674e1 = c0619q2.f10422i;
                                        C0674e0 c0674e2 = c0619q2.f10426o;
                                        C0674e0 c0674e3 = c0619q2.f10427p;
                                        c0674e0.l(f10);
                                        c0674e1.l(vC4.f11483a);
                                        c0676f0.l(i14);
                                        float fK = c0676f0.k();
                                        float f11 = 2;
                                        float fMax = Math.max(fK - (c0674e1.k() / f11), CropImageView.DEFAULT_ASPECT_RATIO);
                                        float fMin = Math.min(c0619q2.f10421h.k() / f11, fMax);
                                        if (c0674e3.k() != fMin || c0674e2.k() != fMax) {
                                            c0674e3.l(fMin);
                                            c0674e2.l(fMax);
                                            c0619q2.k.l(c0619q2.f(c0674e3.k(), c0674e2.k(), c0619q2.f10417d.k()));
                                            c0619q2.f10423l.l(c0619q2.f(c0674e3.k(), c0674e2.k(), c0619q2.f10418e.k()));
                                        }
                                        final int i15 = vC3.f11483a / 2;
                                        final int iX = p078fc.b.X(c0619q2.b() * vC5.f11483a);
                                        final int iX2 = p078fc.b.X((c0619q2.a() * vC5.f11483a) + ((vC3.f11483a - vC4.f11483a) / 2));
                                        final int i16 = (iMax - vC5.f11484b) / 2;
                                        final int i17 = (iMax - vC3.f11484b) / 2;
                                        final int i18 = (iMax - vC4.f11484b) / 2;
                                        return j.S(i14, iMax, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.SliderKt$RangeSliderImpl$2$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((androidx.compose.ui.layout.U) obj);
                                                return kotlin.m.f33901a;
                                            }

                                            public final void invoke(androidx.compose.ui.layout.U u3) {
                                                androidx.compose.ui.layout.U.g(u3, vC5, i15, i16);
                                                androidx.compose.ui.layout.U.g(u3, vC3, iX, i17);
                                                androidx.compose.ui.layout.U.g(u3, vC4, iX2, i18);
                                            }
                                        });
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                U2 u3 = (U2) this.f10135b;
                int size4 = list.size();
                for (int i19 = 0; i19 < size4; i19++) {
                    androidx.compose.ui.layout.G g12 = (androidx.compose.ui.layout.G) list.get(i19);
                    if (AbstractC0760q.h(g12) == SliderComponents.THUMB) {
                        final androidx.compose.ui.layout.V vC6 = g12.C(j2);
                        int size5 = list.size();
                        for (int i20 = 0; i20 < size5; i20++) {
                            androidx.compose.ui.layout.G g13 = (androidx.compose.ui.layout.G) list.get(i20);
                            if (AbstractC0760q.h(g13) == SliderComponents.TRACK) {
                                final androidx.compose.ui.layout.V vC7 = g13.C(T.a.b(0, kotlin.reflect.full.a.N(-vC6.f11483a, 0, 2, j2), 0, 0, 0, 11));
                                int i21 = vC6.f11483a + vC7.f11483a;
                                int iMax2 = Math.max(vC7.f11484b, vC6.f11484b);
                                u3.f10033i.l(vC6.f11483a);
                                u3.f10031g.l(i21);
                                final int i22 = vC6.f11483a / 2;
                                final int iX3 = p078fc.b.X(u3.c() * vC7.f11483a);
                                final int i23 = (iMax2 - vC7.f11484b) / 2;
                                final int i24 = (iMax2 - vC6.f11484b) / 2;
                                return j.S(i21, iMax2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.SliderKt$SliderImpl$2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.layout.U) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.layout.U u5) {
                                        androidx.compose.ui.layout.U.g(u5, vC7, i22, i23);
                                        androidx.compose.ui.layout.U.g(u5, vC6, iX3, i24);
                                    }
                                });
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
