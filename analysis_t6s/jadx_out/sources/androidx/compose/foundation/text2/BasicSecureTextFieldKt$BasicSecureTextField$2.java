package androidx.compose.foundation.text2;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.k0;
import androidx.compose.foundation.text2.input.internal.AbstractC0529c;
import androidx.compose.foundation.text2.input.o;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.Y;
import androidx.compose.ui.p;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.input.w;
import androidx.compose.ui.text.x;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicSecureTextFieldKt$BasicSecureTextField$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ AbstractC0734q $cursorBrush;
    final /* synthetic */ g $decorator;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ int $imeAction;
    final /* synthetic */ androidx.compose.foundation.text2.input.e $inputTransformation;
    final /* synthetic */ m $interactionSource;
    final /* synthetic */ int $keyboardType;
    final /* synthetic */ p $modifier;
    final /* synthetic */ androidx.compose.foundation.text2.input.d $onSubmit;
    final /* synthetic */ Function2 $onTextLayout;
    final /* synthetic */ Function1 $onValueChange;
    final /* synthetic */ k0 $scrollState;
    final /* synthetic */ int $textObfuscationMode;
    final /* synthetic */ B $textStyle;
    final /* synthetic */ String $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicSecureTextFieldKt$BasicSecureTextField$2(String str, Function1 function1, p pVar, androidx.compose.foundation.text2.input.d dVar, int i3, int i10, int i11, boolean z10, androidx.compose.foundation.text2.input.e eVar, B b10, m mVar, AbstractC0734q abstractC0734q, Function2 function2, g gVar, k0 k0Var, int i12, int i13, int i14) {
        super(2);
        this.$value = str;
        this.$onValueChange = function1;
        this.$modifier = pVar;
        this.$onSubmit = dVar;
        this.$imeAction = i3;
        this.$textObfuscationMode = i10;
        this.$keyboardType = i11;
        this.$enabled = z10;
        this.$inputTransformation = eVar;
        this.$textStyle = b10;
        this.$interactionSource = mVar;
        this.$cursorBrush = abstractC0734q;
        this.$onTextLayout = function2;
        this.$decorator = gVar;
        this.$scrollState = k0Var;
        this.$$changed = i12;
        this.$$changed1 = i13;
        this.$$default = i14;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0162  */
    /* JADX WARN: Code duplicated, block: B:103:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x016b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0174  */
    /* JADX WARN: Code duplicated, block: B:108:0x0177  */
    /* JADX WARN: Code duplicated, block: B:110:0x017b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0181  */
    /* JADX WARN: Code duplicated, block: B:114:0x0186  */
    /* JADX WARN: Code duplicated, block: B:117:0x018e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0195  */
    /* JADX WARN: Code duplicated, block: B:121:0x0199  */
    /* JADX WARN: Code duplicated, block: B:123:0x019f  */
    /* JADX WARN: Code duplicated, block: B:127:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:134:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:147:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:149:0x0201  */
    /* JADX WARN: Code duplicated, block: B:151:0x0209  */
    /* JADX WARN: Code duplicated, block: B:152:0x020c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0211  */
    /* JADX WARN: Code duplicated, block: B:157:0x0223  */
    /* JADX WARN: Code duplicated, block: B:163:0x0251  */
    /* JADX WARN: Code duplicated, block: B:165:0x025b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x028b  */
    /* JADX WARN: Code duplicated, block: B:175:0x028e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0294  */
    /* JADX WARN: Code duplicated, block: B:180:0x0298  */
    /* JADX WARN: Code duplicated, block: B:182:0x029c  */
    /* JADX WARN: Code duplicated, block: B:184:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:186:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:188:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:190:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:192:0x02af  */
    /* JADX WARN: Code duplicated, block: B:194:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:195:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:199:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:206:0x0314  */
    /* JADX WARN: Code duplicated, block: B:209:0x0333  */
    /* JADX WARN: Code duplicated, block: B:212:0x0377 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x0379  */
    /* JADX WARN: Code duplicated, block: B:217:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0102  */
    /* JADX WARN: Code duplicated, block: B:69:0x0107  */
    /* JADX WARN: Code duplicated, block: B:71:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:81:0x0128  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0131  */
    /* JADX WARN: Code duplicated, block: B:87:0x013c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0141  */
    /* JADX WARN: Code duplicated, block: B:91:0x0145  */
    /* JADX WARN: Code duplicated, block: B:93:0x014b  */
    /* JADX WARN: Code duplicated, block: B:94:0x014e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0159  */
    /* JADX WARN: Code duplicated, block: B:99:0x015e  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        p pVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.compose.foundation.text2.input.d dVar;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        g gVar;
        int i32;
        k0 k0Var;
        k0 k0Var2;
        g gVar2;
        p pVar2;
        int i33;
        boolean z10;
        androidx.compose.foundation.text2.input.e eVar;
        B b10;
        m mVar;
        AbstractC0734q abstractC0734q;
        g gVar3;
        int i34;
        k0 k0VarM;
        int i35;
        Object objJ;
        T t3;
        Object objJ2;
        final InterfaceC0662b0 interfaceC0662b0;
        boolean zF;
        Object objJ3;
        C0691n c0691n;
        p pVar3;
        androidx.compose.foundation.text2.input.d dVar2;
        int i36;
        int i37;
        int i38;
        boolean z11;
        androidx.compose.foundation.text2.input.e eVar2;
        B b11;
        m mVar2;
        AbstractC0734q abstractC0734q2;
        Function2 function2;
        g gVar4;
        k0 k0Var3;
        C0699r0 c0699r0S;
        String str = this.$value;
        final Function1 function1 = this.$onValueChange;
        p pVar4 = this.$modifier;
        androidx.compose.foundation.text2.input.d dVar3 = this.$onSubmit;
        int i39 = this.$imeAction;
        int i40 = this.$textObfuscationMode;
        int i41 = this.$keyboardType;
        boolean z12 = this.$enabled;
        androidx.compose.foundation.text2.input.e eVar3 = this.$inputTransformation;
        B b12 = this.$textStyle;
        m mVar3 = this.$interactionSource;
        AbstractC0734q y6 = this.$cursorBrush;
        Function2 function3 = this.$onTextLayout;
        g gVar5 = this.$decorator;
        k0 k0Var4 = this.$scrollState;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        Function2 function4 = function3;
        int i42 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(917546540);
        if ((i42 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = iV | (c0691n2.f(str) ? 4 : 2);
        } else {
            i10 = iV;
        }
        if ((i42 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.h(function1) ? 32 : 16;
        }
        int i43 = i10;
        int i44 = i42 & 4;
        if (i44 != 0) {
            i11 = i43 | 384;
        } else if ((iV & 896) == 0) {
            i11 = i43 | (c0691n2.f(pVar4) ? 256 : 128);
        } else {
            i11 = i43;
        }
        int i45 = i42 & 8;
        if (i45 != 0) {
            i11 |= 3072;
            pVar = pVar4;
        } else {
            pVar = pVar4;
            if ((iV & 7168) == 0) {
                i11 |= c0691n2.f(dVar3) ? 2048 : 1024;
            }
        }
        int i46 = i42 & 16;
        int i47 = 8192;
        if (i46 != 0) {
            i11 |= 24576;
        } else if ((iV & 57344) == 0) {
            i11 |= c0691n2.d(i39) ? 16384 : 8192;
        }
        int i48 = i42 & 32;
        if (i48 == 0) {
            if ((iV & 458752) == 0) {
                i12 = c0691n2.d(i40) ? 131072 : DataUtil.SIZE_64K;
            }
            i13 = i42 & 64;
            if (i13 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.d(i41)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                }
                i15 = i42 & 128;
                if (i15 != 0) {
                    if ((iV & 29360128) == 0) {
                        if (c0691n2.g(z12)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                    }
                    i17 = i42 & 256;
                    if (i17 != 0) {
                        if ((iV & 234881024) == 0) {
                            if (c0691n2.f(eVar3)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                        }
                        i19 = i42 & 512;
                        if (i19 != 0) {
                            if ((iV & 1879048192) == 0) {
                                if (c0691n2.f(b12)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = ClientDefaults.MAX_MSG_SIZE;
                                }
                            }
                            i21 = i42 & 1024;
                            if (i21 != 0) {
                                i22 = iV2 | 6;
                            } else if ((iV2 & 14) == 0) {
                                i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                            } else {
                                i22 = iV2;
                            }
                            i23 = i42 & 2048;
                            if (i23 != 0) {
                                i22 |= 48;
                            } else if ((iV2 & 112) == 0) {
                                i22 |= c0691n2.f(y6) ? 32 : 16;
                            }
                            i24 = i22;
                            dVar = dVar3;
                            i25 = i42 & 4096;
                            if (i25 != 0) {
                                i26 = i25;
                                i28 = i24 | 384;
                                i27 = iV2;
                            } else {
                                i26 = i25;
                                i27 = iV2;
                                if ((i27 & 896) == 0) {
                                    int i49 = c0691n2.h(function4) ? 256 : 128;
                                    function4 = function4;
                                    i28 = i24 | i49;
                                } else {
                                    i28 = i24;
                                }
                            }
                            i29 = i39;
                            i30 = i42 & 8192;
                            if (i30 != 0) {
                                i32 = i28 | 3072;
                                gVar = gVar5;
                            } else {
                                i31 = i28;
                                if ((i27 & 7168) == 0) {
                                    gVar = gVar5;
                                    i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                                } else {
                                    gVar = gVar5;
                                    i32 = i31;
                                }
                            }
                            if ((i27 & 57344) == 0) {
                                if ((i42 & 16384) == 0) {
                                    k0Var = k0Var4;
                                    if (c0691n2.f(k0Var)) {
                                        i47 = 16384;
                                    }
                                } else {
                                    k0Var = k0Var4;
                                }
                                i32 |= i47;
                            } else {
                                k0Var = k0Var4;
                            }
                            k0Var2 = k0Var;
                            gVar2 = gVar;
                            if ((i11 & 1533916891) != 306783378 && (i32 & 46811) == 9362 && c0691n2.z()) {
                                c0691n2.N();
                                c0691n = c0691n2;
                                gVar4 = gVar2;
                                function2 = function4;
                                dVar2 = dVar;
                                k0Var3 = k0Var2;
                                pVar3 = pVar;
                                abstractC0734q2 = y6;
                                mVar2 = mVar3;
                                b11 = b12;
                                eVar2 = eVar3;
                                z11 = z12;
                                i38 = i41;
                                i37 = i40;
                                i36 = i29;
                            } else {
                                c0691n2.P();
                                if ((iV & 1) != 0 || c0691n2.y()) {
                                    if (i44 != 0) {
                                        pVar2 = androidx.compose.ui.m.f11532a;
                                    } else {
                                        pVar2 = pVar;
                                    }
                                    if (i45 != 0) {
                                        dVar = null;
                                    }
                                    if (i46 != 0) {
                                        i29 = 1;
                                    }
                                    if (i48 != 0) {
                                        i40 = 1;
                                    }
                                    if (i13 != 0) {
                                        i41 = 7;
                                    }
                                    if (i15 != 0) {
                                        z12 = true;
                                    }
                                    if (i17 != 0) {
                                        eVar3 = null;
                                    }
                                    if (i19 != 0) {
                                        b12 = B.f12169d;
                                    }
                                    if (i21 != 0) {
                                        mVar3 = null;
                                    }
                                    if (i23 != 0) {
                                        y6 = new Y(C0737u.f11260b);
                                    }
                                    if (i26 != 0) {
                                        function4 = null;
                                    }
                                    if (i30 != 0) {
                                        gVar2 = null;
                                    }
                                    if ((i42 & 16384) != 0) {
                                        i32 &= -57345;
                                        k0VarM = AbstractC0446i.m(c0691n2);
                                        i35 = i40;
                                        i33 = i41;
                                        z10 = z12;
                                        eVar = eVar3;
                                        b10 = b12;
                                        mVar = mVar3;
                                        abstractC0734q = y6;
                                        gVar3 = gVar2;
                                        i34 = i29;
                                    } else {
                                        i33 = i41;
                                        z10 = z12;
                                        eVar = eVar3;
                                        b10 = b12;
                                        mVar = mVar3;
                                        abstractC0734q = y6;
                                        gVar3 = gVar2;
                                        i34 = i29;
                                        k0VarM = k0Var2;
                                        i35 = i40;
                                    }
                                } else {
                                    c0691n2.N();
                                    if ((i42 & 16384) != 0) {
                                        i32 &= -57345;
                                    }
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    pVar2 = pVar;
                                    i35 = i40;
                                    mVar = mVar3;
                                }
                                Function2 function5 = function4;
                                androidx.compose.foundation.text2.input.d dVar4 = dVar;
                                c0691n2.r();
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                t3 = C0681i.f10754a;
                                if (objJ == t3) {
                                    int length = str.length();
                                    objJ = new o(str, x.b(length, length));
                                    c0691n2.d0(objJ);
                                }
                                c0691n2.q(false);
                                o oVar = (o) objJ;
                                c0691n2.U(-492369756);
                                objJ2 = c0691n2.J();
                                if (objJ2 == t3) {
                                    int length2 = str.length();
                                    objJ2 = C0663c.J(new w(str, x.b(length2, length2), 4), T.f10671f);
                                    c0691n2.d0(objJ2);
                                }
                                c0691n2.q(false);
                                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                                w wVar = (w) interfaceC0662b0.getValue();
                                c0691n2.U(1829191301);
                                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                                objJ3 = c0691n2.J();
                                if (zF || objJ3 == t3) {
                                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public final void invoke(w wVar2) {
                                            if (!h.b(wVar2.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                                function1.invoke(wVar2.f12344a.f12237a);
                                            }
                                            interfaceC0662b0.setValue(wVar2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((w) obj);
                                            return kotlin.m.f33901a;
                                        }
                                    };
                                    c0691n2.d0(objJ3);
                                }
                                c0691n2.q(false);
                                int i50 = i11 >> 3;
                                c0691n = c0691n2;
                                c.a(oVar, AbstractC0529c.f(pVar2, oVar, wVar, (Function1) objJ3), dVar4, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function5, gVar3, k0VarM, c0691n, (57344 & i50) | (i50 & 896) | 6 | (i50 & 7168) | (i50 & 458752) | (i50 & 3670016) | (i50 & 29360128) | (i50 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                                pVar3 = pVar2;
                                dVar2 = dVar4;
                                i36 = i34;
                                i37 = i35;
                                i38 = i33;
                                z11 = z10;
                                eVar2 = eVar;
                                b11 = b10;
                                mVar2 = mVar;
                                abstractC0734q2 = abstractC0734q;
                                function2 = function5;
                                gVar4 = gVar3;
                                k0Var3 = k0VarM;
                            }
                            c0699r0S = c0691n.s();
                            if (c0699r0S != null) {
                                c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                            }
                        }
                        i20 = 805306368;
                        i11 |= i20;
                        i21 = i42 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i42 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(y6) ? 32 : 16;
                        }
                        i24 = i22;
                        dVar = dVar3;
                        i25 = i42 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.h(function4)) {
                                }
                                function4 = function4;
                                i28 = i24 | i49;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i39;
                        i30 = i42 & 8192;
                        if (i30 != 0) {
                            i32 = i28 | 3072;
                            gVar = gVar5;
                        } else {
                            i31 = i28;
                            if ((i27 & 7168) == 0) {
                                gVar = gVar5;
                                i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                            } else {
                                gVar = gVar5;
                                i32 = i31;
                            }
                        }
                        if ((i27 & 57344) == 0) {
                            if ((i42 & 16384) == 0) {
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i47 = 16384;
                                }
                            } else {
                                k0Var = k0Var4;
                            }
                            i32 |= i47;
                        } else {
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        gVar2 = gVar;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function6 = function4;
                            androidx.compose.foundation.text2.input.d dVar5 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length3 = str.length();
                                objJ = new o(str, x.b(length3, length3));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar2 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length4 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length4, length4), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar2 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar3) {
                                        if (!h.b(wVar3.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar3.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar3) {
                                        if (!h.b(wVar3.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar3.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i51 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar2, AbstractC0529c.f(pVar2, oVar2, wVar2, (Function1) objJ3), dVar5, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function6, gVar3, k0VarM, c0691n, (57344 & i51) | (i51 & 896) | 6 | (i51 & 7168) | (i51 & 458752) | (i51 & 3670016) | (i51 & 29360128) | (i51 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar5;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function6;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function7 = function4;
                            androidx.compose.foundation.text2.input.d dVar6 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length5 = str.length();
                                objJ = new o(str, x.b(length5, length5));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar3 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length6 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length6, length6), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar3 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar4) {
                                        if (!h.b(wVar4.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar4.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar4);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar4) {
                                        if (!h.b(wVar4.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar4.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar4);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i52 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar3, AbstractC0529c.f(pVar2, oVar3, wVar3, (Function1) objJ3), dVar6, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function7, gVar3, k0VarM, c0691n, (57344 & i52) | (i52 & 896) | 6 | (i52 & 7168) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128) | (i52 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar6;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function7;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                        }
                    }
                    i18 = 100663296;
                    i11 |= i18;
                    i19 = i42 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(b12)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i42 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i42 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(y6) ? 32 : 16;
                        }
                        i24 = i22;
                        dVar = dVar3;
                        i25 = i42 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.h(function4)) {
                                }
                                function4 = function4;
                                i28 = i24 | i49;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i39;
                        i30 = i42 & 8192;
                        if (i30 != 0) {
                            i32 = i28 | 3072;
                            gVar = gVar5;
                        } else {
                            i31 = i28;
                            if ((i27 & 7168) == 0) {
                                gVar = gVar5;
                                i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                            } else {
                                gVar = gVar5;
                                i32 = i31;
                            }
                        }
                        if ((i27 & 57344) == 0) {
                            if ((i42 & 16384) == 0) {
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i47 = 16384;
                                }
                            } else {
                                k0Var = k0Var4;
                            }
                            i32 |= i47;
                        } else {
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        gVar2 = gVar;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function8 = function4;
                            androidx.compose.foundation.text2.input.d dVar7 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length7 = str.length();
                                objJ = new o(str, x.b(length7, length7));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar4 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length8 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length8, length8), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar4 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar5) {
                                        if (!h.b(wVar5.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar5.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar5);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar5) {
                                        if (!h.b(wVar5.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar5.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar5);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i53 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar4, AbstractC0529c.f(pVar2, oVar4, wVar4, (Function1) objJ3), dVar7, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function8, gVar3, k0VarM, c0691n, (57344 & i53) | (i53 & 896) | 6 | (i53 & 7168) | (i53 & 458752) | (i53 & 3670016) | (i53 & 29360128) | (i53 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar7;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function8;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function9 = function4;
                            androidx.compose.foundation.text2.input.d dVar8 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length9 = str.length();
                                objJ = new o(str, x.b(length9, length9));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar5 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length10 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length10, length10), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar5 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar6) {
                                        if (!h.b(wVar6.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar6.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar6) {
                                        if (!h.b(wVar6.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar6.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i54 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar5, AbstractC0529c.f(pVar2, oVar5, wVar5, (Function1) objJ3), dVar8, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function9, gVar3, k0VarM, c0691n, (57344 & i54) | (i54 & 896) | 6 | (i54 & 7168) | (i54 & 458752) | (i54 & 3670016) | (i54 & 29360128) | (i54 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar8;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function9;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function10 = function4;
                        androidx.compose.foundation.text2.input.d dVar9 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length11 = str.length();
                            objJ = new o(str, x.b(length11, length11));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar6 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length12 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length12, length12), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar6 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar7) {
                                    if (!h.b(wVar7.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar7.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar7);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar7) {
                                    if (!h.b(wVar7.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar7.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar7);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i55 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar6, AbstractC0529c.f(pVar2, oVar6, wVar6, (Function1) objJ3), dVar9, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function10, gVar3, k0VarM, c0691n, (57344 & i55) | (i55 & 896) | 6 | (i55 & 7168) | (i55 & 458752) | (i55 & 3670016) | (i55 & 29360128) | (i55 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar9;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function10;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function11 = function4;
                        androidx.compose.foundation.text2.input.d dVar10 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length13 = str.length();
                            objJ = new o(str, x.b(length13, length13));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar7 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length14 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length14, length14), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar7 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar8) {
                                    if (!h.b(wVar8.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar8.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar8);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar8) {
                                    if (!h.b(wVar8.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar8.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar8);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i56 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar7, AbstractC0529c.f(pVar2, oVar7, wVar7, (Function1) objJ3), dVar10, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11, gVar3, k0VarM, c0691n, (57344 & i56) | (i56 & 896) | 6 | (i56 & 7168) | (i56 & 458752) | (i56 & 3670016) | (i56 & 29360128) | (i56 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar10;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function11;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i16 = 12582912;
                i11 |= i16;
                i17 = i42 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.f(eVar3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i42 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(b12)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i42 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i42 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(y6) ? 32 : 16;
                        }
                        i24 = i22;
                        dVar = dVar3;
                        i25 = i42 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.h(function4)) {
                                }
                                function4 = function4;
                                i28 = i24 | i49;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i39;
                        i30 = i42 & 8192;
                        if (i30 != 0) {
                            i32 = i28 | 3072;
                            gVar = gVar5;
                        } else {
                            i31 = i28;
                            if ((i27 & 7168) == 0) {
                                gVar = gVar5;
                                i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                            } else {
                                gVar = gVar5;
                                i32 = i31;
                            }
                        }
                        if ((i27 & 57344) == 0) {
                            if ((i42 & 16384) == 0) {
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i47 = 16384;
                                }
                            } else {
                                k0Var = k0Var4;
                            }
                            i32 |= i47;
                        } else {
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        gVar2 = gVar;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function12 = function4;
                            androidx.compose.foundation.text2.input.d dVar11 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length15 = str.length();
                                objJ = new o(str, x.b(length15, length15));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar8 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length16 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length16, length16), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar8 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar9) {
                                        if (!h.b(wVar9.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar9.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar9);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar9) {
                                        if (!h.b(wVar9.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar9.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar9);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i57 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar8, AbstractC0529c.f(pVar2, oVar8, wVar8, (Function1) objJ3), dVar11, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function12, gVar3, k0VarM, c0691n, (57344 & i57) | (i57 & 896) | 6 | (i57 & 7168) | (i57 & 458752) | (i57 & 3670016) | (i57 & 29360128) | (i57 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar11;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function12;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function13 = function4;
                            androidx.compose.foundation.text2.input.d dVar12 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length17 = str.length();
                                objJ = new o(str, x.b(length17, length17));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar9 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length18 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length18, length18), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar9 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar10) {
                                        if (!h.b(wVar10.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar10.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar10);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar10) {
                                        if (!h.b(wVar10.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar10.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar10);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i58 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar9, AbstractC0529c.f(pVar2, oVar9, wVar9, (Function1) objJ3), dVar12, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function13, gVar3, k0VarM, c0691n, (57344 & i58) | (i58 & 896) | 6 | (i58 & 7168) | (i58 & 458752) | (i58 & 3670016) | (i58 & 29360128) | (i58 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar12;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function13;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function14 = function4;
                        androidx.compose.foundation.text2.input.d dVar13 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length19 = str.length();
                            objJ = new o(str, x.b(length19, length19));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar10 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length110 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length110, length110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar10 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11) {
                                    if (!h.b(wVar11.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11) {
                                    if (!h.b(wVar11.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i59 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar10, AbstractC0529c.f(pVar2, oVar10, wVar10, (Function1) objJ3), dVar13, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function14, gVar3, k0VarM, c0691n, (57344 & i59) | (i59 & 896) | 6 | (i59 & 7168) | (i59 & 458752) | (i59 & 3670016) | (i59 & 29360128) | (i59 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar13;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function14;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function15 = function4;
                        androidx.compose.foundation.text2.input.d dVar14 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length111 = str.length();
                            objJ = new o(str, x.b(length111, length111));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar11 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length112 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length112, length112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar11 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar12) {
                                    if (!h.b(wVar12.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar12.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar12);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar12) {
                                    if (!h.b(wVar12.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar12.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar12);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i510 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar11, AbstractC0529c.f(pVar2, oVar11, wVar11, (Function1) objJ3), dVar14, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function15, gVar3, k0VarM, c0691n, (57344 & i510) | (i510 & 896) | 6 | (i510 & 7168) | (i510 & 458752) | (i510 & 3670016) | (i510 & 29360128) | (i510 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar14;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function15;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i18 = 100663296;
                i11 |= i18;
                i19 = i42 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(b12)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function16 = function4;
                        androidx.compose.foundation.text2.input.d dVar15 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length113 = str.length();
                            objJ = new o(str, x.b(length113, length113));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar12 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length114 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length114, length114), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar12 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar13) {
                                    if (!h.b(wVar13.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar13.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar13);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar13) {
                                    if (!h.b(wVar13.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar13.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar13);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i511 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar12, AbstractC0529c.f(pVar2, oVar12, wVar12, (Function1) objJ3), dVar15, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function16, gVar3, k0VarM, c0691n, (57344 & i511) | (i511 & 896) | 6 | (i511 & 7168) | (i511 & 458752) | (i511 & 3670016) | (i511 & 29360128) | (i511 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar15;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function16;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function17 = function4;
                        androidx.compose.foundation.text2.input.d dVar16 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length115 = str.length();
                            objJ = new o(str, x.b(length115, length115));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar13 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length116 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length116, length116), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar13 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar14) {
                                    if (!h.b(wVar14.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar14.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar14);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar14) {
                                    if (!h.b(wVar14.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar14.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar14);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i512 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar13, AbstractC0529c.f(pVar2, oVar13, wVar13, (Function1) objJ3), dVar16, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function17, gVar3, k0VarM, c0691n, (57344 & i512) | (i512 & 896) | 6 | (i512 & 7168) | (i512 & 458752) | (i512 & 3670016) | (i512 & 29360128) | (i512 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar16;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function17;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function18 = function4;
                    androidx.compose.foundation.text2.input.d dVar17 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length117 = str.length();
                        objJ = new o(str, x.b(length117, length117));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar14 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length118 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length118, length118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar14 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar15) {
                                if (!h.b(wVar15.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar15.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar15);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar15) {
                                if (!h.b(wVar15.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar15.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar15);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i513 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar14, AbstractC0529c.f(pVar2, oVar14, wVar14, (Function1) objJ3), dVar17, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function18, gVar3, k0VarM, c0691n, (57344 & i513) | (i513 & 896) | 6 | (i513 & 7168) | (i513 & 458752) | (i513 & 3670016) | (i513 & 29360128) | (i513 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar17;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function18;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function19 = function4;
                    androidx.compose.foundation.text2.input.d dVar18 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length119 = str.length();
                        objJ = new o(str, x.b(length119, length119));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar15 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length1110 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length1110, length1110), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar15 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar16) {
                                if (!h.b(wVar16.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar16.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar16);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar16) {
                                if (!h.b(wVar16.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar16.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar16);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i514 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar15, AbstractC0529c.f(pVar2, oVar15, wVar15, (Function1) objJ3), dVar18, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function19, gVar3, k0VarM, c0691n, (57344 & i514) | (i514 & 896) | 6 | (i514 & 7168) | (i514 & 458752) | (i514 & 3670016) | (i514 & 29360128) | (i514 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar18;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function19;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i14 = 1572864;
            i11 |= i14;
            i15 = i42 & 128;
            if (i15 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.g(z12)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                }
                i17 = i42 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.f(eVar3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i42 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(b12)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i42 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i42 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(y6) ? 32 : 16;
                        }
                        i24 = i22;
                        dVar = dVar3;
                        i25 = i42 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.h(function4)) {
                                }
                                function4 = function4;
                                i28 = i24 | i49;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i39;
                        i30 = i42 & 8192;
                        if (i30 != 0) {
                            i32 = i28 | 3072;
                            gVar = gVar5;
                        } else {
                            i31 = i28;
                            if ((i27 & 7168) == 0) {
                                gVar = gVar5;
                                i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                            } else {
                                gVar = gVar5;
                                i32 = i31;
                            }
                        }
                        if ((i27 & 57344) == 0) {
                            if ((i42 & 16384) == 0) {
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i47 = 16384;
                                }
                            } else {
                                k0Var = k0Var4;
                            }
                            i32 |= i47;
                        } else {
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        gVar2 = gVar;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function110 = function4;
                            androidx.compose.foundation.text2.input.d dVar19 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length1111 = str.length();
                                objJ = new o(str, x.b(length1111, length1111));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar16 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length1112 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length1112, length1112), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar16 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar17) {
                                        if (!h.b(wVar17.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar17.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar17);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar17) {
                                        if (!h.b(wVar17.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar17.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar17);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i515 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar16, AbstractC0529c.f(pVar2, oVar16, wVar16, (Function1) objJ3), dVar19, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function110, gVar3, k0VarM, c0691n, (57344 & i515) | (i515 & 896) | 6 | (i515 & 7168) | (i515 & 458752) | (i515 & 3670016) | (i515 & 29360128) | (i515 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar19;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function110;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function111 = function4;
                            androidx.compose.foundation.text2.input.d dVar110 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length1113 = str.length();
                                objJ = new o(str, x.b(length1113, length1113));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar17 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length1114 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length1114, length1114), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar17 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar18) {
                                        if (!h.b(wVar18.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar18.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar18);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar18) {
                                        if (!h.b(wVar18.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar18.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar18);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i516 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar17, AbstractC0529c.f(pVar2, oVar17, wVar17, (Function1) objJ3), dVar110, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111, gVar3, k0VarM, c0691n, (57344 & i516) | (i516 & 896) | 6 | (i516 & 7168) | (i516 & 458752) | (i516 & 3670016) | (i516 & 29360128) | (i516 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar110;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function111;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function112 = function4;
                        androidx.compose.foundation.text2.input.d dVar111 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length1115 = str.length();
                            objJ = new o(str, x.b(length1115, length1115));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar18 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length1116 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length1116, length1116), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar18 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar19) {
                                    if (!h.b(wVar19.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar19.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar19);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar19) {
                                    if (!h.b(wVar19.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar19.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar19);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i517 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar18, AbstractC0529c.f(pVar2, oVar18, wVar18, (Function1) objJ3), dVar111, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function112, gVar3, k0VarM, c0691n, (57344 & i517) | (i517 & 896) | 6 | (i517 & 7168) | (i517 & 458752) | (i517 & 3670016) | (i517 & 29360128) | (i517 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar111;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function112;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function113 = function4;
                        androidx.compose.foundation.text2.input.d dVar112 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length1117 = str.length();
                            objJ = new o(str, x.b(length1117, length1117));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar19 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length1118 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length1118, length1118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar19 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar110) {
                                    if (!h.b(wVar110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar110.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar110) {
                                    if (!h.b(wVar110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar110.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i518 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar19, AbstractC0529c.f(pVar2, oVar19, wVar19, (Function1) objJ3), dVar112, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function113, gVar3, k0VarM, c0691n, (57344 & i518) | (i518 & 896) | 6 | (i518 & 7168) | (i518 & 458752) | (i518 & 3670016) | (i518 & 29360128) | (i518 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar112;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function113;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i18 = 100663296;
                i11 |= i18;
                i19 = i42 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(b12)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function114 = function4;
                        androidx.compose.foundation.text2.input.d dVar113 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length1119 = str.length();
                            objJ = new o(str, x.b(length1119, length1119));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar110 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length11110 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length11110, length11110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar110 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar111) {
                                    if (!h.b(wVar111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar111) {
                                    if (!h.b(wVar111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i519 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar110, AbstractC0529c.f(pVar2, oVar110, wVar110, (Function1) objJ3), dVar113, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function114, gVar3, k0VarM, c0691n, (57344 & i519) | (i519 & 896) | 6 | (i519 & 7168) | (i519 & 458752) | (i519 & 3670016) | (i519 & 29360128) | (i519 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar113;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function114;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function115 = function4;
                        androidx.compose.foundation.text2.input.d dVar114 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length11111 = str.length();
                            objJ = new o(str, x.b(length11111, length11111));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar111 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length11112 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length11112, length11112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar111 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar112) {
                                    if (!h.b(wVar112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar112) {
                                    if (!h.b(wVar112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i5110 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar111, AbstractC0529c.f(pVar2, oVar111, wVar111, (Function1) objJ3), dVar114, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function115, gVar3, k0VarM, c0691n, (57344 & i5110) | (i5110 & 896) | 6 | (i5110 & 7168) | (i5110 & 458752) | (i5110 & 3670016) | (i5110 & 29360128) | (i5110 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar114;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function115;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function116 = function4;
                    androidx.compose.foundation.text2.input.d dVar115 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length11113 = str.length();
                        objJ = new o(str, x.b(length11113, length11113));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar112 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11114 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11114, length11114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar112 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar113) {
                                if (!h.b(wVar113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar113) {
                                if (!h.b(wVar113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5111 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar112, AbstractC0529c.f(pVar2, oVar112, wVar112, (Function1) objJ3), dVar115, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function116, gVar3, k0VarM, c0691n, (57344 & i5111) | (i5111 & 896) | 6 | (i5111 & 7168) | (i5111 & 458752) | (i5111 & 3670016) | (i5111 & 29360128) | (i5111 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar115;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function116;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function117 = function4;
                    androidx.compose.foundation.text2.input.d dVar116 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length11115 = str.length();
                        objJ = new o(str, x.b(length11115, length11115));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar113 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11116 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11116, length11116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar113 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar114) {
                                if (!h.b(wVar114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar114) {
                                if (!h.b(wVar114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5112 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar113, AbstractC0529c.f(pVar2, oVar113, wVar113, (Function1) objJ3), dVar116, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function117, gVar3, k0VarM, c0691n, (57344 & i5112) | (i5112 & 896) | 6 | (i5112 & 7168) | (i5112 & 458752) | (i5112 & 3670016) | (i5112 & 29360128) | (i5112 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar116;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function117;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i16 = 12582912;
            i11 |= i16;
            i17 = i42 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.f(eVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i42 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(b12)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function118 = function4;
                        androidx.compose.foundation.text2.input.d dVar117 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length11117 = str.length();
                            objJ = new o(str, x.b(length11117, length11117));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar114 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length11118 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length11118, length11118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar114 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar115) {
                                    if (!h.b(wVar115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar115.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar115);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar115) {
                                    if (!h.b(wVar115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar115.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar115);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i5113 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar114, AbstractC0529c.f(pVar2, oVar114, wVar114, (Function1) objJ3), dVar117, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function118, gVar3, k0VarM, c0691n, (57344 & i5113) | (i5113 & 896) | 6 | (i5113 & 7168) | (i5113 & 458752) | (i5113 & 3670016) | (i5113 & 29360128) | (i5113 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar117;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function118;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function119 = function4;
                        androidx.compose.foundation.text2.input.d dVar118 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length11119 = str.length();
                            objJ = new o(str, x.b(length11119, length11119));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar115 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length111110 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length111110, length111110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar115 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar116) {
                                    if (!h.b(wVar116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar116.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar116);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar116) {
                                    if (!h.b(wVar116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar116.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar116);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i5114 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar115, AbstractC0529c.f(pVar2, oVar115, wVar115, (Function1) objJ3), dVar118, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function119, gVar3, k0VarM, c0691n, (57344 & i5114) | (i5114 & 896) | 6 | (i5114 & 7168) | (i5114 & 458752) | (i5114 & 3670016) | (i5114 & 29360128) | (i5114 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar118;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function119;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function1110 = function4;
                    androidx.compose.foundation.text2.input.d dVar119 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111111 = str.length();
                        objJ = new o(str, x.b(length111111, length111111));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar116 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111112 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111112, length111112), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar116 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar117) {
                                if (!h.b(wVar117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar117.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar117);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar117) {
                                if (!h.b(wVar117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar117.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar117);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5115 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar116, AbstractC0529c.f(pVar2, oVar116, wVar116, (Function1) objJ3), dVar119, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1110, gVar3, k0VarM, c0691n, (57344 & i5115) | (i5115 & 896) | 6 | (i5115 & 7168) | (i5115 & 458752) | (i5115 & 3670016) | (i5115 & 29360128) | (i5115 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar119;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function1110;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function1111 = function4;
                    androidx.compose.foundation.text2.input.d dVar1110 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111113 = str.length();
                        objJ = new o(str, x.b(length111113, length111113));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar117 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111114 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111114, length111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar117 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar118) {
                                if (!h.b(wVar118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar118.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar118);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar118) {
                                if (!h.b(wVar118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar118.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar118);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5116 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar117, AbstractC0529c.f(pVar2, oVar117, wVar117, (Function1) objJ3), dVar1110, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111, gVar3, k0VarM, c0691n, (57344 & i5116) | (i5116 & 896) | 6 | (i5116 & 7168) | (i5116 & 458752) | (i5116 & 3670016) | (i5116 & 29360128) | (i5116 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar1110;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function1111;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i18 = 100663296;
            i11 |= i18;
            i19 = i42 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(b12)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function1112 = function4;
                    androidx.compose.foundation.text2.input.d dVar1111 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111115 = str.length();
                        objJ = new o(str, x.b(length111115, length111115));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar118 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111116 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111116, length111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar118 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar119) {
                                if (!h.b(wVar119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar119) {
                                if (!h.b(wVar119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5117 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar118, AbstractC0529c.f(pVar2, oVar118, wVar118, (Function1) objJ3), dVar1111, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1112, gVar3, k0VarM, c0691n, (57344 & i5117) | (i5117 & 896) | 6 | (i5117 & 7168) | (i5117 & 458752) | (i5117 & 3670016) | (i5117 & 29360128) | (i5117 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar1111;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function1112;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function1113 = function4;
                    androidx.compose.foundation.text2.input.d dVar1112 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111117 = str.length();
                        objJ = new o(str, x.b(length111117, length111117));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar119 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111118 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111118, length111118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar119 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar1110) {
                                if (!h.b(wVar1110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar1110) {
                                if (!h.b(wVar1110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5118 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar119, AbstractC0529c.f(pVar2, oVar119, wVar119, (Function1) objJ3), dVar1112, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1113, gVar3, k0VarM, c0691n, (57344 & i5118) | (i5118 & 896) | 6 | (i5118 & 7168) | (i5118 & 458752) | (i5118 & 3670016) | (i5118 & 29360128) | (i5118 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar1112;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function1113;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i42 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i42 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(y6) ? 32 : 16;
            }
            i24 = i22;
            dVar = dVar3;
            i25 = i42 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.h(function4)) {
                    }
                    function4 = function4;
                    i28 = i24 | i49;
                } else {
                    i28 = i24;
                }
            }
            i29 = i39;
            i30 = i42 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
                gVar = gVar5;
            } else {
                i31 = i28;
                if ((i27 & 7168) == 0) {
                    gVar = gVar5;
                    i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                } else {
                    gVar = gVar5;
                    i32 = i31;
                }
            }
            if ((i27 & 57344) == 0) {
                if ((i42 & 16384) == 0) {
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i47 = 16384;
                    }
                } else {
                    k0Var = k0Var4;
                }
                i32 |= i47;
            } else {
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            gVar2 = gVar;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function1114 = function4;
                androidx.compose.foundation.text2.input.d dVar1113 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length111119 = str.length();
                    objJ = new o(str, x.b(length111119, length111119));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar1110 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length1111110 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length1111110, length1111110), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar1110 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111) {
                            if (!h.b(wVar1111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111) {
                            if (!h.b(wVar1111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i5119 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar1110, AbstractC0529c.f(pVar2, oVar1110, wVar1110, (Function1) objJ3), dVar1113, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1114, gVar3, k0VarM, c0691n, (57344 & i5119) | (i5119 & 896) | 6 | (i5119 & 7168) | (i5119 & 458752) | (i5119 & 3670016) | (i5119 & 29360128) | (i5119 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar1113;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function1114;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function1115 = function4;
                androidx.compose.foundation.text2.input.d dVar1114 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length1111111 = str.length();
                    objJ = new o(str, x.b(length1111111, length1111111));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar1111 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length1111112 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length1111112, length1111112), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar1111 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1112) {
                            if (!h.b(wVar1112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1112.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1112);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1112) {
                            if (!h.b(wVar1112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1112.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1112);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i51110 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar1111, AbstractC0529c.f(pVar2, oVar1111, wVar1111, (Function1) objJ3), dVar1114, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1115, gVar3, k0VarM, c0691n, (57344 & i51110) | (i51110 & 896) | 6 | (i51110 & 7168) | (i51110 & 458752) | (i51110 & 3670016) | (i51110 & 29360128) | (i51110 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar1114;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function1115;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
            }
        }
        i12 = 196608;
        i11 |= i12;
        i13 = i42 & 64;
        if (i13 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.d(i41)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
            }
            i15 = i42 & 128;
            if (i15 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.g(z12)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                }
                i17 = i42 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.f(eVar3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i42 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(b12)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i42 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i42 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(y6) ? 32 : 16;
                        }
                        i24 = i22;
                        dVar = dVar3;
                        i25 = i42 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.h(function4)) {
                                }
                                function4 = function4;
                                i28 = i24 | i49;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i39;
                        i30 = i42 & 8192;
                        if (i30 != 0) {
                            i32 = i28 | 3072;
                            gVar = gVar5;
                        } else {
                            i31 = i28;
                            if ((i27 & 7168) == 0) {
                                gVar = gVar5;
                                i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                            } else {
                                gVar = gVar5;
                                i32 = i31;
                            }
                        }
                        if ((i27 & 57344) == 0) {
                            if ((i42 & 16384) == 0) {
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i47 = 16384;
                                }
                            } else {
                                k0Var = k0Var4;
                            }
                            i32 |= i47;
                        } else {
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        gVar2 = gVar;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function1116 = function4;
                            androidx.compose.foundation.text2.input.d dVar1115 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length1111113 = str.length();
                                objJ = new o(str, x.b(length1111113, length1111113));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar1112 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length1111114 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length1111114, length1111114), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar1112 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar1113) {
                                        if (!h.b(wVar1113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1113.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1113);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar1113) {
                                        if (!h.b(wVar1113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1113.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1113);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i51111 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar1112, AbstractC0529c.f(pVar2, oVar1112, wVar1112, (Function1) objJ3), dVar1115, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1116, gVar3, k0VarM, c0691n, (57344 & i51111) | (i51111 & 896) | 6 | (i51111 & 7168) | (i51111 & 458752) | (i51111 & 3670016) | (i51111 & 29360128) | (i51111 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar1115;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function1116;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            } else {
                                if (i44 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i45 != 0) {
                                    dVar = null;
                                }
                                if (i46 != 0) {
                                    i29 = 1;
                                }
                                if (i48 != 0) {
                                    i40 = 1;
                                }
                                if (i13 != 0) {
                                    i41 = 7;
                                }
                                if (i15 != 0) {
                                    z12 = true;
                                }
                                if (i17 != 0) {
                                    eVar3 = null;
                                }
                                if (i19 != 0) {
                                    b12 = B.f12169d;
                                }
                                if (i21 != 0) {
                                    mVar3 = null;
                                }
                                if (i23 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                }
                                if (i26 != 0) {
                                    function4 = null;
                                }
                                if (i30 != 0) {
                                    gVar2 = null;
                                }
                                if ((i42 & 16384) != 0) {
                                    i32 &= -57345;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                    i35 = i40;
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                } else {
                                    i33 = i41;
                                    z10 = z12;
                                    eVar = eVar3;
                                    b10 = b12;
                                    mVar = mVar3;
                                    abstractC0734q = y6;
                                    gVar3 = gVar2;
                                    i34 = i29;
                                    k0VarM = k0Var2;
                                    i35 = i40;
                                }
                            }
                            Function2 function1117 = function4;
                            androidx.compose.foundation.text2.input.d dVar1116 = dVar;
                            c0691n2.r();
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            t3 = C0681i.f10754a;
                            if (objJ == t3) {
                                int length1111115 = str.length();
                                objJ = new o(str, x.b(length1111115, length1111115));
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            o oVar1113 = (o) objJ;
                            c0691n2.U(-492369756);
                            objJ2 = c0691n2.J();
                            if (objJ2 == t3) {
                                int length1111116 = str.length();
                                objJ2 = C0663c.J(new w(str, x.b(length1111116, length1111116), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                            w wVar1113 = (w) interfaceC0662b0.getValue();
                            c0691n2.U(1829191301);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar1114) {
                                        if (!h.b(wVar1114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1114.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1114);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(w wVar1114) {
                                        if (!h.b(wVar1114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1114.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1114);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i51112 = i11 >> 3;
                            c0691n = c0691n2;
                            c.a(oVar1113, AbstractC0529c.f(pVar2, oVar1113, wVar1113, (Function1) objJ3), dVar1116, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1117, gVar3, k0VarM, c0691n, (57344 & i51112) | (i51112 & 896) | 6 | (i51112 & 7168) | (i51112 & 458752) | (i51112 & 3670016) | (i51112 & 29360128) | (i51112 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                            pVar3 = pVar2;
                            dVar2 = dVar1116;
                            i36 = i34;
                            i37 = i35;
                            i38 = i33;
                            z11 = z10;
                            eVar2 = eVar;
                            b11 = b10;
                            mVar2 = mVar;
                            abstractC0734q2 = abstractC0734q;
                            function2 = function1117;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function1118 = function4;
                        androidx.compose.foundation.text2.input.d dVar1117 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length1111117 = str.length();
                            objJ = new o(str, x.b(length1111117, length1111117));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar1114 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length1111118 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length1111118, length1111118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar1114 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1115) {
                                    if (!h.b(wVar1115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1115.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1115);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1115) {
                                    if (!h.b(wVar1115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1115.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1115);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i51113 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar1114, AbstractC0529c.f(pVar2, oVar1114, wVar1114, (Function1) objJ3), dVar1117, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1118, gVar3, k0VarM, c0691n, (57344 & i51113) | (i51113 & 896) | 6 | (i51113 & 7168) | (i51113 & 458752) | (i51113 & 3670016) | (i51113 & 29360128) | (i51113 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar1117;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function1118;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function1119 = function4;
                        androidx.compose.foundation.text2.input.d dVar1118 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length1111119 = str.length();
                            objJ = new o(str, x.b(length1111119, length1111119));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar1115 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length11111110 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length11111110, length11111110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar1115 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1116) {
                                    if (!h.b(wVar1116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1116.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1116);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1116) {
                                    if (!h.b(wVar1116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1116.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1116);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i51114 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar1115, AbstractC0529c.f(pVar2, oVar1115, wVar1115, (Function1) objJ3), dVar1118, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1119, gVar3, k0VarM, c0691n, (57344 & i51114) | (i51114 & 896) | 6 | (i51114 & 7168) | (i51114 & 458752) | (i51114 & 3670016) | (i51114 & 29360128) | (i51114 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar1118;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function1119;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i18 = 100663296;
                i11 |= i18;
                i19 = i42 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(b12)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function11110 = function4;
                        androidx.compose.foundation.text2.input.d dVar1119 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length11111111 = str.length();
                            objJ = new o(str, x.b(length11111111, length11111111));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar1116 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length11111112 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length11111112, length11111112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar1116 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1117) {
                                    if (!h.b(wVar1117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1117.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1117);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1117) {
                                    if (!h.b(wVar1117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1117.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1117);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i51115 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar1116, AbstractC0529c.f(pVar2, oVar1116, wVar1116, (Function1) objJ3), dVar1119, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11110, gVar3, k0VarM, c0691n, (57344 & i51115) | (i51115 & 896) | 6 | (i51115 & 7168) | (i51115 & 458752) | (i51115 & 3670016) | (i51115 & 29360128) | (i51115 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar1119;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function11110;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function11111 = function4;
                        androidx.compose.foundation.text2.input.d dVar11110 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length11111113 = str.length();
                            objJ = new o(str, x.b(length11111113, length11111113));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar1117 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length11111114 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length11111114, length11111114), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar1117 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1118) {
                                    if (!h.b(wVar1118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1118.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar1118) {
                                    if (!h.b(wVar1118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1118.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i51116 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar1117, AbstractC0529c.f(pVar2, oVar1117, wVar1117, (Function1) objJ3), dVar11110, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11111, gVar3, k0VarM, c0691n, (57344 & i51116) | (i51116 & 896) | 6 | (i51116 & 7168) | (i51116 & 458752) | (i51116 & 3670016) | (i51116 & 29360128) | (i51116 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar11110;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function11111;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function11112 = function4;
                    androidx.compose.foundation.text2.input.d dVar11111 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length11111115 = str.length();
                        objJ = new o(str, x.b(length11111115, length11111115));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar1118 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11111116 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11111116, length11111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar1118 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar1119) {
                                if (!h.b(wVar1119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar1119) {
                                if (!h.b(wVar1119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i51117 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar1118, AbstractC0529c.f(pVar2, oVar1118, wVar1118, (Function1) objJ3), dVar11111, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11112, gVar3, k0VarM, c0691n, (57344 & i51117) | (i51117 & 896) | 6 | (i51117 & 7168) | (i51117 & 458752) | (i51117 & 3670016) | (i51117 & 29360128) | (i51117 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar11111;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function11112;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function11113 = function4;
                    androidx.compose.foundation.text2.input.d dVar11112 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length11111117 = str.length();
                        objJ = new o(str, x.b(length11111117, length11111117));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar1119 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11111118 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11111118, length11111118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar1119 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11110) {
                                if (!h.b(wVar11110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11110) {
                                if (!h.b(wVar11110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i51118 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar1119, AbstractC0529c.f(pVar2, oVar1119, wVar1119, (Function1) objJ3), dVar11112, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11113, gVar3, k0VarM, c0691n, (57344 & i51118) | (i51118 & 896) | 6 | (i51118 & 7168) | (i51118 & 458752) | (i51118 & 3670016) | (i51118 & 29360128) | (i51118 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar11112;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function11113;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i16 = 12582912;
            i11 |= i16;
            i17 = i42 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.f(eVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i42 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(b12)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function11114 = function4;
                        androidx.compose.foundation.text2.input.d dVar11113 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length11111119 = str.length();
                            objJ = new o(str, x.b(length11111119, length11111119));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar11110 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length111111110 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length111111110, length111111110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar11110 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11111) {
                                    if (!h.b(wVar11111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11111) {
                                    if (!h.b(wVar11111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i51119 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar11110, AbstractC0529c.f(pVar2, oVar11110, wVar11110, (Function1) objJ3), dVar11113, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11114, gVar3, k0VarM, c0691n, (57344 & i51119) | (i51119 & 896) | 6 | (i51119 & 7168) | (i51119 & 458752) | (i51119 & 3670016) | (i51119 & 29360128) | (i51119 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar11113;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function11114;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function11115 = function4;
                        androidx.compose.foundation.text2.input.d dVar11114 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length111111111 = str.length();
                            objJ = new o(str, x.b(length111111111, length111111111));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar11111 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length111111112 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length111111112, length111111112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar11111 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11112) {
                                    if (!h.b(wVar11112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11112) {
                                    if (!h.b(wVar11112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i511110 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar11111, AbstractC0529c.f(pVar2, oVar11111, wVar11111, (Function1) objJ3), dVar11114, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11115, gVar3, k0VarM, c0691n, (57344 & i511110) | (i511110 & 896) | 6 | (i511110 & 7168) | (i511110 & 458752) | (i511110 & 3670016) | (i511110 & 29360128) | (i511110 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar11114;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function11115;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function11116 = function4;
                    androidx.compose.foundation.text2.input.d dVar11115 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111111113 = str.length();
                        objJ = new o(str, x.b(length111111113, length111111113));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar11112 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111111114 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111111114, length111111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar11112 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11113) {
                                if (!h.b(wVar11113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11113) {
                                if (!h.b(wVar11113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i511111 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar11112, AbstractC0529c.f(pVar2, oVar11112, wVar11112, (Function1) objJ3), dVar11115, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11116, gVar3, k0VarM, c0691n, (57344 & i511111) | (i511111 & 896) | 6 | (i511111 & 7168) | (i511111 & 458752) | (i511111 & 3670016) | (i511111 & 29360128) | (i511111 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar11115;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function11116;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function11117 = function4;
                    androidx.compose.foundation.text2.input.d dVar11116 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111111115 = str.length();
                        objJ = new o(str, x.b(length111111115, length111111115));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar11113 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111111116 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111111116, length111111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar11113 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11114) {
                                if (!h.b(wVar11114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11114) {
                                if (!h.b(wVar11114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i511112 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar11113, AbstractC0529c.f(pVar2, oVar11113, wVar11113, (Function1) objJ3), dVar11116, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11117, gVar3, k0VarM, c0691n, (57344 & i511112) | (i511112 & 896) | 6 | (i511112 & 7168) | (i511112 & 458752) | (i511112 & 3670016) | (i511112 & 29360128) | (i511112 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar11116;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function11117;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i18 = 100663296;
            i11 |= i18;
            i19 = i42 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(b12)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function11118 = function4;
                    androidx.compose.foundation.text2.input.d dVar11117 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111111117 = str.length();
                        objJ = new o(str, x.b(length111111117, length111111117));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar11114 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111111118 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111111118, length111111118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar11114 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11115) {
                                if (!h.b(wVar11115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11115) {
                                if (!h.b(wVar11115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i511113 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar11114, AbstractC0529c.f(pVar2, oVar11114, wVar11114, (Function1) objJ3), dVar11117, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11118, gVar3, k0VarM, c0691n, (57344 & i511113) | (i511113 & 896) | 6 | (i511113 & 7168) | (i511113 & 458752) | (i511113 & 3670016) | (i511113 & 29360128) | (i511113 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar11117;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function11118;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function11119 = function4;
                    androidx.compose.foundation.text2.input.d dVar11118 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111111119 = str.length();
                        objJ = new o(str, x.b(length111111119, length111111119));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar11115 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length1111111110 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length1111111110, length1111111110), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar11115 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11116) {
                                if (!h.b(wVar11116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar11116) {
                                if (!h.b(wVar11116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i511114 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar11115, AbstractC0529c.f(pVar2, oVar11115, wVar11115, (Function1) objJ3), dVar11118, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function11119, gVar3, k0VarM, c0691n, (57344 & i511114) | (i511114 & 896) | 6 | (i511114 & 7168) | (i511114 & 458752) | (i511114 & 3670016) | (i511114 & 29360128) | (i511114 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar11118;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function11119;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i42 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i42 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(y6) ? 32 : 16;
            }
            i24 = i22;
            dVar = dVar3;
            i25 = i42 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.h(function4)) {
                    }
                    function4 = function4;
                    i28 = i24 | i49;
                } else {
                    i28 = i24;
                }
            }
            i29 = i39;
            i30 = i42 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
                gVar = gVar5;
            } else {
                i31 = i28;
                if ((i27 & 7168) == 0) {
                    gVar = gVar5;
                    i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                } else {
                    gVar = gVar5;
                    i32 = i31;
                }
            }
            if ((i27 & 57344) == 0) {
                if ((i42 & 16384) == 0) {
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i47 = 16384;
                    }
                } else {
                    k0Var = k0Var4;
                }
                i32 |= i47;
            } else {
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            gVar2 = gVar;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function111110 = function4;
                androidx.compose.foundation.text2.input.d dVar11119 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length1111111111 = str.length();
                    objJ = new o(str, x.b(length1111111111, length1111111111));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar11116 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length1111111112 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length1111111112, length1111111112), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar11116 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar11117) {
                            if (!h.b(wVar11117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar11117.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar11117);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar11117) {
                            if (!h.b(wVar11117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar11117.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar11117);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i511115 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar11116, AbstractC0529c.f(pVar2, oVar11116, wVar11116, (Function1) objJ3), dVar11119, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111110, gVar3, k0VarM, c0691n, (57344 & i511115) | (i511115 & 896) | 6 | (i511115 & 7168) | (i511115 & 458752) | (i511115 & 3670016) | (i511115 & 29360128) | (i511115 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar11119;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function111110;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function111111 = function4;
                androidx.compose.foundation.text2.input.d dVar111110 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length1111111113 = str.length();
                    objJ = new o(str, x.b(length1111111113, length1111111113));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar11117 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length1111111114 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length1111111114, length1111111114), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar11117 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar11118) {
                            if (!h.b(wVar11118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar11118.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar11118);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar11118) {
                            if (!h.b(wVar11118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar11118.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar11118);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i511116 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar11117, AbstractC0529c.f(pVar2, oVar11117, wVar11117, (Function1) objJ3), dVar111110, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111111, gVar3, k0VarM, c0691n, (57344 & i511116) | (i511116 & 896) | 6 | (i511116 & 7168) | (i511116 & 458752) | (i511116 & 3670016) | (i511116 & 29360128) | (i511116 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar111110;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function111111;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
            }
        }
        i14 = 1572864;
        i11 |= i14;
        i15 = i42 & 128;
        if (i15 != 0) {
            if ((iV & 29360128) == 0) {
                if (c0691n2.g(z12)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
            }
            i17 = i42 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.f(eVar3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i42 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(b12)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i42 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i42 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(y6) ? 32 : 16;
                    }
                    i24 = i22;
                    dVar = dVar3;
                    i25 = i42 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.h(function4)) {
                            }
                            function4 = function4;
                            i28 = i24 | i49;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i39;
                    i30 = i42 & 8192;
                    if (i30 != 0) {
                        i32 = i28 | 3072;
                        gVar = gVar5;
                    } else {
                        i31 = i28;
                        if ((i27 & 7168) == 0) {
                            gVar = gVar5;
                            i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                        } else {
                            gVar = gVar5;
                            i32 = i31;
                        }
                    }
                    if ((i27 & 57344) == 0) {
                        if ((i42 & 16384) == 0) {
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i47 = 16384;
                            }
                        } else {
                            k0Var = k0Var4;
                        }
                        i32 |= i47;
                    } else {
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    gVar2 = gVar;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function111112 = function4;
                        androidx.compose.foundation.text2.input.d dVar111111 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length1111111115 = str.length();
                            objJ = new o(str, x.b(length1111111115, length1111111115));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar11118 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length1111111116 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length1111111116, length1111111116), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar11118 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11119) {
                                    if (!h.b(wVar11119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11119.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11119);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar11119) {
                                    if (!h.b(wVar11119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11119.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11119);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i511117 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar11118, AbstractC0529c.f(pVar2, oVar11118, wVar11118, (Function1) objJ3), dVar111111, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111112, gVar3, k0VarM, c0691n, (57344 & i511117) | (i511117 & 896) | 6 | (i511117 & 7168) | (i511117 & 458752) | (i511117 & 3670016) | (i511117 & 29360128) | (i511117 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar111111;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function111112;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        } else {
                            if (i44 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i45 != 0) {
                                dVar = null;
                            }
                            if (i46 != 0) {
                                i29 = 1;
                            }
                            if (i48 != 0) {
                                i40 = 1;
                            }
                            if (i13 != 0) {
                                i41 = 7;
                            }
                            if (i15 != 0) {
                                z12 = true;
                            }
                            if (i17 != 0) {
                                eVar3 = null;
                            }
                            if (i19 != 0) {
                                b12 = B.f12169d;
                            }
                            if (i21 != 0) {
                                mVar3 = null;
                            }
                            if (i23 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            }
                            if (i26 != 0) {
                                function4 = null;
                            }
                            if (i30 != 0) {
                                gVar2 = null;
                            }
                            if ((i42 & 16384) != 0) {
                                i32 &= -57345;
                                k0VarM = AbstractC0446i.m(c0691n2);
                                i35 = i40;
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                            } else {
                                i33 = i41;
                                z10 = z12;
                                eVar = eVar3;
                                b10 = b12;
                                mVar = mVar3;
                                abstractC0734q = y6;
                                gVar3 = gVar2;
                                i34 = i29;
                                k0VarM = k0Var2;
                                i35 = i40;
                            }
                        }
                        Function2 function111113 = function4;
                        androidx.compose.foundation.text2.input.d dVar111112 = dVar;
                        c0691n2.r();
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        t3 = C0681i.f10754a;
                        if (objJ == t3) {
                            int length1111111117 = str.length();
                            objJ = new o(str, x.b(length1111111117, length1111111117));
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        o oVar11119 = (o) objJ;
                        c0691n2.U(-492369756);
                        objJ2 = c0691n2.J();
                        if (objJ2 == t3) {
                            int length1111111118 = str.length();
                            objJ2 = C0663c.J(new w(str, x.b(length1111111118, length1111111118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                        w wVar11119 = (w) interfaceC0662b0.getValue();
                        c0691n2.U(1829191301);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar111110) {
                                    if (!h.b(wVar111110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111110.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(w wVar111110) {
                                    if (!h.b(wVar111110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111110.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i511118 = i11 >> 3;
                        c0691n = c0691n2;
                        c.a(oVar11119, AbstractC0529c.f(pVar2, oVar11119, wVar11119, (Function1) objJ3), dVar111112, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111113, gVar3, k0VarM, c0691n, (57344 & i511118) | (i511118 & 896) | 6 | (i511118 & 7168) | (i511118 & 458752) | (i511118 & 3670016) | (i511118 & 29360128) | (i511118 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                        pVar3 = pVar2;
                        dVar2 = dVar111112;
                        i36 = i34;
                        i37 = i35;
                        i38 = i33;
                        z11 = z10;
                        eVar2 = eVar;
                        b11 = b10;
                        mVar2 = mVar;
                        abstractC0734q2 = abstractC0734q;
                        function2 = function111113;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function111114 = function4;
                    androidx.compose.foundation.text2.input.d dVar111113 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length1111111119 = str.length();
                        objJ = new o(str, x.b(length1111111119, length1111111119));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar111110 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11111111110 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11111111110, length11111111110), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar111110 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111111) {
                                if (!h.b(wVar111111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111111.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111111) {
                                if (!h.b(wVar111111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111111.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i511119 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar111110, AbstractC0529c.f(pVar2, oVar111110, wVar111110, (Function1) objJ3), dVar111113, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111114, gVar3, k0VarM, c0691n, (57344 & i511119) | (i511119 & 896) | 6 | (i511119 & 7168) | (i511119 & 458752) | (i511119 & 3670016) | (i511119 & 29360128) | (i511119 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar111113;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function111114;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function111115 = function4;
                    androidx.compose.foundation.text2.input.d dVar111114 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length11111111111 = str.length();
                        objJ = new o(str, x.b(length11111111111, length11111111111));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar111111 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11111111112 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11111111112, length11111111112), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar111111 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111112) {
                                if (!h.b(wVar111112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111112.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111112);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111112) {
                                if (!h.b(wVar111112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111112.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111112);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5111110 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar111111, AbstractC0529c.f(pVar2, oVar111111, wVar111111, (Function1) objJ3), dVar111114, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111115, gVar3, k0VarM, c0691n, (57344 & i5111110) | (i5111110 & 896) | 6 | (i5111110 & 7168) | (i5111110 & 458752) | (i5111110 & 3670016) | (i5111110 & 29360128) | (i5111110 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar111114;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function111115;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i18 = 100663296;
            i11 |= i18;
            i19 = i42 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(b12)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function111116 = function4;
                    androidx.compose.foundation.text2.input.d dVar111115 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length11111111113 = str.length();
                        objJ = new o(str, x.b(length11111111113, length11111111113));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar111112 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11111111114 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11111111114, length11111111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar111112 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111113) {
                                if (!h.b(wVar111113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111113) {
                                if (!h.b(wVar111113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5111111 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar111112, AbstractC0529c.f(pVar2, oVar111112, wVar111112, (Function1) objJ3), dVar111115, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111116, gVar3, k0VarM, c0691n, (57344 & i5111111) | (i5111111 & 896) | 6 | (i5111111 & 7168) | (i5111111 & 458752) | (i5111111 & 3670016) | (i5111111 & 29360128) | (i5111111 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar111115;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function111116;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function111117 = function4;
                    androidx.compose.foundation.text2.input.d dVar111116 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length11111111115 = str.length();
                        objJ = new o(str, x.b(length11111111115, length11111111115));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar111113 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length11111111116 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length11111111116, length11111111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar111113 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111114) {
                                if (!h.b(wVar111114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111114) {
                                if (!h.b(wVar111114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5111112 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar111113, AbstractC0529c.f(pVar2, oVar111113, wVar111113, (Function1) objJ3), dVar111116, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111117, gVar3, k0VarM, c0691n, (57344 & i5111112) | (i5111112 & 896) | 6 | (i5111112 & 7168) | (i5111112 & 458752) | (i5111112 & 3670016) | (i5111112 & 29360128) | (i5111112 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar111116;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function111117;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i42 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i42 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(y6) ? 32 : 16;
            }
            i24 = i22;
            dVar = dVar3;
            i25 = i42 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.h(function4)) {
                    }
                    function4 = function4;
                    i28 = i24 | i49;
                } else {
                    i28 = i24;
                }
            }
            i29 = i39;
            i30 = i42 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
                gVar = gVar5;
            } else {
                i31 = i28;
                if ((i27 & 7168) == 0) {
                    gVar = gVar5;
                    i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                } else {
                    gVar = gVar5;
                    i32 = i31;
                }
            }
            if ((i27 & 57344) == 0) {
                if ((i42 & 16384) == 0) {
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i47 = 16384;
                    }
                } else {
                    k0Var = k0Var4;
                }
                i32 |= i47;
            } else {
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            gVar2 = gVar;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function111118 = function4;
                androidx.compose.foundation.text2.input.d dVar111117 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length11111111117 = str.length();
                    objJ = new o(str, x.b(length11111111117, length11111111117));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar111114 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length11111111118 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length11111111118, length11111111118), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar111114 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar111115) {
                            if (!h.b(wVar111115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111115.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111115);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar111115) {
                            if (!h.b(wVar111115.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111115.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111115);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i5111113 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar111114, AbstractC0529c.f(pVar2, oVar111114, wVar111114, (Function1) objJ3), dVar111117, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111118, gVar3, k0VarM, c0691n, (57344 & i5111113) | (i5111113 & 896) | 6 | (i5111113 & 7168) | (i5111113 & 458752) | (i5111113 & 3670016) | (i5111113 & 29360128) | (i5111113 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar111117;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function111118;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function111119 = function4;
                androidx.compose.foundation.text2.input.d dVar111118 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length11111111119 = str.length();
                    objJ = new o(str, x.b(length11111111119, length11111111119));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar111115 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length111111111110 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length111111111110, length111111111110), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar111115 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar111116) {
                            if (!h.b(wVar111116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111116.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111116);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar111116) {
                            if (!h.b(wVar111116.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111116.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111116);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i5111114 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar111115, AbstractC0529c.f(pVar2, oVar111115, wVar111115, (Function1) objJ3), dVar111118, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function111119, gVar3, k0VarM, c0691n, (57344 & i5111114) | (i5111114 & 896) | 6 | (i5111114 & 7168) | (i5111114 & 458752) | (i5111114 & 3670016) | (i5111114 & 29360128) | (i5111114 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar111118;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function111119;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
            }
        }
        i16 = 12582912;
        i11 |= i16;
        i17 = i42 & 256;
        if (i17 != 0) {
            if ((iV & 234881024) == 0) {
                if (c0691n2.f(eVar3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
            }
            i19 = i42 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(b12)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i42 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i42 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(y6) ? 32 : 16;
                }
                i24 = i22;
                dVar = dVar3;
                i25 = i42 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.h(function4)) {
                        }
                        function4 = function4;
                        i28 = i24 | i49;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i39;
                i30 = i42 & 8192;
                if (i30 != 0) {
                    i32 = i28 | 3072;
                    gVar = gVar5;
                } else {
                    i31 = i28;
                    if ((i27 & 7168) == 0) {
                        gVar = gVar5;
                        i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                    } else {
                        gVar = gVar5;
                        i32 = i31;
                    }
                }
                if ((i27 & 57344) == 0) {
                    if ((i42 & 16384) == 0) {
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i47 = 16384;
                        }
                    } else {
                        k0Var = k0Var4;
                    }
                    i32 |= i47;
                } else {
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                gVar2 = gVar;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function1111110 = function4;
                    androidx.compose.foundation.text2.input.d dVar111119 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111111111111 = str.length();
                        objJ = new o(str, x.b(length111111111111, length111111111111));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar111116 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111111111112 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111111111112, length111111111112), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar111116 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111117) {
                                if (!h.b(wVar111117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111117.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111117);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111117) {
                                if (!h.b(wVar111117.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111117.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111117);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5111115 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar111116, AbstractC0529c.f(pVar2, oVar111116, wVar111116, (Function1) objJ3), dVar111119, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111110, gVar3, k0VarM, c0691n, (57344 & i5111115) | (i5111115 & 896) | 6 | (i5111115 & 7168) | (i5111115 & 458752) | (i5111115 & 3670016) | (i5111115 & 29360128) | (i5111115 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar111119;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function1111110;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    } else {
                        if (i44 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i45 != 0) {
                            dVar = null;
                        }
                        if (i46 != 0) {
                            i29 = 1;
                        }
                        if (i48 != 0) {
                            i40 = 1;
                        }
                        if (i13 != 0) {
                            i41 = 7;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        }
                        if (i17 != 0) {
                            eVar3 = null;
                        }
                        if (i19 != 0) {
                            b12 = B.f12169d;
                        }
                        if (i21 != 0) {
                            mVar3 = null;
                        }
                        if (i23 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        }
                        if (i26 != 0) {
                            function4 = null;
                        }
                        if (i30 != 0) {
                            gVar2 = null;
                        }
                        if ((i42 & 16384) != 0) {
                            i32 &= -57345;
                            k0VarM = AbstractC0446i.m(c0691n2);
                            i35 = i40;
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                        } else {
                            i33 = i41;
                            z10 = z12;
                            eVar = eVar3;
                            b10 = b12;
                            mVar = mVar3;
                            abstractC0734q = y6;
                            gVar3 = gVar2;
                            i34 = i29;
                            k0VarM = k0Var2;
                            i35 = i40;
                        }
                    }
                    Function2 function1111111 = function4;
                    androidx.compose.foundation.text2.input.d dVar1111110 = dVar;
                    c0691n2.r();
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    t3 = C0681i.f10754a;
                    if (objJ == t3) {
                        int length111111111113 = str.length();
                        objJ = new o(str, x.b(length111111111113, length111111111113));
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    o oVar111117 = (o) objJ;
                    c0691n2.U(-492369756);
                    objJ2 = c0691n2.J();
                    if (objJ2 == t3) {
                        int length111111111114 = str.length();
                        objJ2 = C0663c.J(new w(str, x.b(length111111111114, length111111111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                    w wVar111117 = (w) interfaceC0662b0.getValue();
                    c0691n2.U(1829191301);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111118) {
                                if (!h.b(wVar111118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111118.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111118);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(w wVar111118) {
                                if (!h.b(wVar111118.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111118.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111118);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i5111116 = i11 >> 3;
                    c0691n = c0691n2;
                    c.a(oVar111117, AbstractC0529c.f(pVar2, oVar111117, wVar111117, (Function1) objJ3), dVar1111110, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111111, gVar3, k0VarM, c0691n, (57344 & i5111116) | (i5111116 & 896) | 6 | (i5111116 & 7168) | (i5111116 & 458752) | (i5111116 & 3670016) | (i5111116 & 29360128) | (i5111116 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                    pVar3 = pVar2;
                    dVar2 = dVar1111110;
                    i36 = i34;
                    i37 = i35;
                    i38 = i33;
                    z11 = z10;
                    eVar2 = eVar;
                    b11 = b10;
                    mVar2 = mVar;
                    abstractC0734q2 = abstractC0734q;
                    function2 = function1111111;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i42 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i42 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(y6) ? 32 : 16;
            }
            i24 = i22;
            dVar = dVar3;
            i25 = i42 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.h(function4)) {
                    }
                    function4 = function4;
                    i28 = i24 | i49;
                } else {
                    i28 = i24;
                }
            }
            i29 = i39;
            i30 = i42 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
                gVar = gVar5;
            } else {
                i31 = i28;
                if ((i27 & 7168) == 0) {
                    gVar = gVar5;
                    i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                } else {
                    gVar = gVar5;
                    i32 = i31;
                }
            }
            if ((i27 & 57344) == 0) {
                if ((i42 & 16384) == 0) {
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i47 = 16384;
                    }
                } else {
                    k0Var = k0Var4;
                }
                i32 |= i47;
            } else {
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            gVar2 = gVar;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function1111112 = function4;
                androidx.compose.foundation.text2.input.d dVar1111111 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length111111111115 = str.length();
                    objJ = new o(str, x.b(length111111111115, length111111111115));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar111118 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length111111111116 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length111111111116, length111111111116), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar111118 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar111119) {
                            if (!h.b(wVar111119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111119.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111119);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar111119) {
                            if (!h.b(wVar111119.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111119.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111119);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i5111117 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar111118, AbstractC0529c.f(pVar2, oVar111118, wVar111118, (Function1) objJ3), dVar1111111, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111112, gVar3, k0VarM, c0691n, (57344 & i5111117) | (i5111117 & 896) | 6 | (i5111117 & 7168) | (i5111117 & 458752) | (i5111117 & 3670016) | (i5111117 & 29360128) | (i5111117 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar1111111;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function1111112;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function1111113 = function4;
                androidx.compose.foundation.text2.input.d dVar1111112 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length111111111117 = str.length();
                    objJ = new o(str, x.b(length111111111117, length111111111117));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar111119 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length111111111118 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length111111111118, length111111111118), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar111119 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111110) {
                            if (!h.b(wVar1111110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111110.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111110);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111110) {
                            if (!h.b(wVar1111110.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111110.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111110);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i5111118 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar111119, AbstractC0529c.f(pVar2, oVar111119, wVar111119, (Function1) objJ3), dVar1111112, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111113, gVar3, k0VarM, c0691n, (57344 & i5111118) | (i5111118 & 896) | 6 | (i5111118 & 7168) | (i5111118 & 458752) | (i5111118 & 3670016) | (i5111118 & 29360128) | (i5111118 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar1111112;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function1111113;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
            }
        }
        i18 = 100663296;
        i11 |= i18;
        i19 = i42 & 512;
        if (i19 != 0) {
            if ((iV & 1879048192) == 0) {
                if (c0691n2.f(b12)) {
                    i20 = 536870912;
                } else {
                    i20 = ClientDefaults.MAX_MSG_SIZE;
                }
            }
            i21 = i42 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i42 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(y6) ? 32 : 16;
            }
            i24 = i22;
            dVar = dVar3;
            i25 = i42 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.h(function4)) {
                    }
                    function4 = function4;
                    i28 = i24 | i49;
                } else {
                    i28 = i24;
                }
            }
            i29 = i39;
            i30 = i42 & 8192;
            if (i30 != 0) {
                i32 = i28 | 3072;
                gVar = gVar5;
            } else {
                i31 = i28;
                if ((i27 & 7168) == 0) {
                    gVar = gVar5;
                    i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
                } else {
                    gVar = gVar5;
                    i32 = i31;
                }
            }
            if ((i27 & 57344) == 0) {
                if ((i42 & 16384) == 0) {
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i47 = 16384;
                    }
                } else {
                    k0Var = k0Var4;
                }
                i32 |= i47;
            } else {
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            gVar2 = gVar;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function1111114 = function4;
                androidx.compose.foundation.text2.input.d dVar1111113 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length111111111119 = str.length();
                    objJ = new o(str, x.b(length111111111119, length111111111119));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar1111110 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length1111111111110 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length1111111111110, length1111111111110), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar1111110 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111111) {
                            if (!h.b(wVar1111111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111111.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111111) {
                            if (!h.b(wVar1111111.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111111.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i5111119 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar1111110, AbstractC0529c.f(pVar2, oVar1111110, wVar1111110, (Function1) objJ3), dVar1111113, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111114, gVar3, k0VarM, c0691n, (57344 & i5111119) | (i5111119 & 896) | 6 | (i5111119 & 7168) | (i5111119 & 458752) | (i5111119 & 3670016) | (i5111119 & 29360128) | (i5111119 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar1111113;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function1111114;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                } else {
                    if (i44 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i45 != 0) {
                        dVar = null;
                    }
                    if (i46 != 0) {
                        i29 = 1;
                    }
                    if (i48 != 0) {
                        i40 = 1;
                    }
                    if (i13 != 0) {
                        i41 = 7;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    }
                    if (i17 != 0) {
                        eVar3 = null;
                    }
                    if (i19 != 0) {
                        b12 = B.f12169d;
                    }
                    if (i21 != 0) {
                        mVar3 = null;
                    }
                    if (i23 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    }
                    if (i26 != 0) {
                        function4 = null;
                    }
                    if (i30 != 0) {
                        gVar2 = null;
                    }
                    if ((i42 & 16384) != 0) {
                        i32 &= -57345;
                        k0VarM = AbstractC0446i.m(c0691n2);
                        i35 = i40;
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                    } else {
                        i33 = i41;
                        z10 = z12;
                        eVar = eVar3;
                        b10 = b12;
                        mVar = mVar3;
                        abstractC0734q = y6;
                        gVar3 = gVar2;
                        i34 = i29;
                        k0VarM = k0Var2;
                        i35 = i40;
                    }
                }
                Function2 function1111115 = function4;
                androidx.compose.foundation.text2.input.d dVar1111114 = dVar;
                c0691n2.r();
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    int length1111111111111 = str.length();
                    objJ = new o(str, x.b(length1111111111111, length1111111111111));
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                o oVar1111111 = (o) objJ;
                c0691n2.U(-492369756);
                objJ2 = c0691n2.J();
                if (objJ2 == t3) {
                    int length1111111111112 = str.length();
                    objJ2 = C0663c.J(new w(str, x.b(length1111111111112, length1111111111112), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
                w wVar1111111 = (w) interfaceC0662b0.getValue();
                c0691n2.U(1829191301);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111112) {
                            if (!h.b(wVar1111112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111112.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111112);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(w wVar1111112) {
                            if (!h.b(wVar1111112.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111112.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111112);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i51111110 = i11 >> 3;
                c0691n = c0691n2;
                c.a(oVar1111111, AbstractC0529c.f(pVar2, oVar1111111, wVar1111111, (Function1) objJ3), dVar1111114, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111115, gVar3, k0VarM, c0691n, (57344 & i51111110) | (i51111110 & 896) | 6 | (i51111110 & 7168) | (i51111110 & 458752) | (i51111110 & 3670016) | (i51111110 & 29360128) | (i51111110 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
                pVar3 = pVar2;
                dVar2 = dVar1111114;
                i36 = i34;
                i37 = i35;
                i38 = i33;
                z11 = z10;
                eVar2 = eVar;
                b11 = b10;
                mVar2 = mVar;
                abstractC0734q2 = abstractC0734q;
                function2 = function1111115;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
            }
        }
        i20 = 805306368;
        i11 |= i20;
        i21 = i42 & 1024;
        if (i21 != 0) {
            i22 = iV2 | 6;
        } else if ((iV2 & 14) == 0) {
            i22 = iV2 | (c0691n2.f(mVar3) ? 4 : 2);
        } else {
            i22 = iV2;
        }
        i23 = i42 & 2048;
        if (i23 != 0) {
            i22 |= 48;
        } else if ((iV2 & 112) == 0) {
            i22 |= c0691n2.f(y6) ? 32 : 16;
        }
        i24 = i22;
        dVar = dVar3;
        i25 = i42 & 4096;
        if (i25 != 0) {
            i26 = i25;
            i28 = i24 | 384;
            i27 = iV2;
        } else {
            i26 = i25;
            i27 = iV2;
            if ((i27 & 896) == 0) {
                if (c0691n2.h(function4)) {
                }
                function4 = function4;
                i28 = i24 | i49;
            } else {
                i28 = i24;
            }
        }
        i29 = i39;
        i30 = i42 & 8192;
        if (i30 != 0) {
            i32 = i28 | 3072;
            gVar = gVar5;
        } else {
            i31 = i28;
            if ((i27 & 7168) == 0) {
                gVar = gVar5;
                i32 = i31 | (c0691n2.f(gVar) ? 2048 : 1024);
            } else {
                gVar = gVar5;
                i32 = i31;
            }
        }
        if ((i27 & 57344) == 0) {
            if ((i42 & 16384) == 0) {
                k0Var = k0Var4;
                if (c0691n2.f(k0Var)) {
                    i47 = 16384;
                }
            } else {
                k0Var = k0Var4;
            }
            i32 |= i47;
        } else {
            k0Var = k0Var4;
        }
        k0Var2 = k0Var;
        gVar2 = gVar;
        if ((i11 & 1533916891) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i44 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i45 != 0) {
                    dVar = null;
                }
                if (i46 != 0) {
                    i29 = 1;
                }
                if (i48 != 0) {
                    i40 = 1;
                }
                if (i13 != 0) {
                    i41 = 7;
                }
                if (i15 != 0) {
                    z12 = true;
                }
                if (i17 != 0) {
                    eVar3 = null;
                }
                if (i19 != 0) {
                    b12 = B.f12169d;
                }
                if (i21 != 0) {
                    mVar3 = null;
                }
                if (i23 != 0) {
                    y6 = new Y(C0737u.f11260b);
                }
                if (i26 != 0) {
                    function4 = null;
                }
                if (i30 != 0) {
                    gVar2 = null;
                }
                if ((i42 & 16384) != 0) {
                    i32 &= -57345;
                    k0VarM = AbstractC0446i.m(c0691n2);
                    i35 = i40;
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                } else {
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                    k0VarM = k0Var2;
                    i35 = i40;
                }
            } else {
                if (i44 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i45 != 0) {
                    dVar = null;
                }
                if (i46 != 0) {
                    i29 = 1;
                }
                if (i48 != 0) {
                    i40 = 1;
                }
                if (i13 != 0) {
                    i41 = 7;
                }
                if (i15 != 0) {
                    z12 = true;
                }
                if (i17 != 0) {
                    eVar3 = null;
                }
                if (i19 != 0) {
                    b12 = B.f12169d;
                }
                if (i21 != 0) {
                    mVar3 = null;
                }
                if (i23 != 0) {
                    y6 = new Y(C0737u.f11260b);
                }
                if (i26 != 0) {
                    function4 = null;
                }
                if (i30 != 0) {
                    gVar2 = null;
                }
                if ((i42 & 16384) != 0) {
                    i32 &= -57345;
                    k0VarM = AbstractC0446i.m(c0691n2);
                    i35 = i40;
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                } else {
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                    k0VarM = k0Var2;
                    i35 = i40;
                }
            }
            Function2 function1111116 = function4;
            androidx.compose.foundation.text2.input.d dVar1111115 = dVar;
            c0691n2.r();
            c0691n2.U(-492369756);
            objJ = c0691n2.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                int length1111111111113 = str.length();
                objJ = new o(str, x.b(length1111111111113, length1111111111113));
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            o oVar1111112 = (o) objJ;
            c0691n2.U(-492369756);
            objJ2 = c0691n2.J();
            if (objJ2 == t3) {
                int length1111111111114 = str.length();
                objJ2 = C0663c.J(new w(str, x.b(length1111111111114, length1111111111114), 4), T.f10671f);
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
            w wVar1111112 = (w) interfaceC0662b0.getValue();
            c0691n2.U(1829191301);
            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
            objJ3 = c0691n2.J();
            if (zF) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(w wVar1111113) {
                        if (!h.b(wVar1111113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111113.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111113);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(w wVar1111113) {
                        if (!h.b(wVar1111113.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111113.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111113);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            int i51111111 = i11 >> 3;
            c0691n = c0691n2;
            c.a(oVar1111112, AbstractC0529c.f(pVar2, oVar1111112, wVar1111112, (Function1) objJ3), dVar1111115, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111116, gVar3, k0VarM, c0691n, (57344 & i51111111) | (i51111111 & 896) | 6 | (i51111111 & 7168) | (i51111111 & 458752) | (i51111111 & 3670016) | (i51111111 & 29360128) | (i51111111 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
            pVar3 = pVar2;
            dVar2 = dVar1111115;
            i36 = i34;
            i37 = i35;
            i38 = i33;
            z11 = z10;
            eVar2 = eVar;
            b11 = b10;
            mVar2 = mVar;
            abstractC0734q2 = abstractC0734q;
            function2 = function1111116;
            gVar4 = gVar3;
            k0Var3 = k0VarM;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i44 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i45 != 0) {
                    dVar = null;
                }
                if (i46 != 0) {
                    i29 = 1;
                }
                if (i48 != 0) {
                    i40 = 1;
                }
                if (i13 != 0) {
                    i41 = 7;
                }
                if (i15 != 0) {
                    z12 = true;
                }
                if (i17 != 0) {
                    eVar3 = null;
                }
                if (i19 != 0) {
                    b12 = B.f12169d;
                }
                if (i21 != 0) {
                    mVar3 = null;
                }
                if (i23 != 0) {
                    y6 = new Y(C0737u.f11260b);
                }
                if (i26 != 0) {
                    function4 = null;
                }
                if (i30 != 0) {
                    gVar2 = null;
                }
                if ((i42 & 16384) != 0) {
                    i32 &= -57345;
                    k0VarM = AbstractC0446i.m(c0691n2);
                    i35 = i40;
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                } else {
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                    k0VarM = k0Var2;
                    i35 = i40;
                }
            } else {
                if (i44 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i45 != 0) {
                    dVar = null;
                }
                if (i46 != 0) {
                    i29 = 1;
                }
                if (i48 != 0) {
                    i40 = 1;
                }
                if (i13 != 0) {
                    i41 = 7;
                }
                if (i15 != 0) {
                    z12 = true;
                }
                if (i17 != 0) {
                    eVar3 = null;
                }
                if (i19 != 0) {
                    b12 = B.f12169d;
                }
                if (i21 != 0) {
                    mVar3 = null;
                }
                if (i23 != 0) {
                    y6 = new Y(C0737u.f11260b);
                }
                if (i26 != 0) {
                    function4 = null;
                }
                if (i30 != 0) {
                    gVar2 = null;
                }
                if ((i42 & 16384) != 0) {
                    i32 &= -57345;
                    k0VarM = AbstractC0446i.m(c0691n2);
                    i35 = i40;
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                } else {
                    i33 = i41;
                    z10 = z12;
                    eVar = eVar3;
                    b10 = b12;
                    mVar = mVar3;
                    abstractC0734q = y6;
                    gVar3 = gVar2;
                    i34 = i29;
                    k0VarM = k0Var2;
                    i35 = i40;
                }
            }
            Function2 function1111117 = function4;
            androidx.compose.foundation.text2.input.d dVar1111116 = dVar;
            c0691n2.r();
            c0691n2.U(-492369756);
            objJ = c0691n2.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                int length1111111111115 = str.length();
                objJ = new o(str, x.b(length1111111111115, length1111111111115));
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            o oVar1111113 = (o) objJ;
            c0691n2.U(-492369756);
            objJ2 = c0691n2.J();
            if (objJ2 == t3) {
                int length1111111111116 = str.length();
                objJ2 = C0663c.J(new w(str, x.b(length1111111111116, length1111111111116), 4), T.f10671f);
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
            interfaceC0662b0.setValue(w.b((w) interfaceC0662b0.getValue(), str));
            w wVar1111113 = (w) interfaceC0662b0.getValue();
            c0691n2.U(1829191301);
            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
            objJ3 = c0691n2.J();
            if (zF) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(w wVar1111114) {
                        if (!h.b(wVar1111114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111114.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111114);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicSecureTextFieldKt$BasicSecureTextField$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(w wVar1111114) {
                        if (!h.b(wVar1111114.f12344a.f12237a, ((w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111114.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111114);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            int i51111112 = i11 >> 3;
            c0691n = c0691n2;
            c.a(oVar1111113, AbstractC0529c.f(pVar2, oVar1111113, wVar1111113, (Function1) objJ3), dVar1111116, i34, i35, i33, z10, eVar, b10, mVar, abstractC0734q, function1111117, gVar3, k0VarM, c0691n, (57344 & i51111112) | (i51111112 & 896) | 6 | (i51111112 & 7168) | (i51111112 & 458752) | (i51111112 & 3670016) | (i51111112 & 29360128) | (i51111112 & 234881024) | ((i32 << 27) & 1879048192), (i32 >> 3) & 8190, 0);
            pVar3 = pVar2;
            dVar2 = dVar1111116;
            i36 = i34;
            i37 = i35;
            i38 = i33;
            z11 = z10;
            eVar2 = eVar;
            b11 = b10;
            mVar2 = mVar;
            abstractC0734q2 = abstractC0734q;
            function2 = function1111117;
            gVar4 = gVar3;
            k0Var3 = k0VarM;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicSecureTextFieldKt$BasicSecureTextField$2(str, function1, pVar3, dVar2, i36, i37, i38, z11, eVar2, b11, mVar2, abstractC0734q2, function2, gVar4, k0Var3, iV, i27, i42);
        }
    }
}
