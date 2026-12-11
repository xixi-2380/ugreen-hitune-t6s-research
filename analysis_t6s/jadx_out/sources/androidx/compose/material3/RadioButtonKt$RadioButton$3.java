package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0375c;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.lib.gif.GifError;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class RadioButtonKt$RadioButton$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0604n2 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioButtonKt$RadioButton$3(boolean z10, p051dc.a aVar, androidx.compose.ui.p pVar, boolean z11, C0604n2 c0604n2, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$selected = z10;
        this.$onClick = aVar;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$colors = c0604n2;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        boolean z10;
        long j;
        final Object objN;
        p051dc.a aVar;
        androidx.compose.foundation.interaction.m mVar;
        ?? r10;
        int i11;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVarA;
        androidx.compose.foundation.interaction.m mVar2;
        androidx.compose.ui.p pVar2;
        C0604n2 c0604n2;
        boolean z11 = this.$selected;
        p051dc.a aVar2 = this.$onClick;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z12 = this.$enabled;
        C0604n2 c0604n3 = this.$colors;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i12 = this.$$default;
        float f10 = AbstractC0609o2.f10383a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(408580840);
        if ((i12 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z11) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i12 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(aVar2) ? 32 : 16;
        }
        int i13 = i12 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar3) ? 256 : 128;
        }
        int i14 = i12 & 8;
        if (i14 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.g(z12) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i12 & 16) == 0 && c0691n.f(c0604n3)) ? 16384 : 8192;
        }
        int i15 = i12 & 32;
        int i16 = 196608;
        if (i15 != 0) {
            i10 |= i16;
        } else if ((iV & 196608) == 0) {
            i16 = c0691n.f(mVar3) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i16;
        }
        if ((i10 & 74899) == 74898 && c0691n.z()) {
            c0691n.N();
            mVar2 = mVar3;
            iV = iV;
            c0604n2 = c0604n3;
            z10 = z12;
            pVar2 = pVar3;
        } else {
            c0691n.P();
            int i17 = iV & 1;
            androidx.compose.ui.p pVar4 = pVar3;
            androidx.compose.ui.m mVar4 = androidx.compose.ui.m.f11532a;
            Object obj = C0681i.f10754a;
            if (i17 == 0 || c0691n.y()) {
                if (i13 != 0) {
                    pVar4 = mVar4;
                }
                if (i14 != 0) {
                    z12 = true;
                }
                if ((i12 & 16) != 0) {
                    c0691n.U(-1191566130);
                    C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                    C0604n2 c0604n4 = c0562f0.f10197j0;
                    if (c0604n4 == null) {
                        c0604n4 = new C0604n2(AbstractC0572h0.c(c0562f0, p285y.O.f38642d), AbstractC0572h0.c(c0562f0, p285y.O.f38644f), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.O.f38640a)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.O.f38641b)));
                        c0562f0.f10197j0 = c0604n4;
                    }
                    c0604n3 = c0604n4;
                    c0691n.q(false);
                }
                if (i15 != 0) {
                    c0691n.U(735546075);
                    Object objJ = c0691n.J();
                    if (objJ == obj) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
            } else {
                c0691n.N();
            }
            C0604n2 c0604n5 = c0604n3;
            z10 = z12;
            c0691n.r();
            final androidx.compose.runtime.Q0 q0A = AbstractC0375c.a(z11 ? AbstractC0609o2.f10384b / 2 : 0, AbstractC0374b.x(100, 0, null, 6), c0691n, 48, 12);
            c0604n5.getClass();
            c0691n.U(-1840145292);
            if (z10 && z11) {
                j = c0604n5.f10370a;
            } else if (!z10 || z11) {
                j = (z10 || !z11) ? c0604n5.f10372d : c0604n5.c;
            } else {
                j = c0604n5.f10371b;
            }
            if (z10) {
                c0691n.U(-1943768162);
                objN = androidx.compose.animation.K.a(j, AbstractC0374b.x(100, 0, null, 6), c0691n, 48);
                c0691n.q(false);
            } else {
                c0691n.U(-1943768057);
                objN = C0663c.N(new C0737u(j), c0691n);
                c0691n.q(false);
            }
            c0691n.q(false);
            c0691n.U(735546399);
            if (aVar2 != null) {
                r10 = 0;
                aVar = aVar2;
                mVar = mVar3;
                i11 = 2;
                obj = obj;
                z11 = z11;
                pVar = mVar4;
                pVarA = androidx.compose.foundation.selection.a.a(pVar, z11, mVar, androidx.compose.material.ripple.m.a(false, p285y.O.f38643e / 2, 0L, c0691n, 54, 4), z10, new androidx.compose.ui.semantics.h(3), aVar);
            } else {
                aVar = aVar2;
                mVar = mVar3;
                r10 = 0;
                z11 = z11;
                i11 = 2;
                pVar = mVar4;
                pVarA = pVar;
            }
            c0691n.q(r10);
            if (aVar != null) {
                androidx.compose.runtime.R0 r3 = AbstractC0627s1.f10485a;
                pVar = MinimumInteractiveModifier.f9944a;
            }
            androidx.compose.ui.p pVarH = androidx.compose.foundation.layout.j0.h(AbstractC0451b.n(androidx.compose.foundation.layout.j0.r(pVar4.f0(pVar).f0(pVarA), androidx.compose.ui.b.f11019d, i11), AbstractC0609o2.f10383a), p285y.O.c);
            c0691n.U(735547384);
            boolean zF = c0691n.f(objN) | c0691n.f(q0A);
            Object objJ2 = c0691n.J();
            if (zF || objJ2 == obj) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((G.e) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(G.e eVar) {
                        float fK0 = eVar.k0(AbstractC0609o2.c);
                        float f11 = 2;
                        float f12 = fK0 / f11;
                        G.e.Q(eVar, ((C0737u) objN.getValue()).f11265a, eVar.k0(p285y.O.c / f11) - f12, 0L, new G.i(fK0, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30), 0, GifError.ERR_D_DATA_TOO_BIG);
                        if (Float.compare(((T.e) q0A.getValue()).f4783a, 0) > 0) {
                            G.e.Q(eVar, ((C0737u) objN.getValue()).f11265a, eVar.k0(((T.e) q0A.getValue()).f4783a) - f12, 0L, G.h.f2096a, 0, GifError.ERR_D_DATA_TOO_BIG);
                        }
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(r10);
            AbstractC0446i.b(pVarH, (Function1) objJ2, c0691n, r10);
            p051dc.a aVar3 = aVar;
            mVar2 = mVar;
            aVar2 = aVar3;
            pVar2 = pVar4;
            c0604n2 = c0604n5;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new RadioButtonKt$RadioButton$3(z11, aVar2, pVar2, z10, c0604n2, mVar2, iV, i12);
        }
    }
}
