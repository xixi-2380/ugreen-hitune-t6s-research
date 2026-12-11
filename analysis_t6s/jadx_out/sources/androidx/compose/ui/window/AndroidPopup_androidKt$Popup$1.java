package androidx.compose.ui.window;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.H;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AndroidPopup_androidKt$Popup$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ androidx.compose.ui.e $alignment;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ long $offset;
    final /* synthetic */ p051dc.a $onDismissRequest;
    final /* synthetic */ s $properties;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$1(androidx.compose.ui.e eVar, long j, p051dc.a aVar, s sVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$alignment = eVar;
        this.$offset = j;
        this.$onDismissRequest = aVar;
        this.$properties = sVar;
        this.$content = function2;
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
        s sVar;
        androidx.compose.ui.e eVar = this.$alignment;
        long jK = this.$offset;
        p051dc.a aVar = this.$onDismissRequest;
        s sVar2 = this.$properties;
        Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        H h10 = f.f12511a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(295309329);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(eVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.e(jK) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.h(aVar) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.f(sVar2) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i10 |= 24576;
        } else if ((57344 & iV) == 0) {
            i10 |= c0691n.h(function2) ? 16384 : 8192;
        }
        if ((46811 & i10) == 9362 && c0691n.z()) {
            c0691n.N();
            sVar = sVar2;
        } else {
            if (i12 != 0) {
                eVar = androidx.compose.ui.b.f11017a;
            }
            if (i13 != 0) {
                jK = ve.a.k(0, 0);
            }
            if (i14 != 0) {
                aVar = null;
            }
            if (i15 != 0) {
                sVar2 = new s(false, 63);
            }
            s sVar3 = sVar2;
            T.i iVar = new T.i(jK);
            c0691n.U(511388516);
            boolean zF = c0691n.f(iVar) | c0691n.f(eVar);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new a(eVar, jK);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            f.a((a) objJ, aVar, sVar3, function2, c0691n, (i10 >> 3) & 8176, 0);
            sVar = sVar3;
        }
        androidx.compose.ui.e eVar2 = eVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AndroidPopup_androidKt$Popup$1(eVar2, jK, aVar, sVar, function2, iV, i11);
        }
    }
}
