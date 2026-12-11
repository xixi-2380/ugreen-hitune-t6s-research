package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TextKt$Text$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ androidx.compose.ui.text.font.k $fontFamily;
    final /* synthetic */ long $fontSize;
    final /* synthetic */ androidx.compose.ui.text.font.p $fontStyle;
    final /* synthetic */ androidx.compose.ui.text.font.s $fontWeight;
    final /* synthetic */ long $letterSpacing;
    final /* synthetic */ long $lineHeight;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ String $text;
    final /* synthetic */ androidx.compose.ui.text.style.h $textAlign;
    final /* synthetic */ androidx.compose.ui.text.style.i $textDecoration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextKt$Text$3(String str, androidx.compose.ui.p pVar, long j, long j2, androidx.compose.ui.text.font.p pVar2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.k kVar, long j3, androidx.compose.ui.text.style.i iVar, androidx.compose.ui.text.style.h hVar, long j9, int i3, boolean z10, int i10, Function1 function1, androidx.compose.ui.text.B b10, int i11, int i12, int i13) {
        super(2);
        this.$text = str;
        this.$modifier = pVar;
        this.$color = j;
        this.$fontSize = j2;
        this.$fontStyle = pVar2;
        this.$fontWeight = sVar;
        this.$fontFamily = kVar;
        this.$letterSpacing = j3;
        this.$textDecoration = iVar;
        this.$textAlign = hVar;
        this.$lineHeight = j9;
        this.$overflow = i3;
        this.$softWrap = z10;
        this.$maxLines = i10;
        this.$onTextLayout = function1;
        this.$style = b10;
        this.$$changed = i11;
        this.$$changed1 = i12;
        this.$$default = i13;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0186  */
    /* JADX WARN: Code duplicated, block: B:106:0x018c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0196  */
    /* JADX WARN: Code duplicated, block: B:110:0x019b  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:125:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:140:0x0205  */
    /* JADX WARN: Code duplicated, block: B:144:0x020f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0218  */
    /* JADX WARN: Code duplicated, block: B:147:0x021e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0226  */
    /* JADX WARN: Code duplicated, block: B:151:0x022b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0236  */
    /* JADX WARN: Code duplicated, block: B:156:0x023e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0249  */
    /* JADX WARN: Code duplicated, block: B:163:0x025b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0290  */
    /* JADX WARN: Code duplicated, block: B:171:0x029a  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:182:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:187:0x02da  */
    /* JADX WARN: Code duplicated, block: B:189:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:198:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:202:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:204:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:206:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:208:0x0300  */
    /* JADX WARN: Code duplicated, block: B:209:0x0303  */
    /* JADX WARN: Code duplicated, block: B:212:0x0309  */
    /* JADX WARN: Code duplicated, block: B:214:0x032f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0392  */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        String str;
        int i11;
        int i12;
        androidx.compose.ui.text.style.h hVar;
        androidx.compose.ui.text.style.h hVar2;
        int i13;
        int i14;
        long j;
        int i15;
        long j2;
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
        Function1 function1;
        int i28;
        androidx.compose.ui.text.B b10;
        androidx.compose.ui.text.B b11;
        Function1 function2;
        long j3;
        Function1 function3;
        androidx.compose.ui.text.B b12;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.text.style.h hVar3;
        int i29;
        int i30;
        Function1 function4;
        long j9;
        int i31;
        String str2;
        int i32;
        C0691n c0691n;
        int i33;
        int i34;
        long j10;
        androidx.compose.ui.text.style.h hVar4;
        androidx.compose.ui.text.style.i iVar;
        long j11;
        androidx.compose.ui.text.font.k kVar;
        androidx.compose.ui.text.font.s sVar;
        androidx.compose.ui.text.font.p pVar2;
        long j12;
        long j13;
        androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        String str3 = this.$text;
        androidx.compose.ui.p pVar4 = this.$modifier;
        long j14 = this.$color;
        long j15 = this.$fontSize;
        androidx.compose.ui.text.font.p pVar5 = this.$fontStyle;
        androidx.compose.ui.text.font.s sVar2 = this.$fontWeight;
        androidx.compose.ui.text.font.k kVar2 = this.$fontFamily;
        long j16 = this.$letterSpacing;
        androidx.compose.ui.text.style.i iVar2 = this.$textDecoration;
        androidx.compose.ui.text.style.h hVar5 = this.$textAlign;
        long j17 = this.$lineHeight;
        int i35 = this.$overflow;
        boolean z10 = this.$softWrap;
        int i36 = this.$maxLines;
        Function1 function5 = this.$onTextLayout;
        androidx.compose.ui.text.B b13 = this.$style;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i37 = this.$$default;
        androidx.compose.runtime.H h10 = z3.f10598a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1968784669);
        if ((i37 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(str3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i38 = i37 & 2;
        if (i38 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar4) ? 32 : 16;
        }
        int i39 = i37 & 4;
        if (i39 != 0) {
            i10 |= 384;
            str = str3;
        } else {
            str = str3;
            if ((iV & 384) == 0) {
                i10 |= c0691n2.e(j14) ? 256 : 128;
            }
        }
        int i40 = i37 & 8;
        if (i40 != 0) {
            i10 |= 3072;
            i11 = i40;
        } else {
            i11 = i40;
            if ((iV & 3072) == 0) {
                i10 |= c0691n2.e(j15) ? 2048 : 1024;
            }
        }
        int i41 = i37 & 16;
        if (i41 != 0) {
            i10 |= 24576;
            i12 = i41;
        } else {
            i12 = i41;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.f(pVar5) ? 16384 : 8192;
            }
        }
        int i42 = i37 & 32;
        int i43 = DataUtil.SIZE_64K;
        if (i42 != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.f(sVar2) ? 131072 : 65536;
        }
        int i44 = i37 & 64;
        int i45 = 1572864;
        if (i44 != 0) {
            i10 |= i45;
        } else if ((iV & 1572864) == 0) {
            i45 = c0691n2.f(kVar2) ? 1048576 : 524288;
            i10 |= i45;
        }
        int i46 = i37 & 128;
        int i47 = 12582912;
        if (i46 != 0) {
            i10 |= i47;
        } else if ((iV & 12582912) == 0) {
            i47 = c0691n2.e(j16) ? 8388608 : 4194304;
            i10 |= i47;
        }
        int i48 = i37 & 256;
        int i49 = 100663296;
        if (i48 != 0) {
            i10 |= i49;
        } else if ((iV & 100663296) == 0) {
            i49 = c0691n2.f(iVar2) ? 67108864 : 33554432;
            i10 |= i49;
        }
        int i50 = i37 & 512;
        if (i50 == 0) {
            if ((iV & 805306368) == 0) {
                hVar = hVar5;
                i10 |= c0691n2.f(hVar) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            }
            hVar2 = hVar;
            i13 = i37 & 1024;
            if (i13 != 0) {
                i15 = iV2 | 6;
                i14 = i13;
                j = j17;
            } else {
                i14 = i13;
                if ((iV2 & 6) == 0) {
                    j = j17;
                    i15 = iV2 | (c0691n2.e(j) ? 4 : 2);
                } else {
                    j = j17;
                    i15 = iV2;
                }
            }
            j2 = j;
            i16 = i37 & 2048;
            if (i16 != 0) {
                if ((iV2 & 48) == 0) {
                    i17 = i35;
                    i15 |= c0691n2.d(i17) ? 32 : 16;
                }
                i18 = i15;
                i19 = i17;
                i20 = i37 & 4096;
                if (i20 != 0) {
                    i21 = i20;
                    i23 = i18 | 384;
                    i22 = iV2;
                } else {
                    i21 = i20;
                    i22 = iV2;
                    if ((i22 & 384) == 0) {
                        int i51 = c0691n2.g(z10) ? 256 : 128;
                        z10 = z10;
                        i23 = i18 | i51;
                    } else {
                        i23 = i18;
                    }
                }
                i24 = i37 & 8192;
                if (i24 != 0) {
                    if ((i22 & 3072) == 0) {
                        i25 = i36;
                        i23 |= c0691n2.d(i25) ? 2048 : 1024;
                    }
                    i26 = i37 & 16384;
                    if (i26 != 0) {
                        i28 = i23 | 24576;
                        function1 = function5;
                    } else {
                        i27 = i23;
                        if ((i22 & 24576) == 0) {
                            function1 = function5;
                            i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
                        } else {
                            function1 = function5;
                            i28 = i27;
                        }
                    }
                    if ((i22 & 196608) == 0) {
                        b10 = b13;
                        if ((i37 & 32768) == 0 && c0691n2.f(b10)) {
                            i43 = 131072;
                        }
                        i28 |= i43;
                    } else {
                        b10 = b13;
                    }
                    b11 = b10;
                    function2 = function1;
                    if ((i10 & 306783379) != 306783378 && (i28 & 74899) == 74898 && c0691n2.z()) {
                        c0691n2.N();
                        c0691n = c0691n2;
                        i33 = i25;
                        iVar = iVar2;
                        i31 = i37;
                        i32 = iV;
                        j10 = j2;
                        function4 = function2;
                        hVar4 = hVar2;
                        i34 = i19;
                        b12 = b11;
                        str2 = str;
                        pVar3 = pVar4;
                        j11 = j16;
                        kVar = kVar2;
                        sVar = sVar2;
                        pVar2 = pVar5;
                        j12 = j15;
                        j13 = j14;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0 || c0691n2.y()) {
                            if (i38 != 0) {
                                pVar4 = androidx.compose.ui.m.f11532a;
                            }
                            if (i39 != 0) {
                                j3 = C0737u.f11263f;
                            } else {
                                j3 = j14;
                            }
                            if (i11 != 0) {
                                j15 = T.m.c;
                            }
                            if (i12 != 0) {
                                pVar5 = null;
                            }
                            if (i42 != 0) {
                                sVar2 = null;
                            }
                            if (i44 != 0) {
                                kVar2 = null;
                            }
                            if (i46 != 0) {
                                j16 = T.m.c;
                            }
                            if (i48 != 0) {
                                iVar2 = null;
                            }
                            androidx.compose.ui.text.style.h hVar6 = i50 == 0 ? hVar2 : null;
                            if (i14 != 0) {
                                j2 = T.m.c;
                            }
                            if (i16 != 0) {
                                i19 = 1;
                            }
                            if (i21 != 0) {
                                z10 = true;
                            }
                            if (i24 != 0) {
                                i25 = Integer.MAX_VALUE;
                            }
                            if (i26 != 0) {
                                function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            } else {
                                function3 = function2;
                            }
                            if ((i37 & 32768) != 0) {
                                i28 &= -458753;
                                b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            } else {
                                b12 = b11;
                            }
                            pVar = pVar4;
                            hVar3 = hVar6;
                            i29 = i25;
                            i30 = i28;
                            function4 = function3;
                            j9 = j3;
                        } else {
                            c0691n2.N();
                            if ((i37 & 32768) != 0) {
                                i28 &= -458753;
                            }
                            i10 = i10;
                            iV = iV;
                            i30 = i28;
                            function4 = function2;
                            hVar3 = hVar2;
                            b12 = b11;
                            pVar = pVar4;
                            i37 = i37;
                            j2 = j2;
                            z10 = z10;
                            i19 = i19;
                            i29 = i25;
                            j9 = j14;
                        }
                        c0691n2.r();
                        int i52 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                        int i53 = i30 << 3;
                        int i54 = i52 | (i53 & 458752) | (i53 & 3670016);
                        i31 = i37;
                        str2 = str;
                        i32 = iV;
                        c0691n = c0691n2;
                        z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i54, 0);
                        i33 = i29;
                        z10 = z10;
                        i34 = i19;
                        j10 = j2;
                        hVar4 = hVar3;
                        iVar = iVar2;
                        j11 = j16;
                        kVar = kVar2;
                        sVar = sVar2;
                        pVar2 = pVar5;
                        j12 = j15;
                        j13 = j9;
                        pVar3 = pVar;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
                    }
                }
                i23 |= 3072;
                i25 = i36;
                i26 = i37 & 16384;
                if (i26 != 0) {
                    i28 = i23 | 24576;
                    function1 = function5;
                } else {
                    i27 = i23;
                    if ((i22 & 24576) == 0) {
                        function1 = function5;
                        i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
                    } else {
                        function1 = function5;
                        i28 = i27;
                    }
                }
                if ((i22 & 196608) == 0) {
                    b10 = b13;
                    if ((i37 & 32768) == 0) {
                        i43 = 131072;
                    }
                    i28 |= i43;
                } else {
                    b10 = b13;
                }
                b11 = b10;
                function2 = function1;
                if ((i10 & 306783379) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    } else {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    }
                    c0691n2.r();
                    int i55 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                    int i56 = i30 << 3;
                    int i57 = i55 | (i56 & 458752) | (i56 & 3670016);
                    i31 = i37;
                    str2 = str;
                    i32 = iV;
                    c0691n = c0691n2;
                    z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i57, 0);
                    i33 = i29;
                    z10 = z10;
                    i34 = i19;
                    j10 = j2;
                    hVar4 = hVar3;
                    iVar = iVar2;
                    j11 = j16;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j12 = j15;
                    j13 = j9;
                    pVar3 = pVar;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    } else {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    }
                    c0691n2.r();
                    int i58 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                    int i59 = i30 << 3;
                    int i510 = i58 | (i59 & 458752) | (i59 & 3670016);
                    i31 = i37;
                    str2 = str;
                    i32 = iV;
                    c0691n = c0691n2;
                    z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i510, 0);
                    i33 = i29;
                    z10 = z10;
                    i34 = i19;
                    j10 = j2;
                    hVar4 = hVar3;
                    iVar = iVar2;
                    j11 = j16;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j12 = j15;
                    j13 = j9;
                    pVar3 = pVar;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
                }
            }
            i15 |= 48;
            i17 = i35;
            i18 = i15;
            i19 = i17;
            i20 = i37 & 4096;
            if (i20 != 0) {
                i21 = i20;
                i23 = i18 | 384;
                i22 = iV2;
            } else {
                i21 = i20;
                i22 = iV2;
                if ((i22 & 384) == 0) {
                    if (c0691n2.g(z10)) {
                    }
                    z10 = z10;
                    i23 = i18 | i51;
                } else {
                    i23 = i18;
                }
            }
            i24 = i37 & 8192;
            if (i24 != 0) {
                if ((i22 & 3072) == 0) {
                    i25 = i36;
                    i23 |= c0691n2.d(i25) ? 2048 : 1024;
                }
                i26 = i37 & 16384;
                if (i26 != 0) {
                    i28 = i23 | 24576;
                    function1 = function5;
                } else {
                    i27 = i23;
                    if ((i22 & 24576) == 0) {
                        function1 = function5;
                        i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
                    } else {
                        function1 = function5;
                        i28 = i27;
                    }
                }
                if ((i22 & 196608) == 0) {
                    b10 = b13;
                    if ((i37 & 32768) == 0) {
                        i43 = 131072;
                    }
                    i28 |= i43;
                } else {
                    b10 = b13;
                }
                b11 = b10;
                function2 = function1;
                if ((i10 & 306783379) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    } else {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    }
                    c0691n2.r();
                    int i511 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                    int i512 = i30 << 3;
                    int i513 = i511 | (i512 & 458752) | (i512 & 3670016);
                    i31 = i37;
                    str2 = str;
                    i32 = iV;
                    c0691n = c0691n2;
                    z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i513, 0);
                    i33 = i29;
                    z10 = z10;
                    i34 = i19;
                    j10 = j2;
                    hVar4 = hVar3;
                    iVar = iVar2;
                    j11 = j16;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j12 = j15;
                    j13 = j9;
                    pVar3 = pVar;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    } else {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    }
                    c0691n2.r();
                    int i514 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                    int i515 = i30 << 3;
                    int i516 = i514 | (i515 & 458752) | (i515 & 3670016);
                    i31 = i37;
                    str2 = str;
                    i32 = iV;
                    c0691n = c0691n2;
                    z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i516, 0);
                    i33 = i29;
                    z10 = z10;
                    i34 = i19;
                    j10 = j2;
                    hVar4 = hVar3;
                    iVar = iVar2;
                    j11 = j16;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j12 = j15;
                    j13 = j9;
                    pVar3 = pVar;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
                }
            }
            i23 |= 3072;
            i25 = i36;
            i26 = i37 & 16384;
            if (i26 != 0) {
                i28 = i23 | 24576;
                function1 = function5;
            } else {
                i27 = i23;
                if ((i22 & 24576) == 0) {
                    function1 = function5;
                    i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
                } else {
                    function1 = function5;
                    i28 = i27;
                }
            }
            if ((i22 & 196608) == 0) {
                b10 = b13;
                if ((i37 & 32768) == 0) {
                    i43 = 131072;
                }
                i28 |= i43;
            } else {
                b10 = b13;
            }
            b11 = b10;
            function2 = function1;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                } else {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                }
                c0691n2.r();
                int i517 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                int i518 = i30 << 3;
                int i519 = i517 | (i518 & 458752) | (i518 & 3670016);
                i31 = i37;
                str2 = str;
                i32 = iV;
                c0691n = c0691n2;
                z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i519, 0);
                i33 = i29;
                z10 = z10;
                i34 = i19;
                j10 = j2;
                hVar4 = hVar3;
                iVar = iVar2;
                j11 = j16;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j12 = j15;
                j13 = j9;
                pVar3 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                } else {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                }
                c0691n2.r();
                int i5110 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                int i5111 = i30 << 3;
                int i5112 = i5110 | (i5111 & 458752) | (i5111 & 3670016);
                i31 = i37;
                str2 = str;
                i32 = iV;
                c0691n = c0691n2;
                z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i5112, 0);
                i33 = i29;
                z10 = z10;
                i34 = i19;
                j10 = j2;
                hVar4 = hVar3;
                iVar = iVar2;
                j11 = j16;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j12 = j15;
                j13 = j9;
                pVar3 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
            }
        }
        i10 |= 805306368;
        hVar = hVar5;
        hVar2 = hVar;
        i13 = i37 & 1024;
        if (i13 != 0) {
            i15 = iV2 | 6;
            i14 = i13;
            j = j17;
        } else {
            i14 = i13;
            if ((iV2 & 6) == 0) {
                j = j17;
                i15 = iV2 | (c0691n2.e(j) ? 4 : 2);
            } else {
                j = j17;
                i15 = iV2;
            }
        }
        j2 = j;
        i16 = i37 & 2048;
        if (i16 != 0) {
            if ((iV2 & 48) == 0) {
                i17 = i35;
                i15 |= c0691n2.d(i17) ? 32 : 16;
            }
            i18 = i15;
            i19 = i17;
            i20 = i37 & 4096;
            if (i20 != 0) {
                i21 = i20;
                i23 = i18 | 384;
                i22 = iV2;
            } else {
                i21 = i20;
                i22 = iV2;
                if ((i22 & 384) == 0) {
                    if (c0691n2.g(z10)) {
                    }
                    z10 = z10;
                    i23 = i18 | i51;
                } else {
                    i23 = i18;
                }
            }
            i24 = i37 & 8192;
            if (i24 != 0) {
                if ((i22 & 3072) == 0) {
                    i25 = i36;
                    i23 |= c0691n2.d(i25) ? 2048 : 1024;
                }
                i26 = i37 & 16384;
                if (i26 != 0) {
                    i28 = i23 | 24576;
                    function1 = function5;
                } else {
                    i27 = i23;
                    if ((i22 & 24576) == 0) {
                        function1 = function5;
                        i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
                    } else {
                        function1 = function5;
                        i28 = i27;
                    }
                }
                if ((i22 & 196608) == 0) {
                    b10 = b13;
                    if ((i37 & 32768) == 0) {
                        i43 = 131072;
                    }
                    i28 |= i43;
                } else {
                    b10 = b13;
                }
                b11 = b10;
                function2 = function1;
                if ((i10 & 306783379) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    } else {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    }
                    c0691n2.r();
                    int i5113 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                    int i5114 = i30 << 3;
                    int i5115 = i5113 | (i5114 & 458752) | (i5114 & 3670016);
                    i31 = i37;
                    str2 = str;
                    i32 = iV;
                    c0691n = c0691n2;
                    z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i5115, 0);
                    i33 = i29;
                    z10 = z10;
                    i34 = i19;
                    j10 = j2;
                    hVar4 = hVar3;
                    iVar = iVar2;
                    j11 = j16;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j12 = j15;
                    j13 = j9;
                    pVar3 = pVar;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    } else {
                        if (i38 != 0) {
                            pVar4 = androidx.compose.ui.m.f11532a;
                        }
                        if (i39 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j14;
                        }
                        if (i11 != 0) {
                            j15 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i42 != 0) {
                            sVar2 = null;
                        }
                        if (i44 != 0) {
                            kVar2 = null;
                        }
                        if (i46 != 0) {
                            j16 = T.m.c;
                        }
                        if (i48 != 0) {
                            iVar2 = null;
                        }
                        if (i50 == 0) {
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z10 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function3 = function2;
                        }
                        if ((i37 & 32768) != 0) {
                            i28 &= -458753;
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        } else {
                            b12 = b11;
                        }
                        pVar = pVar4;
                        hVar3 = hVar6;
                        i29 = i25;
                        i30 = i28;
                        function4 = function3;
                        j9 = j3;
                    }
                    c0691n2.r();
                    int i5116 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                    int i5117 = i30 << 3;
                    int i5118 = i5116 | (i5117 & 458752) | (i5117 & 3670016);
                    i31 = i37;
                    str2 = str;
                    i32 = iV;
                    c0691n = c0691n2;
                    z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i5118, 0);
                    i33 = i29;
                    z10 = z10;
                    i34 = i19;
                    j10 = j2;
                    hVar4 = hVar3;
                    iVar = iVar2;
                    j11 = j16;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j12 = j15;
                    j13 = j9;
                    pVar3 = pVar;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
                }
            }
            i23 |= 3072;
            i25 = i36;
            i26 = i37 & 16384;
            if (i26 != 0) {
                i28 = i23 | 24576;
                function1 = function5;
            } else {
                i27 = i23;
                if ((i22 & 24576) == 0) {
                    function1 = function5;
                    i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
                } else {
                    function1 = function5;
                    i28 = i27;
                }
            }
            if ((i22 & 196608) == 0) {
                b10 = b13;
                if ((i37 & 32768) == 0) {
                    i43 = 131072;
                }
                i28 |= i43;
            } else {
                b10 = b13;
            }
            b11 = b10;
            function2 = function1;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                } else {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                }
                c0691n2.r();
                int i5119 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                int i51110 = i30 << 3;
                int i51111 = i5119 | (i51110 & 458752) | (i51110 & 3670016);
                i31 = i37;
                str2 = str;
                i32 = iV;
                c0691n = c0691n2;
                z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i51111, 0);
                i33 = i29;
                z10 = z10;
                i34 = i19;
                j10 = j2;
                hVar4 = hVar3;
                iVar = iVar2;
                j11 = j16;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j12 = j15;
                j13 = j9;
                pVar3 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                } else {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                }
                c0691n2.r();
                int i51112 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                int i51113 = i30 << 3;
                int i51114 = i51112 | (i51113 & 458752) | (i51113 & 3670016);
                i31 = i37;
                str2 = str;
                i32 = iV;
                c0691n = c0691n2;
                z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i51114, 0);
                i33 = i29;
                z10 = z10;
                i34 = i19;
                j10 = j2;
                hVar4 = hVar3;
                iVar = iVar2;
                j11 = j16;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j12 = j15;
                j13 = j9;
                pVar3 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
            }
        }
        i15 |= 48;
        i17 = i35;
        i18 = i15;
        i19 = i17;
        i20 = i37 & 4096;
        if (i20 != 0) {
            i21 = i20;
            i23 = i18 | 384;
            i22 = iV2;
        } else {
            i21 = i20;
            i22 = iV2;
            if ((i22 & 384) == 0) {
                if (c0691n2.g(z10)) {
                }
                z10 = z10;
                i23 = i18 | i51;
            } else {
                i23 = i18;
            }
        }
        i24 = i37 & 8192;
        if (i24 != 0) {
            if ((i22 & 3072) == 0) {
                i25 = i36;
                i23 |= c0691n2.d(i25) ? 2048 : 1024;
            }
            i26 = i37 & 16384;
            if (i26 != 0) {
                i28 = i23 | 24576;
                function1 = function5;
            } else {
                i27 = i23;
                if ((i22 & 24576) == 0) {
                    function1 = function5;
                    i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
                } else {
                    function1 = function5;
                    i28 = i27;
                }
            }
            if ((i22 & 196608) == 0) {
                b10 = b13;
                if ((i37 & 32768) == 0) {
                    i43 = 131072;
                }
                i28 |= i43;
            } else {
                b10 = b13;
            }
            b11 = b10;
            function2 = function1;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                } else {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                }
                c0691n2.r();
                int i51115 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                int i51116 = i30 << 3;
                int i51117 = i51115 | (i51116 & 458752) | (i51116 & 3670016);
                i31 = i37;
                str2 = str;
                i32 = iV;
                c0691n = c0691n2;
                z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i51117, 0);
                i33 = i29;
                z10 = z10;
                i34 = i19;
                j10 = j2;
                hVar4 = hVar3;
                iVar = iVar2;
                j11 = j16;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j12 = j15;
                j13 = j9;
                pVar3 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                } else {
                    if (i38 != 0) {
                        pVar4 = androidx.compose.ui.m.f11532a;
                    }
                    if (i39 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j14;
                    }
                    if (i11 != 0) {
                        j15 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i42 != 0) {
                        sVar2 = null;
                    }
                    if (i44 != 0) {
                        kVar2 = null;
                    }
                    if (i46 != 0) {
                        j16 = T.m.c;
                    }
                    if (i48 != 0) {
                        iVar2 = null;
                    }
                    if (i50 == 0) {
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z10 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function3 = function2;
                    }
                    if ((i37 & 32768) != 0) {
                        i28 &= -458753;
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    } else {
                        b12 = b11;
                    }
                    pVar = pVar4;
                    hVar3 = hVar6;
                    i29 = i25;
                    i30 = i28;
                    function4 = function3;
                    j9 = j3;
                }
                c0691n2.r();
                int i51118 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
                int i51119 = i30 << 3;
                int i511110 = i51118 | (i51119 & 458752) | (i51119 & 3670016);
                i31 = i37;
                str2 = str;
                i32 = iV;
                c0691n = c0691n2;
                z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i511110, 0);
                i33 = i29;
                z10 = z10;
                i34 = i19;
                j10 = j2;
                hVar4 = hVar3;
                iVar = iVar2;
                j11 = j16;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j12 = j15;
                j13 = j9;
                pVar3 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
            }
        }
        i23 |= 3072;
        i25 = i36;
        i26 = i37 & 16384;
        if (i26 != 0) {
            i28 = i23 | 24576;
            function1 = function5;
        } else {
            i27 = i23;
            if ((i22 & 24576) == 0) {
                function1 = function5;
                i28 = i27 | (c0691n2.h(function1) ? 16384 : 8192);
            } else {
                function1 = function5;
                i28 = i27;
            }
        }
        if ((i22 & 196608) == 0) {
            b10 = b13;
            if ((i37 & 32768) == 0) {
                i43 = 131072;
            }
            i28 |= i43;
        } else {
            b10 = b13;
        }
        b11 = b10;
        function2 = function1;
        if ((i10 & 306783379) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i38 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if (i39 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j14;
                }
                if (i11 != 0) {
                    j15 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i42 != 0) {
                    sVar2 = null;
                }
                if (i44 != 0) {
                    kVar2 = null;
                }
                if (i46 != 0) {
                    j16 = T.m.c;
                }
                if (i48 != 0) {
                    iVar2 = null;
                }
                if (i50 == 0) {
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z10 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function3 = function2;
                }
                if ((i37 & 32768) != 0) {
                    i28 &= -458753;
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                } else {
                    b12 = b11;
                }
                pVar = pVar4;
                hVar3 = hVar6;
                i29 = i25;
                i30 = i28;
                function4 = function3;
                j9 = j3;
            } else {
                if (i38 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if (i39 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j14;
                }
                if (i11 != 0) {
                    j15 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i42 != 0) {
                    sVar2 = null;
                }
                if (i44 != 0) {
                    kVar2 = null;
                }
                if (i46 != 0) {
                    j16 = T.m.c;
                }
                if (i48 != 0) {
                    iVar2 = null;
                }
                if (i50 == 0) {
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z10 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function3 = function2;
                }
                if ((i37 & 32768) != 0) {
                    i28 &= -458753;
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                } else {
                    b12 = b11;
                }
                pVar = pVar4;
                hVar3 = hVar6;
                i29 = i25;
                i30 = i28;
                function4 = function3;
                j9 = j3;
            }
            c0691n2.r();
            int i511111 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
            int i511112 = i30 << 3;
            int i511113 = i511111 | (i511112 & 458752) | (i511112 & 3670016);
            i31 = i37;
            str2 = str;
            i32 = iV;
            c0691n = c0691n2;
            z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i511113, 0);
            i33 = i29;
            z10 = z10;
            i34 = i19;
            j10 = j2;
            hVar4 = hVar3;
            iVar = iVar2;
            j11 = j16;
            kVar = kVar2;
            sVar = sVar2;
            pVar2 = pVar5;
            j12 = j15;
            j13 = j9;
            pVar3 = pVar;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i38 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if (i39 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j14;
                }
                if (i11 != 0) {
                    j15 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i42 != 0) {
                    sVar2 = null;
                }
                if (i44 != 0) {
                    kVar2 = null;
                }
                if (i46 != 0) {
                    j16 = T.m.c;
                }
                if (i48 != 0) {
                    iVar2 = null;
                }
                if (i50 == 0) {
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z10 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function3 = function2;
                }
                if ((i37 & 32768) != 0) {
                    i28 &= -458753;
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                } else {
                    b12 = b11;
                }
                pVar = pVar4;
                hVar3 = hVar6;
                i29 = i25;
                i30 = i28;
                function4 = function3;
                j9 = j3;
            } else {
                if (i38 != 0) {
                    pVar4 = androidx.compose.ui.m.f11532a;
                }
                if (i39 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j14;
                }
                if (i11 != 0) {
                    j15 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i42 != 0) {
                    sVar2 = null;
                }
                if (i44 != 0) {
                    kVar2 = null;
                }
                if (i46 != 0) {
                    j16 = T.m.c;
                }
                if (i48 != 0) {
                    iVar2 = null;
                }
                if (i50 == 0) {
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z10 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    function3 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$2
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function3 = function2;
                }
                if ((i37 & 32768) != 0) {
                    i28 &= -458753;
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                } else {
                    b12 = b11;
                }
                pVar = pVar4;
                hVar3 = hVar6;
                i29 = i25;
                i30 = i28;
                function4 = function3;
                j9 = j3;
            }
            c0691n2.r();
            int i511114 = (i30 & 14) | 24576 | (i30 & 112) | (i30 & 896) | (i30 & 7168);
            int i511115 = i30 << 3;
            int i511116 = i511114 | (i511115 & 458752) | (i511115 & 3670016);
            i31 = i37;
            str2 = str;
            i32 = iV;
            c0691n = c0691n2;
            z3.b(str2, pVar, j9, j15, pVar5, sVar2, kVar2, j16, iVar2, hVar3, j2, i19, z10, i29, 1, function4, b12, c0691n, i10 & 2147483646, i511116, 0);
            i33 = i29;
            z10 = z10;
            i34 = i19;
            j10 = j2;
            hVar4 = hVar3;
            iVar = iVar2;
            j11 = j16;
            kVar = kVar2;
            sVar = sVar2;
            pVar2 = pVar5;
            j12 = j15;
            j13 = j9;
            pVar3 = pVar;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextKt$Text$3(str2, pVar3, j13, j12, pVar2, sVar, kVar, j11, iVar, hVar4, j10, i34, z10, i33, function4, b12, i32, i22, i31);
        }
    }
}
