package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.G;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.InterfaceC0782n;
import androidx.compose.ui.node.InterfaceC0788u;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z extends androidx.compose.ui.o implements InterfaceC0788u, InterfaceC0782n, InterfaceC0777i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public A f9706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9707o;

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, G g3, long j2) {
        final A a2 = this.f9706n;
        LayoutDirection layoutDirection = j.getLayoutDirection();
        androidx.compose.ui.text.font.j jVar = (androidx.compose.ui.text.font.j) E.o(this, AbstractC0801d0.f11935h);
        x xVar = a2.f9550a;
        xVar.getClass();
        v vVar = new v(j, layoutDirection, jVar, j2);
        xVar.f9700b.setValue(vVar);
        w wVar = (w) xVar.f9699a.getValue();
        if (wVar == null) {
            throw new IllegalStateException("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
        }
        androidx.compose.ui.text.z zVarD = xVar.d(wVar, vVar);
        long j3 = zVarD.c;
        Function2 function2 = a2.f9551b;
        if (function2 != null) {
            function2.invoke(j, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final androidx.compose.ui.text.z invoke() {
                    v vVar2;
                    x xVar2 = a2.f9550a;
                    w wVar2 = (w) xVar2.f9699a.getValue();
                    if (wVar2 == null || (vVar2 = (v) xVar2.f9700b.getValue()) == null) {
                        return null;
                    }
                    return xVar2.d(wVar2, vVar2);
                }
            });
        }
        int i3 = (int) (j3 >> 32);
        int i10 = (int) (j3 & 4294967295L);
        final V vC = g3.C(p192p2.d.c(i3, i10));
        this.f9706n.f9555g.setValue(new T.e(this.f9707o ? j.b0(AbstractC0498e.m(zVarD.e(0))) : 0));
        return j.S(i3, i10, kotlin.collections.E.O(new Pair(AbstractC0745b.f11493a, Integer.valueOf(p078fc.b.X(zVarD.f12470d))), new Pair(AbstractC0745b.f11494b, Integer.valueOf(p078fc.b.X(zVarD.f12471e)))), new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldTextLayoutModifierNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                U.d(u3, vC, 0, 0);
            }
        });
    }

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(Y y6) {
        this.f9706n.f9552d.setValue(y6);
    }
}
