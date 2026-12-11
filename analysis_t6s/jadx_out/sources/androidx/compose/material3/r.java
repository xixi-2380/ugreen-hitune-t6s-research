package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.layout.InterfaceC0457h;
import androidx.compose.foundation.layout.InterfaceC0459j;
import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.C0753j;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0457h f10431b;
    public final /* synthetic */ InterfaceC0459j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10432d;

    public r(float f10, InterfaceC0457h interfaceC0457h, InterfaceC0459j interfaceC0459j, int i3) {
        this.f10430a = f10;
        this.f10431b = interfaceC0457h;
        this.c = interfaceC0459j;
        this.f10432d = i3;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, List list, final long j2) {
        int i3;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list.get(i10);
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g3), "navigationIcon")) {
                final androidx.compose.ui.layout.V vC = g3.C(T.a.b(0, j2, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list.get(i11);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g10), "actionIcons")) {
                        final androidx.compose.ui.layout.V vC2 = g10.C(T.a.b(0, j2, 0, 0, 0, 14));
                        if (T.a.i(j2) == Integer.MAX_VALUE) {
                            i3 = T.a.i(j2);
                        } else {
                            i3 = (T.a.i(j2) - vC.f11483a) - vC2.f11483a;
                            if (i3 < 0) {
                                i3 = 0;
                            }
                        }
                        int i12 = i3;
                        int size3 = list.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) list.get(i13);
                            if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g11), "title")) {
                                final androidx.compose.ui.layout.V vC3 = g11.C(T.a.b(0, j2, i12, 0, 0, 12));
                                C0753j c0753j = AbstractC0745b.f11494b;
                                final int iP = vC3.P(c0753j) != Integer.MIN_VALUE ? vC3.P(c0753j) : 0;
                                float f10 = this.f10430a;
                                final int iX = Float.isNaN(f10) ? 0 : p078fc.b.X(f10);
                                int i14 = T.a.i(j2);
                                final InterfaceC0459j interfaceC0459j = this.c;
                                final int i15 = this.f10432d;
                                final InterfaceC0457h interfaceC0457h = this.f10431b;
                                return j.S(i14, iX, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$TopAppBarLayout$2$1$1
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
                                        int i16;
                                        androidx.compose.ui.layout.V v3 = vC;
                                        int iMax = 0;
                                        androidx.compose.ui.layout.U.g(u3, v3, 0, (iX - v3.f11484b) / 2);
                                        androidx.compose.ui.layout.V v8 = vC3;
                                        InterfaceC0457h interfaceC0457h2 = interfaceC0457h;
                                        C0455f c0455f = AbstractC0460k.f8726e;
                                        if (kotlin.jvm.internal.h.b(interfaceC0457h2, c0455f)) {
                                            int i17 = T.a.i(j2);
                                            int i18 = vC3.f11483a;
                                            i16 = (i17 - i18) / 2;
                                            int i19 = vC.f11483a;
                                            if (i16 < i19) {
                                                i16 += i19 - i16;
                                            } else if (i18 + i16 > T.a.i(j2) - vC2.f11483a) {
                                                i16 += (T.a.i(j2) - vC2.f11483a) - (vC3.f11483a + i16);
                                            }
                                        } else {
                                            i16 = kotlin.jvm.internal.h.b(interfaceC0457h2, AbstractC0460k.f8724b) ? (T.a.i(j2) - vC3.f11483a) - vC2.f11483a : Math.max(j.L(AbstractC0625s.f10483i), vC.f11483a);
                                        }
                                        InterfaceC0459j interfaceC0459j2 = interfaceC0459j;
                                        if (kotlin.jvm.internal.h.b(interfaceC0459j2, c0455f)) {
                                            iMax = (iX - vC3.f11484b) / 2;
                                        } else if (kotlin.jvm.internal.h.b(interfaceC0459j2, AbstractC0460k.f8725d)) {
                                            int i20 = i15;
                                            if (i20 == 0) {
                                                iMax = iX - vC3.f11484b;
                                            } else {
                                                int i21 = iX;
                                                int i22 = vC3.f11484b;
                                                iMax = (i21 - i22) - Math.max(0, (i20 - i22) + iP);
                                            }
                                        }
                                        androidx.compose.ui.layout.U.g(u3, v8, i16, iMax);
                                        androidx.compose.ui.layout.V v10 = vC2;
                                        int i23 = T.a.i(j2);
                                        androidx.compose.ui.layout.V v11 = vC2;
                                        androidx.compose.ui.layout.U.g(u3, v10, i23 - v11.f11483a, (iX - v11.f11484b) / 2);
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
    }
}
