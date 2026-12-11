package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.layout.C0750g;
import androidx.compose.ui.layout.InterfaceC0751h;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ImageKt$Image$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ androidx.compose.ui.e $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ AbstractC0738v $colorFilter;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ InterfaceC0751h $contentScale;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ androidx.compose.ui.graphics.painter.b $painter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageKt$Image$2(androidx.compose.ui.graphics.painter.b bVar, String str, androidx.compose.ui.p pVar, androidx.compose.ui.e eVar, InterfaceC0751h interfaceC0751h, float f10, AbstractC0738v abstractC0738v, int i3, int i10) {
        super(2);
        this.$painter = bVar;
        this.$contentDescription = str;
        this.$modifier = pVar;
        this.$alignment = eVar;
        this.$contentScale = interfaceC0751h;
        this.$alpha = f10;
        this.$colorFilter = abstractC0738v;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        androidx.compose.ui.graphics.painter.b bVar = this.$painter;
        final String str = this.$contentDescription;
        androidx.compose.ui.p pVar = this.$modifier;
        androidx.compose.ui.e eVar = this.$alignment;
        InterfaceC0751h interfaceC0751h = this.$contentScale;
        float f10 = this.$alpha;
        AbstractC0738v abstractC0738v = this.$colorFilter;
        int iV = C0663c.V(this.$$changed | 1);
        int i10 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1142754848);
        int i11 = i10 & 4;
        androidx.compose.ui.p pVarB = androidx.compose.ui.m.f11532a;
        androidx.compose.ui.p pVar2 = i11 != 0 ? pVarB : pVar;
        if ((i10 & 8) != 0) {
            eVar = androidx.compose.ui.b.f11019d;
        }
        if ((i10 & 16) != 0) {
            interfaceC0751h = C0750g.f11503a;
        }
        if ((i10 & 32) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 64) != 0) {
            abstractC0738v = null;
        }
        if (str != null) {
            c0691n.U(-175855396);
            boolean zF = c0691n.f(str);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.foundation.ImageKt$Image$semantics$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.k(vVar, str);
                        androidx.compose.ui.semantics.t.p(vVar, 5);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            pVarB = androidx.compose.ui.semantics.n.b(pVarB, false, (Function1) objJ);
        }
        androidx.compose.ui.p pVarG = androidx.compose.ui.draw.f.g(androidx.compose.ui.draw.f.c(pVar2.f0(pVarB)), bVar, eVar, interfaceC0751h, f10, abstractC0738v, 2);
        c0691n.U(544976794);
        int i12 = c0691n.f10798P;
        androidx.compose.ui.p pVarC = androidx.compose.ui.a.c(c0691n, pVarG);
        InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
        InterfaceC0776h.f11724n1.getClass();
        final p051dc.a aVar = C0775g.f11719b;
        c0691n.U(1405779621);
        c0691n.X();
        if (c0691n.f10797O) {
            c0691n.l(new p051dc.a() { // from class: androidx.compose.foundation.ImageKt$Image$$inlined$Layout$1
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
        C0663c.R(c0691n, N.f8366a, C0775g.f11722f);
        C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
        C0663c.R(c0691n, pVarC, C0775g.f11720d);
        Function2 function2 = C0775g.f11723g;
        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
            d1.v(i12, c0691n, i12, function2);
        }
        c0691n.q(true);
        c0691n.q(false);
        c0691n.q(false);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            AbstractC0738v abstractC0738v2 = abstractC0738v;
            InterfaceC0751h interfaceC0751h2 = interfaceC0751h;
            c0699r0S.f10839d = new ImageKt$Image$2(bVar, str, pVar2, eVar, interfaceC0751h2, f10, abstractC0738v2, iV, i10);
        }
    }
}
