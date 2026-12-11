package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class OutlinedTextFieldKt$OutlinedTextField$10 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$changed2;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0624r3 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ androidx.compose.foundation.text.v $keyboardActions;
    final /* synthetic */ androidx.compose.foundation.text.w $keyboardOptions;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ Function2 $leadingIcon;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ int $minLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onValueChange;
    final /* synthetic */ Function2 $placeholder;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2 $supportingText;
    final /* synthetic */ androidx.compose.ui.text.B $textStyle;
    final /* synthetic */ Function2 $trailingIcon;
    final /* synthetic */ androidx.compose.ui.text.input.w $value;
    final /* synthetic */ androidx.compose.ui.text.input.G $visualTransformation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutlinedTextFieldKt$OutlinedTextField$10(androidx.compose.ui.text.input.w wVar, Function1 function1, androidx.compose.ui.p pVar, boolean z10, boolean z11, androidx.compose.ui.text.B b10, Function2 function2, Function2 function3, Function2 function4, Function2 function5, Function2 function6, boolean z12, androidx.compose.ui.text.input.G g3, androidx.compose.foundation.text.w wVar2, androidx.compose.foundation.text.v vVar, boolean z13, int i3, int i10, androidx.compose.foundation.interaction.m mVar, androidx.compose.ui.graphics.W w, C0624r3 c0624r3, int i11, int i12, int i13, int i14) {
        super(2);
        this.$value = wVar;
        this.$onValueChange = function1;
        this.$modifier = pVar;
        this.$enabled = z10;
        this.$readOnly = z11;
        this.$textStyle = b10;
        this.$label = function2;
        this.$placeholder = function3;
        this.$leadingIcon = function4;
        this.$trailingIcon = function5;
        this.$supportingText = function6;
        this.$isError = z12;
        this.$visualTransformation = g3;
        this.$keyboardOptions = wVar2;
        this.$keyboardActions = vVar;
        this.$singleLine = z13;
        this.$maxLines = i3;
        this.$minLines = i10;
        this.$interactionSource = mVar;
        this.$shape = w;
        this.$colors = c0624r3;
        this.$$changed = i11;
        this.$$changed1 = i12;
        this.$$changed2 = i13;
        this.$$default = i14;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:191:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:197:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:201:0x02db  */
    /* JADX WARN: Code duplicated, block: B:202:0x02de  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:209:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:212:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:215:0x0305  */
    /* JADX WARN: Code duplicated, block: B:218:0x0319  */
    /* JADX WARN: Code duplicated, block: B:226:0x0351  */
    /* JADX WARN: Code duplicated, block: B:228:0x0361  */
    /* JADX WARN: Code duplicated, block: B:244:0x03a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:246:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:248:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:250:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:253:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:256:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:258:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:262:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:264:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:266:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:268:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:270:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:272:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:273:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:275:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:278:0x03ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:280:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:283:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:285:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:287:0x040f  */
    /* JADX WARN: Code duplicated, block: B:289:0x041b  */
    /* JADX WARN: Code duplicated, block: B:292:0x0423  */
    /* JADX WARN: Code duplicated, block: B:293:0x042c  */
    /* JADX WARN: Code duplicated, block: B:296:0x0432  */
    /* JADX WARN: Code duplicated, block: B:298:0x045a  */
    /* JADX WARN: Code duplicated, block: B:302:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:304:? A[RETURN, SYNTHETIC] */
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
        androidx.compose.foundation.text.v vVar;
        int i18;
        int i19;
        boolean z10;
        boolean z11;
        int i20;
        int i21;
        int i22;
        androidx.compose.foundation.interaction.m mVar;
        androidx.compose.foundation.interaction.m mVar2;
        androidx.compose.ui.graphics.W w;
        androidx.compose.ui.graphics.W w3;
        C0624r3 c0624r3;
        int i23;
        C0624r3 c0624r4;
        androidx.compose.foundation.text.v vVar2;
        androidx.compose.ui.p pVar;
        androidx.compose.foundation.text.v vVar3;
        androidx.compose.foundation.interaction.m mVar3;
        androidx.compose.ui.graphics.W wF;
        androidx.compose.foundation.interaction.m mVar4;
        C0624r3 c0624r3C;
        int i24;
        androidx.compose.ui.text.input.G g3;
        Object objJ;
        int i25;
        Function1 function1;
        androidx.compose.ui.text.input.w wVar2;
        int i26;
        C0691n c0691n;
        Function2 function2;
        Function2 function3;
        boolean z12;
        androidx.compose.ui.text.input.G g10;
        androidx.compose.foundation.text.w wVar3;
        androidx.compose.foundation.text.v vVar4;
        int i27;
        int i28;
        C0624r3 c0624r5;
        Function2 function4;
        Function2 function5;
        Function2 function6;
        androidx.compose.ui.text.B b10;
        boolean z13;
        boolean z14;
        androidx.compose.ui.p pVar2;
        C0699r0 c0699r0S;
        int i29;
        androidx.compose.ui.text.input.w wVar4 = this.$value;
        Function1 function7 = this.$onValueChange;
        androidx.compose.ui.p pVar3 = this.$modifier;
        boolean z15 = this.$enabled;
        boolean z16 = this.$readOnly;
        androidx.compose.ui.text.B b11 = this.$textStyle;
        Function2 function8 = this.$label;
        Function2 function9 = this.$placeholder;
        Function2 function10 = this.$leadingIcon;
        Function2 function11 = this.$trailingIcon;
        Function2 function12 = this.$supportingText;
        boolean z17 = this.$isError;
        androidx.compose.ui.text.input.G g11 = this.$visualTransformation;
        androidx.compose.foundation.text.w wVar5 = this.$keyboardOptions;
        androidx.compose.foundation.text.v vVar5 = this.$keyboardActions;
        boolean z18 = this.$singleLine;
        int i30 = this.$maxLines;
        int i31 = this.$minLines;
        androidx.compose.foundation.interaction.m mVar5 = this.$interactionSource;
        androidx.compose.ui.graphics.W w10 = this.$shape;
        C0624r3 c0624r6 = this.$colors;
        int iV = C0663c.V(this.$$changed | 1);
        androidx.compose.foundation.text.w wVar6 = wVar5;
        int iV2 = C0663c.V(this.$$changed1);
        androidx.compose.ui.text.input.G g12 = g11;
        int iV3 = C0663c.V(this.$$changed2);
        int i32 = this.$$default;
        float f10 = AbstractC0584j2.f10299a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-989817544);
        int i33 = 4;
        if ((i32 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = iV | (c0691n2.f(wVar4) ? 4 : 2);
        } else {
            i10 = iV;
        }
        if ((i32 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function7) ? 32 : 16;
        }
        int i34 = i10;
        int i35 = i32 & 4;
        if (i35 != 0) {
            i34 |= 384;
            wVar = wVar4;
        } else {
            wVar = wVar4;
            if ((iV & 384) == 0) {
                i34 |= c0691n2.f(pVar3) ? 256 : 128;
            }
        }
        int i36 = i32 & 8;
        if (i36 != 0) {
            i34 |= 3072;
            i11 = i36;
        } else {
            i11 = i36;
            if ((iV & 3072) == 0) {
                i34 |= c0691n2.g(z15) ? 2048 : 1024;
            }
        }
        int i37 = i32 & 16;
        if (i37 != 0) {
            i34 |= 24576;
            i12 = i37;
        } else {
            i12 = i37;
            if ((iV & 24576) == 0) {
                i34 |= c0691n2.g(z16) ? 16384 : 8192;
            }
        }
        if ((iV & 196608) == 0) {
            i34 |= ((i32 & 32) == 0 && c0691n2.f(b11)) ? 131072 : 65536;
        }
        int i38 = i32 & 64;
        if (i38 != 0) {
            i34 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i34 |= c0691n2.h(function8) ? 1048576 : 524288;
        }
        int i39 = i32 & 128;
        if (i39 != 0) {
            i34 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i34 |= c0691n2.h(function9) ? 8388608 : 4194304;
        }
        int i40 = i32 & 256;
        if (i40 != 0) {
            i34 |= 100663296;
        } else if ((iV & 100663296) == 0) {
            i34 |= c0691n2.h(function10) ? 67108864 : 33554432;
        }
        int i41 = i32 & 512;
        int i42 = ClientDefaults.MAX_MSG_SIZE;
        if (i41 != 0) {
            i34 |= 805306368;
        } else if ((iV & 805306368) == 0) {
            i34 |= c0691n2.h(function11) ? 536870912 : 268435456;
        }
        int i43 = i32 & 1024;
        if (i43 != 0) {
            i13 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i13 = iV2 | (c0691n2.h(function12) ? 4 : 2);
        } else {
            i13 = iV2;
        }
        int i44 = i32 & 2048;
        if (i44 != 0) {
            i13 |= 48;
        } else if ((iV2 & 48) == 0) {
            i13 |= c0691n2.g(z17) ? 32 : 16;
        }
        int i45 = i13;
        int i46 = i32 & 4096;
        if (i46 != 0) {
            i14 = i46;
            i16 = i45 | 384;
            i15 = iV2;
        } else {
            i14 = i46;
            i15 = iV2;
            if ((i15 & 384) == 0) {
                int i47 = c0691n2.f(g12) ? 256 : 128;
                g12 = g12;
                i16 = i45 | i47;
            } else {
                i16 = i45;
            }
        }
        int i48 = i32 & 8192;
        if (i48 != 0) {
            i17 = i16 | 3072;
        } else {
            int i49 = i16;
            if ((i15 & 3072) == 0) {
                int i50 = c0691n2.f(wVar6) ? 2048 : 1024;
                wVar6 = wVar6;
                i17 = i49 | i50;
            } else {
                i17 = i49;
            }
        }
        int i51 = i32 & 16384;
        if (i51 != 0) {
            i18 = i17 | 24576;
            vVar = vVar5;
        } else {
            int i52 = i17;
            if ((i15 & 24576) == 0) {
                vVar = vVar5;
                i18 = i52 | (c0691n2.f(vVar) ? 16384 : 8192);
            } else {
                vVar = vVar5;
                i18 = i52;
            }
        }
        int i53 = i32 & 32768;
        if (i53 != 0) {
            i18 |= 196608;
            i19 = i15;
            z10 = z18;
        } else {
            int i54 = i15 & 196608;
            i19 = i15;
            z10 = z18;
            if (i54 == 0) {
                i18 |= c0691n2.g(z10) ? 131072 : 65536;
            }
        }
        if ((i19 & 1572864) == 0) {
            if ((i32 & DataUtil.SIZE_64K) == 0) {
                z11 = z10;
                i20 = i30;
                if (c0691n2.d(i20)) {
                    i29 = 1048576;
                }
                i18 |= i29;
            } else {
                z11 = z10;
                i20 = i30;
            }
            i29 = 524288;
            i18 |= i29;
        } else {
            z11 = z10;
            i20 = i30;
        }
        int i55 = i32 & 131072;
        if (i55 == 0) {
            if ((i19 & 12582912) == 0) {
                i21 = i31;
                i18 |= c0691n2.d(i21) ? 8388608 : 4194304;
            }
            i22 = i32 & 262144;
            if (i22 != 0) {
                if ((i19 & 100663296) == 0) {
                    mVar = mVar5;
                    i18 |= c0691n2.f(mVar) ? 67108864 : 33554432;
                }
                if ((i19 & 805306368) == 0) {
                    if ((i32 & 524288) == 0) {
                        mVar2 = mVar;
                        w = w10;
                        if (c0691n2.f(w)) {
                            i42 = 536870912;
                        }
                    } else {
                        mVar2 = mVar;
                        w = w10;
                    }
                    i18 |= i42;
                } else {
                    mVar2 = mVar;
                    w = w10;
                }
                if ((iV3 & 6) == 0) {
                    if ((i32 & 1048576) == 0) {
                        w3 = w;
                        c0624r3 = c0624r6;
                        if (!c0691n2.f(c0624r3)) {
                        }
                        i23 = iV3 | i33;
                    } else {
                        w3 = w;
                        c0624r3 = c0624r6;
                    }
                    i33 = 2;
                    i23 = iV3 | i33;
                } else {
                    w3 = w;
                    c0624r3 = c0624r6;
                    i23 = iV3;
                }
                c0624r4 = c0624r3;
                vVar2 = vVar;
                if ((i34 & 306783379) != 306783378 && (i18 & 306783379) == 306783378 && (i23 & 3) == 2 && c0691n2.z()) {
                    c0691n2.N();
                    androidx.compose.foundation.text.w wVar7 = wVar6;
                    c0691n = c0691n2;
                    wVar3 = wVar7;
                    g10 = g12;
                    function1 = function7;
                    wVar2 = wVar;
                    i27 = i20;
                    i28 = i21;
                    c0624r5 = c0624r4;
                    vVar4 = vVar2;
                    i26 = i32;
                    z12 = z17;
                    function3 = function12;
                    function2 = function11;
                    function4 = function10;
                    function5 = function9;
                    function6 = function8;
                    b10 = b11;
                    z13 = z16;
                    z14 = z15;
                    pVar2 = pVar3;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0 || c0691n2.y()) {
                        if (i35 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if (i11 != 0) {
                            z15 = true;
                        }
                        if (i12 != 0) {
                            z16 = false;
                        }
                        if ((i32 & 32) != 0) {
                            b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i34 &= -458753;
                        }
                        if (i38 != 0) {
                            function8 = null;
                        }
                        if (i39 != 0) {
                            function9 = null;
                        }
                        if (i40 != 0) {
                            function10 = null;
                        }
                        if (i41 != 0) {
                            function11 = null;
                        }
                        if (i43 != 0) {
                            function12 = null;
                        }
                        if (i44 != 0) {
                            z17 = false;
                        }
                        if (i14 != 0) {
                            g12 = androidx.compose.ui.text.input.F.f12295a;
                        }
                        if (i48 != 0) {
                            wVar6 = androidx.compose.foundation.text.w.f9500e;
                        }
                        if (i51 != 0) {
                            vVar3 = androidx.compose.foundation.text.v.f9494g;
                        } else {
                            vVar3 = vVar2;
                        }
                        if (i53 != 0) {
                            z11 = false;
                        }
                        if ((i32 & DataUtil.SIZE_64K) != 0) {
                            if (z11) {
                                i25 = 1;
                            } else {
                                i25 = Integer.MAX_VALUE;
                            }
                            i18 &= -3670017;
                            i20 = i25;
                        }
                        if (i55 != 0) {
                            i21 = 1;
                        }
                        if (i22 != 0) {
                            c0691n2.U(1663550460);
                            objJ = c0691n2.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n2);
                            }
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n2.q(false);
                        } else {
                            mVar3 = mVar2;
                        }
                        if ((i32 & 524288) != 0) {
                            C0574h2 c0574h2 = C0574h2.f10255a;
                            wF = C0574h2.f(c0691n2);
                            i18 &= -1879048193;
                        } else {
                            wF = w3;
                        }
                        if ((i32 & 1048576) != 0) {
                            C0574h2 c0574h3 = C0574h2.f10255a;
                            mVar4 = mVar3;
                            c0624r3C = C0574h2.c(c0691n2, 6);
                            i24 = i23 & (-15);
                        } else {
                            mVar4 = mVar3;
                            c0624r3C = c0624r4;
                            i24 = i23;
                        }
                        g3 = g12;
                    } else {
                        c0691n2.N();
                        if ((i32 & 32) != 0) {
                            i34 &= -458753;
                        }
                        if ((i32 & DataUtil.SIZE_64K) != 0) {
                            i18 &= -3670017;
                        }
                        if ((i32 & 524288) != 0) {
                            i18 &= -1879048193;
                        }
                        if ((i32 & 1048576) != 0) {
                            i23 &= -15;
                        }
                        i34 = i34;
                        i18 = i18;
                        z11 = z11;
                        wVar6 = wVar6;
                        pVar = pVar3;
                        i20 = i20;
                        c0624r3C = c0624r4;
                        vVar3 = vVar2;
                        z17 = z17;
                        i24 = i23;
                        g3 = g12;
                        wF = w3;
                        mVar4 = mVar2;
                        i21 = i21;
                    }
                    c0691n2.r();
                    int i56 = i34 & 2147483646;
                    int i57 = i18 << 6;
                    int i58 = (i57 & 896) | 54 | (i57 & 7168) | (i57 & 57344) | (i57 & 458752) | (i57 & 3670016) | (i57 & 29360128) | (i57 & 234881024) | (i57 & 1879048192);
                    int i59 = ((i18 >> 24) & 126) | ((i24 << 6) & 896);
                    Function2 function13 = function12;
                    function1 = function7;
                    wVar2 = wVar;
                    i26 = i32;
                    c0691n = c0691n2;
                    AbstractC0584j2.a(wVar2, function1, pVar, z15, z16, b11, function8, function9, function10, function11, null, null, function13, z17, g3, wVar6, vVar3, z11, i20, i21, mVar4, wF, c0624r3C, c0691n, i56, i58, i59, 0);
                    function2 = function11;
                    function3 = function13;
                    z12 = z17;
                    g10 = g3;
                    wVar3 = wVar6;
                    vVar4 = vVar3;
                    z11 = z11;
                    i27 = i20;
                    i28 = i21;
                    mVar2 = mVar4;
                    w3 = wF;
                    c0624r5 = c0624r3C;
                    function4 = function10;
                    function5 = function9;
                    function6 = function8;
                    b10 = b11;
                    z13 = z16;
                    z14 = z15;
                    pVar2 = pVar;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new OutlinedTextFieldKt$OutlinedTextField$10(wVar2, function1, pVar2, z14, z13, b10, function6, function5, function4, function2, function3, z12, g10, wVar3, vVar4, z11, i27, i28, mVar2, w3, c0624r5, iV, i19, iV3, i26);
                }
            }
            i18 |= 100663296;
            mVar = mVar5;
            if ((i19 & 805306368) == 0) {
                if ((i32 & 524288) == 0) {
                    mVar2 = mVar;
                    w = w10;
                    if (c0691n2.f(w)) {
                        i42 = 536870912;
                    }
                } else {
                    mVar2 = mVar;
                    w = w10;
                }
                i18 |= i42;
            } else {
                mVar2 = mVar;
                w = w10;
            }
            if ((iV3 & 6) == 0) {
                if ((i32 & 1048576) == 0) {
                    w3 = w;
                    c0624r3 = c0624r6;
                    if (!c0691n2.f(c0624r3)) {
                    }
                    i23 = iV3 | i33;
                } else {
                    w3 = w;
                    c0624r3 = c0624r6;
                }
                i33 = 2;
                i23 = iV3 | i33;
            } else {
                w3 = w;
                c0624r3 = c0624r6;
                i23 = iV3;
            }
            c0624r4 = c0624r3;
            vVar2 = vVar;
            if ((i34 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h4 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h5 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                } else {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h6 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h7 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                }
                c0691n2.r();
                int i510 = i34 & 2147483646;
                int i511 = i18 << 6;
                int i512 = (i511 & 896) | 54 | (i511 & 7168) | (i511 & 57344) | (i511 & 458752) | (i511 & 3670016) | (i511 & 29360128) | (i511 & 234881024) | (i511 & 1879048192);
                int i513 = ((i18 >> 24) & 126) | ((i24 << 6) & 896);
                Function2 function14 = function12;
                function1 = function7;
                wVar2 = wVar;
                i26 = i32;
                c0691n = c0691n2;
                AbstractC0584j2.a(wVar2, function1, pVar, z15, z16, b11, function8, function9, function10, function11, null, null, function14, z17, g3, wVar6, vVar3, z11, i20, i21, mVar4, wF, c0624r3C, c0691n, i510, i512, i513, 0);
                function2 = function11;
                function3 = function14;
                z12 = z17;
                g10 = g3;
                wVar3 = wVar6;
                vVar4 = vVar3;
                z11 = z11;
                i27 = i20;
                i28 = i21;
                mVar2 = mVar4;
                w3 = wF;
                c0624r5 = c0624r3C;
                function4 = function10;
                function5 = function9;
                function6 = function8;
                b10 = b11;
                z13 = z16;
                z14 = z15;
                pVar2 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h8 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h9 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                } else {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h10 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h11 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                }
                c0691n2.r();
                int i514 = i34 & 2147483646;
                int i515 = i18 << 6;
                int i516 = (i515 & 896) | 54 | (i515 & 7168) | (i515 & 57344) | (i515 & 458752) | (i515 & 3670016) | (i515 & 29360128) | (i515 & 234881024) | (i515 & 1879048192);
                int i517 = ((i18 >> 24) & 126) | ((i24 << 6) & 896);
                Function2 function15 = function12;
                function1 = function7;
                wVar2 = wVar;
                i26 = i32;
                c0691n = c0691n2;
                AbstractC0584j2.a(wVar2, function1, pVar, z15, z16, b11, function8, function9, function10, function11, null, null, function15, z17, g3, wVar6, vVar3, z11, i20, i21, mVar4, wF, c0624r3C, c0691n, i514, i516, i517, 0);
                function2 = function11;
                function3 = function15;
                z12 = z17;
                g10 = g3;
                wVar3 = wVar6;
                vVar4 = vVar3;
                z11 = z11;
                i27 = i20;
                i28 = i21;
                mVar2 = mVar4;
                w3 = wF;
                c0624r5 = c0624r3C;
                function4 = function10;
                function5 = function9;
                function6 = function8;
                b10 = b11;
                z13 = z16;
                z14 = z15;
                pVar2 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new OutlinedTextFieldKt$OutlinedTextField$10(wVar2, function1, pVar2, z14, z13, b10, function6, function5, function4, function2, function3, z12, g10, wVar3, vVar4, z11, i27, i28, mVar2, w3, c0624r5, iV, i19, iV3, i26);
            }
        }
        i18 |= 12582912;
        i21 = i31;
        i22 = i32 & 262144;
        if (i22 != 0) {
            if ((i19 & 100663296) == 0) {
                mVar = mVar5;
                i18 |= c0691n2.f(mVar) ? 67108864 : 33554432;
            }
            if ((i19 & 805306368) == 0) {
                if ((i32 & 524288) == 0) {
                    mVar2 = mVar;
                    w = w10;
                    if (c0691n2.f(w)) {
                        i42 = 536870912;
                    }
                } else {
                    mVar2 = mVar;
                    w = w10;
                }
                i18 |= i42;
            } else {
                mVar2 = mVar;
                w = w10;
            }
            if ((iV3 & 6) == 0) {
                if ((i32 & 1048576) == 0) {
                    w3 = w;
                    c0624r3 = c0624r6;
                    if (!c0691n2.f(c0624r3)) {
                    }
                    i23 = iV3 | i33;
                } else {
                    w3 = w;
                    c0624r3 = c0624r6;
                }
                i33 = 2;
                i23 = iV3 | i33;
            } else {
                w3 = w;
                c0624r3 = c0624r6;
                i23 = iV3;
            }
            c0624r4 = c0624r3;
            vVar2 = vVar;
            if ((i34 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h12 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h13 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                } else {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h14 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h15 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                }
                c0691n2.r();
                int i518 = i34 & 2147483646;
                int i519 = i18 << 6;
                int i5110 = (i519 & 896) | 54 | (i519 & 7168) | (i519 & 57344) | (i519 & 458752) | (i519 & 3670016) | (i519 & 29360128) | (i519 & 234881024) | (i519 & 1879048192);
                int i5111 = ((i18 >> 24) & 126) | ((i24 << 6) & 896);
                Function2 function16 = function12;
                function1 = function7;
                wVar2 = wVar;
                i26 = i32;
                c0691n = c0691n2;
                AbstractC0584j2.a(wVar2, function1, pVar, z15, z16, b11, function8, function9, function10, function11, null, null, function16, z17, g3, wVar6, vVar3, z11, i20, i21, mVar4, wF, c0624r3C, c0691n, i518, i5110, i5111, 0);
                function2 = function11;
                function3 = function16;
                z12 = z17;
                g10 = g3;
                wVar3 = wVar6;
                vVar4 = vVar3;
                z11 = z11;
                i27 = i20;
                i28 = i21;
                mVar2 = mVar4;
                w3 = wF;
                c0624r5 = c0624r3C;
                function4 = function10;
                function5 = function9;
                function6 = function8;
                b10 = b11;
                z13 = z16;
                z14 = z15;
                pVar2 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h16 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h17 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                } else {
                    if (i35 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if (i11 != 0) {
                        z15 = true;
                    }
                    if (i12 != 0) {
                        z16 = false;
                    }
                    if ((i32 & 32) != 0) {
                        b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i34 &= -458753;
                    }
                    if (i38 != 0) {
                        function8 = null;
                    }
                    if (i39 != 0) {
                        function9 = null;
                    }
                    if (i40 != 0) {
                        function10 = null;
                    }
                    if (i41 != 0) {
                        function11 = null;
                    }
                    if (i43 != 0) {
                        function12 = null;
                    }
                    if (i44 != 0) {
                        z17 = false;
                    }
                    if (i14 != 0) {
                        g12 = androidx.compose.ui.text.input.F.f12295a;
                    }
                    if (i48 != 0) {
                        wVar6 = androidx.compose.foundation.text.w.f9500e;
                    }
                    if (i51 != 0) {
                        vVar3 = androidx.compose.foundation.text.v.f9494g;
                    } else {
                        vVar3 = vVar2;
                    }
                    if (i53 != 0) {
                        z11 = false;
                    }
                    if ((i32 & DataUtil.SIZE_64K) != 0) {
                        if (z11) {
                            i25 = 1;
                        } else {
                            i25 = Integer.MAX_VALUE;
                        }
                        i18 &= -3670017;
                        i20 = i25;
                    }
                    if (i55 != 0) {
                        i21 = 1;
                    }
                    if (i22 != 0) {
                        c0691n2.U(1663550460);
                        objJ = c0691n2.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n2);
                        }
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n2.q(false);
                    } else {
                        mVar3 = mVar2;
                    }
                    if ((i32 & 524288) != 0) {
                        C0574h2 c0574h18 = C0574h2.f10255a;
                        wF = C0574h2.f(c0691n2);
                        i18 &= -1879048193;
                    } else {
                        wF = w3;
                    }
                    if ((i32 & 1048576) != 0) {
                        C0574h2 c0574h19 = C0574h2.f10255a;
                        mVar4 = mVar3;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i24 = i23 & (-15);
                    } else {
                        mVar4 = mVar3;
                        c0624r3C = c0624r4;
                        i24 = i23;
                    }
                    g3 = g12;
                }
                c0691n2.r();
                int i5112 = i34 & 2147483646;
                int i5113 = i18 << 6;
                int i5114 = (i5113 & 896) | 54 | (i5113 & 7168) | (i5113 & 57344) | (i5113 & 458752) | (i5113 & 3670016) | (i5113 & 29360128) | (i5113 & 234881024) | (i5113 & 1879048192);
                int i5115 = ((i18 >> 24) & 126) | ((i24 << 6) & 896);
                Function2 function17 = function12;
                function1 = function7;
                wVar2 = wVar;
                i26 = i32;
                c0691n = c0691n2;
                AbstractC0584j2.a(wVar2, function1, pVar, z15, z16, b11, function8, function9, function10, function11, null, null, function17, z17, g3, wVar6, vVar3, z11, i20, i21, mVar4, wF, c0624r3C, c0691n, i5112, i5114, i5115, 0);
                function2 = function11;
                function3 = function17;
                z12 = z17;
                g10 = g3;
                wVar3 = wVar6;
                vVar4 = vVar3;
                z11 = z11;
                i27 = i20;
                i28 = i21;
                mVar2 = mVar4;
                w3 = wF;
                c0624r5 = c0624r3C;
                function4 = function10;
                function5 = function9;
                function6 = function8;
                b10 = b11;
                z13 = z16;
                z14 = z15;
                pVar2 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new OutlinedTextFieldKt$OutlinedTextField$10(wVar2, function1, pVar2, z14, z13, b10, function6, function5, function4, function2, function3, z12, g10, wVar3, vVar4, z11, i27, i28, mVar2, w3, c0624r5, iV, i19, iV3, i26);
            }
        }
        i18 |= 100663296;
        mVar = mVar5;
        if ((i19 & 805306368) == 0) {
            if ((i32 & 524288) == 0) {
                mVar2 = mVar;
                w = w10;
                if (c0691n2.f(w)) {
                    i42 = 536870912;
                }
            } else {
                mVar2 = mVar;
                w = w10;
            }
            i18 |= i42;
        } else {
            mVar2 = mVar;
            w = w10;
        }
        if ((iV3 & 6) == 0) {
            if ((i32 & 1048576) == 0) {
                w3 = w;
                c0624r3 = c0624r6;
                if (!c0691n2.f(c0624r3)) {
                }
                i23 = iV3 | i33;
            } else {
                w3 = w;
                c0624r3 = c0624r6;
            }
            i33 = 2;
            i23 = iV3 | i33;
        } else {
            w3 = w;
            c0624r3 = c0624r6;
            i23 = iV3;
        }
        c0624r4 = c0624r3;
        vVar2 = vVar;
        if ((i34 & 306783379) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i35 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z15 = true;
                }
                if (i12 != 0) {
                    z16 = false;
                }
                if ((i32 & 32) != 0) {
                    b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i34 &= -458753;
                }
                if (i38 != 0) {
                    function8 = null;
                }
                if (i39 != 0) {
                    function9 = null;
                }
                if (i40 != 0) {
                    function10 = null;
                }
                if (i41 != 0) {
                    function11 = null;
                }
                if (i43 != 0) {
                    function12 = null;
                }
                if (i44 != 0) {
                    z17 = false;
                }
                if (i14 != 0) {
                    g12 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i48 != 0) {
                    wVar6 = androidx.compose.foundation.text.w.f9500e;
                }
                if (i51 != 0) {
                    vVar3 = androidx.compose.foundation.text.v.f9494g;
                } else {
                    vVar3 = vVar2;
                }
                if (i53 != 0) {
                    z11 = false;
                }
                if ((i32 & DataUtil.SIZE_64K) != 0) {
                    if (z11) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i18 &= -3670017;
                    i20 = i25;
                }
                if (i55 != 0) {
                    i21 = 1;
                }
                if (i22 != 0) {
                    c0691n2.U(1663550460);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                } else {
                    mVar3 = mVar2;
                }
                if ((i32 & 524288) != 0) {
                    C0574h2 c0574h110 = C0574h2.f10255a;
                    wF = C0574h2.f(c0691n2);
                    i18 &= -1879048193;
                } else {
                    wF = w3;
                }
                if ((i32 & 1048576) != 0) {
                    C0574h2 c0574h111 = C0574h2.f10255a;
                    mVar4 = mVar3;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i24 = i23 & (-15);
                } else {
                    mVar4 = mVar3;
                    c0624r3C = c0624r4;
                    i24 = i23;
                }
                g3 = g12;
            } else {
                if (i35 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z15 = true;
                }
                if (i12 != 0) {
                    z16 = false;
                }
                if ((i32 & 32) != 0) {
                    b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i34 &= -458753;
                }
                if (i38 != 0) {
                    function8 = null;
                }
                if (i39 != 0) {
                    function9 = null;
                }
                if (i40 != 0) {
                    function10 = null;
                }
                if (i41 != 0) {
                    function11 = null;
                }
                if (i43 != 0) {
                    function12 = null;
                }
                if (i44 != 0) {
                    z17 = false;
                }
                if (i14 != 0) {
                    g12 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i48 != 0) {
                    wVar6 = androidx.compose.foundation.text.w.f9500e;
                }
                if (i51 != 0) {
                    vVar3 = androidx.compose.foundation.text.v.f9494g;
                } else {
                    vVar3 = vVar2;
                }
                if (i53 != 0) {
                    z11 = false;
                }
                if ((i32 & DataUtil.SIZE_64K) != 0) {
                    if (z11) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i18 &= -3670017;
                    i20 = i25;
                }
                if (i55 != 0) {
                    i21 = 1;
                }
                if (i22 != 0) {
                    c0691n2.U(1663550460);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                } else {
                    mVar3 = mVar2;
                }
                if ((i32 & 524288) != 0) {
                    C0574h2 c0574h112 = C0574h2.f10255a;
                    wF = C0574h2.f(c0691n2);
                    i18 &= -1879048193;
                } else {
                    wF = w3;
                }
                if ((i32 & 1048576) != 0) {
                    C0574h2 c0574h113 = C0574h2.f10255a;
                    mVar4 = mVar3;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i24 = i23 & (-15);
                } else {
                    mVar4 = mVar3;
                    c0624r3C = c0624r4;
                    i24 = i23;
                }
                g3 = g12;
            }
            c0691n2.r();
            int i5116 = i34 & 2147483646;
            int i5117 = i18 << 6;
            int i5118 = (i5117 & 896) | 54 | (i5117 & 7168) | (i5117 & 57344) | (i5117 & 458752) | (i5117 & 3670016) | (i5117 & 29360128) | (i5117 & 234881024) | (i5117 & 1879048192);
            int i5119 = ((i18 >> 24) & 126) | ((i24 << 6) & 896);
            Function2 function18 = function12;
            function1 = function7;
            wVar2 = wVar;
            i26 = i32;
            c0691n = c0691n2;
            AbstractC0584j2.a(wVar2, function1, pVar, z15, z16, b11, function8, function9, function10, function11, null, null, function18, z17, g3, wVar6, vVar3, z11, i20, i21, mVar4, wF, c0624r3C, c0691n, i5116, i5118, i5119, 0);
            function2 = function11;
            function3 = function18;
            z12 = z17;
            g10 = g3;
            wVar3 = wVar6;
            vVar4 = vVar3;
            z11 = z11;
            i27 = i20;
            i28 = i21;
            mVar2 = mVar4;
            w3 = wF;
            c0624r5 = c0624r3C;
            function4 = function10;
            function5 = function9;
            function6 = function8;
            b10 = b11;
            z13 = z16;
            z14 = z15;
            pVar2 = pVar;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i35 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z15 = true;
                }
                if (i12 != 0) {
                    z16 = false;
                }
                if ((i32 & 32) != 0) {
                    b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i34 &= -458753;
                }
                if (i38 != 0) {
                    function8 = null;
                }
                if (i39 != 0) {
                    function9 = null;
                }
                if (i40 != 0) {
                    function10 = null;
                }
                if (i41 != 0) {
                    function11 = null;
                }
                if (i43 != 0) {
                    function12 = null;
                }
                if (i44 != 0) {
                    z17 = false;
                }
                if (i14 != 0) {
                    g12 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i48 != 0) {
                    wVar6 = androidx.compose.foundation.text.w.f9500e;
                }
                if (i51 != 0) {
                    vVar3 = androidx.compose.foundation.text.v.f9494g;
                } else {
                    vVar3 = vVar2;
                }
                if (i53 != 0) {
                    z11 = false;
                }
                if ((i32 & DataUtil.SIZE_64K) != 0) {
                    if (z11) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i18 &= -3670017;
                    i20 = i25;
                }
                if (i55 != 0) {
                    i21 = 1;
                }
                if (i22 != 0) {
                    c0691n2.U(1663550460);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                } else {
                    mVar3 = mVar2;
                }
                if ((i32 & 524288) != 0) {
                    C0574h2 c0574h114 = C0574h2.f10255a;
                    wF = C0574h2.f(c0691n2);
                    i18 &= -1879048193;
                } else {
                    wF = w3;
                }
                if ((i32 & 1048576) != 0) {
                    C0574h2 c0574h115 = C0574h2.f10255a;
                    mVar4 = mVar3;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i24 = i23 & (-15);
                } else {
                    mVar4 = mVar3;
                    c0624r3C = c0624r4;
                    i24 = i23;
                }
                g3 = g12;
            } else {
                if (i35 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if (i11 != 0) {
                    z15 = true;
                }
                if (i12 != 0) {
                    z16 = false;
                }
                if ((i32 & 32) != 0) {
                    b11 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i34 &= -458753;
                }
                if (i38 != 0) {
                    function8 = null;
                }
                if (i39 != 0) {
                    function9 = null;
                }
                if (i40 != 0) {
                    function10 = null;
                }
                if (i41 != 0) {
                    function11 = null;
                }
                if (i43 != 0) {
                    function12 = null;
                }
                if (i44 != 0) {
                    z17 = false;
                }
                if (i14 != 0) {
                    g12 = androidx.compose.ui.text.input.F.f12295a;
                }
                if (i48 != 0) {
                    wVar6 = androidx.compose.foundation.text.w.f9500e;
                }
                if (i51 != 0) {
                    vVar3 = androidx.compose.foundation.text.v.f9494g;
                } else {
                    vVar3 = vVar2;
                }
                if (i53 != 0) {
                    z11 = false;
                }
                if ((i32 & DataUtil.SIZE_64K) != 0) {
                    if (z11) {
                        i25 = 1;
                    } else {
                        i25 = Integer.MAX_VALUE;
                    }
                    i18 &= -3670017;
                    i20 = i25;
                }
                if (i55 != 0) {
                    i21 = 1;
                }
                if (i22 != 0) {
                    c0691n2.U(1663550460);
                    objJ = c0691n2.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n2);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n2.q(false);
                } else {
                    mVar3 = mVar2;
                }
                if ((i32 & 524288) != 0) {
                    C0574h2 c0574h116 = C0574h2.f10255a;
                    wF = C0574h2.f(c0691n2);
                    i18 &= -1879048193;
                } else {
                    wF = w3;
                }
                if ((i32 & 1048576) != 0) {
                    C0574h2 c0574h117 = C0574h2.f10255a;
                    mVar4 = mVar3;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i24 = i23 & (-15);
                } else {
                    mVar4 = mVar3;
                    c0624r3C = c0624r4;
                    i24 = i23;
                }
                g3 = g12;
            }
            c0691n2.r();
            int i51110 = i34 & 2147483646;
            int i51111 = i18 << 6;
            int i51112 = (i51111 & 896) | 54 | (i51111 & 7168) | (i51111 & 57344) | (i51111 & 458752) | (i51111 & 3670016) | (i51111 & 29360128) | (i51111 & 234881024) | (i51111 & 1879048192);
            int i51113 = ((i18 >> 24) & 126) | ((i24 << 6) & 896);
            Function2 function19 = function12;
            function1 = function7;
            wVar2 = wVar;
            i26 = i32;
            c0691n = c0691n2;
            AbstractC0584j2.a(wVar2, function1, pVar, z15, z16, b11, function8, function9, function10, function11, null, null, function19, z17, g3, wVar6, vVar3, z11, i20, i21, mVar4, wF, c0624r3C, c0691n, i51110, i51112, i51113, 0);
            function2 = function11;
            function3 = function19;
            z12 = z17;
            g10 = g3;
            wVar3 = wVar6;
            vVar4 = vVar3;
            z11 = z11;
            i27 = i20;
            i28 = i21;
            mVar2 = mVar4;
            w3 = wF;
            c0624r5 = c0624r3C;
            function4 = function10;
            function5 = function9;
            function6 = function8;
            b10 = b11;
            z13 = z16;
            z14 = z15;
            pVar2 = pVar;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new OutlinedTextFieldKt$OutlinedTextField$10(wVar2, function1, pVar2, z14, z13, b10, function6, function5, function4, function2, function3, z12, g10, wVar3, vVar4, z11, i27, i28, mVar2, w3, c0624r5, iV, i19, iV3, i26);
        }
    }
}
