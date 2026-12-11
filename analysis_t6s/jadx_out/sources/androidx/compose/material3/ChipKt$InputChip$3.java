package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.C0491q;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p285y.AbstractC2209y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ChipKt$InputChip$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $avatar;
    final /* synthetic */ C0491q $border;
    final /* synthetic */ B2 $colors;
    final /* synthetic */ C2 $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ Function2 $leadingIcon;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ Function2 $trailingIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipKt$InputChip$3(boolean z10, p051dc.a aVar, Function2 function2, androidx.compose.ui.p pVar, boolean z11, Function2 function3, Function2 function4, Function2 function5, androidx.compose.ui.graphics.W w, B2 b10, C2 c10, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, int i3, int i10, int i11) {
        super(2);
        this.$selected = z10;
        this.$onClick = aVar;
        this.$label = function2;
        this.$modifier = pVar;
        this.$enabled = z11;
        this.$leadingIcon = function3;
        this.$avatar = function4;
        this.$trailingIcon = function5;
        this.$shape = w;
        this.$colors = b10;
        this.$elevation = c10;
        this.$border = c0491q;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x0344  */
    /* JADX WARN: Code duplicated, block: B:203:0x0396 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x0398  */
    /* JADX WARN: Code duplicated, block: B:206:0x039d  */
    /* JADX WARN: Code duplicated, block: B:209:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:212:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:213:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:215:0x03da  */
    /* JADX WARN: Code duplicated, block: B:216:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:218:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:220:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:224:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:228:0x03fc  */
    /* JADX WARN: Type inference failed for: r2v40, types: [androidx.compose.material3.ChipKt$InputChip$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13;
        int i14;
        androidx.compose.foundation.interaction.m mVar;
        int i15;
        int i16;
        androidx.compose.ui.p pVar;
        float f10;
        final Function2 function2;
        androidx.compose.ui.p pVar2;
        Function2 function3;
        boolean z11;
        C0491q c0491q;
        C2 c10;
        B2 b10;
        androidx.compose.ui.graphics.W w;
        Function2 function4;
        androidx.compose.runtime.internal.a aVar;
        boolean z12;
        boolean z13;
        boolean z14;
        int i17;
        float f11;
        boolean z15;
        androidx.compose.ui.p pVar3;
        Function2 function5;
        p051dc.a aVar2;
        int i18;
        int i19;
        C0691n c0691n;
        boolean z16;
        androidx.compose.foundation.interaction.m mVar2;
        Function2 function6;
        final float f12;
        boolean z17 = this.$selected;
        p051dc.a aVar3 = this.$onClick;
        Function2 function7 = this.$label;
        androidx.compose.ui.p pVar4 = this.$modifier;
        boolean z18 = this.$enabled;
        Function2 function8 = this.$leadingIcon;
        Function2 function9 = this.$avatar;
        Function2 function10 = this.$trailingIcon;
        androidx.compose.ui.graphics.W wA = this.$shape;
        B2 b11 = this.$colors;
        C2 c11 = this.$elevation;
        C0491q c0491qA = this.$border;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i20 = this.$$default;
        float f13 = AbstractC0552d0.f10128a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1658928131);
        int i21 = 2;
        if ((i20 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = iV | (c0691n2.g(z17) ? 4 : 2);
        } else {
            i10 = iV;
        }
        int i22 = 16;
        if ((i20 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(aVar3) ? 32 : 16;
        }
        int i23 = i10;
        if ((i20 & 4) != 0) {
            i23 |= 384;
            z10 = z17;
        } else {
            z10 = z17;
            if ((iV & 384) == 0) {
                i23 |= c0691n2.h(function7) ? 256 : 128;
            }
        }
        int i24 = i20 & 8;
        if (i24 != 0) {
            i23 |= 3072;
            i11 = i24;
        } else {
            i11 = i24;
            if ((iV & 3072) == 0) {
                i23 |= c0691n2.f(pVar4) ? 2048 : 1024;
            }
        }
        int i25 = i20 & 16;
        if (i25 != 0) {
            i23 |= 24576;
            i12 = i25;
        } else {
            i12 = i25;
            if ((iV & 24576) == 0) {
                i23 |= c0691n2.g(z18) ? 16384 : 8192;
            }
        }
        int i26 = i20 & 32;
        int i27 = 196608;
        if (i26 != 0) {
            i23 |= i27;
        } else if ((iV & 196608) == 0) {
            i27 = c0691n2.h(function8) ? 131072 : DataUtil.SIZE_64K;
            i23 |= i27;
        }
        int i28 = i20 & 64;
        int i29 = 1572864;
        if (i28 != 0) {
            i23 |= i29;
        } else if ((iV & 1572864) == 0) {
            i29 = c0691n2.h(function9) ? 1048576 : 524288;
            i23 |= i29;
        }
        int i30 = i20 & 128;
        int i31 = 12582912;
        if (i30 != 0) {
            i23 |= i31;
        } else if ((iV & 12582912) == 0) {
            i31 = c0691n2.h(function10) ? 8388608 : 4194304;
            i23 |= i31;
        }
        if ((iV & 100663296) == 0) {
            i23 |= ((i20 & 256) == 0 && c0691n2.f(wA)) ? 67108864 : 33554432;
        }
        if ((805306368 & iV) == 0) {
            i23 |= ((i20 & 512) == 0 && c0691n2.f(b11)) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((iV2 & 6) == 0) {
            if ((i20 & 1024) == 0 && c0691n2.f(c11)) {
                i21 = 4;
            }
            i13 = iV2 | i21;
        } else {
            i13 = iV2;
        }
        if ((iV2 & 48) == 0) {
            int i32 = i13;
            if ((i20 & 2048) == 0 && c0691n2.f(c0491qA)) {
                i22 = 32;
            }
            i13 = i32 | i22;
        }
        int i33 = i20 & 4096;
        if (i33 != 0) {
            i16 = i13 | 384;
            i14 = i33;
            mVar = mVar3;
            i15 = iV2;
        } else {
            int i34 = i13;
            i14 = i33;
            if ((iV2 & 384) == 0) {
                mVar = mVar3;
                i15 = iV2;
                i16 = i34 | (c0691n2.f(mVar) ? 256 : 128);
            } else {
                mVar = mVar3;
                i15 = iV2;
                i16 = i34;
            }
        }
        androidx.compose.foundation.interaction.m mVar4 = mVar;
        if ((i23 & 306783379) == 306783378 && (i16 & 147) == 146 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            i18 = iV;
            pVar3 = pVar4;
            z15 = z10;
            aVar2 = aVar3;
            mVar2 = mVar4;
            i19 = i15;
            c0491q = c0491qA;
            c10 = c11;
            b10 = b11;
            w = wA;
            function4 = function10;
            function6 = function9;
            function3 = function8;
            z16 = z18;
            function5 = function7;
        } else {
            c0691n2.P();
            androidx.compose.runtime.internal.a aVarB = null;
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i11 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                }
                if (i12 != 0) {
                    pVar = pVar4;
                    z18 = true;
                }
                if (i26 != 0) {
                    function8 = null;
                }
                if (i28 != 0) {
                    function9 = null;
                }
                if (i30 != 0) {
                    function10 = null;
                }
                if ((i20 & 256) != 0) {
                    float f14 = AbstractC0622r1.f10434a;
                    c0691n2.U(1052444143);
                    wA = J2.a(AbstractC2209y.c, c0691n2);
                    c0691n2.q(false);
                    i23 &= -234881025;
                }
                int i35 = i16;
                if ((i20 & 512) != 0) {
                    float f15 = AbstractC0622r1.f10434a;
                    c0691n2.U(-770375587);
                    C0562f0 c0562f0 = (C0562f0) c0691n2.k(AbstractC0572h0.f10251a);
                    b11 = c0562f0.f10178Y;
                    if (b11 == null) {
                        long j = C0737u.f11262e;
                        B2 b12 = new B2(j, AbstractC0572h0.c(c0562f0, AbstractC2209y.f39095l), AbstractC0572h0.c(c0562f0, AbstractC2209y.f39101r), AbstractC0572h0.c(c0562f0, AbstractC2209y.f39104u), j, C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, AbstractC2209y.f39089d)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, AbstractC2209y.f39099p)), C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, AbstractC2209y.f39102s)), AbstractC0572h0.c(c0562f0, AbstractC2209y.f39094i), C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, AbstractC2209y.f39090e)), AbstractC0572h0.c(c0562f0, AbstractC2209y.j), AbstractC0572h0.c(c0562f0, AbstractC2209y.f39100q), AbstractC0572h0.c(c0562f0, AbstractC2209y.f39103t));
                        c0562f0.f10178Y = b12;
                        b11 = b12;
                        z11 = false;
                        f10 = 0.38f;
                    } else {
                        f10 = 0.38f;
                        z11 = false;
                    }
                    c0691n2.q(z11);
                    i23 &= -1879048193;
                } else {
                    pVar = pVar;
                    f10 = 0.38f;
                }
                if ((i20 & 1024) != 0) {
                    float f16 = AbstractC0622r1.f10434a;
                    c0691n2.U(1745270109);
                    float f17 = AbstractC2209y.f39087a;
                    C2 c12 = new C2(f17, f17, f17, f17, AbstractC2209y.f39092g, f17);
                    c0691n2.q(false);
                    i16 = i35 & (-15);
                    c11 = c12;
                } else {
                    i16 = i35;
                }
                if ((i20 & 2048) != 0) {
                    float f18 = AbstractC0622r1.f10434a;
                    c0691n2.U(2050575347);
                    long jD = AbstractC0572h0.d(AbstractC2209y.f39096m, c0691n2);
                    long j2 = C0737u.f11262e;
                    int i36 = i16;
                    long jB = C0737u.b(0.12f, AbstractC0572h0.d(AbstractC2209y.f39091f, c0691n2));
                    float f19 = AbstractC2209y.f39097n;
                    float f20 = AbstractC2209y.k;
                    if (z18) {
                        if (z10) {
                            jB = j2;
                        } else {
                            jB = jD;
                        }
                    } else if (z10) {
                        jB = j2;
                    }
                    if (z10) {
                        f19 = f20;
                    }
                    c0491qA = AbstractC0446i.a(f19, jB);
                    c0691n2.q(false);
                    i16 = i36 & (-113);
                }
                if (i14 != 0) {
                    c0691n2.U(-1371993939);
                    Object objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    function2 = function9;
                    i15 = i15;
                    mVar4 = (androidx.compose.foundation.interaction.m) objJ;
                    function3 = function8;
                    pVar2 = pVar;
                } else {
                    function2 = function9;
                    pVar2 = pVar;
                }
                c0491q = c0491qA;
                c10 = c11;
                b10 = b11;
                w = wA;
                function4 = function10;
                c0691n2.r();
                c0691n2.U(-1371993712);
                if (function2 == null) {
                    if (z18) {
                        f12 = 1.0f;
                    } else {
                        f12 = f10;
                    }
                    final androidx.compose.ui.graphics.W wA2 = J2.a(AbstractC2209y.f39098o, c0691n2);
                    aVarB = androidx.compose.runtime.internal.b.b(c0691n2, 1154227507, new Function2() { // from class: androidx.compose.material3.ChipKt$InputChip$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i37) {
                            if ((i37 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(946467138);
                            boolean zC = c0691n4.c(f12) | c0691n4.f(wA2);
                            final float f21 = f12;
                            final androidx.compose.ui.graphics.W w3 = wA2;
                            Object objJ2 = c0691n4.J();
                            if (zC || objJ2 == C0681i.f10754a) {
                                objJ2 = new Function1() { // from class: androidx.compose.material3.ChipKt$InputChip$2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.graphics.D) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.D d10) {
                                        androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                                        t3.a(f21);
                                        t3.m(w3);
                                        t3.e(true);
                                    }
                                };
                                c0691n4.d0(objJ2);
                            }
                            c0691n4.q(false);
                            androidx.compose.ui.p pVarL = androidx.compose.ui.graphics.C.l(androidx.compose.ui.m.f11532a, (Function1) objJ2);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                            Function2 function11 = function2;
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            int i38 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar4 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar4);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function12 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i38))) {
                                androidx.appcompat.widget.d1.v(i38, c0691n4, i38, function12);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function11, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    });
                }
                aVar = aVarB;
                c0691n2.q(false);
                androidx.compose.ui.text.B bA = Q3.a((O3) c0691n2.k(Q3.f9996a), AbstractC2209y.f39093h);
                float f21 = AbstractC0622r1.f10434a;
                if (aVar != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (function3 != null) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (function4 != null) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z12 && z13) {
                    f11 = 8;
                    i17 = 4;
                } else {
                    i17 = 4;
                    f11 = 4;
                }
                if (z14) {
                    i17 = 8;
                }
                Function2 function11 = function2;
                androidx.compose.foundation.layout.W wC = AbstractC0451b.c(f11, CropImageView.DEFAULT_ASPECT_RATIO, i17, CropImageView.DEFAULT_ASPECT_RATIO, 10);
                int i37 = i23 << 3;
                int i38 = (i23 & 14) | ((i23 >> 6) & 112) | (i37 & 896) | ((i23 >> 3) & 7168) | ((i23 << 6) & 57344) | (3670016 & i37) | (234881024 & i37) | (i37 & 1879048192);
                int i39 = i16 << 3;
                int i40 = ((i23 >> 27) & 14) | 3072 | (i39 & 112) | (i39 & 896) | ((i16 << 9) & 458752);
                z15 = z10;
                pVar3 = pVar2;
                boolean z19 = z18;
                function5 = function7;
                aVar2 = aVar3;
                i18 = iV;
                i19 = i15;
                c0691n = c0691n2;
                AbstractC0552d0.b(z15, pVar3, aVar2, z19, function5, bA, function3, aVar, function4, w, b10, c10, c0491q, f21, wC, mVar4, c0691n, i38, i40);
                z16 = z19;
                mVar2 = mVar4;
                function6 = function11;
            } else {
                c0691n2.N();
                if ((i20 & 256) != 0) {
                    i23 &= -234881025;
                }
                if ((i20 & 512) != 0) {
                    i23 &= -1879048193;
                }
                if ((i20 & 1024) != 0) {
                    i16 &= -15;
                }
                if ((i20 & 2048) != 0) {
                    i16 &= -113;
                }
                function2 = function9;
                pVar2 = pVar4;
                f10 = 0.38f;
            }
            function3 = function8;
            c0491q = c0491qA;
            c10 = c11;
            b10 = b11;
            w = wA;
            function4 = function10;
            c0691n2.r();
            c0691n2.U(-1371993712);
            if (function2 == null) {
                if (z18) {
                    f12 = 1.0f;
                } else {
                    f12 = f10;
                }
                final androidx.compose.ui.graphics.W wA3 = J2.a(AbstractC2209y.f39098o, c0691n2);
                aVarB = androidx.compose.runtime.internal.b.b(c0691n2, 1154227507, new Function2() { // from class: androidx.compose.material3.ChipKt$InputChip$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i310) {
                        if ((i310 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(946467138);
                        boolean zC = c0691n4.c(f12) | c0691n4.f(wA3);
                        final float f22 = f12;
                        final androidx.compose.ui.graphics.W w3 = wA3;
                        Object objJ2 = c0691n4.J();
                        if (zC || objJ2 == C0681i.f10754a) {
                            objJ2 = new Function1() { // from class: androidx.compose.material3.ChipKt$InputChip$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.graphics.D) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.graphics.D d10) {
                                    androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                                    t3.a(f22);
                                    t3.m(w3);
                                    t3.e(true);
                                }
                            };
                            c0691n4.d0(objJ2);
                        }
                        c0691n4.q(false);
                        androidx.compose.ui.p pVarL = androidx.compose.ui.graphics.C.l(androidx.compose.ui.m.f11532a, (Function1) objJ2);
                        androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                        Function2 function12 = function2;
                        c0691n4.U(733328855);
                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                        c0691n4.U(-1323940314);
                        int i311 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar4 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar4);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hC, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function13 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i311))) {
                            androidx.appcompat.widget.d1.v(i311, c0691n4, i311, function13);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        androidx.appcompat.widget.d1.D(function12, c0691n4, 0, false, true);
                        c0691n4.q(false);
                        c0691n4.q(false);
                    }
                });
            }
            aVar = aVarB;
            c0691n2.q(false);
            androidx.compose.ui.text.B bA2 = Q3.a((O3) c0691n2.k(Q3.f9996a), AbstractC2209y.f39093h);
            float f22 = AbstractC0622r1.f10434a;
            if (aVar != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (function3 != null) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (function4 != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z12) {
                i17 = 4;
                f11 = 4;
            } else {
                i17 = 4;
                f11 = 4;
            }
            if (z14) {
                i17 = 8;
            }
            Function2 function12 = function2;
            androidx.compose.foundation.layout.W wC2 = AbstractC0451b.c(f11, CropImageView.DEFAULT_ASPECT_RATIO, i17, CropImageView.DEFAULT_ASPECT_RATIO, 10);
            int i310 = i23 << 3;
            int i311 = (i23 & 14) | ((i23 >> 6) & 112) | (i310 & 896) | ((i23 >> 3) & 7168) | ((i23 << 6) & 57344) | (3670016 & i310) | (234881024 & i310) | (i310 & 1879048192);
            int i312 = i16 << 3;
            int i41 = ((i23 >> 27) & 14) | 3072 | (i312 & 112) | (i312 & 896) | ((i16 << 9) & 458752);
            z15 = z10;
            pVar3 = pVar2;
            boolean z110 = z18;
            function5 = function7;
            aVar2 = aVar3;
            i18 = iV;
            i19 = i15;
            c0691n = c0691n2;
            AbstractC0552d0.b(z15, pVar3, aVar2, z110, function5, bA2, function3, aVar, function4, w, b10, c10, c0491q, f22, wC2, mVar4, c0691n, i311, i41);
            z16 = z110;
            mVar2 = mVar4;
            function6 = function12;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ChipKt$InputChip$3(z15, aVar2, function5, pVar3, z16, function3, function6, function4, w, b10, c10, c0491q, mVar2, i18, i19, i20);
        }
    }
}
