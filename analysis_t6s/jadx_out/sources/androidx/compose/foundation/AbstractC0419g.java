package androidx.compose.foundation;

import android.os.Build;
import androidx.compose.ui.layout.AbstractC0760q;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0419g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.p f8426a;

    static {
        int i3 = Build.VERSION.SDK_INT;
        androidx.compose.ui.p pVarJ = androidx.compose.ui.m.f11532a;
        if (i3 >= 31) {
            pVarJ = AbstractC0760q.j(AbstractC0760q.j(pVarJ, new p051dc.o() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$1
                @Override // p051dc.o
                public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m52invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                }

                /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                public final androidx.compose.ui.layout.I m52invoke3p2s80s(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
                    final androidx.compose.ui.layout.V vC = g3.C(j2);
                    final int iL = j.L(AbstractC0532w.f9719a * 2);
                    int iW = vC.W() - iL;
                    if (iW < 0) {
                        iW = 0;
                    }
                    int iT = vC.T() - iL;
                    return j.S(iW, iT >= 0 ? iT : 0, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$1.1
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
                            androidx.compose.ui.layout.V v3 = vC;
                            int iW2 = ((-iL) / 2) - ((v3.f11483a - v3.W()) / 2);
                            int i10 = (-iL) / 2;
                            androidx.compose.ui.layout.V v8 = vC;
                            androidx.compose.ui.layout.U.k(u3, v3, iW2, i10 - ((v8.f11484b - v8.T()) / 2), null, 12);
                        }
                    });
                }
            }), new p051dc.o() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$2
                @Override // p051dc.o
                public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m53invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                }

                /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                public final androidx.compose.ui.layout.I m53invoke3p2s80s(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
                    final androidx.compose.ui.layout.V vC = g3.C(j2);
                    final int iL = j.L(AbstractC0532w.f9719a * 2);
                    return j.S(vC.f11483a + iL, vC.f11484b + iL, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$2.1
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
                            androidx.compose.ui.layout.V v3 = vC;
                            int i10 = iL / 2;
                            androidx.compose.ui.layout.U.d(u3, v3, i10, i10);
                        }
                    });
                }
            });
        }
        f8426a = pVarJ;
    }
}
