package androidx.compose.foundation.text;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ClickableTextKt$ClickableText$6 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onClick;
    final /* synthetic */ Function1 $onHover;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ androidx.compose.ui.text.f $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableTextKt$ClickableText$6(androidx.compose.ui.text.f fVar, Function1 function1, androidx.compose.ui.p pVar, androidx.compose.ui.text.B b10, boolean z10, int i3, int i10, Function1 function2, Function1 function3, int i11, int i12) {
        super(2);
        this.$text = fVar;
        this.$onHover = function1;
        this.$modifier = pVar;
        this.$style = b10;
        this.$softWrap = z10;
        this.$overflow = i3;
        this.$maxLines = i10;
        this.$onTextLayout = function2;
        this.$onClick = function3;
        this.$$changed = i11;
        this.$$default = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x0138  */
    /* JADX WARN: Code duplicated, block: B:107:0x013d  */
    /* JADX WARN: Code duplicated, block: B:108:0x013f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x0147  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e  */
    /* JADX WARN: Code duplicated, block: B:119:0x015e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:130:0x0209  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0118  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        int i17;
        Object objJ;
        Object obj;
        final InterfaceC0662b0 interfaceC0662b0;
        Object objJ2;
        Function1 function1;
        boolean zF;
        Object objJ3;
        C0691n c0691n;
        boolean z11;
        androidx.compose.ui.text.f fVar;
        androidx.compose.ui.p pVar;
        int i18;
        Function1 function2;
        int i19;
        androidx.compose.ui.text.B b10;
        C0699r0 c0699r0S;
        androidx.compose.ui.text.f fVar2 = this.$text;
        Function1 function3 = this.$onHover;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.text.B b11 = this.$style;
        boolean z12 = this.$softWrap;
        int i20 = this.$overflow;
        int i21 = this.$maxLines;
        final Function1 function4 = this.$onTextLayout;
        Function1 function5 = this.$onClick;
        int iV = C0663c.V(this.$$changed | 1);
        int i22 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1020774372);
        if ((i22 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(fVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i22 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.h(function3) ? 32 : 16;
        }
        int i23 = i22 & 4;
        if (i23 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n2.f(pVar2) ? 256 : 128;
        }
        int i24 = i22 & 8;
        if (i24 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.f(b11) ? 2048 : 1024;
        }
        int i25 = i22 & 16;
        if (i25 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.g(z12) ? 16384 : 8192;
        }
        int i26 = i22 & 32;
        if (i26 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.d(i20) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i22 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.d(i21)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                i14 = i22 & 128;
                if (i14 != 0) {
                    if ((iV & 29360128) == 0) {
                        if (c0691n2.h(function4)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                    }
                    if ((i22 & 256) != 0) {
                        if ((234881024 & iV) == 0) {
                            if (c0691n2.h(function5)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                        }
                        if ((191739611 & i10) == 38347922 || !c0691n2.z()) {
                            if (i23 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            }
                            androidx.compose.ui.p pVar3 = pVar2;
                            if (i24 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            androidx.compose.ui.text.B b12 = b11;
                            if (i25 != 0) {
                                z10 = true;
                            } else {
                                z10 = z12;
                            }
                            if (i26 != 0) {
                                i17 = 1;
                            } else {
                                i17 = i20;
                            }
                            if (i12 != 0) {
                                i21 = Integer.MAX_VALUE;
                            }
                            int i27 = i21;
                            if (i14 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke((androidx.compose.ui.text.z) obj2);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            obj = C0681i.f10754a;
                            if (objJ == obj) {
                                objJ = C0663c.J(null, T.f10671f);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ;
                            objJ2 = d1.j(c0691n2, 773894976, -492369756);
                            if (objJ2 == obj) {
                                objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                            }
                            c0691n2.q(false);
                            kotlinx.coroutines.internal.e eVar = ((C0713x) objJ2).f10992a;
                            c0691n2.q(false);
                            ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$1 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar, function3, interfaceC0662b0, function5, null);
                            androidx.compose.ui.input.pointer.h hVar = androidx.compose.ui.input.pointer.x.f11442a;
                            function1 = function5;
                            androidx.compose.ui.p pVarF0 = pVar3.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$1, 4));
                            c0691n2.U(-797090299);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                            objJ3 = c0691n2.J();
                            if (zF || objJ3 == obj) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke((androidx.compose.ui.text.z) obj2);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                        interfaceC0662b0.setValue(zVar);
                                        function4.invoke(zVar);
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i28 = i10 >> 3;
                            int i29 = (i10 & 14) | (i28 & 896) | (i28 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                            Function1 function6 = function4;
                            c0691n = c0691n2;
                            z11 = z10;
                            int i30 = i17;
                            fVar = fVar2;
                            b11 = b12;
                            AbstractC0498e.a(fVar, pVarF0, b11, (Function1) objJ3, i30, z11, i27, 0, null, c0691n, i29, 896);
                            pVar = pVar3;
                            i18 = i27;
                            function2 = function6;
                            i19 = i30;
                        } else {
                            c0691n2.N();
                            function1 = function5;
                            fVar = fVar2;
                            pVar = pVar2;
                            c0691n = c0691n2;
                            function2 = function4;
                            i18 = i21;
                            i19 = i20;
                            z11 = z12;
                        }
                        b10 = b11;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                        }
                    }
                    i16 = 100663296;
                    i10 |= i16;
                    if ((191739611 & i10) == 38347922) {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar4 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b13 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i210 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar2 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$2 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar2, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar2 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF1 = pVar4.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$2, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i211 = i10 >> 3;
                        int i212 = (i10 & 14) | (i211 & 896) | (i211 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function7 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i31 = i17;
                        fVar = fVar2;
                        b11 = b13;
                        AbstractC0498e.a(fVar, pVarF1, b11, (Function1) objJ3, i31, z11, i210, 0, null, c0691n, i212, 896);
                        pVar = pVar4;
                        i18 = i210;
                        function2 = function7;
                        i19 = i31;
                    } else {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar5 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b14 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i213 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar3 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$3 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar3, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar3 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF2 = pVar5.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$3, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i214 = i10 >> 3;
                        int i215 = (i10 & 14) | (i214 & 896) | (i214 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function8 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i32 = i17;
                        fVar = fVar2;
                        b11 = b14;
                        AbstractC0498e.a(fVar, pVarF2, b11, (Function1) objJ3, i32, z11, i213, 0, null, c0691n, i215, 896);
                        pVar = pVar5;
                        i18 = i213;
                        function2 = function8;
                        i19 = i32;
                    }
                    b10 = b11;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                    }
                }
                i15 = 12582912;
                i10 |= i15;
                if ((i22 & 256) != 0) {
                    if ((234881024 & iV) == 0) {
                        if (c0691n2.h(function5)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                    }
                    if ((191739611 & i10) == 38347922) {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar6 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b15 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i216 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar4 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$4 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar4, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar4 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF3 = pVar6.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$4, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i217 = i10 >> 3;
                        int i218 = (i10 & 14) | (i217 & 896) | (i217 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function9 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i33 = i17;
                        fVar = fVar2;
                        b11 = b15;
                        AbstractC0498e.a(fVar, pVarF3, b11, (Function1) objJ3, i33, z11, i216, 0, null, c0691n, i218, 896);
                        pVar = pVar6;
                        i18 = i216;
                        function2 = function9;
                        i19 = i33;
                    } else {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar7 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b16 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i219 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar5 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$5 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar5, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar5 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF4 = pVar7.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$5, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i2110 = i10 >> 3;
                        int i2111 = (i10 & 14) | (i2110 & 896) | (i2110 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function10 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i34 = i17;
                        fVar = fVar2;
                        b11 = b16;
                        AbstractC0498e.a(fVar, pVarF4, b11, (Function1) objJ3, i34, z11, i219, 0, null, c0691n, i2111, 896);
                        pVar = pVar7;
                        i18 = i219;
                        function2 = function10;
                        i19 = i34;
                    }
                    b10 = b11;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                    }
                }
                i16 = 100663296;
                i10 |= i16;
                if ((191739611 & i10) == 38347922) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar8 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b17 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i2112 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar6 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$6 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar6, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar6 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF5 = pVar8.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$6, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i2113 = i10 >> 3;
                    int i2114 = (i10 & 14) | (i2113 & 896) | (i2113 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function11 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i35 = i17;
                    fVar = fVar2;
                    b11 = b17;
                    AbstractC0498e.a(fVar, pVarF5, b11, (Function1) objJ3, i35, z11, i2112, 0, null, c0691n, i2114, 896);
                    pVar = pVar8;
                    i18 = i2112;
                    function2 = function11;
                    i19 = i35;
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar9 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b18 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i2115 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar7 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$7 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar7, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar7 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF6 = pVar9.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$7, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i2116 = i10 >> 3;
                    int i2117 = (i10 & 14) | (i2116 & 896) | (i2116 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function12 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i36 = i17;
                    fVar = fVar2;
                    b11 = b18;
                    AbstractC0498e.a(fVar, pVarF6, b11, (Function1) objJ3, i36, z11, i2115, 0, null, c0691n, i2117, 896);
                    pVar = pVar9;
                    i18 = i2115;
                    function2 = function12;
                    i19 = i36;
                }
                b10 = b11;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            i14 = i22 & 128;
            if (i14 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.h(function4)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                if ((i22 & 256) != 0) {
                    if ((234881024 & iV) == 0) {
                        if (c0691n2.h(function5)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                    }
                    if ((191739611 & i10) == 38347922) {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar10 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b19 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i2118 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar8 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$8 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar8, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar8 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF7 = pVar10.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$8, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i2119 = i10 >> 3;
                        int i21110 = (i10 & 14) | (i2119 & 896) | (i2119 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function13 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i37 = i17;
                        fVar = fVar2;
                        b11 = b19;
                        AbstractC0498e.a(fVar, pVarF7, b11, (Function1) objJ3, i37, z11, i2118, 0, null, c0691n, i21110, 896);
                        pVar = pVar10;
                        i18 = i2118;
                        function2 = function13;
                        i19 = i37;
                    } else {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar11 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b110 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i21111 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar9 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$9 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar9, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar9 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF8 = pVar11.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$9, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i21112 = i10 >> 3;
                        int i21113 = (i10 & 14) | (i21112 & 896) | (i21112 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function14 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i38 = i17;
                        fVar = fVar2;
                        b11 = b110;
                        AbstractC0498e.a(fVar, pVarF8, b11, (Function1) objJ3, i38, z11, i21111, 0, null, c0691n, i21113, 896);
                        pVar = pVar11;
                        i18 = i21111;
                        function2 = function14;
                        i19 = i38;
                    }
                    b10 = b11;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                    }
                }
                i16 = 100663296;
                i10 |= i16;
                if ((191739611 & i10) == 38347922) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar12 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b111 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i21114 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar10 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$10 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar10, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar10 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF9 = pVar12.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$10, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i21115 = i10 >> 3;
                    int i21116 = (i10 & 14) | (i21115 & 896) | (i21115 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function15 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i39 = i17;
                    fVar = fVar2;
                    b11 = b111;
                    AbstractC0498e.a(fVar, pVarF9, b11, (Function1) objJ3, i39, z11, i21114, 0, null, c0691n, i21116, 896);
                    pVar = pVar12;
                    i18 = i21114;
                    function2 = function15;
                    i19 = i39;
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar13 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b112 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i21117 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar11 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$11 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar11, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar11 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF10 = pVar13.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$11, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i21118 = i10 >> 3;
                    int i21119 = (i10 & 14) | (i21118 & 896) | (i21118 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function16 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i310 = i17;
                    fVar = fVar2;
                    b11 = b112;
                    AbstractC0498e.a(fVar, pVarF10, b11, (Function1) objJ3, i310, z11, i21117, 0, null, c0691n, i21119, 896);
                    pVar = pVar13;
                    i18 = i21117;
                    function2 = function16;
                    i19 = i310;
                }
                b10 = b11;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                }
            }
            i15 = 12582912;
            i10 |= i15;
            if ((i22 & 256) != 0) {
                if ((234881024 & iV) == 0) {
                    if (c0691n2.h(function5)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                }
                if ((191739611 & i10) == 38347922) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar14 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b113 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i211110 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar12 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$12 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar12, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar12 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF11 = pVar14.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$12, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i211111 = i10 >> 3;
                    int i211112 = (i10 & 14) | (i211111 & 896) | (i211111 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function17 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i311 = i17;
                    fVar = fVar2;
                    b11 = b113;
                    AbstractC0498e.a(fVar, pVarF11, b11, (Function1) objJ3, i311, z11, i211110, 0, null, c0691n, i211112, 896);
                    pVar = pVar14;
                    i18 = i211110;
                    function2 = function17;
                    i19 = i311;
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar15 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b114 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i211113 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar13 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$13 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar13, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar13 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF12 = pVar15.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$13, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i211114 = i10 >> 3;
                    int i211115 = (i10 & 14) | (i211114 & 896) | (i211114 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function18 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i312 = i17;
                    fVar = fVar2;
                    b11 = b114;
                    AbstractC0498e.a(fVar, pVarF12, b11, (Function1) objJ3, i312, z11, i211113, 0, null, c0691n, i211115, 896);
                    pVar = pVar15;
                    i18 = i211113;
                    function2 = function18;
                    i19 = i312;
                }
                b10 = b11;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                }
            }
            i16 = 100663296;
            i10 |= i16;
            if ((191739611 & i10) == 38347922) {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar16 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b115 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i211116 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar14 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$14 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar14, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar14 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF13 = pVar16.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$14, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i211117 = i10 >> 3;
                int i211118 = (i10 & 14) | (i211117 & 896) | (i211117 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function19 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i313 = i17;
                fVar = fVar2;
                b11 = b115;
                AbstractC0498e.a(fVar, pVarF13, b11, (Function1) objJ3, i313, z11, i211116, 0, null, c0691n, i211118, 896);
                pVar = pVar16;
                i18 = i211116;
                function2 = function19;
                i19 = i313;
            } else {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar17 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b116 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i211119 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar15 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$15 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar15, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar15 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF14 = pVar17.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$15, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i2111110 = i10 >> 3;
                int i2111111 = (i10 & 14) | (i2111110 & 896) | (i2111110 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function110 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i314 = i17;
                fVar = fVar2;
                b11 = b116;
                AbstractC0498e.a(fVar, pVarF14, b11, (Function1) objJ3, i314, z11, i211119, 0, null, c0691n, i2111111, 896);
                pVar = pVar17;
                i18 = i211119;
                function2 = function110;
                i19 = i314;
            }
            b10 = b11;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i22 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.d(i21)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            i14 = i22 & 128;
            if (i14 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.h(function4)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                if ((i22 & 256) != 0) {
                    if ((234881024 & iV) == 0) {
                        if (c0691n2.h(function5)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                    }
                    if ((191739611 & i10) == 38347922) {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar18 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b117 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i2111112 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar16 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$16 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar16, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar16 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF15 = pVar18.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$16, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i2111113 = i10 >> 3;
                        int i2111114 = (i10 & 14) | (i2111113 & 896) | (i2111113 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function111 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i315 = i17;
                        fVar = fVar2;
                        b11 = b117;
                        AbstractC0498e.a(fVar, pVarF15, b11, (Function1) objJ3, i315, z11, i2111112, 0, null, c0691n, i2111114, 896);
                        pVar = pVar18;
                        i18 = i2111112;
                        function2 = function111;
                        i19 = i315;
                    } else {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        androidx.compose.ui.p pVar19 = pVar2;
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        androidx.compose.ui.text.B b118 = b11;
                        if (i25 != 0) {
                            z10 = true;
                        } else {
                            z10 = z12;
                        }
                        if (i26 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i20;
                        }
                        if (i12 != 0) {
                            i21 = Integer.MAX_VALUE;
                        }
                        int i2111115 = i21;
                        if (i14 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        obj = C0681i.f10754a;
                        if (objJ == obj) {
                            objJ = C0663c.J(null, T.f10671f);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ;
                        objJ2 = d1.j(c0691n2, 773894976, -492369756);
                        if (objJ2 == obj) {
                            objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                        }
                        c0691n2.q(false);
                        kotlinx.coroutines.internal.e eVar17 = ((C0713x) objJ2).f10992a;
                        c0691n2.q(false);
                        ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$17 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar17, function3, interfaceC0662b0, function5, null);
                        androidx.compose.ui.input.pointer.h hVar17 = androidx.compose.ui.input.pointer.x.f11442a;
                        function1 = function5;
                        androidx.compose.ui.p pVarF16 = pVar19.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$17, 4));
                        c0691n2.U(-797090299);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.text.z) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                    interfaceC0662b0.setValue(zVar);
                                    function4.invoke(zVar);
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i2111116 = i10 >> 3;
                        int i2111117 = (i10 & 14) | (i2111116 & 896) | (i2111116 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                        Function1 function112 = function4;
                        c0691n = c0691n2;
                        z11 = z10;
                        int i316 = i17;
                        fVar = fVar2;
                        b11 = b118;
                        AbstractC0498e.a(fVar, pVarF16, b11, (Function1) objJ3, i316, z11, i2111115, 0, null, c0691n, i2111117, 896);
                        pVar = pVar19;
                        i18 = i2111115;
                        function2 = function112;
                        i19 = i316;
                    }
                    b10 = b11;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                    }
                }
                i16 = 100663296;
                i10 |= i16;
                if ((191739611 & i10) == 38347922) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar110 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b119 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i2111118 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar18 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$18 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar18, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar18 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF17 = pVar110.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$18, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i2111119 = i10 >> 3;
                    int i21111110 = (i10 & 14) | (i2111119 & 896) | (i2111119 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function113 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i317 = i17;
                    fVar = fVar2;
                    b11 = b119;
                    AbstractC0498e.a(fVar, pVarF17, b11, (Function1) objJ3, i317, z11, i2111118, 0, null, c0691n, i21111110, 896);
                    pVar = pVar110;
                    i18 = i2111118;
                    function2 = function113;
                    i19 = i317;
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar111 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b1110 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i21111111 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar19 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$19 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar19, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar19 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF18 = pVar111.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$19, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i21111112 = i10 >> 3;
                    int i21111113 = (i10 & 14) | (i21111112 & 896) | (i21111112 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function114 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i318 = i17;
                    fVar = fVar2;
                    b11 = b1110;
                    AbstractC0498e.a(fVar, pVarF18, b11, (Function1) objJ3, i318, z11, i21111111, 0, null, c0691n, i21111113, 896);
                    pVar = pVar111;
                    i18 = i21111111;
                    function2 = function114;
                    i19 = i318;
                }
                b10 = b11;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                }
            }
            i15 = 12582912;
            i10 |= i15;
            if ((i22 & 256) != 0) {
                if ((234881024 & iV) == 0) {
                    if (c0691n2.h(function5)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                }
                if ((191739611 & i10) == 38347922) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar112 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b1111 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i21111114 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar110 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$110 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar110, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar110 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF19 = pVar112.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$110, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i21111115 = i10 >> 3;
                    int i21111116 = (i10 & 14) | (i21111115 & 896) | (i21111115 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function115 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i319 = i17;
                    fVar = fVar2;
                    b11 = b1111;
                    AbstractC0498e.a(fVar, pVarF19, b11, (Function1) objJ3, i319, z11, i21111114, 0, null, c0691n, i21111116, 896);
                    pVar = pVar112;
                    i18 = i21111114;
                    function2 = function115;
                    i19 = i319;
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar113 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b1112 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i21111117 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar111 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$111 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar111, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar111 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF110 = pVar113.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$111, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i21111118 = i10 >> 3;
                    int i21111119 = (i10 & 14) | (i21111118 & 896) | (i21111118 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function116 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i3110 = i17;
                    fVar = fVar2;
                    b11 = b1112;
                    AbstractC0498e.a(fVar, pVarF110, b11, (Function1) objJ3, i3110, z11, i21111117, 0, null, c0691n, i21111119, 896);
                    pVar = pVar113;
                    i18 = i21111117;
                    function2 = function116;
                    i19 = i3110;
                }
                b10 = b11;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                }
            }
            i16 = 100663296;
            i10 |= i16;
            if ((191739611 & i10) == 38347922) {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar114 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b1113 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i211111110 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar112 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$112 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar112, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar112 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF111 = pVar114.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$112, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i211111111 = i10 >> 3;
                int i211111112 = (i10 & 14) | (i211111111 & 896) | (i211111111 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function117 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i3111 = i17;
                fVar = fVar2;
                b11 = b1113;
                AbstractC0498e.a(fVar, pVarF111, b11, (Function1) objJ3, i3111, z11, i211111110, 0, null, c0691n, i211111112, 896);
                pVar = pVar114;
                i18 = i211111110;
                function2 = function117;
                i19 = i3111;
            } else {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar115 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b1114 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i211111113 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar113 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$113 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar113, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar113 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF112 = pVar115.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$113, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i211111114 = i10 >> 3;
                int i211111115 = (i10 & 14) | (i211111114 & 896) | (i211111114 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function118 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i3112 = i17;
                fVar = fVar2;
                b11 = b1114;
                AbstractC0498e.a(fVar, pVarF112, b11, (Function1) objJ3, i3112, z11, i211111113, 0, null, c0691n, i211111115, 896);
                pVar = pVar115;
                i18 = i211111113;
                function2 = function118;
                i19 = i3112;
            }
            b10 = b11;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        i14 = i22 & 128;
        if (i14 != 0) {
            if ((iV & 29360128) == 0) {
                if (c0691n2.h(function4)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
            }
            if ((i22 & 256) != 0) {
                if ((234881024 & iV) == 0) {
                    if (c0691n2.h(function5)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                }
                if ((191739611 & i10) == 38347922) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar116 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b1115 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i211111116 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar114 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$114 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar114, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar114 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF113 = pVar116.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$114, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i211111117 = i10 >> 3;
                    int i211111118 = (i10 & 14) | (i211111117 & 896) | (i211111117 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function119 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i3113 = i17;
                    fVar = fVar2;
                    b11 = b1115;
                    AbstractC0498e.a(fVar, pVarF113, b11, (Function1) objJ3, i3113, z11, i211111116, 0, null, c0691n, i211111118, 896);
                    pVar = pVar116;
                    i18 = i211111116;
                    function2 = function119;
                    i19 = i3113;
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    androidx.compose.ui.p pVar117 = pVar2;
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    androidx.compose.ui.text.B b1116 = b11;
                    if (i25 != 0) {
                        z10 = true;
                    } else {
                        z10 = z12;
                    }
                    if (i26 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i20;
                    }
                    if (i12 != 0) {
                        i21 = Integer.MAX_VALUE;
                    }
                    int i211111119 = i21;
                    if (i14 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = C0663c.J(null, T.f10671f);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ;
                    objJ2 = d1.j(c0691n2, 773894976, -492369756);
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                    }
                    c0691n2.q(false);
                    kotlinx.coroutines.internal.e eVar115 = ((C0713x) objJ2).f10992a;
                    c0691n2.q(false);
                    ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$115 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar115, function3, interfaceC0662b0, function5, null);
                    androidx.compose.ui.input.pointer.h hVar115 = androidx.compose.ui.input.pointer.x.f11442a;
                    function1 = function5;
                    androidx.compose.ui.p pVarF114 = pVar117.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$115, 4));
                    c0691n2.U(-797090299);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.text.z) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.z zVar) {
                                interfaceC0662b0.setValue(zVar);
                                function4.invoke(zVar);
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i2111111110 = i10 >> 3;
                    int i2111111111 = (i10 & 14) | (i2111111110 & 896) | (i2111111110 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                    Function1 function1110 = function4;
                    c0691n = c0691n2;
                    z11 = z10;
                    int i3114 = i17;
                    fVar = fVar2;
                    b11 = b1116;
                    AbstractC0498e.a(fVar, pVarF114, b11, (Function1) objJ3, i3114, z11, i211111119, 0, null, c0691n, i2111111111, 896);
                    pVar = pVar117;
                    i18 = i211111119;
                    function2 = function1110;
                    i19 = i3114;
                }
                b10 = b11;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
                }
            }
            i16 = 100663296;
            i10 |= i16;
            if ((191739611 & i10) == 38347922) {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar118 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b1117 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i2111111112 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar116 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$116 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar116, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar116 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF115 = pVar118.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$116, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i2111111113 = i10 >> 3;
                int i2111111114 = (i10 & 14) | (i2111111113 & 896) | (i2111111113 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function1111 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i3115 = i17;
                fVar = fVar2;
                b11 = b1117;
                AbstractC0498e.a(fVar, pVarF115, b11, (Function1) objJ3, i3115, z11, i2111111112, 0, null, c0691n, i2111111114, 896);
                pVar = pVar118;
                i18 = i2111111112;
                function2 = function1111;
                i19 = i3115;
            } else {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar119 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b1118 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i2111111115 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar117 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$117 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar117, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar117 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF116 = pVar119.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$117, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i2111111116 = i10 >> 3;
                int i2111111117 = (i10 & 14) | (i2111111116 & 896) | (i2111111116 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function1112 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i3116 = i17;
                fVar = fVar2;
                b11 = b1118;
                AbstractC0498e.a(fVar, pVarF116, b11, (Function1) objJ3, i3116, z11, i2111111115, 0, null, c0691n, i2111111117, 896);
                pVar = pVar119;
                i18 = i2111111115;
                function2 = function1112;
                i19 = i3116;
            }
            b10 = b11;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
            }
        }
        i15 = 12582912;
        i10 |= i15;
        if ((i22 & 256) != 0) {
            if ((234881024 & iV) == 0) {
                if (c0691n2.h(function5)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
            }
            if ((191739611 & i10) == 38347922) {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar1110 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b1119 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i2111111118 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar118 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$118 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar118, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar118 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF117 = pVar1110.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$118, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i2111111119 = i10 >> 3;
                int i21111111110 = (i10 & 14) | (i2111111119 & 896) | (i2111111119 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function1113 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i3117 = i17;
                fVar = fVar2;
                b11 = b1119;
                AbstractC0498e.a(fVar, pVarF117, b11, (Function1) objJ3, i3117, z11, i2111111118, 0, null, c0691n, i21111111110, 896);
                pVar = pVar1110;
                i18 = i2111111118;
                function2 = function1113;
                i19 = i3117;
            } else {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                androidx.compose.ui.p pVar1111 = pVar2;
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                androidx.compose.ui.text.B b11110 = b11;
                if (i25 != 0) {
                    z10 = true;
                } else {
                    z10 = z12;
                }
                if (i26 != 0) {
                    i17 = 1;
                } else {
                    i17 = i20;
                }
                if (i12 != 0) {
                    i21 = Integer.MAX_VALUE;
                }
                int i21111111111 = i21;
                if (i14 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                obj = C0681i.f10754a;
                if (objJ == obj) {
                    objJ = C0663c.J(null, T.f10671f);
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ;
                objJ2 = d1.j(c0691n2, 773894976, -492369756);
                if (objJ2 == obj) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
                }
                c0691n2.q(false);
                kotlinx.coroutines.internal.e eVar119 = ((C0713x) objJ2).f10992a;
                c0691n2.q(false);
                ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$119 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar119, function3, interfaceC0662b0, function5, null);
                androidx.compose.ui.input.pointer.h hVar119 = androidx.compose.ui.input.pointer.x.f11442a;
                function1 = function5;
                androidx.compose.ui.p pVarF118 = pVar1111.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$119, 4));
                c0691n2.U(-797090299);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.text.z) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.text.z zVar) {
                            interfaceC0662b0.setValue(zVar);
                            function4.invoke(zVar);
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i21111111112 = i10 >> 3;
                int i21111111113 = (i10 & 14) | (i21111111112 & 896) | (i21111111112 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
                Function1 function1114 = function4;
                c0691n = c0691n2;
                z11 = z10;
                int i3118 = i17;
                fVar = fVar2;
                b11 = b11110;
                AbstractC0498e.a(fVar, pVarF118, b11, (Function1) objJ3, i3118, z11, i21111111111, 0, null, c0691n, i21111111113, 896);
                pVar = pVar1111;
                i18 = i21111111111;
                function2 = function1114;
                i19 = i3118;
            }
            b10 = b11;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
            }
        }
        i16 = 100663296;
        i10 |= i16;
        if ((191739611 & i10) == 38347922) {
            if (i23 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            androidx.compose.ui.p pVar1112 = pVar2;
            if (i24 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            androidx.compose.ui.text.B b11111 = b11;
            if (i25 != 0) {
                z10 = true;
            } else {
                z10 = z12;
            }
            if (i26 != 0) {
                i17 = 1;
            } else {
                i17 = i20;
            }
            if (i12 != 0) {
                i21 = Integer.MAX_VALUE;
            }
            int i21111111114 = i21;
            if (i14 != 0) {
                function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                    public final void invoke(androidx.compose.ui.text.z zVar) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.text.z) obj2);
                        return kotlin.m.f33901a;
                    }
                };
            }
            c0691n2.U(-492369756);
            objJ = c0691n2.J();
            obj = C0681i.f10754a;
            if (objJ == obj) {
                objJ = C0663c.J(null, T.f10671f);
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ;
            objJ2 = d1.j(c0691n2, 773894976, -492369756);
            if (objJ2 == obj) {
                objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            kotlinx.coroutines.internal.e eVar1110 = ((C0713x) objJ2).f10992a;
            c0691n2.q(false);
            ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$1110 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar1110, function3, interfaceC0662b0, function5, null);
            androidx.compose.ui.input.pointer.h hVar1110 = androidx.compose.ui.input.pointer.x.f11442a;
            function1 = function5;
            androidx.compose.ui.p pVarF119 = pVar1112.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$1110, 4));
            c0691n2.U(-797090299);
            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
            objJ3 = c0691n2.J();
            if (zF) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.text.z) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function4.invoke(zVar);
                    }
                };
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.text.z) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function4.invoke(zVar);
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            int i21111111115 = i10 >> 3;
            int i21111111116 = (i10 & 14) | (i21111111115 & 896) | (i21111111115 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
            Function1 function1115 = function4;
            c0691n = c0691n2;
            z11 = z10;
            int i3119 = i17;
            fVar = fVar2;
            b11 = b11111;
            AbstractC0498e.a(fVar, pVarF119, b11, (Function1) objJ3, i3119, z11, i21111111114, 0, null, c0691n, i21111111116, 896);
            pVar = pVar1112;
            i18 = i21111111114;
            function2 = function1115;
            i19 = i3119;
        } else {
            if (i23 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            androidx.compose.ui.p pVar1113 = pVar2;
            if (i24 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            androidx.compose.ui.text.B b11112 = b11;
            if (i25 != 0) {
                z10 = true;
            } else {
                z10 = z12;
            }
            if (i26 != 0) {
                i17 = 1;
            } else {
                i17 = i20;
            }
            if (i12 != 0) {
                i21 = Integer.MAX_VALUE;
            }
            int i21111111117 = i21;
            if (i14 != 0) {
                function4 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$4
                    public final void invoke(androidx.compose.ui.text.z zVar) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.text.z) obj2);
                        return kotlin.m.f33901a;
                    }
                };
            }
            c0691n2.U(-492369756);
            objJ = c0691n2.J();
            obj = C0681i.f10754a;
            if (objJ == obj) {
                objJ = C0663c.J(null, T.f10671f);
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ;
            objJ2 = d1.j(c0691n2, 773894976, -492369756);
            if (objJ2 == obj) {
                objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            kotlinx.coroutines.internal.e eVar1111 = ((C0713x) objJ2).f10992a;
            c0691n2.q(false);
            ClickableTextKt$ClickableText$pointerInputModifier$1 clickableTextKt$ClickableText$pointerInputModifier$1111 = new ClickableTextKt$ClickableText$pointerInputModifier$1(eVar1111, function3, interfaceC0662b0, function5, null);
            androidx.compose.ui.input.pointer.h hVar1111 = androidx.compose.ui.input.pointer.x.f11442a;
            function1 = function5;
            androidx.compose.ui.p pVarF1110 = pVar1113.f0(new SuspendPointerInputElement(function5, function3, null, clickableTextKt$ClickableText$pointerInputModifier$1111, 4));
            c0691n2.U(-797090299);
            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function4);
            objJ3 = c0691n2.J();
            if (zF) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.text.z) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function4.invoke(zVar);
                    }
                };
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((androidx.compose.ui.text.z) obj2);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.text.z zVar) {
                        interfaceC0662b0.setValue(zVar);
                        function4.invoke(zVar);
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            int i21111111118 = i10 >> 3;
            int i21111111119 = (i10 & 14) | (i21111111118 & 896) | (i21111111118 & 57344) | ((i10 << 3) & 458752) | (i10 & 3670016);
            Function1 function1116 = function4;
            c0691n = c0691n2;
            z11 = z10;
            int i31110 = i17;
            fVar = fVar2;
            b11 = b11112;
            AbstractC0498e.a(fVar, pVarF1110, b11, (Function1) objJ3, i31110, z11, i21111111117, 0, null, c0691n, i21111111119, 896);
            pVar = pVar1113;
            i18 = i21111111117;
            function2 = function1116;
            i19 = i31110;
        }
        b10 = b11;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new ClickableTextKt$ClickableText$6(fVar, function3, pVar, b10, z11, i19, i18, function2, function1, iV, i22);
        }
    }
}
