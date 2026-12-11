package androidx.compose.foundation.text;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.Y;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicTextFieldKt$BasicTextField$15 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ AbstractC0734q $cursorBrush;
    final /* synthetic */ p051dc.o $decorationBox;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ v $keyboardActions;
    final /* synthetic */ w $keyboardOptions;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ Function1 $onValueChange;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ androidx.compose.ui.text.B $textStyle;
    final /* synthetic */ androidx.compose.ui.text.input.w $value;
    final /* synthetic */ androidx.compose.ui.text.input.G $visualTransformation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$15(androidx.compose.ui.text.input.w wVar, Function1 function1, androidx.compose.ui.p pVar, boolean z10, boolean z11, androidx.compose.ui.text.B b10, w wVar2, v vVar, boolean z12, int i3, androidx.compose.ui.text.input.G g3, Function1 function2, androidx.compose.foundation.interaction.m mVar, AbstractC0734q abstractC0734q, p051dc.o oVar, int i10, int i11, int i12) {
        super(2);
        this.$value = wVar;
        this.$onValueChange = function1;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$readOnly = z11;
        this.$textStyle = b10;
        this.$keyboardOptions = wVar2;
        this.$keyboardActions = vVar;
        this.$singleLine = z12;
        this.$maxLines = i3;
        this.$visualTransformation = g3;
        this.$onTextLayout = function2;
        this.$interactionSource = mVar;
        this.$cursorBrush = abstractC0734q;
        this.$decorationBox = oVar;
        this.$$changed = i10;
        this.$$changed1 = i11;
        this.$$default = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0161  */
    /* JADX WARN: Code duplicated, block: B:102:0x0164  */
    /* JADX WARN: Code duplicated, block: B:105:0x016d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0170  */
    /* JADX WARN: Code duplicated, block: B:108:0x0174  */
    /* JADX WARN: Code duplicated, block: B:110:0x017a  */
    /* JADX WARN: Code duplicated, block: B:112:0x017f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0187  */
    /* JADX WARN: Code duplicated, block: B:117:0x018e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01de  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:145:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:146:0x0204  */
    /* JADX WARN: Code duplicated, block: B:148:0x0208  */
    /* JADX WARN: Code duplicated, block: B:150:0x0212  */
    /* JADX WARN: Code duplicated, block: B:152:0x0217  */
    /* JADX WARN: Code duplicated, block: B:155:0x022b  */
    /* JADX WARN: Code duplicated, block: B:161:0x025b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x025d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0260  */
    /* JADX WARN: Code duplicated, block: B:165:0x0264  */
    /* JADX WARN: Code duplicated, block: B:167:0x0268  */
    /* JADX WARN: Code duplicated, block: B:169:0x026b  */
    /* JADX WARN: Code duplicated, block: B:171:0x026f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0273  */
    /* JADX WARN: Code duplicated, block: B:175:0x0277  */
    /* JADX WARN: Code duplicated, block: B:177:0x027a  */
    /* JADX WARN: Code duplicated, block: B:179:0x027f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0283  */
    /* JADX WARN: Code duplicated, block: B:183:0x0287  */
    /* JADX WARN: Code duplicated, block: B:185:0x0297  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:190:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:192:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:193:0x02be  */
    /* JADX WARN: Code duplicated, block: B:197:0x0307  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:72:0x010d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0116  */
    /* JADX WARN: Code duplicated, block: B:77:0x011b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:81:0x0127  */
    /* JADX WARN: Code duplicated, block: B:82:0x012a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0133  */
    /* JADX WARN: Code duplicated, block: B:87:0x0138  */
    /* JADX WARN: Code duplicated, block: B:89:0x013e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144  */
    /* JADX WARN: Code duplicated, block: B:92:0x0147  */
    /* JADX WARN: Code duplicated, block: B:95:0x0150  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    /* JADX WARN: Code duplicated, block: B:99:0x015b  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.text.input.w wVar;
        int i11;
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
        int i29;
        int i30;
        AbstractC0734q abstractC0734q;
        int i31;
        AbstractC0734q abstractC0734q2;
        int i32;
        p051dc.o oVar;
        int i33;
        p051dc.o oVar2;
        androidx.compose.ui.p pVar;
        androidx.compose.foundation.interaction.m mVar;
        AbstractC0734q y6;
        p051dc.o oVar3;
        p051dc.o oVar4;
        AbstractC0734q abstractC0734q3;
        Function1 function1;
        Function1 function2;
        androidx.compose.ui.text.input.G g3;
        int i34;
        androidx.compose.foundation.interaction.m mVar2;
        androidx.compose.ui.text.input.w wVar2;
        C0691n c0691n;
        int i35;
        boolean z10;
        v vVar;
        w wVar3;
        androidx.compose.ui.text.B b10;
        boolean z11;
        boolean z12;
        androidx.compose.ui.p pVar2;
        Object objJ;
        C0699r0 c0699r0S;
        androidx.compose.ui.text.input.w wVar4 = this.$value;
        Function1 function3 = this.$onValueChange;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z13 = this.$enabled;
        boolean z14 = this.$readOnly;
        androidx.compose.ui.text.B b11 = this.$textStyle;
        w wVar5 = this.$keyboardOptions;
        v vVar2 = this.$keyboardActions;
        boolean z15 = this.$singleLine;
        int i36 = this.$maxLines;
        androidx.compose.ui.text.input.G g10 = this.$visualTransformation;
        Function1 function4 = this.$onTextLayout;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        AbstractC0734q abstractC0734q4 = this.$cursorBrush;
        p051dc.o oVar5 = this.$decorationBox;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        androidx.compose.foundation.interaction.m mVar4 = mVar3;
        int i37 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-560482651);
        if ((i37 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(wVar4) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i37 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.h(function3) ? 32 : 16;
        }
        int i38 = i37 & 4;
        if (i38 != 0) {
            i10 |= 384;
            wVar = wVar4;
        } else {
            wVar = wVar4;
            if ((iV & 896) == 0) {
                i10 |= c0691n2.f(pVar3) ? 256 : 128;
            }
        }
        int i39 = i37 & 8;
        if (i39 != 0) {
            i10 |= 3072;
            i11 = i39;
        } else {
            i11 = i39;
            if ((iV & 7168) == 0) {
                i10 |= c0691n2.g(z13) ? 2048 : 1024;
            }
        }
        int i40 = i37 & 16;
        if (i40 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.g(z14) ? 16384 : 8192;
        }
        int i41 = i37 & 32;
        if (i41 == 0) {
            if ((iV & 458752) == 0) {
                i12 = c0691n2.f(b11) ? 131072 : DataUtil.SIZE_64K;
            }
            i13 = i37 & 64;
            if (i13 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.f(wVar5)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                }
                i15 = i37 & 128;
                if (i15 != 0) {
                    if ((iV & 29360128) == 0) {
                        if (c0691n2.f(vVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                    }
                    i17 = i37 & 256;
                    if (i17 != 0) {
                        if ((iV & 234881024) == 0) {
                            if (c0691n2.g(z15)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                        }
                        i19 = i37 & 512;
                        if (i19 != 0) {
                            if ((iV & 1879048192) == 0) {
                                if (c0691n2.d(i36)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = ClientDefaults.MAX_MSG_SIZE;
                                }
                            }
                            i21 = i37 & 1024;
                            if (i21 != 0) {
                                i22 = iV2 | 6;
                            } else if ((iV2 & 14) == 0) {
                                i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                            } else {
                                i22 = iV2;
                            }
                            i23 = i37 & 2048;
                            if (i23 != 0) {
                                i22 |= 48;
                            } else if ((iV2 & 112) == 0) {
                                i22 |= c0691n2.h(function4) ? 32 : 16;
                            }
                            i24 = i22;
                            i25 = i37 & 4096;
                            if (i25 != 0) {
                                i26 = i25;
                                i28 = i24 | 384;
                                i27 = iV2;
                            } else {
                                i26 = i25;
                                i27 = iV2;
                                if ((i27 & 896) == 0) {
                                    int i42 = c0691n2.f(mVar4) ? 256 : 128;
                                    mVar4 = mVar4;
                                    i28 = i24 | i42;
                                } else {
                                    i28 = i24;
                                }
                            }
                            i29 = i37 & 8192;
                            if (i29 != 0) {
                                i31 = i28 | 3072;
                                abstractC0734q = abstractC0734q4;
                            } else {
                                i30 = i28;
                                if ((i27 & 7168) == 0) {
                                    abstractC0734q = abstractC0734q4;
                                    i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                                } else {
                                    abstractC0734q = abstractC0734q4;
                                    i31 = i30;
                                }
                            }
                            abstractC0734q2 = abstractC0734q;
                            i32 = i37 & 16384;
                            if (i32 != 0) {
                                i33 = i31 | 24576;
                                oVar = oVar5;
                            } else if ((i27 & 57344) == 0) {
                                int i43 = i31;
                                oVar = oVar5;
                                i33 = i43 | (c0691n2.h(oVar) ? 16384 : 8192);
                            } else {
                                int i44 = i31;
                                oVar = oVar5;
                                i33 = i44;
                            }
                            oVar2 = oVar;
                            if ((i10 & 1533916891) != 306783378 && (i33 & 46811) == 9362 && c0691n2.z()) {
                                c0691n2.N();
                                c0691n = c0691n2;
                                i34 = i37;
                                abstractC0734q3 = abstractC0734q2;
                                mVar2 = mVar4;
                                function1 = function3;
                                oVar4 = oVar2;
                                wVar2 = wVar;
                                function2 = function4;
                                g3 = g10;
                                i35 = i36;
                                z10 = z15;
                                vVar = vVar2;
                                wVar3 = wVar5;
                                b10 = b11;
                                z11 = z14;
                                z12 = z13;
                                pVar2 = pVar3;
                            } else {
                                if (i38 != 0) {
                                    pVar = androidx.compose.ui.m.f11532a;
                                } else {
                                    pVar = pVar3;
                                }
                                if (i11 != 0) {
                                    z13 = true;
                                }
                                if (i40 != 0) {
                                    z14 = false;
                                }
                                if (i41 != 0) {
                                    b11 = androidx.compose.ui.text.B.f12169d;
                                }
                                if (i13 != 0) {
                                    wVar5 = w.f9500e;
                                }
                                if (i15 != 0) {
                                    vVar2 = v.f9494g;
                                }
                                if (i17 != 0) {
                                    z15 = false;
                                }
                                if (i19 != 0) {
                                    i36 = Integer.MAX_VALUE;
                                }
                                if (i21 != 0) {
                                    g10 = androidx.compose.ui.text.input.F.f12295a;
                                }
                                if (i23 != 0) {
                                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                        public final void invoke(androidx.compose.ui.text.z zVar) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((androidx.compose.ui.text.z) obj);
                                            return kotlin.m.f33901a;
                                        }
                                    };
                                }
                                if (i26 != 0) {
                                    c0691n2.U(-492369756);
                                    objJ = c0691n2.J();
                                    if (objJ == C0681i.f10754a) {
                                        objJ = d1.g(c0691n2);
                                    }
                                    c0691n2.q(false);
                                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                                } else {
                                    mVar = mVar4;
                                }
                                if (i29 != 0) {
                                    y6 = new Y(C0737u.f11260b);
                                } else {
                                    y6 = abstractC0734q2;
                                }
                                if (i32 != 0) {
                                    oVar3 = AbstractC0499f.f9237d;
                                } else {
                                    oVar3 = oVar2;
                                }
                                int i45 = i10 & 2147483646;
                                int i46 = i33 << 3;
                                oVar4 = oVar3;
                                int i47 = (i46 & 896) | (i46 & 112) | 6 | (i46 & 7168) | (i46 & 57344) | (i46 & 458752);
                                abstractC0734q3 = y6;
                                function1 = function3;
                                function2 = function4;
                                g3 = g10;
                                i34 = i37;
                                mVar2 = mVar;
                                androidx.compose.ui.p pVar4 = pVar;
                                wVar2 = wVar;
                                AbstractC0498e.c(wVar2, function1, pVar4, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i45, i47, 0);
                                c0691n = c0691n2;
                                i35 = i36;
                                z10 = z15;
                                vVar = vVar2;
                                wVar3 = wVar5;
                                b10 = b11;
                                z11 = z14;
                                z12 = z13;
                                pVar2 = pVar4;
                            }
                            c0699r0S = c0691n.s();
                            if (c0699r0S != null) {
                                c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                            }
                        }
                        i20 = 805306368;
                        i10 |= i20;
                        i21 = i37 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i37 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.h(function4) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i37 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(mVar4)) {
                                }
                                mVar4 = mVar4;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i37 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            abstractC0734q = abstractC0734q4;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                            } else {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30;
                            }
                        }
                        abstractC0734q2 = abstractC0734q;
                        i32 = i37 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            oVar = oVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i48 = i31;
                            oVar = oVar5;
                            i33 = i48 | (c0691n2.h(oVar) ? 16384 : 8192);
                        } else {
                            int i49 = i31;
                            oVar = oVar5;
                            i33 = i49;
                        }
                        oVar2 = oVar;
                        if ((i10 & 1533916891) != 306783378) {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i410 = i10 & 2147483646;
                            int i411 = i33 << 3;
                            oVar4 = oVar3;
                            int i412 = (i411 & 896) | (i411 & 112) | 6 | (i411 & 7168) | (i411 & 57344) | (i411 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar5 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar5, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i410, i412, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar5;
                        } else {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i413 = i10 & 2147483646;
                            int i414 = i33 << 3;
                            oVar4 = oVar3;
                            int i415 = (i414 & 896) | (i414 & 112) | 6 | (i414 & 7168) | (i414 & 57344) | (i414 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar6 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar6, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i413, i415, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar6;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                        }
                    }
                    i18 = 100663296;
                    i10 |= i18;
                    i19 = i37 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.d(i36)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i37 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i37 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.h(function4) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i37 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(mVar4)) {
                                }
                                mVar4 = mVar4;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i37 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            abstractC0734q = abstractC0734q4;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                            } else {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30;
                            }
                        }
                        abstractC0734q2 = abstractC0734q;
                        i32 = i37 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            oVar = oVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i416 = i31;
                            oVar = oVar5;
                            i33 = i416 | (c0691n2.h(oVar) ? 16384 : 8192);
                        } else {
                            int i417 = i31;
                            oVar = oVar5;
                            i33 = i417;
                        }
                        oVar2 = oVar;
                        if ((i10 & 1533916891) != 306783378) {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i418 = i10 & 2147483646;
                            int i419 = i33 << 3;
                            oVar4 = oVar3;
                            int i4110 = (i419 & 896) | (i419 & 112) | 6 | (i419 & 7168) | (i419 & 57344) | (i419 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar7 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar7, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i418, i4110, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar7;
                        } else {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i4111 = i10 & 2147483646;
                            int i4112 = i33 << 3;
                            oVar4 = oVar3;
                            int i4113 = (i4112 & 896) | (i4112 & 112) | 6 | (i4112 & 7168) | (i4112 & 57344) | (i4112 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar8 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar8, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111, i4113, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar8;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i10 |= i20;
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i4114 = i31;
                        oVar = oVar5;
                        i33 = i4114 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i4115 = i31;
                        oVar = oVar5;
                        i33 = i4115;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4116 = i10 & 2147483646;
                        int i4117 = i33 << 3;
                        oVar4 = oVar3;
                        int i4118 = (i4117 & 896) | (i4117 & 112) | 6 | (i4117 & 7168) | (i4117 & 57344) | (i4117 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar9 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar9, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4116, i4118, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar9;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4119 = i10 & 2147483646;
                        int i41110 = i33 << 3;
                        oVar4 = oVar3;
                        int i41111 = (i41110 & 896) | (i41110 & 112) | 6 | (i41110 & 7168) | (i41110 & 57344) | (i41110 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar10 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar10, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4119, i41111, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar10;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i16 = 12582912;
                i10 |= i16;
                i17 = i37 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.g(z15)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i37 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.d(i36)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i37 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i37 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.h(function4) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i37 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(mVar4)) {
                                }
                                mVar4 = mVar4;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i37 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            abstractC0734q = abstractC0734q4;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                            } else {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30;
                            }
                        }
                        abstractC0734q2 = abstractC0734q;
                        i32 = i37 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            oVar = oVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i41112 = i31;
                            oVar = oVar5;
                            i33 = i41112 | (c0691n2.h(oVar) ? 16384 : 8192);
                        } else {
                            int i41113 = i31;
                            oVar = oVar5;
                            i33 = i41113;
                        }
                        oVar2 = oVar;
                        if ((i10 & 1533916891) != 306783378) {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i41114 = i10 & 2147483646;
                            int i41115 = i33 << 3;
                            oVar4 = oVar3;
                            int i41116 = (i41115 & 896) | (i41115 & 112) | 6 | (i41115 & 7168) | (i41115 & 57344) | (i41115 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar11 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar11, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41114, i41116, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar11;
                        } else {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i41117 = i10 & 2147483646;
                            int i41118 = i33 << 3;
                            oVar4 = oVar3;
                            int i41119 = (i41118 & 896) | (i41118 & 112) | 6 | (i41118 & 7168) | (i41118 & 57344) | (i41118 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar12 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar12, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41117, i41119, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar12;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i10 |= i20;
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411110 = i31;
                        oVar = oVar5;
                        i33 = i411110 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i411111 = i31;
                        oVar = oVar5;
                        i33 = i411111;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411112 = i10 & 2147483646;
                        int i411113 = i33 << 3;
                        oVar4 = oVar3;
                        int i411114 = (i411113 & 896) | (i411113 & 112) | 6 | (i411113 & 7168) | (i411113 & 57344) | (i411113 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar13 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar13, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411112, i411114, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar13;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411115 = i10 & 2147483646;
                        int i411116 = i33 << 3;
                        oVar4 = oVar3;
                        int i411117 = (i411116 & 896) | (i411116 & 112) | 6 | (i411116 & 7168) | (i411116 & 57344) | (i411116 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar14 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar14, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411115, i411117, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar14;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i18 = 100663296;
                i10 |= i18;
                i19 = i37 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.d(i36)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411118 = i31;
                        oVar = oVar5;
                        i33 = i411118 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i411119 = i31;
                        oVar = oVar5;
                        i33 = i411119;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4111110 = i10 & 2147483646;
                        int i4111111 = i33 << 3;
                        oVar4 = oVar3;
                        int i4111112 = (i4111111 & 896) | (i4111111 & 112) | 6 | (i4111111 & 7168) | (i4111111 & 57344) | (i4111111 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar15 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar15, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111110, i4111112, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar15;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4111113 = i10 & 2147483646;
                        int i4111114 = i33 << 3;
                        oVar4 = oVar3;
                        int i4111115 = (i4111114 & 896) | (i4111114 & 112) | 6 | (i4111114 & 7168) | (i4111114 & 57344) | (i4111114 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar16 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar16, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111113, i4111115, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar16;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i10 |= i20;
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111116 = i31;
                    oVar = oVar5;
                    i33 = i4111116 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i4111117 = i31;
                    oVar = oVar5;
                    i33 = i4111117;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111118 = i10 & 2147483646;
                    int i4111119 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111110 = (i4111119 & 896) | (i4111119 & 112) | 6 | (i4111119 & 7168) | (i4111119 & 57344) | (i4111119 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar17 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar17, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111118, i41111110, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar17;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111 = i10 & 2147483646;
                    int i41111112 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111113 = (i41111112 & 896) | (i41111112 & 112) | 6 | (i41111112 & 7168) | (i41111112 & 57344) | (i41111112 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar18 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar18, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111, i41111113, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar18;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i14 = 1572864;
            i10 |= i14;
            i15 = i37 & 128;
            if (i15 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.f(vVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                }
                i17 = i37 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.g(z15)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i37 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.d(i36)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i37 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i37 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.h(function4) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i37 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(mVar4)) {
                                }
                                mVar4 = mVar4;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i37 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            abstractC0734q = abstractC0734q4;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                            } else {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30;
                            }
                        }
                        abstractC0734q2 = abstractC0734q;
                        i32 = i37 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            oVar = oVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i41111114 = i31;
                            oVar = oVar5;
                            i33 = i41111114 | (c0691n2.h(oVar) ? 16384 : 8192);
                        } else {
                            int i41111115 = i31;
                            oVar = oVar5;
                            i33 = i41111115;
                        }
                        oVar2 = oVar;
                        if ((i10 & 1533916891) != 306783378) {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i41111116 = i10 & 2147483646;
                            int i41111117 = i33 << 3;
                            oVar4 = oVar3;
                            int i41111118 = (i41111117 & 896) | (i41111117 & 112) | 6 | (i41111117 & 7168) | (i41111117 & 57344) | (i41111117 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar19 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar19, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111116, i41111118, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar19;
                        } else {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i41111119 = i10 & 2147483646;
                            int i411111110 = i33 << 3;
                            oVar4 = oVar3;
                            int i411111111 = (i411111110 & 896) | (i411111110 & 112) | 6 | (i411111110 & 7168) | (i411111110 & 57344) | (i411111110 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar110 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar110, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111119, i411111111, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar110;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i10 |= i20;
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411111112 = i31;
                        oVar = oVar5;
                        i33 = i411111112 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i411111113 = i31;
                        oVar = oVar5;
                        i33 = i411111113;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111114 = i10 & 2147483646;
                        int i411111115 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111116 = (i411111115 & 896) | (i411111115 & 112) | 6 | (i411111115 & 7168) | (i411111115 & 57344) | (i411111115 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar111 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar111, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111114, i411111116, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar111;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111117 = i10 & 2147483646;
                        int i411111118 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111119 = (i411111118 & 896) | (i411111118 & 112) | 6 | (i411111118 & 7168) | (i411111118 & 57344) | (i411111118 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar112 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar112, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111117, i411111119, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar112;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i18 = 100663296;
                i10 |= i18;
                i19 = i37 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.d(i36)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i4111111110 = i31;
                        oVar = oVar5;
                        i33 = i4111111110 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i4111111111 = i31;
                        oVar = oVar5;
                        i33 = i4111111111;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4111111112 = i10 & 2147483646;
                        int i4111111113 = i33 << 3;
                        oVar4 = oVar3;
                        int i4111111114 = (i4111111113 & 896) | (i4111111113 & 112) | 6 | (i4111111113 & 7168) | (i4111111113 & 57344) | (i4111111113 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar113 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar113, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111112, i4111111114, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar113;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4111111115 = i10 & 2147483646;
                        int i4111111116 = i33 << 3;
                        oVar4 = oVar3;
                        int i4111111117 = (i4111111116 & 896) | (i4111111116 & 112) | 6 | (i4111111116 & 7168) | (i4111111116 & 57344) | (i4111111116 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar114 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar114, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111115, i4111111117, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar114;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i10 |= i20;
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111111118 = i31;
                    oVar = oVar5;
                    i33 = i4111111118 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i4111111119 = i31;
                    oVar = oVar5;
                    i33 = i4111111119;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111110 = i10 & 2147483646;
                    int i41111111111 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111112 = (i41111111111 & 896) | (i41111111111 & 112) | 6 | (i41111111111 & 7168) | (i41111111111 & 57344) | (i41111111111 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar115 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar115, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111110, i41111111112, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar115;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111113 = i10 & 2147483646;
                    int i41111111114 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111115 = (i41111111114 & 896) | (i41111111114 & 112) | 6 | (i41111111114 & 7168) | (i41111111114 & 57344) | (i41111111114 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar116 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar116, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111113, i41111111115, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar116;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i16 = 12582912;
            i10 |= i16;
            i17 = i37 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z15)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i37 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.d(i36)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i41111111116 = i31;
                        oVar = oVar5;
                        i33 = i41111111116 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i41111111117 = i31;
                        oVar = oVar5;
                        i33 = i41111111117;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i41111111118 = i10 & 2147483646;
                        int i41111111119 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111111110 = (i41111111119 & 896) | (i41111111119 & 112) | 6 | (i41111111119 & 7168) | (i41111111119 & 57344) | (i41111111119 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar117 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar117, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111118, i411111111110, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar117;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111111111 = i10 & 2147483646;
                        int i411111111112 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111111113 = (i411111111112 & 896) | (i411111111112 & 112) | 6 | (i411111111112 & 7168) | (i411111111112 & 57344) | (i411111111112 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar118 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar118, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111, i411111111113, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar118;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i10 |= i20;
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i411111111114 = i31;
                    oVar = oVar5;
                    i33 = i411111111114 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i411111111115 = i31;
                    oVar = oVar5;
                    i33 = i411111111115;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i411111111116 = i10 & 2147483646;
                    int i411111111117 = i33 << 3;
                    oVar4 = oVar3;
                    int i411111111118 = (i411111111117 & 896) | (i411111111117 & 112) | 6 | (i411111111117 & 7168) | (i411111111117 & 57344) | (i411111111117 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar119 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar119, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111116, i411111111118, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar119;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i411111111119 = i10 & 2147483646;
                    int i4111111111110 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111111 = (i4111111111110 & 896) | (i4111111111110 & 112) | 6 | (i4111111111110 & 7168) | (i4111111111110 & 57344) | (i4111111111110 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar1110 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar1110, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111119, i4111111111111, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar1110;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i18 = 100663296;
            i10 |= i18;
            i19 = i37 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.d(i36)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111111111112 = i31;
                    oVar = oVar5;
                    i33 = i4111111111112 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i4111111111113 = i31;
                    oVar = oVar5;
                    i33 = i4111111111113;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111111111114 = i10 & 2147483646;
                    int i4111111111115 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111116 = (i4111111111115 & 896) | (i4111111111115 & 112) | 6 | (i4111111111115 & 7168) | (i4111111111115 & 57344) | (i4111111111115 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar1111 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar1111, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111114, i4111111111116, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar1111;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111111111117 = i10 & 2147483646;
                    int i4111111111118 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111119 = (i4111111111118 & 896) | (i4111111111118 & 112) | 6 | (i4111111111118 & 7168) | (i4111111111118 & 57344) | (i4111111111118 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar1112 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar1112, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111117, i4111111111119, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar1112;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i10 |= i20;
            i21 = i37 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i37 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.h(function4) ? 32 : 16;
            }
            i24 = i22;
            i25 = i37 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(mVar4)) {
                    }
                    mVar4 = mVar4;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            i29 = i37 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                abstractC0734q = abstractC0734q4;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                } else {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30;
                }
            }
            abstractC0734q2 = abstractC0734q;
            i32 = i37 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                oVar = oVar5;
            } else if ((i27 & 57344) == 0) {
                int i41111111111110 = i31;
                oVar = oVar5;
                i33 = i41111111111110 | (c0691n2.h(oVar) ? 16384 : 8192);
            } else {
                int i41111111111111 = i31;
                oVar = oVar5;
                i33 = i41111111111111;
            }
            oVar2 = oVar;
            if ((i10 & 1533916891) != 306783378) {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i41111111111112 = i10 & 2147483646;
                int i41111111111113 = i33 << 3;
                oVar4 = oVar3;
                int i41111111111114 = (i41111111111113 & 896) | (i41111111111113 & 112) | 6 | (i41111111111113 & 7168) | (i41111111111113 & 57344) | (i41111111111113 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar1113 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar1113, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111112, i41111111111114, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar1113;
            } else {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i41111111111115 = i10 & 2147483646;
                int i41111111111116 = i33 << 3;
                oVar4 = oVar3;
                int i41111111111117 = (i41111111111116 & 896) | (i41111111111116 & 112) | 6 | (i41111111111116 & 7168) | (i41111111111116 & 57344) | (i41111111111116 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar1114 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar1114, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111115, i41111111111117, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar1114;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
            }
        }
        i12 = 196608;
        i10 |= i12;
        i13 = i37 & 64;
        if (i13 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.f(wVar5)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
            }
            i15 = i37 & 128;
            if (i15 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n2.f(vVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                }
                i17 = i37 & 256;
                if (i17 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.g(z15)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                    }
                    i19 = i37 & 512;
                    if (i19 != 0) {
                        if ((iV & 1879048192) == 0) {
                            if (c0691n2.d(i36)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        i21 = i37 & 1024;
                        if (i21 != 0) {
                            i22 = iV2 | 6;
                        } else if ((iV2 & 14) == 0) {
                            i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                        } else {
                            i22 = iV2;
                        }
                        i23 = i37 & 2048;
                        if (i23 != 0) {
                            i22 |= 48;
                        } else if ((iV2 & 112) == 0) {
                            i22 |= c0691n2.h(function4) ? 32 : 16;
                        }
                        i24 = i22;
                        i25 = i37 & 4096;
                        if (i25 != 0) {
                            i26 = i25;
                            i28 = i24 | 384;
                            i27 = iV2;
                        } else {
                            i26 = i25;
                            i27 = iV2;
                            if ((i27 & 896) == 0) {
                                if (c0691n2.f(mVar4)) {
                                }
                                mVar4 = mVar4;
                                i28 = i24 | i42;
                            } else {
                                i28 = i24;
                            }
                        }
                        i29 = i37 & 8192;
                        if (i29 != 0) {
                            i31 = i28 | 3072;
                            abstractC0734q = abstractC0734q4;
                        } else {
                            i30 = i28;
                            if ((i27 & 7168) == 0) {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                            } else {
                                abstractC0734q = abstractC0734q4;
                                i31 = i30;
                            }
                        }
                        abstractC0734q2 = abstractC0734q;
                        i32 = i37 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                            oVar = oVar5;
                        } else if ((i27 & 57344) == 0) {
                            int i41111111111118 = i31;
                            oVar = oVar5;
                            i33 = i41111111111118 | (c0691n2.h(oVar) ? 16384 : 8192);
                        } else {
                            int i41111111111119 = i31;
                            oVar = oVar5;
                            i33 = i41111111111119;
                        }
                        oVar2 = oVar;
                        if ((i10 & 1533916891) != 306783378) {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i411111111111110 = i10 & 2147483646;
                            int i411111111111111 = i33 << 3;
                            oVar4 = oVar3;
                            int i411111111111112 = (i411111111111111 & 896) | (i411111111111111 & 112) | 6 | (i411111111111111 & 7168) | (i411111111111111 & 57344) | (i411111111111111 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar1115 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar1115, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111110, i411111111111112, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar1115;
                        } else {
                            if (i38 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if (i11 != 0) {
                                z13 = true;
                            }
                            if (i40 != 0) {
                                z14 = false;
                            }
                            if (i41 != 0) {
                                b11 = androidx.compose.ui.text.B.f12169d;
                            }
                            if (i13 != 0) {
                                wVar5 = w.f9500e;
                            }
                            if (i15 != 0) {
                                vVar2 = v.f9494g;
                            }
                            if (i17 != 0) {
                                z15 = false;
                            }
                            if (i19 != 0) {
                                i36 = Integer.MAX_VALUE;
                            }
                            if (i21 != 0) {
                                g10 = androidx.compose.ui.text.input.F.f12295a;
                            }
                            if (i23 != 0) {
                                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            }
                            if (i26 != 0) {
                                c0691n2.U(-492369756);
                                objJ = c0691n2.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = d1.g(c0691n2);
                                }
                                c0691n2.q(false);
                                mVar = (androidx.compose.foundation.interaction.m) objJ;
                            } else {
                                mVar = mVar4;
                            }
                            if (i29 != 0) {
                                y6 = new Y(C0737u.f11260b);
                            } else {
                                y6 = abstractC0734q2;
                            }
                            if (i32 != 0) {
                                oVar3 = AbstractC0499f.f9237d;
                            } else {
                                oVar3 = oVar2;
                            }
                            int i411111111111113 = i10 & 2147483646;
                            int i411111111111114 = i33 << 3;
                            oVar4 = oVar3;
                            int i411111111111115 = (i411111111111114 & 896) | (i411111111111114 & 112) | 6 | (i411111111111114 & 7168) | (i411111111111114 & 57344) | (i411111111111114 & 458752);
                            abstractC0734q3 = y6;
                            function1 = function3;
                            function2 = function4;
                            g3 = g10;
                            i34 = i37;
                            mVar2 = mVar;
                            androidx.compose.ui.p pVar1116 = pVar;
                            wVar2 = wVar;
                            AbstractC0498e.c(wVar2, function1, pVar1116, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111113, i411111111111115, 0);
                            c0691n = c0691n2;
                            i35 = i36;
                            z10 = z15;
                            vVar = vVar2;
                            wVar3 = wVar5;
                            b10 = b11;
                            z11 = z14;
                            z12 = z13;
                            pVar2 = pVar1116;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                        }
                    }
                    i20 = 805306368;
                    i10 |= i20;
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411111111111116 = i31;
                        oVar = oVar5;
                        i33 = i411111111111116 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i411111111111117 = i31;
                        oVar = oVar5;
                        i33 = i411111111111117;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111111111118 = i10 & 2147483646;
                        int i411111111111119 = i33 << 3;
                        oVar4 = oVar3;
                        int i4111111111111110 = (i411111111111119 & 896) | (i411111111111119 & 112) | 6 | (i411111111111119 & 7168) | (i411111111111119 & 57344) | (i411111111111119 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar1117 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar1117, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111118, i4111111111111110, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar1117;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4111111111111111 = i10 & 2147483646;
                        int i4111111111111112 = i33 << 3;
                        oVar4 = oVar3;
                        int i4111111111111113 = (i4111111111111112 & 896) | (i4111111111111112 & 112) | 6 | (i4111111111111112 & 7168) | (i4111111111111112 & 57344) | (i4111111111111112 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar1118 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar1118, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111, i4111111111111113, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar1118;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i18 = 100663296;
                i10 |= i18;
                i19 = i37 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.d(i36)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i4111111111111114 = i31;
                        oVar = oVar5;
                        i33 = i4111111111111114 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i4111111111111115 = i31;
                        oVar = oVar5;
                        i33 = i4111111111111115;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4111111111111116 = i10 & 2147483646;
                        int i4111111111111117 = i33 << 3;
                        oVar4 = oVar3;
                        int i4111111111111118 = (i4111111111111117 & 896) | (i4111111111111117 & 112) | 6 | (i4111111111111117 & 7168) | (i4111111111111117 & 57344) | (i4111111111111117 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar1119 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar1119, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111116, i4111111111111118, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar1119;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i4111111111111119 = i10 & 2147483646;
                        int i41111111111111110 = i33 << 3;
                        oVar4 = oVar3;
                        int i41111111111111111 = (i41111111111111110 & 896) | (i41111111111111110 & 112) | 6 | (i41111111111111110 & 7168) | (i41111111111111110 & 57344) | (i41111111111111110 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar11110 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar11110, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111119, i41111111111111111, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar11110;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i10 |= i20;
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i41111111111111112 = i31;
                    oVar = oVar5;
                    i33 = i41111111111111112 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i41111111111111113 = i31;
                    oVar = oVar5;
                    i33 = i41111111111111113;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111111111114 = i10 & 2147483646;
                    int i41111111111111115 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111111111116 = (i41111111111111115 & 896) | (i41111111111111115 & 112) | 6 | (i41111111111111115 & 7168) | (i41111111111111115 & 57344) | (i41111111111111115 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar11111 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar11111, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111114, i41111111111111116, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar11111;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111111111117 = i10 & 2147483646;
                    int i41111111111111118 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111111111119 = (i41111111111111118 & 896) | (i41111111111111118 & 112) | 6 | (i41111111111111118 & 7168) | (i41111111111111118 & 57344) | (i41111111111111118 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar11112 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar11112, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111117, i41111111111111119, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar11112;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i16 = 12582912;
            i10 |= i16;
            i17 = i37 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z15)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i37 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.d(i36)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411111111111111110 = i31;
                        oVar = oVar5;
                        i33 = i411111111111111110 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i411111111111111111 = i31;
                        oVar = oVar5;
                        i33 = i411111111111111111;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111111111111112 = i10 & 2147483646;
                        int i411111111111111113 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111111111111114 = (i411111111111111113 & 896) | (i411111111111111113 & 112) | 6 | (i411111111111111113 & 7168) | (i411111111111111113 & 57344) | (i411111111111111113 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar11113 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar11113, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111112, i411111111111111114, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar11113;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111111111111115 = i10 & 2147483646;
                        int i411111111111111116 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111111111111117 = (i411111111111111116 & 896) | (i411111111111111116 & 112) | 6 | (i411111111111111116 & 7168) | (i411111111111111116 & 57344) | (i411111111111111116 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar11114 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar11114, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111115, i411111111111111117, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar11114;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i10 |= i20;
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i411111111111111118 = i31;
                    oVar = oVar5;
                    i33 = i411111111111111118 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i411111111111111119 = i31;
                    oVar = oVar5;
                    i33 = i411111111111111119;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111111111111111110 = i10 & 2147483646;
                    int i4111111111111111111 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111111111112 = (i4111111111111111111 & 896) | (i4111111111111111111 & 112) | 6 | (i4111111111111111111 & 7168) | (i4111111111111111111 & 57344) | (i4111111111111111111 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar11115 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar11115, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111110, i4111111111111111112, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar11115;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111111111111111113 = i10 & 2147483646;
                    int i4111111111111111114 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111111111115 = (i4111111111111111114 & 896) | (i4111111111111111114 & 112) | 6 | (i4111111111111111114 & 7168) | (i4111111111111111114 & 57344) | (i4111111111111111114 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar11116 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar11116, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111113, i4111111111111111115, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar11116;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i18 = 100663296;
            i10 |= i18;
            i19 = i37 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.d(i36)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111111111111111116 = i31;
                    oVar = oVar5;
                    i33 = i4111111111111111116 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i4111111111111111117 = i31;
                    oVar = oVar5;
                    i33 = i4111111111111111117;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111111111111111118 = i10 & 2147483646;
                    int i4111111111111111119 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111111111111110 = (i4111111111111111119 & 896) | (i4111111111111111119 & 112) | 6 | (i4111111111111111119 & 7168) | (i4111111111111111119 & 57344) | (i4111111111111111119 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar11117 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar11117, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111118, i41111111111111111110, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar11117;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111111111111111 = i10 & 2147483646;
                    int i41111111111111111112 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111111111111113 = (i41111111111111111112 & 896) | (i41111111111111111112 & 112) | 6 | (i41111111111111111112 & 7168) | (i41111111111111111112 & 57344) | (i41111111111111111112 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar11118 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar11118, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111111, i41111111111111111113, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar11118;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i10 |= i20;
            i21 = i37 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i37 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.h(function4) ? 32 : 16;
            }
            i24 = i22;
            i25 = i37 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(mVar4)) {
                    }
                    mVar4 = mVar4;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            i29 = i37 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                abstractC0734q = abstractC0734q4;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                } else {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30;
                }
            }
            abstractC0734q2 = abstractC0734q;
            i32 = i37 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                oVar = oVar5;
            } else if ((i27 & 57344) == 0) {
                int i41111111111111111114 = i31;
                oVar = oVar5;
                i33 = i41111111111111111114 | (c0691n2.h(oVar) ? 16384 : 8192);
            } else {
                int i41111111111111111115 = i31;
                oVar = oVar5;
                i33 = i41111111111111111115;
            }
            oVar2 = oVar;
            if ((i10 & 1533916891) != 306783378) {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i41111111111111111116 = i10 & 2147483646;
                int i41111111111111111117 = i33 << 3;
                oVar4 = oVar3;
                int i41111111111111111118 = (i41111111111111111117 & 896) | (i41111111111111111117 & 112) | 6 | (i41111111111111111117 & 7168) | (i41111111111111111117 & 57344) | (i41111111111111111117 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar11119 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar11119, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111116, i41111111111111111118, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar11119;
            } else {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i41111111111111111119 = i10 & 2147483646;
                int i411111111111111111110 = i33 << 3;
                oVar4 = oVar3;
                int i411111111111111111111 = (i411111111111111111110 & 896) | (i411111111111111111110 & 112) | 6 | (i411111111111111111110 & 7168) | (i411111111111111111110 & 57344) | (i411111111111111111110 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar111110 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar111110, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111119, i411111111111111111111, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar111110;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
            }
        }
        i14 = 1572864;
        i10 |= i14;
        i15 = i37 & 128;
        if (i15 != 0) {
            if ((iV & 29360128) == 0) {
                if (c0691n2.f(vVar2)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
            }
            i17 = i37 & 256;
            if (i17 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z15)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                i19 = i37 & 512;
                if (i19 != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.d(i36)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    i21 = i37 & 1024;
                    if (i21 != 0) {
                        i22 = iV2 | 6;
                    } else if ((iV2 & 14) == 0) {
                        i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                    } else {
                        i22 = iV2;
                    }
                    i23 = i37 & 2048;
                    if (i23 != 0) {
                        i22 |= 48;
                    } else if ((iV2 & 112) == 0) {
                        i22 |= c0691n2.h(function4) ? 32 : 16;
                    }
                    i24 = i22;
                    i25 = i37 & 4096;
                    if (i25 != 0) {
                        i26 = i25;
                        i28 = i24 | 384;
                        i27 = iV2;
                    } else {
                        i26 = i25;
                        i27 = iV2;
                        if ((i27 & 896) == 0) {
                            if (c0691n2.f(mVar4)) {
                            }
                            mVar4 = mVar4;
                            i28 = i24 | i42;
                        } else {
                            i28 = i24;
                        }
                    }
                    i29 = i37 & 8192;
                    if (i29 != 0) {
                        i31 = i28 | 3072;
                        abstractC0734q = abstractC0734q4;
                    } else {
                        i30 = i28;
                        if ((i27 & 7168) == 0) {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                        } else {
                            abstractC0734q = abstractC0734q4;
                            i31 = i30;
                        }
                    }
                    abstractC0734q2 = abstractC0734q;
                    i32 = i37 & 16384;
                    if (i32 != 0) {
                        i33 = i31 | 24576;
                        oVar = oVar5;
                    } else if ((i27 & 57344) == 0) {
                        int i411111111111111111112 = i31;
                        oVar = oVar5;
                        i33 = i411111111111111111112 | (c0691n2.h(oVar) ? 16384 : 8192);
                    } else {
                        int i411111111111111111113 = i31;
                        oVar = oVar5;
                        i33 = i411111111111111111113;
                    }
                    oVar2 = oVar;
                    if ((i10 & 1533916891) != 306783378) {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111111111111111114 = i10 & 2147483646;
                        int i411111111111111111115 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111111111111111116 = (i411111111111111111115 & 896) | (i411111111111111111115 & 112) | 6 | (i411111111111111111115 & 7168) | (i411111111111111111115 & 57344) | (i411111111111111111115 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar111111 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar111111, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111111114, i411111111111111111116, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar111111;
                    } else {
                        if (i38 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z13 = true;
                        }
                        if (i40 != 0) {
                            z14 = false;
                        }
                        if (i41 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i13 != 0) {
                            wVar5 = w.f9500e;
                        }
                        if (i15 != 0) {
                            vVar2 = v.f9494g;
                        }
                        if (i17 != 0) {
                            z15 = false;
                        }
                        if (i19 != 0) {
                            i36 = Integer.MAX_VALUE;
                        }
                        if (i21 != 0) {
                            g10 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i23 != 0) {
                            function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        }
                        if (i26 != 0) {
                            c0691n2.U(-492369756);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = d1.g(c0691n2);
                            }
                            c0691n2.q(false);
                            mVar = (androidx.compose.foundation.interaction.m) objJ;
                        } else {
                            mVar = mVar4;
                        }
                        if (i29 != 0) {
                            y6 = new Y(C0737u.f11260b);
                        } else {
                            y6 = abstractC0734q2;
                        }
                        if (i32 != 0) {
                            oVar3 = AbstractC0499f.f9237d;
                        } else {
                            oVar3 = oVar2;
                        }
                        int i411111111111111111117 = i10 & 2147483646;
                        int i411111111111111111118 = i33 << 3;
                        oVar4 = oVar3;
                        int i411111111111111111119 = (i411111111111111111118 & 896) | (i411111111111111111118 & 112) | 6 | (i411111111111111111118 & 7168) | (i411111111111111111118 & 57344) | (i411111111111111111118 & 458752);
                        abstractC0734q3 = y6;
                        function1 = function3;
                        function2 = function4;
                        g3 = g10;
                        i34 = i37;
                        mVar2 = mVar;
                        androidx.compose.ui.p pVar111112 = pVar;
                        wVar2 = wVar;
                        AbstractC0498e.c(wVar2, function1, pVar111112, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111111117, i411111111111111111119, 0);
                        c0691n = c0691n2;
                        i35 = i36;
                        z10 = z15;
                        vVar = vVar2;
                        wVar3 = wVar5;
                        b10 = b11;
                        z11 = z14;
                        z12 = z13;
                        pVar2 = pVar111112;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                    }
                }
                i20 = 805306368;
                i10 |= i20;
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111111111111111111110 = i31;
                    oVar = oVar5;
                    i33 = i4111111111111111111110 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i4111111111111111111111 = i31;
                    oVar = oVar5;
                    i33 = i4111111111111111111111;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111111111111111111112 = i10 & 2147483646;
                    int i4111111111111111111113 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111111111111114 = (i4111111111111111111113 & 896) | (i4111111111111111111113 & 112) | 6 | (i4111111111111111111113 & 7168) | (i4111111111111111111113 & 57344) | (i4111111111111111111113 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar111113 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar111113, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111111112, i4111111111111111111114, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar111113;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i4111111111111111111115 = i10 & 2147483646;
                    int i4111111111111111111116 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111111111111117 = (i4111111111111111111116 & 896) | (i4111111111111111111116 & 112) | 6 | (i4111111111111111111116 & 7168) | (i4111111111111111111116 & 57344) | (i4111111111111111111116 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar111114 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar111114, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111111115, i4111111111111111111117, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar111114;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i18 = 100663296;
            i10 |= i18;
            i19 = i37 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.d(i36)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i4111111111111111111118 = i31;
                    oVar = oVar5;
                    i33 = i4111111111111111111118 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i4111111111111111111119 = i31;
                    oVar = oVar5;
                    i33 = i4111111111111111111119;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111111111111111110 = i10 & 2147483646;
                    int i41111111111111111111111 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111111111111111112 = (i41111111111111111111111 & 896) | (i41111111111111111111111 & 112) | 6 | (i41111111111111111111111 & 7168) | (i41111111111111111111111 & 57344) | (i41111111111111111111111 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar111115 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar111115, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111111110, i41111111111111111111112, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar111115;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i41111111111111111111113 = i10 & 2147483646;
                    int i41111111111111111111114 = i33 << 3;
                    oVar4 = oVar3;
                    int i41111111111111111111115 = (i41111111111111111111114 & 896) | (i41111111111111111111114 & 112) | 6 | (i41111111111111111111114 & 7168) | (i41111111111111111111114 & 57344) | (i41111111111111111111114 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar111116 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar111116, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111111113, i41111111111111111111115, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar111116;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i10 |= i20;
            i21 = i37 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i37 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.h(function4) ? 32 : 16;
            }
            i24 = i22;
            i25 = i37 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(mVar4)) {
                    }
                    mVar4 = mVar4;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            i29 = i37 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                abstractC0734q = abstractC0734q4;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                } else {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30;
                }
            }
            abstractC0734q2 = abstractC0734q;
            i32 = i37 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                oVar = oVar5;
            } else if ((i27 & 57344) == 0) {
                int i41111111111111111111116 = i31;
                oVar = oVar5;
                i33 = i41111111111111111111116 | (c0691n2.h(oVar) ? 16384 : 8192);
            } else {
                int i41111111111111111111117 = i31;
                oVar = oVar5;
                i33 = i41111111111111111111117;
            }
            oVar2 = oVar;
            if ((i10 & 1533916891) != 306783378) {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i41111111111111111111118 = i10 & 2147483646;
                int i41111111111111111111119 = i33 << 3;
                oVar4 = oVar3;
                int i411111111111111111111110 = (i41111111111111111111119 & 896) | (i41111111111111111111119 & 112) | 6 | (i41111111111111111111119 & 7168) | (i41111111111111111111119 & 57344) | (i41111111111111111111119 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar111117 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar111117, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111111118, i411111111111111111111110, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar111117;
            } else {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i411111111111111111111111 = i10 & 2147483646;
                int i411111111111111111111112 = i33 << 3;
                oVar4 = oVar3;
                int i411111111111111111111113 = (i411111111111111111111112 & 896) | (i411111111111111111111112 & 112) | 6 | (i411111111111111111111112 & 7168) | (i411111111111111111111112 & 57344) | (i411111111111111111111112 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar111118 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar111118, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111111111111, i411111111111111111111113, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar111118;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
            }
        }
        i16 = 12582912;
        i10 |= i16;
        i17 = i37 & 256;
        if (i17 != 0) {
            if ((iV & 234881024) == 0) {
                if (c0691n2.g(z15)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
            }
            i19 = i37 & 512;
            if (i19 != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.d(i36)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                i21 = i37 & 1024;
                if (i21 != 0) {
                    i22 = iV2 | 6;
                } else if ((iV2 & 14) == 0) {
                    i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
                } else {
                    i22 = iV2;
                }
                i23 = i37 & 2048;
                if (i23 != 0) {
                    i22 |= 48;
                } else if ((iV2 & 112) == 0) {
                    i22 |= c0691n2.h(function4) ? 32 : 16;
                }
                i24 = i22;
                i25 = i37 & 4096;
                if (i25 != 0) {
                    i26 = i25;
                    i28 = i24 | 384;
                    i27 = iV2;
                } else {
                    i26 = i25;
                    i27 = iV2;
                    if ((i27 & 896) == 0) {
                        if (c0691n2.f(mVar4)) {
                        }
                        mVar4 = mVar4;
                        i28 = i24 | i42;
                    } else {
                        i28 = i24;
                    }
                }
                i29 = i37 & 8192;
                if (i29 != 0) {
                    i31 = i28 | 3072;
                    abstractC0734q = abstractC0734q4;
                } else {
                    i30 = i28;
                    if ((i27 & 7168) == 0) {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                    } else {
                        abstractC0734q = abstractC0734q4;
                        i31 = i30;
                    }
                }
                abstractC0734q2 = abstractC0734q;
                i32 = i37 & 16384;
                if (i32 != 0) {
                    i33 = i31 | 24576;
                    oVar = oVar5;
                } else if ((i27 & 57344) == 0) {
                    int i411111111111111111111114 = i31;
                    oVar = oVar5;
                    i33 = i411111111111111111111114 | (c0691n2.h(oVar) ? 16384 : 8192);
                } else {
                    int i411111111111111111111115 = i31;
                    oVar = oVar5;
                    i33 = i411111111111111111111115;
                }
                oVar2 = oVar;
                if ((i10 & 1533916891) != 306783378) {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i411111111111111111111116 = i10 & 2147483646;
                    int i411111111111111111111117 = i33 << 3;
                    oVar4 = oVar3;
                    int i411111111111111111111118 = (i411111111111111111111117 & 896) | (i411111111111111111111117 & 112) | 6 | (i411111111111111111111117 & 7168) | (i411111111111111111111117 & 57344) | (i411111111111111111111117 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar111119 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar111119, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111111111116, i411111111111111111111118, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar111119;
                } else {
                    if (i38 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    }
                    if (i40 != 0) {
                        z14 = false;
                    }
                    if (i41 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i13 != 0) {
                        wVar5 = w.f9500e;
                    }
                    if (i15 != 0) {
                        vVar2 = v.f9494g;
                    }
                    if (i17 != 0) {
                        z15 = false;
                    }
                    if (i19 != 0) {
                        i36 = Integer.MAX_VALUE;
                    }
                    if (i21 != 0) {
                        g10 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i23 != 0) {
                        function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    }
                    if (i26 != 0) {
                        c0691n2.U(-492369756);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = d1.g(c0691n2);
                        }
                        c0691n2.q(false);
                        mVar = (androidx.compose.foundation.interaction.m) objJ;
                    } else {
                        mVar = mVar4;
                    }
                    if (i29 != 0) {
                        y6 = new Y(C0737u.f11260b);
                    } else {
                        y6 = abstractC0734q2;
                    }
                    if (i32 != 0) {
                        oVar3 = AbstractC0499f.f9237d;
                    } else {
                        oVar3 = oVar2;
                    }
                    int i411111111111111111111119 = i10 & 2147483646;
                    int i4111111111111111111111110 = i33 << 3;
                    oVar4 = oVar3;
                    int i4111111111111111111111111 = (i4111111111111111111111110 & 896) | (i4111111111111111111111110 & 112) | 6 | (i4111111111111111111111110 & 7168) | (i4111111111111111111111110 & 57344) | (i4111111111111111111111110 & 458752);
                    abstractC0734q3 = y6;
                    function1 = function3;
                    function2 = function4;
                    g3 = g10;
                    i34 = i37;
                    mVar2 = mVar;
                    androidx.compose.ui.p pVar1111110 = pVar;
                    wVar2 = wVar;
                    AbstractC0498e.c(wVar2, function1, pVar1111110, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111111111119, i4111111111111111111111111, 0);
                    c0691n = c0691n2;
                    i35 = i36;
                    z10 = z15;
                    vVar = vVar2;
                    wVar3 = wVar5;
                    b10 = b11;
                    z11 = z14;
                    z12 = z13;
                    pVar2 = pVar1111110;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
                }
            }
            i20 = 805306368;
            i10 |= i20;
            i21 = i37 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i37 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.h(function4) ? 32 : 16;
            }
            i24 = i22;
            i25 = i37 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(mVar4)) {
                    }
                    mVar4 = mVar4;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            i29 = i37 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                abstractC0734q = abstractC0734q4;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                } else {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30;
                }
            }
            abstractC0734q2 = abstractC0734q;
            i32 = i37 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                oVar = oVar5;
            } else if ((i27 & 57344) == 0) {
                int i4111111111111111111111112 = i31;
                oVar = oVar5;
                i33 = i4111111111111111111111112 | (c0691n2.h(oVar) ? 16384 : 8192);
            } else {
                int i4111111111111111111111113 = i31;
                oVar = oVar5;
                i33 = i4111111111111111111111113;
            }
            oVar2 = oVar;
            if ((i10 & 1533916891) != 306783378) {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i4111111111111111111111114 = i10 & 2147483646;
                int i4111111111111111111111115 = i33 << 3;
                oVar4 = oVar3;
                int i4111111111111111111111116 = (i4111111111111111111111115 & 896) | (i4111111111111111111111115 & 112) | 6 | (i4111111111111111111111115 & 7168) | (i4111111111111111111111115 & 57344) | (i4111111111111111111111115 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar1111111 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar1111111, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111111111114, i4111111111111111111111116, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar1111111;
            } else {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i4111111111111111111111117 = i10 & 2147483646;
                int i4111111111111111111111118 = i33 << 3;
                oVar4 = oVar3;
                int i4111111111111111111111119 = (i4111111111111111111111118 & 896) | (i4111111111111111111111118 & 112) | 6 | (i4111111111111111111111118 & 7168) | (i4111111111111111111111118 & 57344) | (i4111111111111111111111118 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar1111112 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar1111112, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i4111111111111111111111117, i4111111111111111111111119, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar1111112;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
            }
        }
        i18 = 100663296;
        i10 |= i18;
        i19 = i37 & 512;
        if (i19 != 0) {
            if ((iV & 1879048192) == 0) {
                if (c0691n2.d(i36)) {
                    i20 = 536870912;
                } else {
                    i20 = ClientDefaults.MAX_MSG_SIZE;
                }
            }
            i21 = i37 & 1024;
            if (i21 != 0) {
                i22 = iV2 | 6;
            } else if ((iV2 & 14) == 0) {
                i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
            } else {
                i22 = iV2;
            }
            i23 = i37 & 2048;
            if (i23 != 0) {
                i22 |= 48;
            } else if ((iV2 & 112) == 0) {
                i22 |= c0691n2.h(function4) ? 32 : 16;
            }
            i24 = i22;
            i25 = i37 & 4096;
            if (i25 != 0) {
                i26 = i25;
                i28 = i24 | 384;
                i27 = iV2;
            } else {
                i26 = i25;
                i27 = iV2;
                if ((i27 & 896) == 0) {
                    if (c0691n2.f(mVar4)) {
                    }
                    mVar4 = mVar4;
                    i28 = i24 | i42;
                } else {
                    i28 = i24;
                }
            }
            i29 = i37 & 8192;
            if (i29 != 0) {
                i31 = i28 | 3072;
                abstractC0734q = abstractC0734q4;
            } else {
                i30 = i28;
                if ((i27 & 7168) == 0) {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
                } else {
                    abstractC0734q = abstractC0734q4;
                    i31 = i30;
                }
            }
            abstractC0734q2 = abstractC0734q;
            i32 = i37 & 16384;
            if (i32 != 0) {
                i33 = i31 | 24576;
                oVar = oVar5;
            } else if ((i27 & 57344) == 0) {
                int i41111111111111111111111110 = i31;
                oVar = oVar5;
                i33 = i41111111111111111111111110 | (c0691n2.h(oVar) ? 16384 : 8192);
            } else {
                int i41111111111111111111111111 = i31;
                oVar = oVar5;
                i33 = i41111111111111111111111111;
            }
            oVar2 = oVar;
            if ((i10 & 1533916891) != 306783378) {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i41111111111111111111111112 = i10 & 2147483646;
                int i41111111111111111111111113 = i33 << 3;
                oVar4 = oVar3;
                int i41111111111111111111111114 = (i41111111111111111111111113 & 896) | (i41111111111111111111111113 & 112) | 6 | (i41111111111111111111111113 & 7168) | (i41111111111111111111111113 & 57344) | (i41111111111111111111111113 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar1111113 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar1111113, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111111111112, i41111111111111111111111114, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar1111113;
            } else {
                if (i38 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z13 = true;
                }
                if (i40 != 0) {
                    z14 = false;
                }
                if (i41 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i13 != 0) {
                    wVar5 = w.f9500e;
                }
                if (i15 != 0) {
                    vVar2 = v.f9494g;
                }
                if (i17 != 0) {
                    z15 = false;
                }
                if (i19 != 0) {
                    i36 = Integer.MAX_VALUE;
                }
                if (i21 != 0) {
                    g10 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i23 != 0) {
                    function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                }
                if (i26 != 0) {
                    c0691n2.U(-492369756);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = d1.g(c0691n2);
                    }
                    c0691n2.q(false);
                    mVar = (androidx.compose.foundation.interaction.m) objJ;
                } else {
                    mVar = mVar4;
                }
                if (i29 != 0) {
                    y6 = new Y(C0737u.f11260b);
                } else {
                    y6 = abstractC0734q2;
                }
                if (i32 != 0) {
                    oVar3 = AbstractC0499f.f9237d;
                } else {
                    oVar3 = oVar2;
                }
                int i41111111111111111111111115 = i10 & 2147483646;
                int i41111111111111111111111116 = i33 << 3;
                oVar4 = oVar3;
                int i41111111111111111111111117 = (i41111111111111111111111116 & 896) | (i41111111111111111111111116 & 112) | 6 | (i41111111111111111111111116 & 7168) | (i41111111111111111111111116 & 57344) | (i41111111111111111111111116 & 458752);
                abstractC0734q3 = y6;
                function1 = function3;
                function2 = function4;
                g3 = g10;
                i34 = i37;
                mVar2 = mVar;
                androidx.compose.ui.p pVar1111114 = pVar;
                wVar2 = wVar;
                AbstractC0498e.c(wVar2, function1, pVar1111114, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i41111111111111111111111115, i41111111111111111111111117, 0);
                c0691n = c0691n2;
                i35 = i36;
                z10 = z15;
                vVar = vVar2;
                wVar3 = wVar5;
                b10 = b11;
                z11 = z14;
                z12 = z13;
                pVar2 = pVar1111114;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
            }
        }
        i20 = 805306368;
        i10 |= i20;
        i21 = i37 & 1024;
        if (i21 != 0) {
            i22 = iV2 | 6;
        } else if ((iV2 & 14) == 0) {
            i22 = iV2 | (c0691n2.f(g10) ? 4 : 2);
        } else {
            i22 = iV2;
        }
        i23 = i37 & 2048;
        if (i23 != 0) {
            i22 |= 48;
        } else if ((iV2 & 112) == 0) {
            i22 |= c0691n2.h(function4) ? 32 : 16;
        }
        i24 = i22;
        i25 = i37 & 4096;
        if (i25 != 0) {
            i26 = i25;
            i28 = i24 | 384;
            i27 = iV2;
        } else {
            i26 = i25;
            i27 = iV2;
            if ((i27 & 896) == 0) {
                if (c0691n2.f(mVar4)) {
                }
                mVar4 = mVar4;
                i28 = i24 | i42;
            } else {
                i28 = i24;
            }
        }
        i29 = i37 & 8192;
        if (i29 != 0) {
            i31 = i28 | 3072;
            abstractC0734q = abstractC0734q4;
        } else {
            i30 = i28;
            if ((i27 & 7168) == 0) {
                abstractC0734q = abstractC0734q4;
                i31 = i30 | (c0691n2.f(abstractC0734q) ? 2048 : 1024);
            } else {
                abstractC0734q = abstractC0734q4;
                i31 = i30;
            }
        }
        abstractC0734q2 = abstractC0734q;
        i32 = i37 & 16384;
        if (i32 != 0) {
            i33 = i31 | 24576;
            oVar = oVar5;
        } else if ((i27 & 57344) == 0) {
            int i41111111111111111111111118 = i31;
            oVar = oVar5;
            i33 = i41111111111111111111111118 | (c0691n2.h(oVar) ? 16384 : 8192);
        } else {
            int i41111111111111111111111119 = i31;
            oVar = oVar5;
            i33 = i41111111111111111111111119;
        }
        oVar2 = oVar;
        if ((i10 & 1533916891) != 306783378) {
            if (i38 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            } else {
                pVar = pVar3;
            }
            if (i11 != 0) {
                z13 = true;
            }
            if (i40 != 0) {
                z14 = false;
            }
            if (i41 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i13 != 0) {
                wVar5 = w.f9500e;
            }
            if (i15 != 0) {
                vVar2 = v.f9494g;
            }
            if (i17 != 0) {
                z15 = false;
            }
            if (i19 != 0) {
                i36 = Integer.MAX_VALUE;
            }
            if (i21 != 0) {
                g10 = androidx.compose.ui.text.input.F.f12295a;
            }
            if (i23 != 0) {
                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                    public final void invoke(androidx.compose.ui.text.z zVar) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }
                };
            }
            if (i26 != 0) {
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                if (objJ == C0681i.f10754a) {
                    objJ = d1.g(c0691n2);
                }
                c0691n2.q(false);
                mVar = (androidx.compose.foundation.interaction.m) objJ;
            } else {
                mVar = mVar4;
            }
            if (i29 != 0) {
                y6 = new Y(C0737u.f11260b);
            } else {
                y6 = abstractC0734q2;
            }
            if (i32 != 0) {
                oVar3 = AbstractC0499f.f9237d;
            } else {
                oVar3 = oVar2;
            }
            int i411111111111111111111111110 = i10 & 2147483646;
            int i411111111111111111111111111 = i33 << 3;
            oVar4 = oVar3;
            int i411111111111111111111111112 = (i411111111111111111111111111 & 896) | (i411111111111111111111111111 & 112) | 6 | (i411111111111111111111111111 & 7168) | (i411111111111111111111111111 & 57344) | (i411111111111111111111111111 & 458752);
            abstractC0734q3 = y6;
            function1 = function3;
            function2 = function4;
            g3 = g10;
            i34 = i37;
            mVar2 = mVar;
            androidx.compose.ui.p pVar1111115 = pVar;
            wVar2 = wVar;
            AbstractC0498e.c(wVar2, function1, pVar1111115, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111111111111110, i411111111111111111111111112, 0);
            c0691n = c0691n2;
            i35 = i36;
            z10 = z15;
            vVar = vVar2;
            wVar3 = wVar5;
            b10 = b11;
            z11 = z14;
            z12 = z13;
            pVar2 = pVar1111115;
        } else {
            if (i38 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            } else {
                pVar = pVar3;
            }
            if (i11 != 0) {
                z13 = true;
            }
            if (i40 != 0) {
                z14 = false;
            }
            if (i41 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i13 != 0) {
                wVar5 = w.f9500e;
            }
            if (i15 != 0) {
                vVar2 = v.f9494g;
            }
            if (i17 != 0) {
                z15 = false;
            }
            if (i19 != 0) {
                i36 = Integer.MAX_VALUE;
            }
            if (i21 != 0) {
                g10 = androidx.compose.ui.text.input.F.f12295a;
            }
            if (i23 != 0) {
                function4 = new Function1() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13
                    public final void invoke(androidx.compose.ui.text.z zVar) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.text.z) obj);
                        return kotlin.m.f33901a;
                    }
                };
            }
            if (i26 != 0) {
                c0691n2.U(-492369756);
                objJ = c0691n2.J();
                if (objJ == C0681i.f10754a) {
                    objJ = d1.g(c0691n2);
                }
                c0691n2.q(false);
                mVar = (androidx.compose.foundation.interaction.m) objJ;
            } else {
                mVar = mVar4;
            }
            if (i29 != 0) {
                y6 = new Y(C0737u.f11260b);
            } else {
                y6 = abstractC0734q2;
            }
            if (i32 != 0) {
                oVar3 = AbstractC0499f.f9237d;
            } else {
                oVar3 = oVar2;
            }
            int i411111111111111111111111113 = i10 & 2147483646;
            int i411111111111111111111111114 = i33 << 3;
            oVar4 = oVar3;
            int i411111111111111111111111115 = (i411111111111111111111111114 & 896) | (i411111111111111111111111114 & 112) | 6 | (i411111111111111111111111114 & 7168) | (i411111111111111111111111114 & 57344) | (i411111111111111111111111114 & 458752);
            abstractC0734q3 = y6;
            function1 = function3;
            function2 = function4;
            g3 = g10;
            i34 = i37;
            mVar2 = mVar;
            androidx.compose.ui.p pVar1111116 = pVar;
            wVar2 = wVar;
            AbstractC0498e.c(wVar2, function1, pVar1111116, z13, z14, b11, wVar5, vVar2, z15, i36, 1, g3, function2, mVar2, abstractC0734q3, oVar4, c0691n2, i411111111111111111111111113, i411111111111111111111111115, 0);
            c0691n = c0691n2;
            i35 = i36;
            z10 = z15;
            vVar = vVar2;
            wVar3 = wVar5;
            b10 = b11;
            z11 = z14;
            z12 = z13;
            pVar2 = pVar1111116;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTextFieldKt$BasicTextField$15(wVar2, function1, pVar2, z12, z11, b10, wVar3, vVar, z10, i35, g3, function2, mVar2, abstractC0734q3, oVar4, iV, i27, i34);
        }
    }
}
