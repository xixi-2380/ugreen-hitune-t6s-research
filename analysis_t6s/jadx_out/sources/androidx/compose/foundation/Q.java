package androidx.compose.foundation;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.R0;
import androidx.compose.ui.platform.AbstractC0825p0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final R0 f8367a = new R0(new p051dc.a() { // from class: androidx.compose.foundation.IndicationKt$LocalIndication$1
        @Override // p051dc.a
        public final O invoke() {
            return A.f8320b;
        }
    });

    public static final androidx.compose.ui.p a(androidx.compose.ui.p pVar, final androidx.compose.foundation.interaction.l lVar, final O o3) {
        return androidx.compose.ui.a.b(pVar, AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.foundation.IndicationKt$indication$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j, int i3) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                c0691n.U(-353972293);
                O o5 = o3;
                if (o5 == null) {
                    o5 = A.c;
                }
                P pA = o5.a(lVar, c0691n);
                c0691n.U(1157296644);
                boolean zF = c0691n.f(pA);
                Object objJ = c0691n.J();
                if (zF || objJ == C0681i.f10754a) {
                    objJ = new S(pA);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                S s10 = (S) objJ;
                c0691n.q(false);
                return s10;
            }
        });
    }
}
