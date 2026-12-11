package androidx.compose.foundation.text2;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.k0;
import androidx.compose.foundation.text.v;
import androidx.compose.foundation.text.w;
import androidx.compose.foundation.text2.input.internal.AbstractC0529c;
import androidx.compose.foundation.text2.input.l;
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
final class BasicTextField2Kt$BasicTextField2$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ androidx.compose.foundation.text2.input.a $codepointTransformation;
    final /* synthetic */ AbstractC0734q $cursorBrush;
    final /* synthetic */ g $decorator;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.text2.input.e $inputTransformation;
    final /* synthetic */ m $interactionSource;
    final /* synthetic */ v $keyboardActions;
    final /* synthetic */ w $keyboardOptions;
    final /* synthetic */ l $lineLimits;
    final /* synthetic */ p $modifier;
    final /* synthetic */ Function2 $onTextLayout;
    final /* synthetic */ Function1 $onValueChange;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ k0 $scrollState;
    final /* synthetic */ B $textStyle;
    final /* synthetic */ String $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextField2Kt$BasicTextField2$2(String str, Function1 function1, p pVar, boolean z10, boolean z11, androidx.compose.foundation.text2.input.e eVar, B b10, w wVar, v vVar, l lVar, Function2 function2, m mVar, AbstractC0734q abstractC0734q, androidx.compose.foundation.text2.input.a aVar, g gVar, k0 k0Var, int i3, int i10, int i11) {
        super(2);
        this.$value = str;
        this.$onValueChange = function1;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$readOnly = z11;
        this.$inputTransformation = eVar;
        this.$textStyle = b10;
        this.$keyboardOptions = wVar;
        this.$keyboardActions = vVar;
        this.$lineLimits = lVar;
        this.$onTextLayout = function2;
        this.$interactionSource = mVar;
        this.$cursorBrush = abstractC0734q;
        this.$codepointTransformation = aVar;
        this.$decorator = gVar;
        this.$scrollState = k0Var;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0170  */
    /* JADX WARN: Code duplicated, block: B:104:0x0173  */
    /* JADX WARN: Code duplicated, block: B:107:0x017c  */
    /* JADX WARN: Code duplicated, block: B:108:0x017f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0183  */
    /* JADX WARN: Code duplicated, block: B:112:0x0189  */
    /* JADX WARN: Code duplicated, block: B:114:0x018e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0196  */
    /* JADX WARN: Code duplicated, block: B:119:0x019d  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01df  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:147:0x020a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0213  */
    /* JADX WARN: Code duplicated, block: B:150:0x0217  */
    /* JADX WARN: Code duplicated, block: B:152:0x0221  */
    /* JADX WARN: Code duplicated, block: B:154:0x0226  */
    /* JADX WARN: Code duplicated, block: B:157:0x0233  */
    /* JADX WARN: Code duplicated, block: B:159:0x0237  */
    /* JADX WARN: Code duplicated, block: B:161:0x0241  */
    /* JADX WARN: Code duplicated, block: B:162:0x0244  */
    /* JADX WARN: Code duplicated, block: B:164:0x024b  */
    /* JADX WARN: Code duplicated, block: B:167:0x025d  */
    /* JADX WARN: Code duplicated, block: B:173:0x028e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0298  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:184:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:187:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:189:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:192:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:194:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:202:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:204:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:206:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:207:0x0309  */
    /* JADX WARN: Code duplicated, block: B:209:0x0311  */
    /* JADX WARN: Code duplicated, block: B:212:0x0316  */
    /* JADX WARN: Code duplicated, block: B:215:0x031c  */
    /* JADX WARN: Code duplicated, block: B:217:0x033f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0369  */
    /* JADX WARN: Code duplicated, block: B:223:0x0388  */
    /* JADX WARN: Code duplicated, block: B:226:0x03cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:227:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:231:0x0433  */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x010a  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:74:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0130  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    /* JADX WARN: Code duplicated, block: B:87:0x0144  */
    /* JADX WARN: Code duplicated, block: B:89:0x0149  */
    /* JADX WARN: Code duplicated, block: B:91:0x014d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0153  */
    /* JADX WARN: Code duplicated, block: B:94:0x0156  */
    /* JADX WARN: Code duplicated, block: B:97:0x0161  */
    /* JADX WARN: Code duplicated, block: B:99:0x0166  */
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
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z10;
        int i29;
        int i30;
        androidx.compose.foundation.text2.input.a aVar;
        int i31;
        androidx.compose.foundation.text2.input.a aVar2;
        int i32;
        g gVar;
        int i33;
        g gVar2;
        k0 k0Var;
        k0 k0Var2;
        p pVar2;
        AbstractC0734q y6;
        g gVar3;
        k0 k0VarM;
        boolean z11;
        androidx.compose.foundation.text2.input.a aVar3;
        Object objJ;
        T t3;
        Object objJ2;
        final InterfaceC0662b0 interfaceC0662b0;
        boolean zF;
        Object objJ3;
        C0691n c0691n;
        p pVar3;
        boolean z12;
        boolean z13;
        androidx.compose.foundation.text2.input.e eVar;
        B b10;
        w wVar;
        v vVar;
        l lVar;
        Function2 function2;
        m mVar;
        AbstractC0734q abstractC0734q;
        androidx.compose.foundation.text2.input.a aVar4;
        g gVar4;
        k0 k0Var3;
        C0699r0 c0699r0S;
        String str = this.$value;
        final Function1 function1 = this.$onValueChange;
        p pVar4 = this.$modifier;
        boolean z14 = this.$enabled;
        boolean z15 = this.$readOnly;
        androidx.compose.foundation.text2.input.e eVar2 = this.$inputTransformation;
        B b11 = this.$textStyle;
        w wVar2 = this.$keyboardOptions;
        v vVar2 = this.$keyboardActions;
        l lVar2 = this.$lineLimits;
        Function2 function3 = this.$onTextLayout;
        m mVar2 = this.$interactionSource;
        AbstractC0734q abstractC0734q2 = this.$cursorBrush;
        androidx.compose.foundation.text2.input.a aVar5 = this.$codepointTransformation;
        g gVar5 = this.$decorator;
        k0 k0Var4 = this.$scrollState;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        AbstractC0734q abstractC0734q3 = abstractC0734q2;
        int i34 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-797091052);
        if ((i34 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = iV | (c0691n2.f(str) ? 4 : 2);
        } else {
            i10 = iV;
        }
        if ((i34 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.h(function1) ? 32 : 16;
        }
        int i35 = i10;
        int i36 = i34 & 4;
        if (i36 != 0) {
            i11 = i35 | 384;
        } else if ((iV & 896) == 0) {
            i11 = i35 | (c0691n2.f(pVar4) ? 256 : 128);
        } else {
            i11 = i35;
        }
        int i37 = i34 & 8;
        if (i37 != 0) {
            i11 |= 3072;
            pVar = pVar4;
        } else {
            pVar = pVar4;
            if ((iV & 7168) == 0) {
                i11 |= c0691n2.g(z14) ? 2048 : 1024;
            }
        }
        int i38 = i34 & 16;
        int i39 = 57344;
        if (i38 != 0) {
            i11 |= 24576;
        } else if ((iV & 57344) == 0) {
            i11 |= c0691n2.g(z15) ? 16384 : 8192;
        }
        int i40 = i34 & 32;
        int i41 = DataUtil.SIZE_64K;
        if (i40 == 0) {
            if ((iV & 458752) == 0) {
                i12 = c0691n2.f(eVar2) ? 131072 : 65536;
            }
            i13 = i34 & 64;
            if (i13 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.f(b11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                }
                i15 = i34 & 128;
                if (i15 != 0) {
                    if ((iV & 29360128) == 0) {
                        if (c0691n2.f(wVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                    }
                    i17 = i34 & 256;
                    if (i17 != 0) {
                        if ((iV & 234881024) == 0) {
                            if (c0691n2.f(vVar2)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                        }
                        i19 = i34 & 512;
                        if (i19 != 0) {
                            if ((iV & 1879048192) == 0) {
                                if (c0691n2.f(lVar2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = ClientDefaults.MAX_MSG_SIZE;
                                }
                            }
                            i21 = i34 & 1024;
                            if (i21 != 0) {
                                i22 = iV2 | 6;
                            } else if ((iV2 & 14) == 0) {
                                i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                            } else {
                                i22 = iV2;
                            }
                            i23 = i34 & 2048;
                            if (i23 != 0) {
                                i22 |= 48;
                            } else if ((iV2 & 112) == 0) {
                                i22 |= c0691n2.f(mVar2) ? 32 : 16;
                            }
                            i24 = i22;
                            i25 = i34 & 4096;
                            if (i25 != 0) {
                                i26 = i25;
                                i28 = i24 | 384;
                                i27 = iV2;
                            } else {
                                i26 = i25;
                                i27 = iV2;
                                if ((i27 & 896) == 0) {
                                    int i42 = c0691n2.f(abstractC0734q3) ? 256 : 128;
                                    abstractC0734q3 = abstractC0734q3;
                                    i28 = i24 | i42;
                                } else {
                                    i28 = i24;
                                }
                            }
                            z10 = z15;
                            i29 = i34 & 8192;
                            if (i29 != 0) {
                                i31 = i28 | 3072;
                                aVar = aVar5;
                            } else {
                                i30 = i28;
                                if ((i27 & 7168) == 0) {
                                    aVar = aVar5;
                                    i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                                } else {
                                    aVar = aVar5;
                                    i31 = i30;
                                }
                            }
                            aVar2 = aVar;
                            i32 = i34 & 16384;
                            if (i32 != 0) {
                                i33 = i31 | 24576;
                                gVar = gVar5;
                            } else if ((i27 & 57344) == 0) {
                                int i43 = i31;
                                gVar = gVar5;
                                i33 = i43 | (c0691n2.f(gVar) ? 16384 : 8192);
                            } else {
                                int i44 = i31;
                                gVar = gVar5;
                                i33 = i44;
                            }
                            if ((i27 & 458752) == 0) {
                                if ((i34 & 32768) == 0) {
                                    gVar2 = gVar;
                                    k0Var = k0Var4;
                                    if (c0691n2.f(k0Var)) {
                                        i41 = 131072;
                                    }
                                } else {
                                    gVar2 = gVar;
                                    k0Var = k0Var4;
                                }
                                i33 |= i41;
                            } else {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                            }
                            k0Var2 = k0Var;
                            if ((i11 & 1533916891) != 306783378 && (i33 & 374491) == 74898 && c0691n2.z()) {
                                c0691n2.N();
                                c0691n = c0691n2;
                                aVar4 = aVar2;
                                abstractC0734q = abstractC0734q3;
                                z12 = z14;
                                gVar4 = gVar2;
                                k0Var3 = k0Var2;
                                pVar3 = pVar;
                                mVar = mVar2;
                                function2 = function3;
                                lVar = lVar2;
                                vVar = vVar2;
                                wVar = wVar2;
                                b10 = b11;
                                eVar = eVar2;
                                z13 = z10;
                            } else {
                                c0691n2.P();
                                if ((iV & 1) != 0 || c0691n2.y()) {
                                    if (i36 != 0) {
                                        pVar2 = androidx.compose.ui.m.f11532a;
                                    } else {
                                        pVar2 = pVar;
                                    }
                                    boolean z16 = i37 == 0 ? z14 : true;
                                    if (i38 != 0) {
                                        z10 = false;
                                    }
                                    if (i40 != 0) {
                                        eVar2 = null;
                                    }
                                    if (i13 != 0) {
                                        b11 = B.f12169d;
                                    }
                                    if (i15 != 0) {
                                        wVar2 = w.f9500e;
                                    }
                                    if (i17 != 0) {
                                        vVar2 = v.f9494g;
                                    }
                                    if (i19 != 0) {
                                        l.f9710l1.getClass();
                                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                    }
                                    if (i21 != 0) {
                                        function3 = null;
                                    }
                                    if (i23 != 0) {
                                        mVar2 = null;
                                    }
                                    if (i26 != 0) {
                                        y6 = new Y(C0737u.f11260b);
                                    } else {
                                        y6 = abstractC0734q3;
                                    }
                                    if (i29 != 0) {
                                        aVar2 = null;
                                    }
                                    gVar3 = i32 == 0 ? gVar2 : null;
                                    if ((i34 & 32768) != 0) {
                                        i33 &= -458753;
                                        k0VarM = AbstractC0446i.m(c0691n2);
                                    } else {
                                        k0VarM = k0Var2;
                                    }
                                    z11 = z16;
                                    aVar3 = aVar2;
                                } else {
                                    c0691n2.N();
                                    if ((i34 & 32768) != 0) {
                                        i33 &= -458753;
                                    }
                                    b11 = b11;
                                    wVar2 = wVar2;
                                    lVar2 = lVar2;
                                    mVar2 = mVar2;
                                    y6 = abstractC0734q3;
                                    z10 = z10;
                                    gVar3 = gVar2;
                                    k0VarM = k0Var2;
                                    pVar2 = pVar;
                                    i39 = 57344;
                                    eVar2 = eVar2;
                                    vVar2 = vVar2;
                                    function3 = function3;
                                    aVar3 = aVar2;
                                    z11 = z14;
                                }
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
                                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length2, length2), 4), T.f10671f);
                                    c0691n2.d0(objJ2);
                                }
                                c0691n2.q(false);
                                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                                androidx.compose.ui.text.input.w wVar3 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                                c0691n2.U(1290401378);
                                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                                objJ3 = c0691n2.J();
                                if (zF || objJ3 == t3) {
                                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public final void invoke(androidx.compose.ui.text.input.w wVar4) {
                                            if (!h.b(wVar4.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                                function1.invoke(wVar4.f12344a.f12237a);
                                            }
                                            interfaceC0662b0.setValue(wVar4);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((androidx.compose.ui.text.input.w) obj);
                                            return kotlin.m.f33901a;
                                        }
                                    };
                                    c0691n2.d0(objJ3);
                                }
                                c0691n2.q(false);
                                int i45 = i11 >> 3;
                                c0691n = c0691n2;
                                c.b(oVar, AbstractC0529c.f(pVar2, oVar, wVar3, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i45) | (i45 & 896) | 6 | (i45 & 7168) | (i45 & 458752) | (i45 & 3670016) | (i45 & 29360128) | (i45 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                                pVar3 = pVar2;
                                z12 = z11;
                                z13 = z10;
                                eVar = eVar2;
                                b10 = b11;
                                wVar = wVar2;
                                vVar = vVar2;
                                lVar = lVar2;
                                function2 = function3;
                                mVar = mVar2;
                                abstractC0734q = y6;
                                aVar4 = aVar3;
                                gVar4 = gVar3;
                                k0Var3 = k0VarM;
                            }
                            c0699r0S = c0691n.s();
                            if (c0699r0S != null) {
                                c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                            }
                        }
                        i20 = 805306368;
                        i11 |= i20;
                        i21 = i34 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i34 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(mVar2) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i34 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(abstractC0734q3)) {
                                }
                                abstractC0734q3 = abstractC0734q3;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        z10 = z15;
                        i29 = i34 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            aVar = aVar5;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                aVar = aVar5;
                                i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                            } else {
                                aVar = aVar5;
                                i31 = i30;
                            }
                        }
                        aVar2 = aVar;
                        i32 = i34 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            gVar = gVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i46 = i31;
                            gVar = gVar5;
                            i33 = i46 | (c0691n2.f(gVar) ? 16384 : 8192);
                        } else {
                            int i47 = i31;
                            gVar = gVar5;
                            i33 = i47;
                        }
                        if ((i27 & 458752) == 0) {
                            if ((i34 & 32768) == 0) {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i41 = 131072;
                                }
                            } else {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                            }
                            i33 |= i41;
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length4, length4), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar4 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar5) {
                                        if (!h.b(wVar5.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar5.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar5);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar5) {
                                        if (!h.b(wVar5.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar5.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar5);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i48 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar2, AbstractC0529c.f(pVar2, oVar2, wVar4, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i48) | (i48 & 896) | 6 | (i48 & 7168) | (i48 & 458752) | (i48 & 3670016) | (i48 & 29360128) | (i48 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length6, length6), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar5 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar6) {
                                        if (!h.b(wVar6.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar6.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar6) {
                                        if (!h.b(wVar6.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar6.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i49 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar3, AbstractC0529c.f(pVar2, oVar3, wVar5, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i49) | (i49 & 896) | 6 | (i49 & 7168) | (i49 & 458752) | (i49 & 3670016) | (i49 & 29360128) | (i49 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                        }
                    }
                    i18 = 100663296;
                    i11 |= i18;
                    i19 = i34 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(lVar2)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i34 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i34 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(mVar2) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i34 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(abstractC0734q3)) {
                                }
                                abstractC0734q3 = abstractC0734q3;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        z10 = z15;
                        i29 = i34 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            aVar = aVar5;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                aVar = aVar5;
                                i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                            } else {
                                aVar = aVar5;
                                i31 = i30;
                            }
                        }
                        aVar2 = aVar;
                        i32 = i34 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            gVar = gVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i410 = i31;
                            gVar = gVar5;
                            i33 = i410 | (c0691n2.f(gVar) ? 16384 : 8192);
                        } else {
                            int i411 = i31;
                            gVar = gVar5;
                            i33 = i411;
                        }
                        if ((i27 & 458752) == 0) {
                            if ((i34 & 32768) == 0) {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i41 = 131072;
                                }
                            } else {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                            }
                            i33 |= i41;
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length8, length8), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar6 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar7) {
                                        if (!h.b(wVar7.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar7.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar7);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar7) {
                                        if (!h.b(wVar7.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar7.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar7);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i412 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar4, AbstractC0529c.f(pVar2, oVar4, wVar6, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i412) | (i412 & 896) | 6 | (i412 & 7168) | (i412 & 458752) | (i412 & 3670016) | (i412 & 29360128) | (i412 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length10, length10), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar7 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar8) {
                                        if (!h.b(wVar8.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar8.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar8);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar8) {
                                        if (!h.b(wVar8.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar8.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar8);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i413 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar5, AbstractC0529c.f(pVar2, oVar5, wVar7, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i413) | (i413 & 896) | 6 | (i413 & 7168) | (i413 & 458752) | (i413 & 3670016) | (i413 & 29360128) | (i413 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i414 = i31;
                        gVar = gVar5;
                        i33 = i414 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i415 = i31;
                        gVar = gVar5;
                        i33 = i415;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length12, length12), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar8 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar9) {
                                    if (!h.b(wVar9.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar9.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar9);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar9) {
                                    if (!h.b(wVar9.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar9.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar9);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i416 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar6, AbstractC0529c.f(pVar2, oVar6, wVar8, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i416) | (i416 & 896) | 6 | (i416 & 7168) | (i416 & 458752) | (i416 & 3670016) | (i416 & 29360128) | (i416 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length14, length14), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar9 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar10) {
                                    if (!h.b(wVar10.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar10.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar10);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar10) {
                                    if (!h.b(wVar10.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar10.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar10);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i417 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar7, AbstractC0529c.f(pVar2, oVar7, wVar9, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i417) | (i417 & 896) | 6 | (i417 & 7168) | (i417 & 458752) | (i417 & 3670016) | (i417 & 29360128) | (i417 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i16 = 12582912;
                i11 |= i16;
                i17 = i34 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.f(vVar2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i34 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(lVar2)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i34 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i34 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(mVar2) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i34 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(abstractC0734q3)) {
                                }
                                abstractC0734q3 = abstractC0734q3;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        z10 = z15;
                        i29 = i34 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            aVar = aVar5;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                aVar = aVar5;
                                i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                            } else {
                                aVar = aVar5;
                                i31 = i30;
                            }
                        }
                        aVar2 = aVar;
                        i32 = i34 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            gVar = gVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i418 = i31;
                            gVar = gVar5;
                            i33 = i418 | (c0691n2.f(gVar) ? 16384 : 8192);
                        } else {
                            int i419 = i31;
                            gVar = gVar5;
                            i33 = i419;
                        }
                        if ((i27 & 458752) == 0) {
                            if ((i34 & 32768) == 0) {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i41 = 131072;
                                }
                            } else {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                            }
                            i33 |= i41;
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length16, length16), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar10 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar11) {
                                        if (!h.b(wVar11.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar11.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar11);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar11) {
                                        if (!h.b(wVar11.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar11.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar11);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i4110 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar8, AbstractC0529c.f(pVar2, oVar8, wVar10, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4110) | (i4110 & 896) | 6 | (i4110 & 7168) | (i4110 & 458752) | (i4110 & 3670016) | (i4110 & 29360128) | (i4110 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length18, length18), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar11 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar12) {
                                        if (!h.b(wVar12.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar12.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar12);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar12) {
                                        if (!h.b(wVar12.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar12.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar12);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i4111 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar9, AbstractC0529c.f(pVar2, oVar9, wVar11, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111) | (i4111 & 896) | 6 | (i4111 & 7168) | (i4111 & 458752) | (i4111 & 3670016) | (i4111 & 29360128) | (i4111 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i4112 = i31;
                        gVar = gVar5;
                        i33 = i4112 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i4113 = i31;
                        gVar = gVar5;
                        i33 = i4113;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length110, length110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar12 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar13) {
                                    if (!h.b(wVar13.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar13.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar13);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar13) {
                                    if (!h.b(wVar13.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar13.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar13);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4114 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar10, AbstractC0529c.f(pVar2, oVar10, wVar12, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4114) | (i4114 & 896) | 6 | (i4114 & 7168) | (i4114 & 458752) | (i4114 & 3670016) | (i4114 & 29360128) | (i4114 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length112, length112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar13 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar14) {
                                    if (!h.b(wVar14.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar14.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar14);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar14) {
                                    if (!h.b(wVar14.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar14.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar14);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4115 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar11, AbstractC0529c.f(pVar2, oVar11, wVar13, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4115) | (i4115 & 896) | 6 | (i4115 & 7168) | (i4115 & 458752) | (i4115 & 3670016) | (i4115 & 29360128) | (i4115 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i18 = 100663296;
                i11 |= i18;
                i19 = i34 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(lVar2)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i4116 = i31;
                        gVar = gVar5;
                        i33 = i4116 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i4117 = i31;
                        gVar = gVar5;
                        i33 = i4117;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length114, length114), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar14 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar15) {
                                    if (!h.b(wVar15.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar15.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar15);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar15) {
                                    if (!h.b(wVar15.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar15.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar15);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4118 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar12, AbstractC0529c.f(pVar2, oVar12, wVar14, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4118) | (i4118 & 896) | 6 | (i4118 & 7168) | (i4118 & 458752) | (i4118 & 3670016) | (i4118 & 29360128) | (i4118 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length116, length116), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar15 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar16) {
                                    if (!h.b(wVar16.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar16.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar16);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar16) {
                                    if (!h.b(wVar16.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar16.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar16);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4119 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar13, AbstractC0529c.f(pVar2, oVar13, wVar15, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4119) | (i4119 & 896) | 6 | (i4119 & 7168) | (i4119 & 458752) | (i4119 & 3670016) | (i4119 & 29360128) | (i4119 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i41110 = i31;
                    gVar = gVar5;
                    i33 = i41110 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i41111 = i31;
                    gVar = gVar5;
                    i33 = i41111;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length118, length118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar16 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar17) {
                                if (!h.b(wVar17.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar17.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar17);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar17) {
                                if (!h.b(wVar17.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar17.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar17);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i41112 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar14, AbstractC0529c.f(pVar2, oVar14, wVar16, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41112) | (i41112 & 896) | 6 | (i41112 & 7168) | (i41112 & 458752) | (i41112 & 3670016) | (i41112 & 29360128) | (i41112 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1110, length1110), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar17 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar18) {
                                if (!h.b(wVar18.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar18.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar18);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar18) {
                                if (!h.b(wVar18.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar18.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar18);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i41113 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar15, AbstractC0529c.f(pVar2, oVar15, wVar17, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41113) | (i41113 & 896) | 6 | (i41113 & 7168) | (i41113 & 458752) | (i41113 & 3670016) | (i41113 & 29360128) | (i41113 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i14 = 1572864;
            i11 |= i14;
            i15 = i34 & 128;
            if (i15 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.f(wVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                }
                i17 = i34 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.f(vVar2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i34 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(lVar2)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i34 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i34 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(mVar2) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i34 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(abstractC0734q3)) {
                                }
                                abstractC0734q3 = abstractC0734q3;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        z10 = z15;
                        i29 = i34 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            aVar = aVar5;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                aVar = aVar5;
                                i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                            } else {
                                aVar = aVar5;
                                i31 = i30;
                            }
                        }
                        aVar2 = aVar;
                        i32 = i34 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            gVar = gVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i41114 = i31;
                            gVar = gVar5;
                            i33 = i41114 | (c0691n2.f(gVar) ? 16384 : 8192);
                        } else {
                            int i41115 = i31;
                            gVar = gVar5;
                            i33 = i41115;
                        }
                        if ((i27 & 458752) == 0) {
                            if ((i34 & 32768) == 0) {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i41 = 131072;
                                }
                            } else {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                            }
                            i33 |= i41;
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1112, length1112), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar18 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar19) {
                                        if (!h.b(wVar19.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar19.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar19);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar19) {
                                        if (!h.b(wVar19.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar19.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar19);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i41116 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar16, AbstractC0529c.f(pVar2, oVar16, wVar18, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41116) | (i41116 & 896) | 6 | (i41116 & 7168) | (i41116 & 458752) | (i41116 & 3670016) | (i41116 & 29360128) | (i41116 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1114, length1114), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar19 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar110) {
                                        if (!h.b(wVar110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar110.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar110);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar110) {
                                        if (!h.b(wVar110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar110.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar110);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i41117 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar17, AbstractC0529c.f(pVar2, oVar17, wVar19, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41117) | (i41117 & 896) | 6 | (i41117 & 7168) | (i41117 & 458752) | (i41117 & 3670016) | (i41117 & 29360128) | (i41117 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i41118 = i31;
                        gVar = gVar5;
                        i33 = i41118 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i41119 = i31;
                        gVar = gVar5;
                        i33 = i41119;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1116, length1116), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar110 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar111) {
                                    if (!h.b(wVar111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar111) {
                                    if (!h.b(wVar111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411110 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar18, AbstractC0529c.f(pVar2, oVar18, wVar110, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411110) | (i411110 & 896) | 6 | (i411110 & 7168) | (i411110 & 458752) | (i411110 & 3670016) | (i411110 & 29360128) | (i411110 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1118, length1118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar111 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar112) {
                                    if (!h.b(wVar112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar112) {
                                    if (!h.b(wVar112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411111 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar19, AbstractC0529c.f(pVar2, oVar19, wVar111, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111) | (i411111 & 896) | 6 | (i411111 & 7168) | (i411111 & 458752) | (i411111 & 3670016) | (i411111 & 29360128) | (i411111 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i18 = 100663296;
                i11 |= i18;
                i19 = i34 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(lVar2)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411112 = i31;
                        gVar = gVar5;
                        i33 = i411112 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i411113 = i31;
                        gVar = gVar5;
                        i33 = i411113;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11110, length11110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar112 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar113) {
                                    if (!h.b(wVar113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar113.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar113);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar113) {
                                    if (!h.b(wVar113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar113.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar113);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411114 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar110, AbstractC0529c.f(pVar2, oVar110, wVar112, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411114) | (i411114 & 896) | 6 | (i411114 & 7168) | (i411114 & 458752) | (i411114 & 3670016) | (i411114 & 29360128) | (i411114 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11112, length11112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar113 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar114) {
                                    if (!h.b(wVar114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar114.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar114);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar114) {
                                    if (!h.b(wVar114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar114.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar114);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411115 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar111, AbstractC0529c.f(pVar2, oVar111, wVar113, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411115) | (i411115 & 896) | 6 | (i411115 & 7168) | (i411115 & 458752) | (i411115 & 3670016) | (i411115 & 29360128) | (i411115 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i411116 = i31;
                    gVar = gVar5;
                    i33 = i411116 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i411117 = i31;
                    gVar = gVar5;
                    i33 = i411117;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11114, length11114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar114 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar115) {
                                if (!h.b(wVar115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar115) {
                                if (!h.b(wVar115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i411118 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar112, AbstractC0529c.f(pVar2, oVar112, wVar114, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411118) | (i411118 & 896) | 6 | (i411118 & 7168) | (i411118 & 458752) | (i411118 & 3670016) | (i411118 & 29360128) | (i411118 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11116, length11116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar115 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar116) {
                                if (!h.b(wVar116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar116) {
                                if (!h.b(wVar116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i411119 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar113, AbstractC0529c.f(pVar2, oVar113, wVar115, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411119) | (i411119 & 896) | 6 | (i411119 & 7168) | (i411119 & 458752) | (i411119 & 3670016) | (i411119 & 29360128) | (i411119 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i16 = 12582912;
            i11 |= i16;
            i17 = i34 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.f(vVar2)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i34 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(lVar2)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i4111110 = i31;
                        gVar = gVar5;
                        i33 = i4111110 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i4111111 = i31;
                        gVar = gVar5;
                        i33 = i4111111;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11118, length11118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar116 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar117) {
                                    if (!h.b(wVar117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar117.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar117);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar117) {
                                    if (!h.b(wVar117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar117.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar117);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4111112 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar114, AbstractC0529c.f(pVar2, oVar114, wVar116, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111112) | (i4111112 & 896) | 6 | (i4111112 & 7168) | (i4111112 & 458752) | (i4111112 & 3670016) | (i4111112 & 29360128) | (i4111112 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111110, length111110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar117 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar118) {
                                    if (!h.b(wVar118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar118.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar118) {
                                    if (!h.b(wVar118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar118.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4111113 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar115, AbstractC0529c.f(pVar2, oVar115, wVar117, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111113) | (i4111113 & 896) | 6 | (i4111113 & 7168) | (i4111113 & 458752) | (i4111113 & 3670016) | (i4111113 & 29360128) | (i4111113 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111114 = i31;
                    gVar = gVar5;
                    i33 = i4111114 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i4111115 = i31;
                    gVar = gVar5;
                    i33 = i4111115;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111112, length111112), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar118 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar119) {
                                if (!h.b(wVar119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar119) {
                                if (!h.b(wVar119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111116 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar116, AbstractC0529c.f(pVar2, oVar116, wVar118, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111116) | (i4111116 & 896) | 6 | (i4111116 & 7168) | (i4111116 & 458752) | (i4111116 & 3670016) | (i4111116 & 29360128) | (i4111116 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111114, length111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar119 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1110) {
                                if (!h.b(wVar1110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1110) {
                                if (!h.b(wVar1110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111117 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar117, AbstractC0529c.f(pVar2, oVar117, wVar119, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111117) | (i4111117 & 896) | 6 | (i4111117 & 7168) | (i4111117 & 458752) | (i4111117 & 3670016) | (i4111117 & 29360128) | (i4111117 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i18 = 100663296;
            i11 |= i18;
            i19 = i34 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(lVar2)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111118 = i31;
                    gVar = gVar5;
                    i33 = i4111118 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i4111119 = i31;
                    gVar = gVar5;
                    i33 = i4111119;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111116, length111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar1110 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1111) {
                                if (!h.b(wVar1111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1111.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1111) {
                                if (!h.b(wVar1111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1111.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i41111110 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar118, AbstractC0529c.f(pVar2, oVar118, wVar1110, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111110) | (i41111110 & 896) | 6 | (i41111110 & 7168) | (i41111110 & 458752) | (i41111110 & 3670016) | (i41111110 & 29360128) | (i41111110 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111118, length111118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar1111 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1112) {
                                if (!h.b(wVar1112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1112.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1112);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1112) {
                                if (!h.b(wVar1112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1112.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1112);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i41111111 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar119, AbstractC0529c.f(pVar2, oVar119, wVar1111, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111) | (i41111111 & 896) | 6 | (i41111111 & 7168) | (i41111111 & 458752) | (i41111111 & 3670016) | (i41111111 & 29360128) | (i41111111 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i34 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i34 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(mVar2) ? 32 : 16;
            }
            i24 = i22;
            i25 = i34 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(abstractC0734q3)) {
                    }
                    abstractC0734q3 = abstractC0734q3;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            z10 = z15;
            i29 = i34 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                aVar = aVar5;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    aVar = aVar5;
                    i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                } else {
                    aVar = aVar5;
                    i31 = i30;
                }
            }
            aVar2 = aVar;
            i32 = i34 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                gVar = gVar5;
            } else if ((i27 & 57344) == 0) {
                int i41111112 = i31;
                gVar = gVar5;
                i33 = i41111112 | (c0691n2.f(gVar) ? 16384 : 8192);
            } else {
                int i41111113 = i31;
                gVar = gVar5;
                i33 = i41111113;
            }
            if ((i27 & 458752) == 0) {
                if ((i34 & 32768) == 0) {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i41 = 131072;
                    }
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                i33 |= i41;
            } else {
                gVar2 = gVar;
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111110, length1111110), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar1112 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1113) {
                            if (!h.b(wVar1113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1113.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1113);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1113) {
                            if (!h.b(wVar1113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1113.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1113);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111114 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar1110, AbstractC0529c.f(pVar2, oVar1110, wVar1112, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111114) | (i41111114 & 896) | 6 | (i41111114 & 7168) | (i41111114 & 458752) | (i41111114 & 3670016) | (i41111114 & 29360128) | (i41111114 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111112, length1111112), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar1113 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1114) {
                            if (!h.b(wVar1114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1114.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1114);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1114) {
                            if (!h.b(wVar1114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1114.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1114);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111115 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar1111, AbstractC0529c.f(pVar2, oVar1111, wVar1113, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111115) | (i41111115 & 896) | 6 | (i41111115 & 7168) | (i41111115 & 458752) | (i41111115 & 3670016) | (i41111115 & 29360128) | (i41111115 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
            }
        }
        i12 = 196608;
        i11 |= i12;
        i13 = i34 & 64;
        if (i13 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.f(b11)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
            }
            i15 = i34 & 128;
            if (i15 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.f(wVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                }
                i17 = i34 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.f(vVar2)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i34 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.f(lVar2)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i34 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i34 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.f(mVar2) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i34 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(abstractC0734q3)) {
                                }
                                abstractC0734q3 = abstractC0734q3;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        z10 = z15;
                        i29 = i34 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            aVar = aVar5;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                aVar = aVar5;
                                i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                            } else {
                                aVar = aVar5;
                                i31 = i30;
                            }
                        }
                        aVar2 = aVar;
                        i32 = i34 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            gVar = gVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i41111116 = i31;
                            gVar = gVar5;
                            i33 = i41111116 | (c0691n2.f(gVar) ? 16384 : 8192);
                        } else {
                            int i41111117 = i31;
                            gVar = gVar5;
                            i33 = i41111117;
                        }
                        if ((i27 & 458752) == 0) {
                            if ((i34 & 32768) == 0) {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                                if (c0691n2.f(k0Var)) {
                                    i41 = 131072;
                                }
                            } else {
                                gVar2 = gVar;
                                k0Var = k0Var4;
                            }
                            i33 |= i41;
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        k0Var2 = k0Var;
                        if ((i11 & 1533916891) != 306783378) {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111114, length1111114), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar1114 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar1115) {
                                        if (!h.b(wVar1115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1115.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1115);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar1115) {
                                        if (!h.b(wVar1115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1115.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1115);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i41111118 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar1112, AbstractC0529c.f(pVar2, oVar1112, wVar1114, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111118) | (i41111118 & 896) | 6 | (i41111118 & 7168) | (i41111118 & 458752) | (i41111118 & 3670016) | (i41111118 & 29360128) | (i41111118 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        } else {
                            c0691n2.P();
                            if ((iV & 1) != 0) {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            } else {
                                if (i36 != 0) {
                                    pVar2 = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar2 = pVar;
                                }
                                if (i37 == 0) {
                                }
                                if (i38 != 0) {
                                    z10 = false;
                                }
                                if (i40 != 0) {
                                    eVar2 = null;
                                }
                                if (i13 != 0) {
                                    b11 = B.f12169d;
                                }
                                if (i15 != 0) {
                                    wVar2 = w.f9500e;
                                }
                                if (i17 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i19 != 0) {
                                    l.f9710l1.getClass();
                                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                                }
                                if (i21 != 0) {
                                    function3 = null;
                                }
                                if (i23 != 0) {
                                    mVar2 = null;
                                }
                                if (i26 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q3;
                                }
                                if (i29 != 0) {
                                    aVar2 = null;
                                }
                                if (i32 == 0) {
                                }
                                if ((i34 & 32768) != 0) {
                                    i33 &= -458753;
                                    k0VarM = AbstractC0446i.m(c0691n2);
                                } else {
                                    k0VarM = k0Var2;
                                }
                                z11 = z16;
                                aVar3 = aVar2;
                            }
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
                                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111116, length1111116), 4), T.f10671f);
                                c0691n2.d0(objJ2);
                            }
                            c0691n2.q(false);
                            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                            androidx.compose.ui.text.input.w wVar1115 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                            c0691n2.U(1290401378);
                            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                            objJ3 = c0691n2.J();
                            if (zF) {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar1116) {
                                        if (!h.b(wVar1116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1116.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1116);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            } else {
                                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar1116) {
                                        if (!h.b(wVar1116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                            function1.invoke(wVar1116.f12344a.f12237a);
                                        }
                                        interfaceC0662b0.setValue(wVar1116);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            int i41111119 = i11 >> 3;
                            c0691n = c0691n2;
                            c.b(oVar1113, AbstractC0529c.f(pVar2, oVar1113, wVar1115, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111119) | (i41111119 & 896) | 6 | (i41111119 & 7168) | (i41111119 & 458752) | (i41111119 & 3670016) | (i41111119 & 29360128) | (i41111119 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                            pVar3 = pVar2;
                            z12 = z11;
                            z13 = z10;
                            eVar = eVar2;
                            b10 = b11;
                            wVar = wVar2;
                            vVar = vVar2;
                            lVar = lVar2;
                            function2 = function3;
                            mVar = mVar2;
                            abstractC0734q = y6;
                            aVar4 = aVar3;
                            gVar4 = gVar3;
                            k0Var3 = k0VarM;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i11 |= i20;
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411111110 = i31;
                        gVar = gVar5;
                        i33 = i411111110 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i411111111 = i31;
                        gVar = gVar5;
                        i33 = i411111111;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111118, length1111118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar1116 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar1117) {
                                    if (!h.b(wVar1117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1117.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1117);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar1117) {
                                    if (!h.b(wVar1117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1117.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1117);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411111112 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar1114, AbstractC0529c.f(pVar2, oVar1114, wVar1116, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111112) | (i411111112 & 896) | 6 | (i411111112 & 7168) | (i411111112 & 458752) | (i411111112 & 3670016) | (i411111112 & 29360128) | (i411111112 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111110, length11111110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar1117 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar1118) {
                                    if (!h.b(wVar1118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1118.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar1118) {
                                    if (!h.b(wVar1118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1118.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411111113 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar1115, AbstractC0529c.f(pVar2, oVar1115, wVar1117, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111113) | (i411111113 & 896) | 6 | (i411111113 & 7168) | (i411111113 & 458752) | (i411111113 & 3670016) | (i411111113 & 29360128) | (i411111113 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i18 = 100663296;
                i11 |= i18;
                i19 = i34 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(lVar2)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411111114 = i31;
                        gVar = gVar5;
                        i33 = i411111114 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i411111115 = i31;
                        gVar = gVar5;
                        i33 = i411111115;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111112, length11111112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar1118 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar1119) {
                                    if (!h.b(wVar1119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1119.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1119);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar1119) {
                                    if (!h.b(wVar1119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar1119.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar1119);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411111116 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar1116, AbstractC0529c.f(pVar2, oVar1116, wVar1118, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111116) | (i411111116 & 896) | 6 | (i411111116 & 7168) | (i411111116 & 458752) | (i411111116 & 3670016) | (i411111116 & 29360128) | (i411111116 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111114, length11111114), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar1119 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar11110) {
                                    if (!h.b(wVar11110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11110.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar11110) {
                                    if (!h.b(wVar11110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11110.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411111117 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar1117, AbstractC0529c.f(pVar2, oVar1117, wVar1119, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111117) | (i411111117 & 896) | 6 | (i411111117 & 7168) | (i411111117 & 458752) | (i411111117 & 3670016) | (i411111117 & 29360128) | (i411111117 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i411111118 = i31;
                    gVar = gVar5;
                    i33 = i411111118 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i411111119 = i31;
                    gVar = gVar5;
                    i33 = i411111119;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111116, length11111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar11110 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11111) {
                                if (!h.b(wVar11111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11111.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11111) {
                                if (!h.b(wVar11111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11111.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111111110 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar1118, AbstractC0529c.f(pVar2, oVar1118, wVar11110, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111110) | (i4111111110 & 896) | 6 | (i4111111110 & 7168) | (i4111111110 & 458752) | (i4111111110 & 3670016) | (i4111111110 & 29360128) | (i4111111110 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111118, length11111118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar11111 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11112) {
                                if (!h.b(wVar11112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11112.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11112);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11112) {
                                if (!h.b(wVar11112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11112.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11112);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111111111 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar1119, AbstractC0529c.f(pVar2, oVar1119, wVar11111, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111111) | (i4111111111 & 896) | 6 | (i4111111111 & 7168) | (i4111111111 & 458752) | (i4111111111 & 3670016) | (i4111111111 & 29360128) | (i4111111111 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i16 = 12582912;
            i11 |= i16;
            i17 = i34 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.f(vVar2)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i34 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(lVar2)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i4111111112 = i31;
                        gVar = gVar5;
                        i33 = i4111111112 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i4111111113 = i31;
                        gVar = gVar5;
                        i33 = i4111111113;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111110, length111111110), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar11112 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar11113) {
                                    if (!h.b(wVar11113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11113.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11113);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar11113) {
                                    if (!h.b(wVar11113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11113.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11113);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4111111114 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar11110, AbstractC0529c.f(pVar2, oVar11110, wVar11112, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111114) | (i4111111114 & 896) | 6 | (i4111111114 & 7168) | (i4111111114 & 458752) | (i4111111114 & 3670016) | (i4111111114 & 29360128) | (i4111111114 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111112, length111111112), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar11113 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar11114) {
                                    if (!h.b(wVar11114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11114.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11114);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar11114) {
                                    if (!h.b(wVar11114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar11114.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar11114);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i4111111115 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar11111, AbstractC0529c.f(pVar2, oVar11111, wVar11113, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111115) | (i4111111115 & 896) | 6 | (i4111111115 & 7168) | (i4111111115 & 458752) | (i4111111115 & 3670016) | (i4111111115 & 29360128) | (i4111111115 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111111116 = i31;
                    gVar = gVar5;
                    i33 = i4111111116 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i4111111117 = i31;
                    gVar = gVar5;
                    i33 = i4111111117;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111114, length111111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar11114 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11115) {
                                if (!h.b(wVar11115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11115) {
                                if (!h.b(wVar11115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111111118 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar11112, AbstractC0529c.f(pVar2, oVar11112, wVar11114, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111118) | (i4111111118 & 896) | 6 | (i4111111118 & 7168) | (i4111111118 & 458752) | (i4111111118 & 3670016) | (i4111111118 & 29360128) | (i4111111118 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111116, length111111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar11115 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11116) {
                                if (!h.b(wVar11116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11116) {
                                if (!h.b(wVar11116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111111119 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar11113, AbstractC0529c.f(pVar2, oVar11113, wVar11115, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111119) | (i4111111119 & 896) | 6 | (i4111111119 & 7168) | (i4111111119 & 458752) | (i4111111119 & 3670016) | (i4111111119 & 29360128) | (i4111111119 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i18 = 100663296;
            i11 |= i18;
            i19 = i34 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(lVar2)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i41111111110 = i31;
                    gVar = gVar5;
                    i33 = i41111111110 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i41111111111 = i31;
                    gVar = gVar5;
                    i33 = i41111111111;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111118, length111111118), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar11116 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11117) {
                                if (!h.b(wVar11117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11117.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11117);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11117) {
                                if (!h.b(wVar11117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11117.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11117);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i41111111112 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar11114, AbstractC0529c.f(pVar2, oVar11114, wVar11116, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111112) | (i41111111112 & 896) | 6 | (i41111111112 & 7168) | (i41111111112 & 458752) | (i41111111112 & 3670016) | (i41111111112 & 29360128) | (i41111111112 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111110, length1111111110), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar11117 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11118) {
                                if (!h.b(wVar11118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11118.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11118);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar11118) {
                                if (!h.b(wVar11118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar11118.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar11118);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i41111111113 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar11115, AbstractC0529c.f(pVar2, oVar11115, wVar11117, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111113) | (i41111111113 & 896) | 6 | (i41111111113 & 7168) | (i41111111113 & 458752) | (i41111111113 & 3670016) | (i41111111113 & 29360128) | (i41111111113 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i34 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i34 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(mVar2) ? 32 : 16;
            }
            i24 = i22;
            i25 = i34 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(abstractC0734q3)) {
                    }
                    abstractC0734q3 = abstractC0734q3;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            z10 = z15;
            i29 = i34 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                aVar = aVar5;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    aVar = aVar5;
                    i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                } else {
                    aVar = aVar5;
                    i31 = i30;
                }
            }
            aVar2 = aVar;
            i32 = i34 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                gVar = gVar5;
            } else if ((i27 & 57344) == 0) {
                int i41111111114 = i31;
                gVar = gVar5;
                i33 = i41111111114 | (c0691n2.f(gVar) ? 16384 : 8192);
            } else {
                int i41111111115 = i31;
                gVar = gVar5;
                i33 = i41111111115;
            }
            if ((i27 & 458752) == 0) {
                if ((i34 & 32768) == 0) {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i41 = 131072;
                    }
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                i33 |= i41;
            } else {
                gVar2 = gVar;
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111112, length1111111112), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar11118 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar11119) {
                            if (!h.b(wVar11119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar11119.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar11119);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar11119) {
                            if (!h.b(wVar11119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar11119.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar11119);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111111116 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar11116, AbstractC0529c.f(pVar2, oVar11116, wVar11118, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111116) | (i41111111116 & 896) | 6 | (i41111111116 & 7168) | (i41111111116 & 458752) | (i41111111116 & 3670016) | (i41111111116 & 29360128) | (i41111111116 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111114, length1111111114), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar11119 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar111110) {
                            if (!h.b(wVar111110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111110.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111110);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar111110) {
                            if (!h.b(wVar111110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111110.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111110);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111111117 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar11117, AbstractC0529c.f(pVar2, oVar11117, wVar11119, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111117) | (i41111111117 & 896) | 6 | (i41111111117 & 7168) | (i41111111117 & 458752) | (i41111111117 & 3670016) | (i41111111117 & 29360128) | (i41111111117 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
            }
        }
        i14 = 1572864;
        i11 |= i14;
        i15 = i34 & 128;
        if (i15 != 0) {
            if ((iV & 29360128) == 0) {
                if (c0691n2.f(wVar2)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
            }
            i17 = i34 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.f(vVar2)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i34 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.f(lVar2)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i34 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i34 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.f(mVar2) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i34 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(abstractC0734q3)) {
                            }
                            abstractC0734q3 = abstractC0734q3;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    z10 = z15;
                    i29 = i34 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        aVar = aVar5;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            aVar = aVar5;
                            i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                        } else {
                            aVar = aVar5;
                            i31 = i30;
                        }
                    }
                    aVar2 = aVar;
                    i32 = i34 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        gVar = gVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i41111111118 = i31;
                        gVar = gVar5;
                        i33 = i41111111118 | (c0691n2.f(gVar) ? 16384 : 8192);
                    } else {
                        int i41111111119 = i31;
                        gVar = gVar5;
                        i33 = i41111111119;
                    }
                    if ((i27 & 458752) == 0) {
                        if ((i34 & 32768) == 0) {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                            if (c0691n2.f(k0Var)) {
                                i41 = 131072;
                            }
                        } else {
                            gVar2 = gVar;
                            k0Var = k0Var4;
                        }
                        i33 |= i41;
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    k0Var2 = k0Var;
                    if ((i11 & 1533916891) != 306783378) {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111116, length1111111116), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar111110 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar111111) {
                                    if (!h.b(wVar111111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar111111) {
                                    if (!h.b(wVar111111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111111.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411111111110 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar11118, AbstractC0529c.f(pVar2, oVar11118, wVar111110, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111111110) | (i411111111110 & 896) | 6 | (i411111111110 & 7168) | (i411111111110 & 458752) | (i411111111110 & 3670016) | (i411111111110 & 29360128) | (i411111111110 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0) {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        } else {
                            if (i36 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i37 == 0) {
                            }
                            if (i38 != 0) {
                                z10 = false;
                            }
                            if (i40 != 0) {
                                eVar2 = null;
                            }
                            if (i13 != 0) {
                                b11 = B.f12169d;
                            }
                            if (i15 != 0) {
                                wVar2 = w.f9500e;
                            }
                            if (i17 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i19 != 0) {
                                l.f9710l1.getClass();
                                lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                            }
                            if (i21 != 0) {
                                function3 = null;
                            }
                            if (i23 != 0) {
                                mVar2 = null;
                            }
                            if (i26 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q3;
                            }
                            if (i29 != 0) {
                                aVar2 = null;
                            }
                            if (i32 == 0) {
                            }
                            if ((i34 & 32768) != 0) {
                                i33 &= -458753;
                                k0VarM = AbstractC0446i.m(c0691n2);
                            } else {
                                k0VarM = k0Var2;
                            }
                            z11 = z16;
                            aVar3 = aVar2;
                        }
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
                            objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111118, length1111111118), 4), T.f10671f);
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                        interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                        androidx.compose.ui.text.input.w wVar111111 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                        c0691n2.U(1290401378);
                        zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                        objJ3 = c0691n2.J();
                        if (zF) {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar111112) {
                                    if (!h.b(wVar111112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar111112) {
                                    if (!h.b(wVar111112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                        function1.invoke(wVar111112.f12344a.f12237a);
                                    }
                                    interfaceC0662b0.setValue(wVar111112);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        int i411111111111 = i11 >> 3;
                        c0691n = c0691n2;
                        c.b(oVar11119, AbstractC0529c.f(pVar2, oVar11119, wVar111111, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111111111) | (i411111111111 & 896) | 6 | (i411111111111 & 7168) | (i411111111111 & 458752) | (i411111111111 & 3670016) | (i411111111111 & 29360128) | (i411111111111 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                        pVar3 = pVar2;
                        z12 = z11;
                        z13 = z10;
                        eVar = eVar2;
                        b10 = b11;
                        wVar = wVar2;
                        vVar = vVar2;
                        lVar = lVar2;
                        function2 = function3;
                        mVar = mVar2;
                        abstractC0734q = y6;
                        aVar4 = aVar3;
                        gVar4 = gVar3;
                        k0Var3 = k0VarM;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i11 |= i20;
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i411111111112 = i31;
                    gVar = gVar5;
                    i33 = i411111111112 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i411111111113 = i31;
                    gVar = gVar5;
                    i33 = i411111111113;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111111110, length11111111110), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar111112 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111113) {
                                if (!h.b(wVar111113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111113) {
                                if (!h.b(wVar111113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111113.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111113);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i411111111114 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar111110, AbstractC0529c.f(pVar2, oVar111110, wVar111112, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111111114) | (i411111111114 & 896) | 6 | (i411111111114 & 7168) | (i411111111114 & 458752) | (i411111111114 & 3670016) | (i411111111114 & 29360128) | (i411111111114 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111111112, length11111111112), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar111113 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111114) {
                                if (!h.b(wVar111114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111114) {
                                if (!h.b(wVar111114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111114.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i411111111115 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar111111, AbstractC0529c.f(pVar2, oVar111111, wVar111113, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111111115) | (i411111111115 & 896) | 6 | (i411111111115 & 7168) | (i411111111115 & 458752) | (i411111111115 & 3670016) | (i411111111115 & 29360128) | (i411111111115 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i18 = 100663296;
            i11 |= i18;
            i19 = i34 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(lVar2)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i411111111116 = i31;
                    gVar = gVar5;
                    i33 = i411111111116 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i411111111117 = i31;
                    gVar = gVar5;
                    i33 = i411111111117;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111111114, length11111111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar111114 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111115) {
                                if (!h.b(wVar111115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111115) {
                                if (!h.b(wVar111115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111115.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111115);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i411111111118 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar111112, AbstractC0529c.f(pVar2, oVar111112, wVar111114, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111111118) | (i411111111118 & 896) | 6 | (i411111111118 & 7168) | (i411111111118 & 458752) | (i411111111118 & 3670016) | (i411111111118 & 29360128) | (i411111111118 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111111116, length11111111116), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar111115 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111116) {
                                if (!h.b(wVar111116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111116) {
                                if (!h.b(wVar111116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111116.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i411111111119 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar111113, AbstractC0529c.f(pVar2, oVar111113, wVar111115, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i411111111119) | (i411111111119 & 896) | 6 | (i411111111119 & 7168) | (i411111111119 & 458752) | (i411111111119 & 3670016) | (i411111111119 & 29360128) | (i411111111119 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i34 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i34 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(mVar2) ? 32 : 16;
            }
            i24 = i22;
            i25 = i34 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(abstractC0734q3)) {
                    }
                    abstractC0734q3 = abstractC0734q3;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            z10 = z15;
            i29 = i34 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                aVar = aVar5;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    aVar = aVar5;
                    i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                } else {
                    aVar = aVar5;
                    i31 = i30;
                }
            }
            aVar2 = aVar;
            i32 = i34 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                gVar = gVar5;
            } else if ((i27 & 57344) == 0) {
                int i4111111111110 = i31;
                gVar = gVar5;
                i33 = i4111111111110 | (c0691n2.f(gVar) ? 16384 : 8192);
            } else {
                int i4111111111111 = i31;
                gVar = gVar5;
                i33 = i4111111111111;
            }
            if ((i27 & 458752) == 0) {
                if ((i34 & 32768) == 0) {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i41 = 131072;
                    }
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                i33 |= i41;
            } else {
                gVar2 = gVar;
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length11111111118, length11111111118), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar111116 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar111117) {
                            if (!h.b(wVar111117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111117.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111117);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar111117) {
                            if (!h.b(wVar111117.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111117.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111117);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i4111111111112 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar111114, AbstractC0529c.f(pVar2, oVar111114, wVar111116, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111111112) | (i4111111111112 & 896) | 6 | (i4111111111112 & 7168) | (i4111111111112 & 458752) | (i4111111111112 & 3670016) | (i4111111111112 & 29360128) | (i4111111111112 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111111110, length111111111110), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar111117 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar111118) {
                            if (!h.b(wVar111118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111118.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111118);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar111118) {
                            if (!h.b(wVar111118.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar111118.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar111118);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i4111111111113 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar111115, AbstractC0529c.f(pVar2, oVar111115, wVar111117, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111111113) | (i4111111111113 & 896) | 6 | (i4111111111113 & 7168) | (i4111111111113 & 458752) | (i4111111111113 & 3670016) | (i4111111111113 & 29360128) | (i4111111111113 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
            }
        }
        i16 = 12582912;
        i11 |= i16;
        i17 = i34 & 256;
        if (i17 != 0) {
            if ((iV & 234881024) == 0) {
                if (c0691n2.f(vVar2)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
            }
            i19 = i34 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.f(lVar2)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i34 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i34 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.f(mVar2) ? 32 : 16;
                }
                i24 = i22;
                i25 = i34 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(abstractC0734q3)) {
                        }
                        abstractC0734q3 = abstractC0734q3;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                z10 = z15;
                i29 = i34 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    aVar = aVar5;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        aVar = aVar5;
                        i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                    } else {
                        aVar = aVar5;
                        i31 = i30;
                    }
                }
                aVar2 = aVar;
                i32 = i34 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    gVar = gVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111111111114 = i31;
                    gVar = gVar5;
                    i33 = i4111111111114 | (c0691n2.f(gVar) ? 16384 : 8192);
                } else {
                    int i4111111111115 = i31;
                    gVar = gVar5;
                    i33 = i4111111111115;
                }
                if ((i27 & 458752) == 0) {
                    if ((i34 & 32768) == 0) {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                        if (c0691n2.f(k0Var)) {
                            i41 = 131072;
                        }
                    } else {
                        gVar2 = gVar;
                        k0Var = k0Var4;
                    }
                    i33 |= i41;
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                k0Var2 = k0Var;
                if ((i11 & 1533916891) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111111112, length111111111112), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar111118 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111119) {
                                if (!h.b(wVar111119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar111119) {
                                if (!h.b(wVar111119.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar111119.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar111119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111111111116 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar111116, AbstractC0529c.f(pVar2, oVar111116, wVar111118, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111111116) | (i4111111111116 & 896) | 6 | (i4111111111116 & 7168) | (i4111111111116 & 458752) | (i4111111111116 & 3670016) | (i4111111111116 & 29360128) | (i4111111111116 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    } else {
                        if (i36 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i37 == 0) {
                        }
                        if (i38 != 0) {
                            z10 = false;
                        }
                        if (i40 != 0) {
                            eVar2 = null;
                        }
                        if (i13 != 0) {
                            b11 = B.f12169d;
                        }
                        if (i15 != 0) {
                            wVar2 = w.f9500e;
                        }
                        if (i17 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i19 != 0) {
                            l.f9710l1.getClass();
                            lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                        }
                        if (i21 != 0) {
                            function3 = null;
                        }
                        if (i23 != 0) {
                            mVar2 = null;
                        }
                        if (i26 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q3;
                        }
                        if (i29 != 0) {
                            aVar2 = null;
                        }
                        if (i32 == 0) {
                        }
                        if ((i34 & 32768) != 0) {
                            i33 &= -458753;
                            k0VarM = AbstractC0446i.m(c0691n2);
                        } else {
                            k0VarM = k0Var2;
                        }
                        z11 = z16;
                        aVar3 = aVar2;
                    }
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
                        objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111111114, length111111111114), 4), T.f10671f);
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                    interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                    androidx.compose.ui.text.input.w wVar111119 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                    c0691n2.U(1290401378);
                    zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                    objJ3 = c0691n2.J();
                    if (zF) {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1111110) {
                                if (!h.b(wVar1111110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1111110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1111110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar1111110) {
                                if (!h.b(wVar1111110.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                    function1.invoke(wVar1111110.f12344a.f12237a);
                                }
                                interfaceC0662b0.setValue(wVar1111110);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    int i4111111111117 = i11 >> 3;
                    c0691n = c0691n2;
                    c.b(oVar111117, AbstractC0529c.f(pVar2, oVar111117, wVar111119, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i4111111111117) | (i4111111111117 & 896) | 6 | (i4111111111117 & 7168) | (i4111111111117 & 458752) | (i4111111111117 & 3670016) | (i4111111111117 & 29360128) | (i4111111111117 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                    pVar3 = pVar2;
                    z12 = z11;
                    z13 = z10;
                    eVar = eVar2;
                    b10 = b11;
                    wVar = wVar2;
                    vVar = vVar2;
                    lVar = lVar2;
                    function2 = function3;
                    mVar = mVar2;
                    abstractC0734q = y6;
                    aVar4 = aVar3;
                    gVar4 = gVar3;
                    k0Var3 = k0VarM;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i11 |= i20;
            i21 = i34 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i34 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(mVar2) ? 32 : 16;
            }
            i24 = i22;
            i25 = i34 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(abstractC0734q3)) {
                    }
                    abstractC0734q3 = abstractC0734q3;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            z10 = z15;
            i29 = i34 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                aVar = aVar5;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    aVar = aVar5;
                    i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                } else {
                    aVar = aVar5;
                    i31 = i30;
                }
            }
            aVar2 = aVar;
            i32 = i34 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                gVar = gVar5;
            } else if ((i27 & 57344) == 0) {
                int i4111111111118 = i31;
                gVar = gVar5;
                i33 = i4111111111118 | (c0691n2.f(gVar) ? 16384 : 8192);
            } else {
                int i4111111111119 = i31;
                gVar = gVar5;
                i33 = i4111111111119;
            }
            if ((i27 & 458752) == 0) {
                if ((i34 & 32768) == 0) {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i41 = 131072;
                    }
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                i33 |= i41;
            } else {
                gVar2 = gVar;
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111111116, length111111111116), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar1111110 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111111) {
                            if (!h.b(wVar1111111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111111.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111111) {
                            if (!h.b(wVar1111111.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111111.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111111111110 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar111118, AbstractC0529c.f(pVar2, oVar111118, wVar1111110, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111111110) | (i41111111111110 & 896) | 6 | (i41111111111110 & 7168) | (i41111111111110 & 458752) | (i41111111111110 & 3670016) | (i41111111111110 & 29360128) | (i41111111111110 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length111111111118, length111111111118), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar1111111 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111112) {
                            if (!h.b(wVar1111112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111112.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111112);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111112) {
                            if (!h.b(wVar1111112.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111112.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111112);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111111111111 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar111119, AbstractC0529c.f(pVar2, oVar111119, wVar1111111, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111111111) | (i41111111111111 & 896) | 6 | (i41111111111111 & 7168) | (i41111111111111 & 458752) | (i41111111111111 & 3670016) | (i41111111111111 & 29360128) | (i41111111111111 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
            }
        }
        i18 = 100663296;
        i11 |= i18;
        i19 = i34 & 512;
        if (i19 != 0) {
            if ((iV & 1879048192) == 0) {
                if (c0691n2.f(lVar2)) {
                    i20 = 536870912;
                } else {
                    i20 = ClientDefaults.MAX_MSG_SIZE;
                }
            }
            i21 = i34 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i34 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.f(mVar2) ? 32 : 16;
            }
            i24 = i22;
            i25 = i34 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(abstractC0734q3)) {
                    }
                    abstractC0734q3 = abstractC0734q3;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            z10 = z15;
            i29 = i34 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                aVar = aVar5;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    aVar = aVar5;
                    i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
                } else {
                    aVar = aVar5;
                    i31 = i30;
                }
            }
            aVar2 = aVar;
            i32 = i34 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                gVar = gVar5;
            } else if ((i27 & 57344) == 0) {
                int i41111111111112 = i31;
                gVar = gVar5;
                i33 = i41111111111112 | (c0691n2.f(gVar) ? 16384 : 8192);
            } else {
                int i41111111111113 = i31;
                gVar = gVar5;
                i33 = i41111111111113;
            }
            if ((i27 & 458752) == 0) {
                if ((i34 & 32768) == 0) {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                    if (c0691n2.f(k0Var)) {
                        i41 = 131072;
                    }
                } else {
                    gVar2 = gVar;
                    k0Var = k0Var4;
                }
                i33 |= i41;
            } else {
                gVar2 = gVar;
                k0Var = k0Var4;
            }
            k0Var2 = k0Var;
            if ((i11 & 1533916891) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111111110, length1111111111110), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar1111112 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111113) {
                            if (!h.b(wVar1111113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111113.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111113);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111113) {
                            if (!h.b(wVar1111113.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111113.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111113);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111111111114 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar1111110, AbstractC0529c.f(pVar2, oVar1111110, wVar1111112, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111111114) | (i41111111111114 & 896) | 6 | (i41111111111114 & 7168) | (i41111111111114 & 458752) | (i41111111111114 & 3670016) | (i41111111111114 & 29360128) | (i41111111111114 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                } else {
                    if (i36 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i37 == 0) {
                    }
                    if (i38 != 0) {
                        z10 = false;
                    }
                    if (i40 != 0) {
                        eVar2 = null;
                    }
                    if (i13 != 0) {
                        b11 = B.f12169d;
                    }
                    if (i15 != 0) {
                        wVar2 = w.f9500e;
                    }
                    if (i17 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i19 != 0) {
                        l.f9710l1.getClass();
                        lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                    }
                    if (i21 != 0) {
                        function3 = null;
                    }
                    if (i23 != 0) {
                        mVar2 = null;
                    }
                    if (i26 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q3;
                    }
                    if (i29 != 0) {
                        aVar2 = null;
                    }
                    if (i32 == 0) {
                    }
                    if ((i34 & 32768) != 0) {
                        i33 &= -458753;
                        k0VarM = AbstractC0446i.m(c0691n2);
                    } else {
                        k0VarM = k0Var2;
                    }
                    z11 = z16;
                    aVar3 = aVar2;
                }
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
                    objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111111112, length1111111111112), 4), T.f10671f);
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                interfaceC0662b0 = (InterfaceC0662b0) objJ2;
                interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
                androidx.compose.ui.text.input.w wVar1111113 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
                c0691n2.U(1290401378);
                zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
                objJ3 = c0691n2.J();
                if (zF) {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111114) {
                            if (!h.b(wVar1111114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111114.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111114);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(androidx.compose.ui.text.input.w wVar1111114) {
                            if (!h.b(wVar1111114.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                                function1.invoke(wVar1111114.f12344a.f12237a);
                            }
                            interfaceC0662b0.setValue(wVar1111114);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.input.w) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                int i41111111111115 = i11 >> 3;
                c0691n = c0691n2;
                c.b(oVar1111111, AbstractC0529c.f(pVar2, oVar1111111, wVar1111113, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111111115) | (i41111111111115 & 896) | 6 | (i41111111111115 & 7168) | (i41111111111115 & 458752) | (i41111111111115 & 3670016) | (i41111111111115 & 29360128) | (i41111111111115 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
                pVar3 = pVar2;
                z12 = z11;
                z13 = z10;
                eVar = eVar2;
                b10 = b11;
                wVar = wVar2;
                vVar = vVar2;
                lVar = lVar2;
                function2 = function3;
                mVar = mVar2;
                abstractC0734q = y6;
                aVar4 = aVar3;
                gVar4 = gVar3;
                k0Var3 = k0VarM;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
            }
        }
        i20 = 805306368;
        i11 |= i20;
        i21 = i34 & 1024;
        if (i21 != 0) {
            i22 = iV2 | 6;
        } else if ((iV2 & 14) == 0) {
            i22 = iV2 | (c0691n2.h(function3) ? 4 : 2);
        } else {
            i22 = iV2;
        }
        i23 = i34 & 2048;
        if (i23 != 0) {
            i22 |= 48;
        } else if ((iV2 & 112) == 0) {
            i22 |= c0691n2.f(mVar2) ? 32 : 16;
        }
        i24 = i22;
        i25 = i34 & 4096;
        if (i25 != 0) {
            i26 = i25;
            i28 = i24 | 384;
            i27 = iV2;
        } else {
            i26 = i25;
            i27 = iV2;
            if ((i27 & 896) == 0) {
                if (c0691n2.f(abstractC0734q3)) {
                }
                abstractC0734q3 = abstractC0734q3;
                i28 = i24 | i42;
            } else {
                i28 = i24;
            }
        }
        z10 = z15;
        i29 = i34 & 8192;
        if (i29 != 0) {
            i31 = i28 | 3072;
            aVar = aVar5;
        } else {
            i30 = i28;
            if ((i27 & 7168) == 0) {
                aVar = aVar5;
                i31 = i30 | (c0691n2.f(aVar) ? 2048 : 1024);
            } else {
                aVar = aVar5;
                i31 = i30;
            }
        }
        aVar2 = aVar;
        i32 = i34 & 16384;
        if (i32 != 0) {
            i33 = i31 | 24576;
            gVar = gVar5;
        } else if ((i27 & 57344) == 0) {
            int i41111111111116 = i31;
            gVar = gVar5;
            i33 = i41111111111116 | (c0691n2.f(gVar) ? 16384 : 8192);
        } else {
            int i41111111111117 = i31;
            gVar = gVar5;
            i33 = i41111111111117;
        }
        if ((i27 & 458752) == 0) {
            if ((i34 & 32768) == 0) {
                gVar2 = gVar;
                k0Var = k0Var4;
                if (c0691n2.f(k0Var)) {
                    i41 = 131072;
                }
            } else {
                gVar2 = gVar;
                k0Var = k0Var4;
            }
            i33 |= i41;
        } else {
            gVar2 = gVar;
            k0Var = k0Var4;
        }
        k0Var2 = k0Var;
        if ((i11 & 1533916891) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i36 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    z10 = false;
                }
                if (i40 != 0) {
                    eVar2 = null;
                }
                if (i13 != 0) {
                    b11 = B.f12169d;
                }
                if (i15 != 0) {
                    wVar2 = w.f9500e;
                }
                if (i17 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i19 != 0) {
                    l.f9710l1.getClass();
                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                }
                if (i21 != 0) {
                    function3 = null;
                }
                if (i23 != 0) {
                    mVar2 = null;
                }
                if (i26 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q3;
                }
                if (i29 != 0) {
                    aVar2 = null;
                }
                if (i32 == 0) {
                }
                if ((i34 & 32768) != 0) {
                    i33 &= -458753;
                    k0VarM = AbstractC0446i.m(c0691n2);
                } else {
                    k0VarM = k0Var2;
                }
                z11 = z16;
                aVar3 = aVar2;
            } else {
                if (i36 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    z10 = false;
                }
                if (i40 != 0) {
                    eVar2 = null;
                }
                if (i13 != 0) {
                    b11 = B.f12169d;
                }
                if (i15 != 0) {
                    wVar2 = w.f9500e;
                }
                if (i17 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i19 != 0) {
                    l.f9710l1.getClass();
                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                }
                if (i21 != 0) {
                    function3 = null;
                }
                if (i23 != 0) {
                    mVar2 = null;
                }
                if (i26 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q3;
                }
                if (i29 != 0) {
                    aVar2 = null;
                }
                if (i32 == 0) {
                }
                if ((i34 & 32768) != 0) {
                    i33 &= -458753;
                    k0VarM = AbstractC0446i.m(c0691n2);
                } else {
                    k0VarM = k0Var2;
                }
                z11 = z16;
                aVar3 = aVar2;
            }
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
                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111111114, length1111111111114), 4), T.f10671f);
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
            androidx.compose.ui.text.input.w wVar1111114 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
            c0691n2.U(1290401378);
            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
            objJ3 = c0691n2.J();
            if (zF) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(androidx.compose.ui.text.input.w wVar1111115) {
                        if (!h.b(wVar1111115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111115.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111115);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.input.w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(androidx.compose.ui.text.input.w wVar1111115) {
                        if (!h.b(wVar1111115.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111115.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111115);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.input.w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            int i41111111111118 = i11 >> 3;
            c0691n = c0691n2;
            c.b(oVar1111112, AbstractC0529c.f(pVar2, oVar1111112, wVar1111114, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111111118) | (i41111111111118 & 896) | 6 | (i41111111111118 & 7168) | (i41111111111118 & 458752) | (i41111111111118 & 3670016) | (i41111111111118 & 29360128) | (i41111111111118 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
            pVar3 = pVar2;
            z12 = z11;
            z13 = z10;
            eVar = eVar2;
            b10 = b11;
            wVar = wVar2;
            vVar = vVar2;
            lVar = lVar2;
            function2 = function3;
            mVar = mVar2;
            abstractC0734q = y6;
            aVar4 = aVar3;
            gVar4 = gVar3;
            k0Var3 = k0VarM;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i36 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    z10 = false;
                }
                if (i40 != 0) {
                    eVar2 = null;
                }
                if (i13 != 0) {
                    b11 = B.f12169d;
                }
                if (i15 != 0) {
                    wVar2 = w.f9500e;
                }
                if (i17 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i19 != 0) {
                    l.f9710l1.getClass();
                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                }
                if (i21 != 0) {
                    function3 = null;
                }
                if (i23 != 0) {
                    mVar2 = null;
                }
                if (i26 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q3;
                }
                if (i29 != 0) {
                    aVar2 = null;
                }
                if (i32 == 0) {
                }
                if ((i34 & 32768) != 0) {
                    i33 &= -458753;
                    k0VarM = AbstractC0446i.m(c0691n2);
                } else {
                    k0VarM = k0Var2;
                }
                z11 = z16;
                aVar3 = aVar2;
            } else {
                if (i36 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i37 == 0) {
                }
                if (i38 != 0) {
                    z10 = false;
                }
                if (i40 != 0) {
                    eVar2 = null;
                }
                if (i13 != 0) {
                    b11 = B.f12169d;
                }
                if (i15 != 0) {
                    wVar2 = w.f9500e;
                }
                if (i17 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i19 != 0) {
                    l.f9710l1.getClass();
                    lVar2 = androidx.compose.foundation.text2.input.b.f9543e;
                }
                if (i21 != 0) {
                    function3 = null;
                }
                if (i23 != 0) {
                    mVar2 = null;
                }
                if (i26 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q3;
                }
                if (i29 != 0) {
                    aVar2 = null;
                }
                if (i32 == 0) {
                }
                if ((i34 & 32768) != 0) {
                    i33 &= -458753;
                    k0VarM = AbstractC0446i.m(c0691n2);
                } else {
                    k0VarM = k0Var2;
                }
                z11 = z16;
                aVar3 = aVar2;
            }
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
                objJ2 = C0663c.J(new androidx.compose.ui.text.input.w(str, x.b(length1111111111116, length1111111111116), 4), T.f10671f);
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            interfaceC0662b0 = (InterfaceC0662b0) objJ2;
            interfaceC0662b0.setValue(androidx.compose.ui.text.input.w.b((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue(), str));
            androidx.compose.ui.text.input.w wVar1111115 = (androidx.compose.ui.text.input.w) interfaceC0662b0.getValue();
            c0691n2.U(1290401378);
            zF = c0691n2.f(interfaceC0662b0) | c0691n2.h(function1);
            objJ3 = c0691n2.J();
            if (zF) {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(androidx.compose.ui.text.input.w wVar1111116) {
                        if (!h.b(wVar1111116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111116.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111116);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.input.w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(androidx.compose.ui.text.input.w wVar1111116) {
                        if (!h.b(wVar1111116.f12344a.f12237a, ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a)) {
                            function1.invoke(wVar1111116.f12344a.f12237a);
                        }
                        interfaceC0662b0.setValue(wVar1111116);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.input.w) obj);
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            int i41111111111119 = i11 >> 3;
            c0691n = c0691n2;
            c.b(oVar1111113, AbstractC0529c.f(pVar2, oVar1111113, wVar1111115, (Function1) objJ3), z11, z10, eVar2, b11, wVar2, vVar2, lVar2, function3, mVar2, y6, aVar3, gVar3, k0VarM, c0691n, (i39 & i41111111111119) | (i41111111111119 & 896) | 6 | (i41111111111119 & 7168) | (i41111111111119 & 458752) | (i41111111111119 & 3670016) | (i41111111111119 & 29360128) | (i41111111111119 & 234881024) | ((i33 << 27) & 1879048192), (i33 >> 3) & 65534, 0);
            pVar3 = pVar2;
            z12 = z11;
            z13 = z10;
            eVar = eVar2;
            b10 = b11;
            wVar = wVar2;
            vVar = vVar2;
            lVar = lVar2;
            function2 = function3;
            mVar = mVar2;
            abstractC0734q = y6;
            aVar4 = aVar3;
            gVar4 = gVar3;
            k0Var3 = k0VarM;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTextField2Kt$BasicTextField2$2(str, function1, pVar3, z12, z13, eVar, b10, wVar, vVar, lVar, function2, mVar, abstractC0734q, aVar4, gVar4, k0Var3, iV, i27, i34);
        }
    }
}
