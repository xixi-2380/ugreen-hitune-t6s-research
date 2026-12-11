package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class MaterialThemeKt$MaterialTheme$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0562f0 $colorScheme;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ H2 $shapes;
    final /* synthetic */ O3 $typography;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialThemeKt$MaterialTheme$2(C0562f0 c0562f0, H2 h10, O3 o3, Function2 function2, int i3, int i10) {
        super(2);
        this.$colorScheme = c0562f0;
        this.$shapes = h10;
        this.$typography = o3;
        this.$content = function2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.compose.material3.MaterialThemeKt$MaterialTheme$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        C0562f0 c0562f0 = this.$colorScheme;
        H2 h10 = this.$shapes;
        final O3 o3 = this.$typography;
        final Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2127166334);
        if ((iV & 6) == 0) {
            i10 = (((i11 & 1) == 0 && c0691n.f(c0562f0)) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((iV & 48) == 0) {
            i10 |= ((i11 & 2) == 0 && c0691n.f(h10)) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n.f(o3)) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if ((i11 & 1) != 0) {
                    c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                }
                if ((i11 & 2) != 0) {
                    h10 = (H2) c0691n.k(J2.f9912a);
                }
                if ((i11 & 4) != 0) {
                    o3 = (O3) c0691n.k(Q3.f9996a);
                }
            } else {
                c0691n.N();
            }
            c0691n.r();
            androidx.compose.material.ripple.d dVarA = androidx.compose.material.ripple.m.a(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, c0691n, 0, 7);
            c0691n.U(1866455512);
            long j = c0562f0.f10180a;
            c0691n.U(-314518050);
            boolean zE = c0691n.e(j);
            Object objJ = c0691n.J();
            if (zE || objJ == C0681i.f10754a) {
                objJ = new androidx.compose.foundation.text.selection.S(j, C0737u.b(0.4f, j));
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            c0691n.q(false);
            C0663c.b(new C0698q0[]{AbstractC0572h0.f10251a.b(c0562f0), androidx.compose.foundation.Q.f8367a.b(dVarA), androidx.compose.material.ripple.o.f9771a.b(H1.f9892a), J2.f9912a.b(h10), androidx.compose.foundation.text.selection.T.f9434a.b((androidx.compose.foundation.text.selection.S) objJ), Q3.f9996a.b(o3)}, androidx.compose.runtime.internal.b.b(c0691n, -1066563262, new Function2() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialTheme$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    if ((i12 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    z3.a(o3.j, function2, interfaceC0683j2, 0);
                }
            }), c0691n, 48);
        }
        C0562f0 c0562f1 = c0562f0;
        H2 h11 = h10;
        O3 o5 = o3;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new MaterialThemeKt$MaterialTheme$2(c0562f1, h11, o5, function2, iV, i11);
        }
    }
}
