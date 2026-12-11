package androidx.compose.material3;

import androidx.compose.foundation.layout.C0466q;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ScaffoldKt$Scaffold$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $bottomBar;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ androidx.compose.foundation.layout.q0 $contentWindowInsets;
    final /* synthetic */ Function2 $floatingActionButton;
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function2 $snackbarHost;
    final /* synthetic */ Function2 $topBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$Scaffold$3(androidx.compose.ui.p pVar, Function2 function2, Function2 function3, Function2 function4, Function2 function5, int i3, long j, long j2, androidx.compose.foundation.layout.q0 q0Var, p051dc.o oVar, int i10, int i11) {
        super(2);
        this.$modifier = pVar;
        this.$topBar = function2;
        this.$bottomBar = function3;
        this.$snackbarHost = function4;
        this.$floatingActionButton = function5;
        this.$floatingActionButtonPosition = i3;
        this.$containerColor = j;
        this.$contentColor = j2;
        this.$contentWindowInsets = q0Var;
        this.$content = oVar;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.material3.ScaffoldKt$Scaffold$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.p pVar;
        Function2 function2;
        int i16;
        int i17;
        final Function2 function3;
        final int i18;
        int i19;
        int i20;
        C0691n c0691n;
        long j;
        Function2 function4;
        int i21;
        androidx.compose.ui.p pVar2;
        androidx.compose.ui.p pVar3 = this.$modifier;
        Function2 function5 = this.$topBar;
        final Function2 function6 = this.$bottomBar;
        final Function2 function7 = this.$snackbarHost;
        final Function2 function8 = this.$floatingActionButton;
        int i22 = this.$floatingActionButtonPosition;
        long j2 = this.$containerColor;
        long jB = this.$contentColor;
        final androidx.compose.foundation.layout.q0 q0Var = this.$contentWindowInsets;
        final p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i23 = this.$$default;
        C0682i0 c0682i0 = AbstractC0628s2.f10487a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1219521777);
        int i24 = i23 & 1;
        if (i24 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = iV | (c0691n2.f(pVar3) ? 4 : 2);
        } else {
            i10 = iV;
        }
        int i25 = i23 & 2;
        if (i25 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function5) ? 32 : 16;
        }
        int i26 = i10;
        int i27 = i23 & 4;
        if (i27 != 0) {
            i11 = i26 | 384;
        } else if ((iV & 384) == 0) {
            i11 = i26 | (c0691n2.h(function6) ? 256 : 128);
        } else {
            i11 = i26;
        }
        int i28 = i23 & 8;
        if (i28 != 0) {
            i12 = i11 | 3072;
        } else {
            int i29 = i11;
            if ((iV & 3072) == 0) {
                i12 = i29 | (c0691n2.h(function7) ? 2048 : 1024);
            } else {
                i12 = i29;
            }
        }
        int i30 = i23 & 16;
        if (i30 != 0) {
            i13 = i12 | 24576;
        } else {
            int i31 = i12;
            if ((iV & 24576) == 0) {
                i13 = i31 | (c0691n2.h(function8) ? 16384 : 8192);
            } else {
                i13 = i31;
            }
        }
        int i32 = i23 & 32;
        int i33 = 196608;
        if (i32 != 0) {
            i13 |= i33;
        } else if ((iV & 196608) == 0) {
            i33 = c0691n2.d(i22) ? 131072 : DataUtil.SIZE_64K;
            i13 |= i33;
        }
        if ((iV & 1572864) == 0) {
            i13 |= ((i23 & 64) == 0 && c0691n2.e(j2)) ? 1048576 : 524288;
        }
        if ((iV & 12582912) == 0) {
            i13 |= ((i23 & 128) == 0 && c0691n2.e(jB)) ? 8388608 : 4194304;
        }
        int i34 = i13;
        if ((iV & 100663296) == 0) {
            i14 = i34 | (((i23 & 256) == 0 && c0691n2.f(q0Var)) ? 67108864 : 33554432);
        } else {
            i14 = i34;
        }
        int i35 = i14;
        if ((i23 & 512) != 0) {
            i15 = i35 | 805306368;
        } else if ((iV & 805306368) == 0) {
            i15 = i35 | (c0691n2.h(oVar) ? 536870912 : ClientDefaults.MAX_MSG_SIZE);
        } else {
            i15 = i35;
        }
        int i36 = i15;
        if ((i36 & 306783379) == 306783378 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            function7 = function7;
            function4 = function8;
            i21 = i22;
            jB = jB;
            i19 = iV;
            i20 = i23;
            pVar2 = pVar3;
            function3 = function5;
            j = j2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i24 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i25 != 0) {
                    pVar = pVar3;
                    function2 = AbstractC0607o0.f10377a;
                } else {
                    pVar = pVar3;
                    function2 = function5;
                }
                if (i27 != 0) {
                    function6 = AbstractC0607o0.f10378b;
                }
                if (i28 != 0) {
                    function7 = AbstractC0607o0.c;
                }
                if (i30 != 0) {
                    function8 = AbstractC0607o0.f10379d;
                }
                if (i32 != 0) {
                    i22 = 2;
                }
                if ((i23 & 64) != 0) {
                    j2 = ((C0562f0) c0691n2.k(AbstractC0572h0.f10251a)).f10202n;
                    i16 = i36 & (-3670017);
                } else {
                    i16 = i36;
                }
                if ((i23 & 128) != 0) {
                    jB = AbstractC0572h0.b(j2, c0691n2);
                    i16 &= -29360129;
                }
                if ((i23 & 256) != 0) {
                    c0691n2.U(757124140);
                    c0691n2.U(1816710665);
                    c0691n2.U(-282936756);
                    WeakHashMap weakHashMap = androidx.compose.foundation.layout.s0.x;
                    q0Var = C0466q.f(c0691n2).f8761g;
                    androidx.appcompat.widget.d1.z(c0691n2, false, false, false);
                    i17 = i16 & (-234881025);
                } else {
                    i17 = i16;
                }
                function3 = function2;
                i18 = i22;
            } else {
                c0691n2.N();
                i17 = (i23 & 64) != 0 ? i36 & (-3670017) : i36;
                if ((i23 & 128) != 0) {
                    i17 &= -29360129;
                }
                if ((i23 & 256) != 0) {
                    i17 &= -234881025;
                }
                i23 = i23;
                function3 = function5;
                function7 = function7;
                function8 = function8;
                i18 = i22;
                jB = jB;
                pVar = pVar3;
                function6 = function6;
            }
            c0691n2.r();
            c0691n2.U(-889185358);
            int i37 = (234881024 & i17) ^ 100663296;
            boolean z10 = (i37 > 67108864 && c0691n2.f(q0Var)) || (i17 & 100663296) == 67108864;
            Object objJ = c0691n2.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (z10 || objJ == t3) {
                objJ = new X1(q0Var);
                c0691n2.d0(objJ);
            }
            final X1 x1 = (X1) objJ;
            c0691n2.q(false);
            c0691n2.U(-889185200);
            boolean zF = ((i37 > 67108864 && c0691n2.f(q0Var)) || (i17 & 100663296) == 67108864) | c0691n2.f(x1);
            Object objJ2 = c0691n2.J();
            if (zF || objJ2 == t3) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.foundation.layout.q0) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.q0 q0Var2) {
                        X1 x8 = x1;
                        x8.f10064a.setValue(new androidx.compose.foundation.layout.A(q0Var, q0Var2));
                    }
                };
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarB = androidx.compose.foundation.layout.u0.b(pVar, (Function1) objJ2);
            i19 = iV;
            i20 = i23;
            Function2 function9 = function6;
            int i38 = i17 >> 12;
            c0691n = c0691n2;
            j = j2;
            AbstractC0550c3.a(pVarB, null, j, jB, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, -1979205334, new Function2() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i39) {
                    if ((i39 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    AbstractC0628s2.c(i18, function3, oVar, function7, function8, x1, function6, interfaceC0683j2, 0);
                }
            }), c0691n, (i38 & 896) | 12582912 | (i38 & 7168), UMErrorCode.E_UM_BE_FILE_OVERSIZE);
            function6 = function9;
            function4 = function8;
            i21 = i18;
            pVar2 = pVar;
        }
        androidx.compose.foundation.layout.q0 q0Var2 = q0Var;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ScaffoldKt$Scaffold$3(pVar2, function3, function6, function7, function4, i21, j, jB, q0Var2, oVar, i19, i20);
        }
    }
}
