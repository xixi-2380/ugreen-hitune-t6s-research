package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class IconKt$Icon$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ androidx.compose.ui.graphics.F $bitmap;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ long $tint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconKt$Icon$2(androidx.compose.ui.graphics.F f10, String str, androidx.compose.ui.p pVar, long j, int i3, int i10) {
        super(2);
        this.$bitmap = f10;
        this.$contentDescription = str;
        this.$modifier = pVar;
        this.$tint = j;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        long j;
        androidx.compose.ui.graphics.F f10 = this.$bitmap;
        String str = this.$contentDescription;
        androidx.compose.ui.p pVar2 = this.$modifier;
        long j2 = this.$tint;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        androidx.compose.ui.p pVar3 = AbstractC0613p1.f10390a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1092052280);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(f10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(str) ? 32 : 16;
        }
        int i12 = i11 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar2) ? 256 : 128;
        }
        if ((iV & 3072) == 0) {
            i10 |= ((i11 & 8) == 0 && c0691n.e(j2)) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
            j = j2;
            pVar = pVar2;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if ((i11 & 8) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i10 &= -7169;
                }
            } else {
                c0691n.N();
                if ((i11 & 8) != 0) {
                    i10 &= -7169;
                }
            }
            long j3 = j2;
            androidx.compose.ui.p pVar4 = pVar2;
            c0691n.r();
            c0691n.U(69354988);
            boolean zF = c0691n.f(f10);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new androidx.compose.ui.graphics.painter.a(f10);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0613p1.a((androidx.compose.ui.graphics.painter.a) objJ, str, pVar4, j3, c0691n, i10 & 8176, 0);
            str = str;
            pVar = pVar4;
            j = j3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new IconKt$Icon$2(f10, str, pVar, j, iV, i11);
        }
    }
}
