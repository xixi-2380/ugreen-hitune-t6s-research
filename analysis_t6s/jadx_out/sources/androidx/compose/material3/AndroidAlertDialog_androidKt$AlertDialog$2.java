package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p285y.AbstractC2193h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AndroidAlertDialog_androidKt$AlertDialog$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $confirmButton;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ Function2 $dismissButton;
    final /* synthetic */ Function2 $icon;
    final /* synthetic */ long $iconContentColor;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onDismissRequest;
    final /* synthetic */ androidx.compose.ui.window.j $properties;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ Function2 $text;
    final /* synthetic */ long $textContentColor;
    final /* synthetic */ Function2 $title;
    final /* synthetic */ long $titleContentColor;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAlertDialog_androidKt$AlertDialog$2(p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, Function2 function3, Function2 function4, Function2 function5, Function2 function6, androidx.compose.ui.graphics.W w, long j, long j2, long j3, long j9, float f10, androidx.compose.ui.window.j jVar, int i3, int i10, int i11) {
        super(2);
        this.$onDismissRequest = aVar;
        this.$confirmButton = function2;
        this.$modifier = pVar;
        this.$dismissButton = function3;
        this.$icon = function4;
        this.$title = function5;
        this.$text = function6;
        this.$shape = w;
        this.$containerColor = j;
        this.$iconContentColor = j2;
        this.$titleContentColor = j3;
        this.$textContentColor = j9;
        this.$tonalElevation = f10;
        this.$properties = jVar;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        p051dc.a aVar;
        int i11;
        int i12;
        long jD;
        int i13;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.window.j jVar;
        int i17;
        int i18;
        androidx.compose.ui.window.j jVar2;
        Function2 function2;
        androidx.compose.ui.p pVar;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        androidx.compose.ui.graphics.W w;
        long j;
        long j2;
        Function2 function6;
        float f10;
        long j3;
        long j9;
        long j10;
        p051dc.a aVar2 = this.$onDismissRequest;
        final Function2 function7 = this.$confirmButton;
        androidx.compose.ui.p pVar2 = this.$modifier;
        Function2 function8 = this.$dismissButton;
        Function2 function9 = this.$icon;
        Function2 function10 = this.$title;
        Function2 function11 = this.$text;
        androidx.compose.ui.graphics.W wA = this.$shape;
        long jD2 = this.$containerColor;
        long jD3 = this.$iconContentColor;
        long j11 = this.$titleContentColor;
        long j12 = this.$textContentColor;
        float f11 = this.$tonalElevation;
        androidx.compose.ui.window.j jVar3 = this.$properties;
        int iV = C0663c.V(this.$$changed | 1);
        long jD4 = j12;
        int iV2 = C0663c.V(this.$$changed1);
        int i19 = this.$$default;
        float f12 = AbstractC0606o.f10375a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2081346864);
        int i20 = 2;
        if ((i19 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(aVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i21 = 16;
        if ((i19 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function7) ? 32 : 16;
        }
        int i22 = i19 & 4;
        if (i22 != 0) {
            i10 |= 384;
            aVar = aVar2;
        } else {
            aVar = aVar2;
            if ((iV & 384) == 0) {
                i10 |= c0691n.f(pVar2) ? 256 : 128;
            }
        }
        int i23 = i19 & 8;
        if (i23 != 0) {
            i10 |= 3072;
            i11 = i23;
        } else {
            i11 = i23;
            if ((iV & 3072) == 0) {
                i10 |= c0691n.h(function8) ? 2048 : 1024;
            }
        }
        int i24 = i19 & 16;
        if (i24 != 0) {
            i10 |= 24576;
            i12 = i24;
        } else {
            i12 = i24;
            if ((iV & 24576) == 0) {
                i10 |= c0691n.h(function9) ? 16384 : 8192;
            }
        }
        int i25 = i19 & 32;
        int i26 = 196608;
        if (i25 != 0) {
            i10 |= i26;
        } else if ((iV & 196608) == 0) {
            i26 = c0691n.h(function10) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i26;
        }
        int i27 = i19 & 64;
        int i28 = 1572864;
        if (i27 != 0) {
            i10 |= i28;
        } else if ((iV & 1572864) == 0) {
            i28 = c0691n.h(function11) ? 1048576 : 524288;
            i10 |= i28;
        }
        if ((iV & 12582912) == 0) {
            i10 |= ((i19 & 128) == 0 && c0691n.f(wA)) ? 8388608 : 4194304;
        }
        if ((100663296 & iV) == 0) {
            i10 |= ((i19 & 256) == 0 && c0691n.e(jD2)) ? 67108864 : 33554432;
        }
        if ((805306368 & iV) == 0) {
            i10 |= ((i19 & 512) == 0 && c0691n.e(jD3)) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((iV2 & 6) == 0) {
            if ((i19 & 1024) == 0) {
                jD = j11;
                if (c0691n.e(jD)) {
                    i20 = 4;
                }
            } else {
                jD = j11;
            }
            i13 = iV2 | i20;
        } else {
            jD = j11;
            i13 = iV2;
        }
        if ((iV2 & 48) == 0) {
            if ((i19 & 2048) == 0) {
                j10 = jD4;
                if (c0691n.e(j10)) {
                    i21 = 32;
                }
            } else {
                j10 = jD4;
            }
            i13 |= i21;
            jD4 = j10;
        }
        int i29 = i13;
        int i30 = i19 & 4096;
        if (i30 != 0) {
            i14 = i30;
            i16 = i29 | 384;
            i15 = iV2;
        } else {
            i14 = i30;
            i15 = iV2;
            if ((i15 & 384) == 0) {
                int i31 = c0691n.c(f11) ? 256 : 128;
                f11 = f11;
                i16 = i29 | i31;
            } else {
                i16 = i29;
            }
        }
        int i32 = i19 & 8192;
        if (i32 != 0) {
            i17 = i16 | 3072;
            jVar = jVar3;
        } else {
            int i33 = i16;
            if ((i15 & 3072) == 0) {
                jVar = jVar3;
                i17 = i33 | (c0691n.f(jVar) ? 2048 : 1024);
            } else {
                jVar = jVar3;
                i17 = i33;
            }
        }
        androidx.compose.ui.window.j jVar4 = jVar;
        if ((i10 & 306783379) == 306783378 && (i17 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
            j2 = jD3;
            f10 = f11;
            function2 = function7;
            j9 = jD4;
            jVar2 = jVar4;
            j = jD2;
            w = wA;
            function5 = function11;
            function4 = function10;
            function3 = function9;
            function6 = function8;
            pVar = pVar2;
            j3 = jD;
        } else {
            c0691n.P();
            if ((iV & 1) == 0 || c0691n.y()) {
                androidx.compose.ui.p pVar3 = i22 != 0 ? androidx.compose.ui.m.f11532a : pVar2;
                if (i11 != 0) {
                    function8 = null;
                }
                if (i12 != 0) {
                    function9 = null;
                }
                if (i25 != 0) {
                    function10 = null;
                }
                if (i27 != 0) {
                    function11 = null;
                }
                int i34 = i17;
                if ((i19 & 128) != 0) {
                    float f13 = AbstractC0541b.f10105a;
                    c0691n.U(-331760525);
                    wA = J2.a(AbstractC2193h.f38869e, c0691n);
                    c0691n.q(false);
                    i10 &= -29360129;
                }
                if ((i19 & 256) != 0) {
                    float f14 = AbstractC0541b.f10105a;
                    c0691n.U(-285850401);
                    jD2 = AbstractC0572h0.d(AbstractC2193h.c, c0691n);
                    c0691n.q(false);
                    i10 &= -234881025;
                }
                if ((i19 & 512) != 0) {
                    float f15 = AbstractC0541b.f10105a;
                    c0691n.U(1074292351);
                    jD3 = AbstractC0572h0.d(AbstractC2193h.j, c0691n);
                    c0691n.q(false);
                    i10 &= -1879048193;
                }
                if ((i19 & 1024) != 0) {
                    float f16 = AbstractC0541b.f10105a;
                    c0691n.U(11981687);
                    jD = AbstractC0572h0.d(AbstractC2193h.f38870f, c0691n);
                    c0691n.q(false);
                    i18 = i34 & (-15);
                } else {
                    i18 = i34;
                }
                if ((i19 & 2048) != 0) {
                    float f17 = AbstractC0541b.f10105a;
                    c0691n.U(-1352479489);
                    jD4 = AbstractC0572h0.d(AbstractC2193h.f38872h, c0691n);
                    c0691n.q(false);
                    i17 = i18 & (-113);
                } else {
                    i17 = i18;
                }
                if (i14 != 0) {
                    f11 = AbstractC0541b.f10105a;
                }
                if (i32 != 0) {
                    pVar2 = pVar3;
                    jVar4 = new androidx.compose.ui.window.j();
                } else {
                    pVar2 = pVar3;
                }
            } else {
                c0691n.N();
                if ((i19 & 128) != 0) {
                    i10 &= -29360129;
                }
                if ((i19 & 256) != 0) {
                    i10 &= -234881025;
                }
                if ((i19 & 512) != 0) {
                    i10 &= -1879048193;
                }
                if ((i19 & 1024) != 0) {
                    i17 &= -15;
                }
                if ((i19 & 2048) != 0) {
                    i17 &= -113;
                }
            }
            final Function2 function12 = function9;
            final Function2 function13 = function11;
            int i35 = i10;
            final float f18 = f11;
            final Function2 function14 = function8;
            final Function2 function15 = function10;
            final androidx.compose.ui.graphics.W w3 = wA;
            final long j13 = jD2;
            final long j14 = jD3;
            final long j15 = jD;
            final long j16 = jD4;
            c0691n.r();
            androidx.compose.ui.window.j jVar5 = jVar4;
            androidx.compose.ui.p pVar4 = pVar2;
            AbstractC0606o.a(aVar, pVar4, jVar5, androidx.compose.runtime.internal.b.b(c0691n, 461081686, new Function2() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                    if ((i36 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    final Function2 function16 = function14;
                    final Function2 function17 = function7;
                    AbstractC0551d.a(androidx.compose.runtime.internal.b.b(interfaceC0683j2, -3244296, new Function2() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1$1$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i37) {
                            if ((i37 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            float f19 = AbstractC0606o.f10375a;
                            float f20 = AbstractC0606o.f10376b;
                            final Function2 function18 = function16;
                            final Function2 function19 = function17;
                            AbstractC0551d.b(f19, f20, androidx.compose.runtime.internal.b.b(interfaceC0683j3, -909933713, new Function2() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt.AlertDialog.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j4, int i38) {
                                    if ((i38 & 3) == 2) {
                                        C0691n c0691n4 = (C0691n) interfaceC0683j4;
                                        if (c0691n4.z()) {
                                            c0691n4.N();
                                            return;
                                        }
                                    }
                                    Function2 function20 = function18;
                                    C0691n c0691n5 = (C0691n) interfaceC0683j4;
                                    c0691n5.U(-1969500671);
                                    if (function20 != null) {
                                        function20.invoke(c0691n5, 0);
                                    }
                                    c0691n5.q(false);
                                    function19.invoke(c0691n5, 0);
                                }
                            }), interfaceC0683j3, 438);
                        }
                    }), null, function12, function15, function13, w3, j13, f18, AbstractC0572h0.d(AbstractC2193h.f38866a, interfaceC0683j2), j14, j15, j16, interfaceC0683j2, 6, 0, 2);
                }
            }), c0691n, (i35 & 14) | 3072 | ((i35 >> 3) & 112) | ((i17 >> 3) & 896), 0);
            jVar2 = jVar5;
            function2 = function7;
            pVar = pVar4;
            c0691n = c0691n;
            function3 = function12;
            function4 = function15;
            function5 = function13;
            w = w3;
            j = j13;
            j2 = j14;
            function6 = function14;
            f10 = f18;
            j3 = j15;
            j9 = j16;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AndroidAlertDialog_androidKt$AlertDialog$2(aVar, function2, pVar, function6, function3, function4, function5, w, j, j2, j3, j9, f10, jVar2, iV, i15, i19);
        }
    }
}
