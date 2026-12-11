package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "(Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TooltipKt$TooltipBox$1 extends Lambda implements Function2 {
    final /* synthetic */ F3 $scope;
    final /* synthetic */ p051dc.o $tooltip;
    final /* synthetic */ androidx.compose.animation.core.W $transition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$TooltipBox$1(androidx.compose.animation.core.W w, p051dc.o oVar, F3 f10) {
        super(2);
        this.$transition = w;
        this.$tooltip = oVar;
        this.$scope = f10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        if ((i3 & 3) == 2) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        final androidx.compose.animation.core.W w = this.$transition;
        float f10 = G3.f9877a;
        androidx.compose.ui.p pVarB = androidx.compose.ui.a.b(androidx.compose.ui.m.f11532a, AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2
            {
                super(3);
            }

            private static final float invoke$lambda$1(androidx.compose.runtime.Q0 q3) {
                return ((Number) q3.getValue()).floatValue();
            }

            private static final float invoke$lambda$3(androidx.compose.runtime.Q0 q3) {
                return ((Number) q3.getValue()).floatValue();
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j2, int i10) {
                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                c0691n2.U(-1498516085);
                androidx.compose.animation.core.W w3 = w;
                TooltipKt$animateTooltip$2$scale$2 tooltipKt$animateTooltip$2$scale$2 = new p051dc.o() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2$scale$2
                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    }

                    public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j3, int i11) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j3;
                        c0691n3.U(386845748);
                        androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(150, 0, AbstractC0393v.f8274b, 2) : AbstractC0374b.x(75, 0, AbstractC0393v.f8274b, 2);
                        c0691n3.q(false);
                        return yX;
                    }
                };
                c0691n2.U(-1338768149);
                androidx.compose.animation.core.a0 a0Var = androidx.compose.animation.core.b0.f8220a;
                c0691n2.U(-142660079);
                boolean zBooleanValue = ((Boolean) w3.b()).booleanValue();
                c0691n2.U(-1553362193);
                float f11 = zBooleanValue ? 1.0f : 0.8f;
                c0691n2.q(false);
                Float fValueOf = Float.valueOf(f11);
                boolean zBooleanValue2 = ((Boolean) w3.c.getValue()).booleanValue();
                c0691n2.U(-1553362193);
                float f12 = zBooleanValue2 ? 1.0f : 0.8f;
                c0691n2.q(false);
                androidx.compose.animation.core.V vQ = AbstractC0374b.q(w3, fValueOf, Float.valueOf(f12), (InterfaceC0394w) tooltipKt$animateTooltip$2$scale$2.invoke((Object) w3.c(), (Object) c0691n2, (Object) 0), a0Var, c0691n2);
                c0691n2.q(false);
                c0691n2.q(false);
                androidx.compose.animation.core.W w10 = w;
                TooltipKt$animateTooltip$2$alpha$2 tooltipKt$animateTooltip$2$alpha$2 = new p051dc.o() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2$alpha$2
                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    }

                    public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j3, int i11) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j3;
                        c0691n3.U(-281714272);
                        androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(150, 0, AbstractC0393v.f8275d, 2) : AbstractC0374b.x(75, 0, AbstractC0393v.f8275d, 2);
                        c0691n3.q(false);
                        return yX;
                    }
                };
                c0691n2.U(-1338768149);
                c0691n2.U(-142660079);
                boolean zBooleanValue3 = ((Boolean) w10.b()).booleanValue();
                c0691n2.U(2073045083);
                float f13 = zBooleanValue3 ? 1.0f : 0.0f;
                c0691n2.q(false);
                Float fValueOf2 = Float.valueOf(f13);
                boolean zBooleanValue4 = ((Boolean) w10.c.getValue()).booleanValue();
                c0691n2.U(2073045083);
                float f14 = zBooleanValue4 ? 1.0f : 0.0f;
                c0691n2.q(false);
                androidx.compose.animation.core.V vQ2 = AbstractC0374b.q(w10, fValueOf2, Float.valueOf(f14), (InterfaceC0394w) tooltipKt$animateTooltip$2$alpha$2.invoke((Object) w10.c(), (Object) c0691n2, (Object) 0), a0Var, c0691n2);
                c0691n2.q(false);
                c0691n2.q(false);
                androidx.compose.ui.p pVarM = androidx.compose.ui.graphics.C.m(pVar, invoke$lambda$1(vQ), invoke$lambda$1(vQ), invoke$lambda$3(vQ2), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, false, 131064);
                c0691n2.q(false);
                return pVarM;
            }
        });
        p051dc.o oVar = this.$tooltip;
        F3 f11 = this.$scope;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.U(733328855);
        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n2);
        c0691n2.U(-1323940314);
        int i10 = c0691n2.f10798P;
        InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
        InterfaceC0776h.f11724n1.getClass();
        p051dc.a aVar = C0775g.f11719b;
        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarB);
        c0691n2.X();
        if (c0691n2.f10797O) {
            c0691n2.l(aVar);
        } else {
            c0691n2.g0();
        }
        C0663c.R(c0691n2, hC, C0775g.f11722f);
        C0663c.R(c0691n2, interfaceC0688l0M, C0775g.f11721e);
        Function2 function2 = C0775g.f11723g;
        if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i10))) {
            androidx.appcompat.widget.d1.v(i10, c0691n2, i10, function2);
        }
        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
        oVar.invoke(f11, c0691n2, 6);
        c0691n2.q(false);
        androidx.appcompat.widget.d1.z(c0691n2, true, false, false);
    }
}
