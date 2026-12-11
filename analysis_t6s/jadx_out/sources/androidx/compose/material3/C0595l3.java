package androidx.compose.material3;

import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.AbstractC0760q;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0595l3 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f10325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f10326b;

    public C0595l3(Function2 function2, Function2 function3) {
        this.f10325a = function2;
        this.f10326b = function3;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, List list, long j2) {
        final androidx.compose.ui.layout.V vC;
        final androidx.compose.ui.layout.V vC2;
        if (this.f10325a != null) {
            int size = list.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list.get(i3);
                if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g3), "text")) {
                    vC = g3.C(T.a.b(0, j2, 0, 0, 0, 11));
                    break;
                }
                i3++;
            }
        } else {
            vC = null;
        }
        if (this.f10326b != null) {
            int size2 = list.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size2) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list.get(i10);
                if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g10), "icon")) {
                    vC2 = g10.C(j2);
                    break;
                }
                i10++;
            }
        } else {
            vC2 = null;
        }
        final int iMax = Math.max(vC != null ? vC.f11483a : 0, vC2 != null ? vC2.f11483a : 0);
        final int iMax2 = Math.max(j.L((vC == null || vC2 == null) ? AbstractC0600m3.f10346a : AbstractC0600m3.f10347b), j.q0(AbstractC0600m3.f10350f) + (vC2 != null ? vC2.f11484b : 0) + (vC != null ? vC.f11484b : 0));
        final Integer numValueOf = vC != null ? Integer.valueOf(vC.P(AbstractC0745b.f11493a)) : null;
        final Integer numValueOf2 = vC != null ? Integer.valueOf(vC.P(AbstractC0745b.f11494b)) : null;
        return j.S(iMax, iMax2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TabKt$TabBaselineLayout$2$1$1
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
                androidx.compose.ui.layout.V v3;
                androidx.compose.ui.layout.V v8 = vC;
                if (v8 == null || (v3 = vC2) == null) {
                    if (v8 != null) {
                        int i11 = iMax2;
                        float f10 = AbstractC0600m3.f10346a;
                        androidx.compose.ui.layout.U.g(u3, v8, 0, (i11 - v8.f11484b) / 2);
                        return;
                    } else {
                        androidx.compose.ui.layout.V v10 = vC2;
                        if (v10 != null) {
                            int i12 = iMax2;
                            float f11 = AbstractC0600m3.f10346a;
                            androidx.compose.ui.layout.U.g(u3, v10, 0, (i12 - v10.f11484b) / 2);
                            return;
                        }
                        return;
                    }
                }
                androidx.compose.ui.layout.J j3 = j;
                int i13 = iMax;
                int i14 = iMax2;
                Integer num = numValueOf;
                kotlin.jvm.internal.h.d(num);
                int iIntValue = num.intValue();
                Integer num2 = numValueOf2;
                kotlin.jvm.internal.h.d(num2);
                int iIntValue2 = num2.intValue();
                int iL = j3.L(p285y.N.f38635b) + j3.L(iIntValue == iIntValue2 ? AbstractC0600m3.f10348d : AbstractC0600m3.f10349e);
                int iQ0 = (j3.q0(AbstractC0600m3.f10350f) + v3.f11484b) - iIntValue;
                int i15 = (i14 - iIntValue2) - iL;
                androidx.compose.ui.layout.U.g(u3, v8, (i13 - v8.f11483a) / 2, i15);
                androidx.compose.ui.layout.U.g(u3, v3, (i13 - v3.f11483a) / 2, i15 - iQ0);
            }
        });
    }
}
