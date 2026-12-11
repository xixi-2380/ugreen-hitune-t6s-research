package androidx.compose.material3;

import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.C0753j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p285y.AbstractC2187b;

/* JADX INFO: renamed from: androidx.compose.material3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0635u implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.Y f10505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.Y f10506b;
    public final /* synthetic */ androidx.compose.runtime.Y c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.Y f10507d;

    public C0635u(androidx.compose.runtime.Y y6, androidx.compose.runtime.Y y10, androidx.compose.runtime.Y y11, androidx.compose.runtime.Y y12) {
        this.f10505a = y6;
        this.f10506b = y10;
        this.c = y11;
        this.f10507d = y12;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, List list, long j2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list.get(i3);
            if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g3), "badge")) {
                final androidx.compose.ui.layout.V vC = g3.C(T.a.b(0, j2, 0, 0, 0, 11));
                int size2 = list.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list.get(i10);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g10), "anchor")) {
                        final androidx.compose.ui.layout.V vC2 = g10.C(j2);
                        C0753j c0753j = AbstractC0745b.f11493a;
                        int iP = vC2.P(c0753j);
                        C0753j c0753j2 = AbstractC0745b.f11494b;
                        int iP2 = vC2.P(c0753j2);
                        int i11 = vC2.f11483a;
                        int i12 = vC2.f11484b;
                        Map mapO = kotlin.collections.E.O(new Pair(c0753j, Integer.valueOf(iP)), new Pair(c0753j2, Integer.valueOf(iP2)));
                        final androidx.compose.runtime.Y y6 = this.c;
                        final androidx.compose.runtime.Y y10 = this.f10507d;
                        final androidx.compose.runtime.Y y11 = this.f10505a;
                        final androidx.compose.runtime.Y y12 = this.f10506b;
                        return j.S(i11, i12, mapO, new Function1() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1$1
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
                                boolean z10 = vC.f11483a > j.L(AbstractC2187b.f38749f);
                                float f10 = z10 ? AbstractC0639v.f10523b : AbstractC0639v.f10524d;
                                float f11 = z10 ? AbstractC0639v.c : AbstractC0639v.f10524d;
                                androidx.compose.ui.layout.U.g(u3, vC2, 0, 0);
                                int iL = j.L(f10) + vC2.f11483a;
                                int iL2 = j.L(f11) + ((-vC.f11484b) / 2);
                                float fK = ((androidx.compose.runtime.E0) y11).k() + iL2;
                                float fK2 = ((androidx.compose.runtime.E0) y6).k() - ((((androidx.compose.runtime.E0) y12).k() + iL) + vC.f11483a);
                                float fK3 = fK - ((androidx.compose.runtime.E0) y10).k();
                                if (fK2 < CropImageView.DEFAULT_ASPECT_RATIO) {
                                    iL += p078fc.b.X(fK2);
                                }
                                if (fK3 < CropImageView.DEFAULT_ASPECT_RATIO) {
                                    iL2 -= p078fc.b.X(fK3);
                                }
                                androidx.compose.ui.layout.U.g(u3, vC, iL, iL2);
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
