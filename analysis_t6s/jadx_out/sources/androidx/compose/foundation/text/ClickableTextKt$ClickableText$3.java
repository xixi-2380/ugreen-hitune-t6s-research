package androidx.compose.foundation.text;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ClickableTextKt$ClickableText$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onClick;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ androidx.compose.ui.text.f $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableTextKt$ClickableText$3(androidx.compose.ui.text.f fVar, androidx.compose.ui.p pVar, androidx.compose.ui.text.B b10, boolean z10, int i3, int i10, Function1 function1, Function1 function2, int i11, int i12) {
        super(2);
        this.$text = fVar;
        this.$modifier = pVar;
        this.$style = b10;
        this.$softWrap = z10;
        this.$overflow = i3;
        this.$maxLines = i10;
        this.$onTextLayout = function1;
        this.$onClick = function2;
        this.$$changed = i11;
        this.$$default = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:102:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137  */
    /* JADX WARN: Code duplicated, block: B:108:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x015e  */
    /* JADX WARN: Code duplicated, block: B:112:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x018c  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x010d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        androidx.compose.ui.m mVar;
        androidx.compose.ui.p pVar;
        final Function1 function1;
        Object objJ;
        T t3;
        final InterfaceC0662b0 interfaceC0662b0;
        boolean zF;
        Object objJ2;
        boolean zF2;
        Object objJ3;
        int i15;
        androidx.compose.ui.text.f fVar;
        int i16;
        boolean z10;
        androidx.compose.ui.text.B b10;
        Function1 function2;
        androidx.compose.ui.p pVar2;
        C0699r0 c0699r0S;
        androidx.compose.ui.text.f fVar2 = this.$text;
        androidx.compose.ui.p pVar3 = this.$modifier;
        androidx.compose.ui.text.B b11 = this.$style;
        boolean z11 = this.$softWrap;
        int i17 = this.$overflow;
        int i18 = this.$maxLines;
        Function1 function3 = this.$onTextLayout;
        Function1 function4 = this.$onClick;
        int iV = C0663c.V(this.$$changed | 1);
        int i19 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-246609449);
        if ((i19 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(fVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i20 = i19 & 2;
        if (i20 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.f(pVar3) ? 32 : 16;
        }
        int i21 = i19 & 4;
        if (i21 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(b11) ? 256 : 128;
        }
        int i22 = i19 & 8;
        if (i22 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.g(z11) ? 2048 : 1024;
        }
        int i23 = i19 & 16;
        if (i23 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n.d(i17) ? 16384 : 8192;
        }
        int i24 = i19 & 32;
        if (i24 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n.d(i18) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i19 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n.h(function3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                if ((i19 & 128) != 0) {
                    if ((29360128 & iV) == 0) {
                        if (c0691n.h(function4)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                    }
                    if ((23967451 & i10) == 4793490 || !c0691n.z()) {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i20 != 0) {
                            pVar = mVar;
                        } else {
                            pVar = pVar3;
                        }
                        if (i21 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i22 != 0) {
                            z11 = true;
                        }
                        if (i23 != 0) {
                            i17 = 1;
                        }
                        if (i24 != 0) {
                            i18 = Integer.MAX_VALUE;
                        }
                        if (i12 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        function1 = function3;
                        c0691n.U(-492369756);
                        objJ = c0691n.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n.d0(objJ);
                        }
                        c0691n.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        c0691n.U(-797094589);
                        zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                        objJ2 = c0691n.J();
                        if (zF || objJ2 == t3) {
                            objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                            c0691n.d0(objJ2);
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVarF0 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                        c0691n.U(-797094184);
                        zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                        objJ3 = c0691n.J();
                        if (zF2 || objJ3 == t3) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function1.invoke(zVar);
                                }
                            };
                            c0691n.d0(objJ3);
                        }
                        c0691n.q(false);
                        i15 = i18;
                        boolean z12 = z11;
                        androidx.compose.ui.p pVar4 = pVar;
                        fVar = fVar2;
                        AbstractC0498e.a(fVar, pVarF0, b11, (Function1) objJ3, i17, z12, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                        i16 = i17;
                        z10 = z12;
                        b10 = b11;
                        function2 = function1;
                        pVar2 = pVar4;
                    } else {
                        c0691n.N();
                        function2 = function3;
                        fVar = fVar2;
                        i15 = i18;
                        i16 = i17;
                        z10 = z11;
                        b10 = b11;
                        pVar2 = pVar3;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
                    }
                }
                i14 = 12582912;
                i10 |= i14;
                if ((23967451 & i10) == 4793490) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i20 != 0) {
                        pVar = mVar;
                    } else {
                        pVar = pVar3;
                    }
                    if (i21 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i22 != 0) {
                        z11 = true;
                    }
                    if (i23 != 0) {
                        i17 = 1;
                    }
                    if (i24 != 0) {
                        i18 = Integer.MAX_VALUE;
                    }
                    if (i12 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    function1 = function3;
                    c0691n.U(-492369756);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    c0691n.U(-797094589);
                    zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                    objJ2 = c0691n.J();
                    if (zF) {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarF1 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                    c0691n.U(-797094184);
                    zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                    objJ3 = c0691n.J();
                    if (zF2) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    i15 = i18;
                    boolean z13 = z11;
                    androidx.compose.ui.p pVar5 = pVar;
                    fVar = fVar2;
                    AbstractC0498e.a(fVar, pVarF1, b11, (Function1) objJ3, i17, z13, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                    i16 = i17;
                    z10 = z13;
                    b10 = b11;
                    function2 = function1;
                    pVar2 = pVar5;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i20 != 0) {
                        pVar = mVar;
                    } else {
                        pVar = pVar3;
                    }
                    if (i21 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i22 != 0) {
                        z11 = true;
                    }
                    if (i23 != 0) {
                        i17 = 1;
                    }
                    if (i24 != 0) {
                        i18 = Integer.MAX_VALUE;
                    }
                    if (i12 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    function1 = function3;
                    c0691n.U(-492369756);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    c0691n.U(-797094589);
                    zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                    objJ2 = c0691n.J();
                    if (zF) {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarF2 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                    c0691n.U(-797094184);
                    zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                    objJ3 = c0691n.J();
                    if (zF2) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    i15 = i18;
                    boolean z14 = z11;
                    androidx.compose.ui.p pVar6 = pVar;
                    fVar = fVar2;
                    AbstractC0498e.a(fVar, pVarF2, b11, (Function1) objJ3, i17, z14, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                    i16 = i17;
                    z10 = z14;
                    b10 = b11;
                    function2 = function1;
                    pVar2 = pVar6;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            if ((i19 & 128) != 0) {
                if ((29360128 & iV) == 0) {
                    if (c0691n.h(function4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                }
                if ((23967451 & i10) == 4793490) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i20 != 0) {
                        pVar = mVar;
                    } else {
                        pVar = pVar3;
                    }
                    if (i21 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i22 != 0) {
                        z11 = true;
                    }
                    if (i23 != 0) {
                        i17 = 1;
                    }
                    if (i24 != 0) {
                        i18 = Integer.MAX_VALUE;
                    }
                    if (i12 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    function1 = function3;
                    c0691n.U(-492369756);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    c0691n.U(-797094589);
                    zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                    objJ2 = c0691n.J();
                    if (zF) {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarF3 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                    c0691n.U(-797094184);
                    zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                    objJ3 = c0691n.J();
                    if (zF2) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    i15 = i18;
                    boolean z15 = z11;
                    androidx.compose.ui.p pVar7 = pVar;
                    fVar = fVar2;
                    AbstractC0498e.a(fVar, pVarF3, b11, (Function1) objJ3, i17, z15, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                    i16 = i17;
                    z10 = z15;
                    b10 = b11;
                    function2 = function1;
                    pVar2 = pVar7;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i20 != 0) {
                        pVar = mVar;
                    } else {
                        pVar = pVar3;
                    }
                    if (i21 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i22 != 0) {
                        z11 = true;
                    }
                    if (i23 != 0) {
                        i17 = 1;
                    }
                    if (i24 != 0) {
                        i18 = Integer.MAX_VALUE;
                    }
                    if (i12 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    function1 = function3;
                    c0691n.U(-492369756);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    c0691n.U(-797094589);
                    zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                    objJ2 = c0691n.J();
                    if (zF) {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarF4 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                    c0691n.U(-797094184);
                    zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                    objJ3 = c0691n.J();
                    if (zF2) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    i15 = i18;
                    boolean z16 = z11;
                    androidx.compose.ui.p pVar8 = pVar;
                    fVar = fVar2;
                    AbstractC0498e.a(fVar, pVarF4, b11, (Function1) objJ3, i17, z16, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                    i16 = i17;
                    z10 = z16;
                    b10 = b11;
                    function2 = function1;
                    pVar2 = pVar8;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
                }
            }
            i14 = 12582912;
            i10 |= i14;
            if ((23967451 & i10) == 4793490) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i20 != 0) {
                    pVar = mVar;
                } else {
                    pVar = pVar3;
                }
                if (i21 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i22 != 0) {
                    z11 = true;
                }
                if (i23 != 0) {
                    i17 = 1;
                }
                if (i24 != 0) {
                    i18 = Integer.MAX_VALUE;
                }
                if (i12 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                function1 = function3;
                c0691n.U(-492369756);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                c0691n.U(-797094589);
                zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarF5 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                c0691n.U(-797094184);
                zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                objJ3 = c0691n.J();
                if (zF2) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                i15 = i18;
                boolean z17 = z11;
                androidx.compose.ui.p pVar9 = pVar;
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVarF5, b11, (Function1) objJ3, i17, z17, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                i16 = i17;
                z10 = z17;
                b10 = b11;
                function2 = function1;
                pVar2 = pVar9;
            } else {
                mVar = androidx.compose.ui.m.f11532a;
                if (i20 != 0) {
                    pVar = mVar;
                } else {
                    pVar = pVar3;
                }
                if (i21 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i22 != 0) {
                    z11 = true;
                }
                if (i23 != 0) {
                    i17 = 1;
                }
                if (i24 != 0) {
                    i18 = Integer.MAX_VALUE;
                }
                if (i12 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                function1 = function3;
                c0691n.U(-492369756);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                c0691n.U(-797094589);
                zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarF6 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                c0691n.U(-797094184);
                zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                objJ3 = c0691n.J();
                if (zF2) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                i15 = i18;
                boolean z18 = z11;
                androidx.compose.ui.p pVar10 = pVar;
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVarF6, b11, (Function1) objJ3, i17, z18, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                i16 = i17;
                z10 = z18;
                b10 = b11;
                function2 = function1;
                pVar2 = pVar10;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i19 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n.h(function3)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            if ((i19 & 128) != 0) {
                if ((29360128 & iV) == 0) {
                    if (c0691n.h(function4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                }
                if ((23967451 & i10) == 4793490) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i20 != 0) {
                        pVar = mVar;
                    } else {
                        pVar = pVar3;
                    }
                    if (i21 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i22 != 0) {
                        z11 = true;
                    }
                    if (i23 != 0) {
                        i17 = 1;
                    }
                    if (i24 != 0) {
                        i18 = Integer.MAX_VALUE;
                    }
                    if (i12 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    function1 = function3;
                    c0691n.U(-492369756);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    c0691n.U(-797094589);
                    zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                    objJ2 = c0691n.J();
                    if (zF) {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarF7 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                    c0691n.U(-797094184);
                    zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                    objJ3 = c0691n.J();
                    if (zF2) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    i15 = i18;
                    boolean z19 = z11;
                    androidx.compose.ui.p pVar11 = pVar;
                    fVar = fVar2;
                    AbstractC0498e.a(fVar, pVarF7, b11, (Function1) objJ3, i17, z19, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                    i16 = i17;
                    z10 = z19;
                    b10 = b11;
                    function2 = function1;
                    pVar2 = pVar11;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i20 != 0) {
                        pVar = mVar;
                    } else {
                        pVar = pVar3;
                    }
                    if (i21 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i22 != 0) {
                        z11 = true;
                    }
                    if (i23 != 0) {
                        i17 = 1;
                    }
                    if (i24 != 0) {
                        i18 = Integer.MAX_VALUE;
                    }
                    if (i12 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    function1 = function3;
                    c0691n.U(-492369756);
                    objJ = c0691n.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    c0691n.U(-797094589);
                    zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                    objJ2 = c0691n.J();
                    if (zF) {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    } else {
                        objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarF8 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                    c0691n.U(-797094184);
                    zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                    objJ3 = c0691n.J();
                    if (zF2) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function1.invoke(zVar);
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    i15 = i18;
                    boolean z110 = z11;
                    androidx.compose.ui.p pVar12 = pVar;
                    fVar = fVar2;
                    AbstractC0498e.a(fVar, pVarF8, b11, (Function1) objJ3, i17, z110, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                    i16 = i17;
                    z10 = z110;
                    b10 = b11;
                    function2 = function1;
                    pVar2 = pVar12;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
                }
            }
            i14 = 12582912;
            i10 |= i14;
            if ((23967451 & i10) == 4793490) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i20 != 0) {
                    pVar = mVar;
                } else {
                    pVar = pVar3;
                }
                if (i21 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i22 != 0) {
                    z11 = true;
                }
                if (i23 != 0) {
                    i17 = 1;
                }
                if (i24 != 0) {
                    i18 = Integer.MAX_VALUE;
                }
                if (i12 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                function1 = function3;
                c0691n.U(-492369756);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                c0691n.U(-797094589);
                zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarF9 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                c0691n.U(-797094184);
                zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                objJ3 = c0691n.J();
                if (zF2) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                i15 = i18;
                boolean z111 = z11;
                androidx.compose.ui.p pVar13 = pVar;
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVarF9, b11, (Function1) objJ3, i17, z111, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                i16 = i17;
                z10 = z111;
                b10 = b11;
                function2 = function1;
                pVar2 = pVar13;
            } else {
                mVar = androidx.compose.ui.m.f11532a;
                if (i20 != 0) {
                    pVar = mVar;
                } else {
                    pVar = pVar3;
                }
                if (i21 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i22 != 0) {
                    z11 = true;
                }
                if (i23 != 0) {
                    i17 = 1;
                }
                if (i24 != 0) {
                    i18 = Integer.MAX_VALUE;
                }
                if (i12 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                function1 = function3;
                c0691n.U(-492369756);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                c0691n.U(-797094589);
                zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarF10 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                c0691n.U(-797094184);
                zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                objJ3 = c0691n.J();
                if (zF2) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                i15 = i18;
                boolean z112 = z11;
                androidx.compose.ui.p pVar14 = pVar;
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVarF10, b11, (Function1) objJ3, i17, z112, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                i16 = i17;
                z10 = z112;
                b10 = b11;
                function2 = function1;
                pVar2 = pVar14;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        if ((i19 & 128) != 0) {
            if ((29360128 & iV) == 0) {
                if (c0691n.h(function4)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
            }
            if ((23967451 & i10) == 4793490) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i20 != 0) {
                    pVar = mVar;
                } else {
                    pVar = pVar3;
                }
                if (i21 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i22 != 0) {
                    z11 = true;
                }
                if (i23 != 0) {
                    i17 = 1;
                }
                if (i24 != 0) {
                    i18 = Integer.MAX_VALUE;
                }
                if (i12 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                function1 = function3;
                c0691n.U(-492369756);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                c0691n.U(-797094589);
                zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarF11 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                c0691n.U(-797094184);
                zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                objJ3 = c0691n.J();
                if (zF2) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                i15 = i18;
                boolean z113 = z11;
                androidx.compose.ui.p pVar15 = pVar;
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVarF11, b11, (Function1) objJ3, i17, z113, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                i16 = i17;
                z10 = z113;
                b10 = b11;
                function2 = function1;
                pVar2 = pVar15;
            } else {
                mVar = androidx.compose.ui.m.f11532a;
                if (i20 != 0) {
                    pVar = mVar;
                } else {
                    pVar = pVar3;
                }
                if (i21 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i22 != 0) {
                    z11 = true;
                }
                if (i23 != 0) {
                    i17 = 1;
                }
                if (i24 != 0) {
                    i18 = Integer.MAX_VALUE;
                }
                if (i12 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                function1 = function3;
                c0691n.U(-492369756);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                c0691n.U(-797094589);
                zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarF12 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
                c0691n.U(-797094184);
                zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
                objJ3 = c0691n.J();
                if (zF2) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function1.invoke(zVar);
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                i15 = i18;
                boolean z114 = z11;
                androidx.compose.ui.p pVar16 = pVar;
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVarF12, b11, (Function1) objJ3, i17, z114, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
                i16 = i17;
                z10 = z114;
                b10 = b11;
                function2 = function1;
                pVar2 = pVar16;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
            }
        }
        i14 = 12582912;
        i10 |= i14;
        if ((23967451 & i10) == 4793490) {
            mVar = androidx.compose.ui.m.f11532a;
            if (i20 != 0) {
                pVar = mVar;
            } else {
                pVar = pVar3;
            }
            if (i21 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i22 != 0) {
                z11 = true;
            }
            if (i23 != 0) {
                i17 = 1;
            }
            if (i24 != 0) {
                i18 = Integer.MAX_VALUE;
            }
            if (i12 != 0) {
                function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                    public final void invoke(androidx.compose.ui.text.z zVar) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }
                };
            }
            function1 = function3;
            c0691n.U(-492369756);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = C0663c.J(null, T.f10671f);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ;
            c0691n.U(-797094589);
            zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                c0691n.d0(objJ2);
            } else {
                objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarF13 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
            c0691n.U(-797094184);
            zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
            objJ3 = c0691n.J();
            if (zF2) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function1.invoke(zVar);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function1.invoke(zVar);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            i15 = i18;
            boolean z115 = z11;
            androidx.compose.ui.p pVar17 = pVar;
            fVar = fVar2;
            AbstractC0498e.a(fVar, pVarF13, b11, (Function1) objJ3, i17, z115, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
            i16 = i17;
            z10 = z115;
            b10 = b11;
            function2 = function1;
            pVar2 = pVar17;
        } else {
            mVar = androidx.compose.ui.m.f11532a;
            if (i20 != 0) {
                pVar = mVar;
            } else {
                pVar = pVar3;
            }
            if (i21 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i22 != 0) {
                z11 = true;
            }
            if (i23 != 0) {
                i17 = 1;
            }
            if (i24 != 0) {
                i18 = Integer.MAX_VALUE;
            }
            if (i12 != 0) {
                function3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$1
                    public final void invoke(androidx.compose.ui.text.z zVar) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }
                };
            }
            function1 = function3;
            c0691n.U(-492369756);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = C0663c.J(null, T.f10671f);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ;
            c0691n.U(-797094589);
            zF = c0691n.f(interfaceC0662b0) | c0691n.h(function4);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                c0691n.d0(objJ2);
            } else {
                objJ2 = new ClickableTextKt$ClickableText$pressIndicator$1$1(interfaceC0662b0, function4, null);
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarF14 = pVar.f0(androidx.compose.ui.input.pointer.x.a(mVar, function4, (Function2) objJ2));
            c0691n.U(-797094184);
            zF2 = c0691n.f(interfaceC0662b0) | c0691n.h(function1);
            objJ3 = c0691n.J();
            if (zF2) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function1.invoke(zVar);
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function1.invoke(zVar);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            i15 = i18;
            boolean z116 = z11;
            androidx.compose.ui.p pVar18 = pVar;
            fVar = fVar2;
            AbstractC0498e.a(fVar, pVarF14, b11, (Function1) objJ3, i17, z116, i15, 0, null, c0691n, (58254 & i10) | ((i10 << 6) & 458752) | ((i10 << 3) & 3670016), 896);
            i16 = i17;
            z10 = z116;
            b10 = b11;
            function2 = function1;
            pVar2 = pVar18;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ClickableTextKt$ClickableText$3(fVar, pVar2, b10, z10, i16, i15, function2, function4, iV, i19);
        }
    }
}
