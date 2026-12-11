package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AndroidMenu_androidKt$DropdownMenu$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ long $offset;
    final /* synthetic */ p051dc.a $onDismissRequest;
    final /* synthetic */ androidx.compose.ui.window.s $properties;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidMenu_androidKt$DropdownMenu$3(boolean z10, p051dc.a aVar, androidx.compose.ui.p pVar, long j, androidx.compose.ui.window.s sVar, p051dc.o oVar, int i3, int i10) {
        super(2);
        this.$expanded = z10;
        this.$onDismissRequest = aVar;
        this.$modifier = pVar;
        this.$offset = j;
        this.$properties = sVar;
        this.$content = oVar;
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
        C0691n c0691n;
        androidx.compose.ui.window.s sVar;
        boolean z10 = this.$expanded;
        p051dc.a aVar = this.$onDismissRequest;
        androidx.compose.ui.p pVar = this.$modifier;
        long jB = this.$offset;
        androidx.compose.ui.window.s sVar2 = this.$properties;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(354826666);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.g(z10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(aVar) ? 32 : 16;
        }
        int i12 = i11 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n2.f(pVar) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.e(jB) ? 2048 : 1024;
        }
        int i14 = i11 & 16;
        if (i14 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.f(sVar2) ? 16384 : 8192;
        }
        if ((i11 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.h(oVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            sVar = sVar2;
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            if (i13 != 0) {
                float f10 = 0;
                jB = p195p6.a.b(f10, f10);
            }
            if (i14 != 0) {
                sVar2 = new androidx.compose.ui.window.s(true, 62);
            }
            androidx.compose.foundation.k0 k0VarM = AbstractC0446i.m(c0691n2);
            int i15 = i10 & 8190;
            int i16 = i10 << 3;
            int i17 = (i16 & 3670016) | i15 | (458752 & i16);
            c0691n = c0691n2;
            sVar = sVar2;
            AbstractC0581j.g(z10, aVar, pVar, jB, k0VarM, sVar, oVar, c0691n, i17, 0);
        }
        long j = jB;
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AndroidMenu_androidKt$DropdownMenu$3(z10, aVar, pVar2, j, sVar, oVar, iV, i11);
        }
    }
}
