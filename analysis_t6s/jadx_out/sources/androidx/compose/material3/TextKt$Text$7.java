package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TextKt$Text$7 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ androidx.compose.ui.text.font.k $fontFamily;
    final /* synthetic */ long $fontSize;
    final /* synthetic */ androidx.compose.ui.text.font.p $fontStyle;
    final /* synthetic */ androidx.compose.ui.text.font.s $fontWeight;
    final /* synthetic */ Map<String, Object> $inlineContent;
    final /* synthetic */ long $letterSpacing;
    final /* synthetic */ long $lineHeight;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ androidx.compose.ui.text.f $text;
    final /* synthetic */ androidx.compose.ui.text.style.h $textAlign;
    final /* synthetic */ androidx.compose.ui.text.style.i $textDecoration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextKt$Text$7(androidx.compose.ui.text.f fVar, androidx.compose.ui.p pVar, long j, long j2, androidx.compose.ui.text.font.p pVar2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.k kVar, long j3, androidx.compose.ui.text.style.i iVar, androidx.compose.ui.text.style.h hVar, long j9, int i3, boolean z10, int i10, Map<String, Object> map, Function1 function1, androidx.compose.ui.text.B b10, int i11, int i12, int i13) {
        super(2);
        this.$text = fVar;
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
        this.$inlineContent = map;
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

    /* JADX WARN: Code duplicated, block: B:104:0x0186  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0195  */
    /* JADX WARN: Code duplicated, block: B:109:0x019f  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:137:0x0202  */
    /* JADX WARN: Code duplicated, block: B:139:0x0206  */
    /* JADX WARN: Code duplicated, block: B:141:0x020e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0218  */
    /* JADX WARN: Code duplicated, block: B:146:0x0221  */
    /* JADX WARN: Code duplicated, block: B:148:0x0227  */
    /* JADX WARN: Code duplicated, block: B:150:0x022f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0234  */
    /* JADX WARN: Code duplicated, block: B:155:0x023f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0246  */
    /* JADX WARN: Code duplicated, block: B:158:0x024e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0255  */
    /* JADX WARN: Code duplicated, block: B:165:0x025d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0261  */
    /* JADX WARN: Code duplicated, block: B:169:0x026b  */
    /* JADX WARN: Code duplicated, block: B:170:0x026e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0275  */
    /* JADX WARN: Code duplicated, block: B:175:0x0287  */
    /* JADX WARN: Code duplicated, block: B:181:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:183:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:194:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:195:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:197:0x0302  */
    /* JADX WARN: Code duplicated, block: B:200:0x0308  */
    /* JADX WARN: Code duplicated, block: B:202:0x030c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0310  */
    /* JADX WARN: Code duplicated, block: B:206:0x0314  */
    /* JADX WARN: Code duplicated, block: B:208:0x0318  */
    /* JADX WARN: Code duplicated, block: B:210:0x031c  */
    /* JADX WARN: Code duplicated, block: B:212:0x0320  */
    /* JADX WARN: Code duplicated, block: B:214:0x0324  */
    /* JADX WARN: Code duplicated, block: B:216:0x0328  */
    /* JADX WARN: Code duplicated, block: B:218:0x032c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0331  */
    /* JADX WARN: Code duplicated, block: B:221:0x0336  */
    /* JADX WARN: Code duplicated, block: B:223:0x033a  */
    /* JADX WARN: Code duplicated, block: B:224:0x033d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0343  */
    /* JADX WARN: Code duplicated, block: B:229:0x036b  */
    /* JADX WARN: Code duplicated, block: B:233:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:235:? A[RETURN, SYNTHETIC] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.text.f fVar;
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
        Map<String, Object> map;
        int i28;
        int i29;
        int i30;
        int i31;
        Function1 function1;
        Function1 function2;
        androidx.compose.ui.text.B b10;
        androidx.compose.ui.text.B b11;
        Map<String, Object> map2;
        androidx.compose.ui.p pVar;
        long j3;
        Map<String, Object> mapJ;
        int i32;
        androidx.compose.ui.text.B b12;
        long j9;
        boolean z10;
        int i33;
        int i34;
        long j10;
        androidx.compose.ui.text.f fVar2;
        int i35;
        C0691n c0691n;
        int i36;
        int i37;
        long j11;
        androidx.compose.ui.text.style.h hVar3;
        androidx.compose.ui.text.style.i iVar;
        long j12;
        androidx.compose.ui.text.font.k kVar;
        androidx.compose.ui.text.font.s sVar;
        androidx.compose.ui.text.font.p pVar2;
        long j13;
        long j14;
        androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        androidx.compose.ui.text.f fVar3 = this.$text;
        androidx.compose.ui.p pVar4 = this.$modifier;
        long j15 = this.$color;
        long j16 = this.$fontSize;
        androidx.compose.ui.text.font.p pVar5 = this.$fontStyle;
        androidx.compose.ui.text.font.s sVar2 = this.$fontWeight;
        androidx.compose.ui.text.font.k kVar2 = this.$fontFamily;
        long j17 = this.$letterSpacing;
        androidx.compose.ui.text.style.i iVar2 = this.$textDecoration;
        androidx.compose.ui.text.style.h hVar4 = this.$textAlign;
        long j18 = this.$lineHeight;
        int i38 = this.$overflow;
        boolean z11 = this.$softWrap;
        int i39 = this.$maxLines;
        Map<String, Object> map3 = this.$inlineContent;
        Function1 function3 = this.$onTextLayout;
        androidx.compose.ui.text.B b13 = this.$style;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i40 = this.$$default;
        androidx.compose.runtime.H h10 = z3.f10598a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(224529679);
        if ((i40 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(fVar3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i41 = i40 & 2;
        if (i41 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar4) ? 32 : 16;
        }
        int i42 = i40 & 4;
        if (i42 != 0) {
            i10 |= 384;
            fVar = fVar3;
        } else {
            fVar = fVar3;
            if ((iV & 384) == 0) {
                i10 |= c0691n2.e(j15) ? 256 : 128;
            }
        }
        int i43 = i40 & 8;
        if (i43 != 0) {
            i10 |= 3072;
            i11 = i43;
        } else {
            i11 = i43;
            if ((iV & 3072) == 0) {
                i10 |= c0691n2.e(j16) ? 2048 : 1024;
            }
        }
        int i44 = i40 & 16;
        if (i44 != 0) {
            i10 |= 24576;
            i12 = i44;
        } else {
            i12 = i44;
            if ((iV & 24576) == 0) {
                i10 |= c0691n2.f(pVar5) ? 16384 : 8192;
            }
        }
        int i45 = i40 & 32;
        if (i45 != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.f(sVar2) ? 131072 : 65536;
        }
        int i46 = i40 & 64;
        int i47 = 524288;
        if (i46 != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.f(kVar2) ? 1048576 : 524288;
        }
        int i48 = i40 & 128;
        int i49 = 12582912;
        if (i48 != 0) {
            i10 |= i49;
        } else if ((iV & 12582912) == 0) {
            i49 = c0691n2.e(j17) ? 8388608 : 4194304;
            i10 |= i49;
        }
        int i50 = i40 & 256;
        int i51 = 100663296;
        if (i50 != 0) {
            i10 |= i51;
        } else if ((iV & 100663296) == 0) {
            i51 = c0691n2.f(iVar2) ? 67108864 : 33554432;
            i10 |= i51;
        }
        int i52 = i40 & 512;
        if (i52 == 0) {
            if ((iV & 805306368) == 0) {
                hVar = hVar4;
                i10 |= c0691n2.f(hVar) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            }
            hVar2 = hVar;
            i13 = i40 & 1024;
            if (i13 != 0) {
                i15 = iV2 | 6;
                i14 = i13;
                j = j18;
            } else {
                i14 = i13;
                if ((iV2 & 6) == 0) {
                    j = j18;
                    i15 = iV2 | (c0691n2.e(j) ? 4 : 2);
                } else {
                    j = j18;
                    i15 = iV2;
                }
            }
            j2 = j;
            i16 = i40 & 2048;
            if (i16 != 0) {
                if ((iV2 & 48) == 0) {
                    i17 = i38;
                    i15 |= c0691n2.d(i17) ? 32 : 16;
                }
                i18 = i15;
                i19 = i17;
                i20 = i40 & 4096;
                if (i20 != 0) {
                    i21 = i20;
                    i23 = i18 | 384;
                    i22 = iV2;
                } else {
                    i21 = i20;
                    i22 = iV2;
                    if ((i22 & 384) == 0) {
                        int i53 = c0691n2.g(z11) ? 256 : 128;
                        z11 = z11;
                        i23 = i18 | i53;
                    } else {
                        i23 = i18;
                    }
                }
                i24 = i40 & 8192;
                if (i24 != 0) {
                    if ((i22 & 3072) == 0) {
                        i25 = i39;
                        i23 |= c0691n2.d(i25) ? 2048 : 1024;
                    }
                    i26 = i40 & 16384;
                    if (i26 != 0) {
                        i28 = i23 | 24576;
                        map = map3;
                    } else {
                        i27 = i23;
                        if ((i22 & 24576) == 0) {
                            map = map3;
                            i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
                        } else {
                            map = map3;
                            i28 = i27;
                        }
                    }
                    i29 = i40 & 32768;
                    if (i29 != 0) {
                        i28 |= 196608;
                        i31 = i22;
                        function1 = function3;
                    } else {
                        i30 = i22 & 196608;
                        i31 = i22;
                        function1 = function3;
                        if (i30 == 0) {
                            i28 |= c0691n2.h(function1) ? 131072 : 65536;
                        }
                    }
                    if ((i31 & 1572864) == 0) {
                        if ((i40 & DataUtil.SIZE_64K) == 0) {
                            function2 = function1;
                            b10 = b13;
                            if (c0691n2.f(b10)) {
                                i47 = 1048576;
                            }
                        } else {
                            function2 = function1;
                            b10 = b13;
                        }
                        i28 |= i47;
                    } else {
                        function2 = function1;
                        b10 = b13;
                    }
                    b11 = b10;
                    map2 = map;
                    if ((i10 & 306783379) != 306783378 && (i28 & 599187) == 599186 && c0691n2.z()) {
                        c0691n2.N();
                        c0691n = c0691n2;
                        i36 = i25;
                        iVar = iVar2;
                        i35 = iV;
                        j11 = j2;
                        mapJ = map2;
                        hVar3 = hVar2;
                        i37 = i19;
                        b12 = b11;
                        fVar2 = fVar;
                        pVar3 = pVar4;
                        j12 = j17;
                        kVar = kVar2;
                        sVar = sVar2;
                        pVar2 = pVar5;
                        j13 = j16;
                        j14 = j15;
                    } else {
                        c0691n2.P();
                        if ((iV & 1) != 0 || c0691n2.y()) {
                            if (i41 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar4;
                            }
                            if (i42 != 0) {
                                j3 = C0737u.f11263f;
                            } else {
                                j3 = j15;
                            }
                            if (i11 != 0) {
                                j16 = T.m.c;
                            }
                            if (i12 != 0) {
                                pVar5 = null;
                            }
                            if (i45 != 0) {
                                sVar2 = null;
                            }
                            if (i46 != 0) {
                                kVar2 = null;
                            }
                            if (i48 != 0) {
                                j17 = T.m.c;
                            }
                            if (i50 != 0) {
                                iVar2 = null;
                            }
                            if (i52 != 0) {
                                hVar2 = null;
                            }
                            if (i14 != 0) {
                                j2 = T.m.c;
                            }
                            if (i16 != 0) {
                                i19 = 1;
                            }
                            if (i21 != 0) {
                                z11 = true;
                            }
                            if (i24 != 0) {
                                i25 = Integer.MAX_VALUE;
                            }
                            if (i26 != 0) {
                                mapJ = kotlin.collections.E.J();
                            } else {
                                mapJ = map2;
                            }
                            if (i29 != 0) {
                                function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                    public final void invoke(androidx.compose.ui.text.z zVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.z) obj);
                                        return kotlin.m.f33901a;
                                    }
                                };
                            } else {
                                function2 = function2;
                            }
                            if ((i40 & DataUtil.SIZE_64K) != 0) {
                                b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                                i32 = i28 & (-3670017);
                            } else {
                                i32 = i28;
                                b12 = b11;
                            }
                            j9 = j2;
                            z10 = z11;
                            i33 = i19;
                            i34 = i25;
                            j10 = j3;
                        } else {
                            c0691n2.N();
                            if ((i40 & DataUtil.SIZE_64K) != 0) {
                                i28 &= -3670017;
                            }
                            i10 = i10;
                            iV = iV;
                            i32 = i28;
                            mapJ = map2;
                            hVar2 = hVar2;
                            b12 = b11;
                            pVar = pVar4;
                            j9 = j2;
                            z10 = z11;
                            i33 = i19;
                            i34 = i25;
                            j10 = j15;
                        }
                        c0691n2.r();
                        int i54 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                        int i55 = i32 << 3;
                        int i56 = i54 | (i55 & 458752) | (i55 & 3670016) | (i55 & 29360128);
                        fVar2 = fVar;
                        i35 = iV;
                        c0691n = c0691n2;
                        z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i56, 0);
                        i36 = i34;
                        z11 = z10;
                        i37 = i33;
                        j11 = j9;
                        hVar3 = hVar2;
                        iVar = iVar2;
                        j12 = j17;
                        kVar = kVar2;
                        sVar = sVar2;
                        pVar2 = pVar5;
                        j13 = j16;
                        j14 = j10;
                        pVar3 = pVar;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
                    }
                }
                i23 |= 3072;
                i25 = i39;
                i26 = i40 & 16384;
                if (i26 != 0) {
                    i28 = i23 | 24576;
                    map = map3;
                } else {
                    i27 = i23;
                    if ((i22 & 24576) == 0) {
                        map = map3;
                        i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
                    } else {
                        map = map3;
                        i28 = i27;
                    }
                }
                i29 = i40 & 32768;
                if (i29 != 0) {
                    i28 |= 196608;
                    i31 = i22;
                    function1 = function3;
                } else {
                    i30 = i22 & 196608;
                    i31 = i22;
                    function1 = function3;
                    if (i30 == 0) {
                        i28 |= c0691n2.h(function1) ? 131072 : 65536;
                    }
                }
                if ((i31 & 1572864) == 0) {
                    if ((i40 & DataUtil.SIZE_64K) == 0) {
                        function2 = function1;
                        b10 = b13;
                        if (c0691n2.f(b10)) {
                            i47 = 1048576;
                        }
                    } else {
                        function2 = function1;
                        b10 = b13;
                    }
                    i28 |= i47;
                } else {
                    function2 = function1;
                    b10 = b13;
                }
                b11 = b10;
                map2 = map;
                if ((i10 & 306783379) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    } else {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    }
                    c0691n2.r();
                    int i57 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                    int i58 = i32 << 3;
                    int i59 = i57 | (i58 & 458752) | (i58 & 3670016) | (i58 & 29360128);
                    fVar2 = fVar;
                    i35 = iV;
                    c0691n = c0691n2;
                    z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i59, 0);
                    i36 = i34;
                    z11 = z10;
                    i37 = i33;
                    j11 = j9;
                    hVar3 = hVar2;
                    iVar = iVar2;
                    j12 = j17;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j13 = j16;
                    j14 = j10;
                    pVar3 = pVar;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    } else {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    }
                    c0691n2.r();
                    int i510 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                    int i511 = i32 << 3;
                    int i512 = i510 | (i511 & 458752) | (i511 & 3670016) | (i511 & 29360128);
                    fVar2 = fVar;
                    i35 = iV;
                    c0691n = c0691n2;
                    z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i512, 0);
                    i36 = i34;
                    z11 = z10;
                    i37 = i33;
                    j11 = j9;
                    hVar3 = hVar2;
                    iVar = iVar2;
                    j12 = j17;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j13 = j16;
                    j14 = j10;
                    pVar3 = pVar;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
                }
            }
            i15 |= 48;
            i17 = i38;
            i18 = i15;
            i19 = i17;
            i20 = i40 & 4096;
            if (i20 != 0) {
                i21 = i20;
                i23 = i18 | 384;
                i22 = iV2;
            } else {
                i21 = i20;
                i22 = iV2;
                if ((i22 & 384) == 0) {
                    if (c0691n2.g(z11)) {
                    }
                    z11 = z11;
                    i23 = i18 | i53;
                } else {
                    i23 = i18;
                }
            }
            i24 = i40 & 8192;
            if (i24 != 0) {
                if ((i22 & 3072) == 0) {
                    i25 = i39;
                    i23 |= c0691n2.d(i25) ? 2048 : 1024;
                }
                i26 = i40 & 16384;
                if (i26 != 0) {
                    i28 = i23 | 24576;
                    map = map3;
                } else {
                    i27 = i23;
                    if ((i22 & 24576) == 0) {
                        map = map3;
                        i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
                    } else {
                        map = map3;
                        i28 = i27;
                    }
                }
                i29 = i40 & 32768;
                if (i29 != 0) {
                    i28 |= 196608;
                    i31 = i22;
                    function1 = function3;
                } else {
                    i30 = i22 & 196608;
                    i31 = i22;
                    function1 = function3;
                    if (i30 == 0) {
                        i28 |= c0691n2.h(function1) ? 131072 : 65536;
                    }
                }
                if ((i31 & 1572864) == 0) {
                    if ((i40 & DataUtil.SIZE_64K) == 0) {
                        function2 = function1;
                        b10 = b13;
                        if (c0691n2.f(b10)) {
                            i47 = 1048576;
                        }
                    } else {
                        function2 = function1;
                        b10 = b13;
                    }
                    i28 |= i47;
                } else {
                    function2 = function1;
                    b10 = b13;
                }
                b11 = b10;
                map2 = map;
                if ((i10 & 306783379) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    } else {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    }
                    c0691n2.r();
                    int i513 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                    int i514 = i32 << 3;
                    int i515 = i513 | (i514 & 458752) | (i514 & 3670016) | (i514 & 29360128);
                    fVar2 = fVar;
                    i35 = iV;
                    c0691n = c0691n2;
                    z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i515, 0);
                    i36 = i34;
                    z11 = z10;
                    i37 = i33;
                    j11 = j9;
                    hVar3 = hVar2;
                    iVar = iVar2;
                    j12 = j17;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j13 = j16;
                    j14 = j10;
                    pVar3 = pVar;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    } else {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    }
                    c0691n2.r();
                    int i516 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                    int i517 = i32 << 3;
                    int i518 = i516 | (i517 & 458752) | (i517 & 3670016) | (i517 & 29360128);
                    fVar2 = fVar;
                    i35 = iV;
                    c0691n = c0691n2;
                    z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i518, 0);
                    i36 = i34;
                    z11 = z10;
                    i37 = i33;
                    j11 = j9;
                    hVar3 = hVar2;
                    iVar = iVar2;
                    j12 = j17;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j13 = j16;
                    j14 = j10;
                    pVar3 = pVar;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
                }
            }
            i23 |= 3072;
            i25 = i39;
            i26 = i40 & 16384;
            if (i26 != 0) {
                i28 = i23 | 24576;
                map = map3;
            } else {
                i27 = i23;
                if ((i22 & 24576) == 0) {
                    map = map3;
                    i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
                } else {
                    map = map3;
                    i28 = i27;
                }
            }
            i29 = i40 & 32768;
            if (i29 != 0) {
                i28 |= 196608;
                i31 = i22;
                function1 = function3;
            } else {
                i30 = i22 & 196608;
                i31 = i22;
                function1 = function3;
                if (i30 == 0) {
                    i28 |= c0691n2.h(function1) ? 131072 : 65536;
                }
            }
            if ((i31 & 1572864) == 0) {
                if ((i40 & DataUtil.SIZE_64K) == 0) {
                    function2 = function1;
                    b10 = b13;
                    if (c0691n2.f(b10)) {
                        i47 = 1048576;
                    }
                } else {
                    function2 = function1;
                    b10 = b13;
                }
                i28 |= i47;
            } else {
                function2 = function1;
                b10 = b13;
            }
            b11 = b10;
            map2 = map;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                } else {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                }
                c0691n2.r();
                int i519 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                int i5110 = i32 << 3;
                int i5111 = i519 | (i5110 & 458752) | (i5110 & 3670016) | (i5110 & 29360128);
                fVar2 = fVar;
                i35 = iV;
                c0691n = c0691n2;
                z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i5111, 0);
                i36 = i34;
                z11 = z10;
                i37 = i33;
                j11 = j9;
                hVar3 = hVar2;
                iVar = iVar2;
                j12 = j17;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j13 = j16;
                j14 = j10;
                pVar3 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                } else {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                }
                c0691n2.r();
                int i5112 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                int i5113 = i32 << 3;
                int i5114 = i5112 | (i5113 & 458752) | (i5113 & 3670016) | (i5113 & 29360128);
                fVar2 = fVar;
                i35 = iV;
                c0691n = c0691n2;
                z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i5114, 0);
                i36 = i34;
                z11 = z10;
                i37 = i33;
                j11 = j9;
                hVar3 = hVar2;
                iVar = iVar2;
                j12 = j17;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j13 = j16;
                j14 = j10;
                pVar3 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
            }
        }
        i10 |= 805306368;
        hVar = hVar4;
        hVar2 = hVar;
        i13 = i40 & 1024;
        if (i13 != 0) {
            i15 = iV2 | 6;
            i14 = i13;
            j = j18;
        } else {
            i14 = i13;
            if ((iV2 & 6) == 0) {
                j = j18;
                i15 = iV2 | (c0691n2.e(j) ? 4 : 2);
            } else {
                j = j18;
                i15 = iV2;
            }
        }
        j2 = j;
        i16 = i40 & 2048;
        if (i16 != 0) {
            if ((iV2 & 48) == 0) {
                i17 = i38;
                i15 |= c0691n2.d(i17) ? 32 : 16;
            }
            i18 = i15;
            i19 = i17;
            i20 = i40 & 4096;
            if (i20 != 0) {
                i21 = i20;
                i23 = i18 | 384;
                i22 = iV2;
            } else {
                i21 = i20;
                i22 = iV2;
                if ((i22 & 384) == 0) {
                    if (c0691n2.g(z11)) {
                    }
                    z11 = z11;
                    i23 = i18 | i53;
                } else {
                    i23 = i18;
                }
            }
            i24 = i40 & 8192;
            if (i24 != 0) {
                if ((i22 & 3072) == 0) {
                    i25 = i39;
                    i23 |= c0691n2.d(i25) ? 2048 : 1024;
                }
                i26 = i40 & 16384;
                if (i26 != 0) {
                    i28 = i23 | 24576;
                    map = map3;
                } else {
                    i27 = i23;
                    if ((i22 & 24576) == 0) {
                        map = map3;
                        i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
                    } else {
                        map = map3;
                        i28 = i27;
                    }
                }
                i29 = i40 & 32768;
                if (i29 != 0) {
                    i28 |= 196608;
                    i31 = i22;
                    function1 = function3;
                } else {
                    i30 = i22 & 196608;
                    i31 = i22;
                    function1 = function3;
                    if (i30 == 0) {
                        i28 |= c0691n2.h(function1) ? 131072 : 65536;
                    }
                }
                if ((i31 & 1572864) == 0) {
                    if ((i40 & DataUtil.SIZE_64K) == 0) {
                        function2 = function1;
                        b10 = b13;
                        if (c0691n2.f(b10)) {
                            i47 = 1048576;
                        }
                    } else {
                        function2 = function1;
                        b10 = b13;
                    }
                    i28 |= i47;
                } else {
                    function2 = function1;
                    b10 = b13;
                }
                b11 = b10;
                map2 = map;
                if ((i10 & 306783379) != 306783378) {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    } else {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    }
                    c0691n2.r();
                    int i5115 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                    int i5116 = i32 << 3;
                    int i5117 = i5115 | (i5116 & 458752) | (i5116 & 3670016) | (i5116 & 29360128);
                    fVar2 = fVar;
                    i35 = iV;
                    c0691n = c0691n2;
                    z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i5117, 0);
                    i36 = i34;
                    z11 = z10;
                    i37 = i33;
                    j11 = j9;
                    hVar3 = hVar2;
                    iVar = iVar2;
                    j12 = j17;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j13 = j16;
                    j14 = j10;
                    pVar3 = pVar;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0) {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    } else {
                        if (i41 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar4;
                        }
                        if (i42 != 0) {
                            j3 = C0737u.f11263f;
                        } else {
                            j3 = j15;
                        }
                        if (i11 != 0) {
                            j16 = T.m.c;
                        }
                        if (i12 != 0) {
                            pVar5 = null;
                        }
                        if (i45 != 0) {
                            sVar2 = null;
                        }
                        if (i46 != 0) {
                            kVar2 = null;
                        }
                        if (i48 != 0) {
                            j17 = T.m.c;
                        }
                        if (i50 != 0) {
                            iVar2 = null;
                        }
                        if (i52 != 0) {
                            hVar2 = null;
                        }
                        if (i14 != 0) {
                            j2 = T.m.c;
                        }
                        if (i16 != 0) {
                            i19 = 1;
                        }
                        if (i21 != 0) {
                            z11 = true;
                        }
                        if (i24 != 0) {
                            i25 = Integer.MAX_VALUE;
                        }
                        if (i26 != 0) {
                            mapJ = kotlin.collections.E.J();
                        } else {
                            mapJ = map2;
                        }
                        if (i29 != 0) {
                            function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                                public final void invoke(androidx.compose.ui.text.z zVar) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.z) obj);
                                    return kotlin.m.f33901a;
                                }
                            };
                        } else {
                            function2 = function2;
                        }
                        if ((i40 & DataUtil.SIZE_64K) != 0) {
                            b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                            i32 = i28 & (-3670017);
                        } else {
                            i32 = i28;
                            b12 = b11;
                        }
                        j9 = j2;
                        z10 = z11;
                        i33 = i19;
                        i34 = i25;
                        j10 = j3;
                    }
                    c0691n2.r();
                    int i5118 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                    int i5119 = i32 << 3;
                    int i51110 = i5118 | (i5119 & 458752) | (i5119 & 3670016) | (i5119 & 29360128);
                    fVar2 = fVar;
                    i35 = iV;
                    c0691n = c0691n2;
                    z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i51110, 0);
                    i36 = i34;
                    z11 = z10;
                    i37 = i33;
                    j11 = j9;
                    hVar3 = hVar2;
                    iVar = iVar2;
                    j12 = j17;
                    kVar = kVar2;
                    sVar = sVar2;
                    pVar2 = pVar5;
                    j13 = j16;
                    j14 = j10;
                    pVar3 = pVar;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
                }
            }
            i23 |= 3072;
            i25 = i39;
            i26 = i40 & 16384;
            if (i26 != 0) {
                i28 = i23 | 24576;
                map = map3;
            } else {
                i27 = i23;
                if ((i22 & 24576) == 0) {
                    map = map3;
                    i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
                } else {
                    map = map3;
                    i28 = i27;
                }
            }
            i29 = i40 & 32768;
            if (i29 != 0) {
                i28 |= 196608;
                i31 = i22;
                function1 = function3;
            } else {
                i30 = i22 & 196608;
                i31 = i22;
                function1 = function3;
                if (i30 == 0) {
                    i28 |= c0691n2.h(function1) ? 131072 : 65536;
                }
            }
            if ((i31 & 1572864) == 0) {
                if ((i40 & DataUtil.SIZE_64K) == 0) {
                    function2 = function1;
                    b10 = b13;
                    if (c0691n2.f(b10)) {
                        i47 = 1048576;
                    }
                } else {
                    function2 = function1;
                    b10 = b13;
                }
                i28 |= i47;
            } else {
                function2 = function1;
                b10 = b13;
            }
            b11 = b10;
            map2 = map;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                } else {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                }
                c0691n2.r();
                int i51111 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                int i51112 = i32 << 3;
                int i51113 = i51111 | (i51112 & 458752) | (i51112 & 3670016) | (i51112 & 29360128);
                fVar2 = fVar;
                i35 = iV;
                c0691n = c0691n2;
                z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i51113, 0);
                i36 = i34;
                z11 = z10;
                i37 = i33;
                j11 = j9;
                hVar3 = hVar2;
                iVar = iVar2;
                j12 = j17;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j13 = j16;
                j14 = j10;
                pVar3 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                } else {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                }
                c0691n2.r();
                int i51114 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                int i51115 = i32 << 3;
                int i51116 = i51114 | (i51115 & 458752) | (i51115 & 3670016) | (i51115 & 29360128);
                fVar2 = fVar;
                i35 = iV;
                c0691n = c0691n2;
                z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i51116, 0);
                i36 = i34;
                z11 = z10;
                i37 = i33;
                j11 = j9;
                hVar3 = hVar2;
                iVar = iVar2;
                j12 = j17;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j13 = j16;
                j14 = j10;
                pVar3 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
            }
        }
        i15 |= 48;
        i17 = i38;
        i18 = i15;
        i19 = i17;
        i20 = i40 & 4096;
        if (i20 != 0) {
            i21 = i20;
            i23 = i18 | 384;
            i22 = iV2;
        } else {
            i21 = i20;
            i22 = iV2;
            if ((i22 & 384) == 0) {
                if (c0691n2.g(z11)) {
                }
                z11 = z11;
                i23 = i18 | i53;
            } else {
                i23 = i18;
            }
        }
        i24 = i40 & 8192;
        if (i24 != 0) {
            if ((i22 & 3072) == 0) {
                i25 = i39;
                i23 |= c0691n2.d(i25) ? 2048 : 1024;
            }
            i26 = i40 & 16384;
            if (i26 != 0) {
                i28 = i23 | 24576;
                map = map3;
            } else {
                i27 = i23;
                if ((i22 & 24576) == 0) {
                    map = map3;
                    i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
                } else {
                    map = map3;
                    i28 = i27;
                }
            }
            i29 = i40 & 32768;
            if (i29 != 0) {
                i28 |= 196608;
                i31 = i22;
                function1 = function3;
            } else {
                i30 = i22 & 196608;
                i31 = i22;
                function1 = function3;
                if (i30 == 0) {
                    i28 |= c0691n2.h(function1) ? 131072 : 65536;
                }
            }
            if ((i31 & 1572864) == 0) {
                if ((i40 & DataUtil.SIZE_64K) == 0) {
                    function2 = function1;
                    b10 = b13;
                    if (c0691n2.f(b10)) {
                        i47 = 1048576;
                    }
                } else {
                    function2 = function1;
                    b10 = b13;
                }
                i28 |= i47;
            } else {
                function2 = function1;
                b10 = b13;
            }
            b11 = b10;
            map2 = map;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                } else {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                }
                c0691n2.r();
                int i51117 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                int i51118 = i32 << 3;
                int i51119 = i51117 | (i51118 & 458752) | (i51118 & 3670016) | (i51118 & 29360128);
                fVar2 = fVar;
                i35 = iV;
                c0691n = c0691n2;
                z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i51119, 0);
                i36 = i34;
                z11 = z10;
                i37 = i33;
                j11 = j9;
                hVar3 = hVar2;
                iVar = iVar2;
                j12 = j17;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j13 = j16;
                j14 = j10;
                pVar3 = pVar;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                } else {
                    if (i41 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar4;
                    }
                    if (i42 != 0) {
                        j3 = C0737u.f11263f;
                    } else {
                        j3 = j15;
                    }
                    if (i11 != 0) {
                        j16 = T.m.c;
                    }
                    if (i12 != 0) {
                        pVar5 = null;
                    }
                    if (i45 != 0) {
                        sVar2 = null;
                    }
                    if (i46 != 0) {
                        kVar2 = null;
                    }
                    if (i48 != 0) {
                        j17 = T.m.c;
                    }
                    if (i50 != 0) {
                        iVar2 = null;
                    }
                    if (i52 != 0) {
                        hVar2 = null;
                    }
                    if (i14 != 0) {
                        j2 = T.m.c;
                    }
                    if (i16 != 0) {
                        i19 = 1;
                    }
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i24 != 0) {
                        i25 = Integer.MAX_VALUE;
                    }
                    if (i26 != 0) {
                        mapJ = kotlin.collections.E.J();
                    } else {
                        mapJ = map2;
                    }
                    if (i29 != 0) {
                        function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                            public final void invoke(androidx.compose.ui.text.z zVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.z) obj);
                                return kotlin.m.f33901a;
                            }
                        };
                    } else {
                        function2 = function2;
                    }
                    if ((i40 & DataUtil.SIZE_64K) != 0) {
                        b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                        i32 = i28 & (-3670017);
                    } else {
                        i32 = i28;
                        b12 = b11;
                    }
                    j9 = j2;
                    z10 = z11;
                    i33 = i19;
                    i34 = i25;
                    j10 = j3;
                }
                c0691n2.r();
                int i511110 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
                int i511111 = i32 << 3;
                int i511112 = i511110 | (i511111 & 458752) | (i511111 & 3670016) | (i511111 & 29360128);
                fVar2 = fVar;
                i35 = iV;
                c0691n = c0691n2;
                z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i511112, 0);
                i36 = i34;
                z11 = z10;
                i37 = i33;
                j11 = j9;
                hVar3 = hVar2;
                iVar = iVar2;
                j12 = j17;
                kVar = kVar2;
                sVar = sVar2;
                pVar2 = pVar5;
                j13 = j16;
                j14 = j10;
                pVar3 = pVar;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
            }
        }
        i23 |= 3072;
        i25 = i39;
        i26 = i40 & 16384;
        if (i26 != 0) {
            i28 = i23 | 24576;
            map = map3;
        } else {
            i27 = i23;
            if ((i22 & 24576) == 0) {
                map = map3;
                i28 = i27 | (c0691n2.h(map) ? 16384 : 8192);
            } else {
                map = map3;
                i28 = i27;
            }
        }
        i29 = i40 & 32768;
        if (i29 != 0) {
            i28 |= 196608;
            i31 = i22;
            function1 = function3;
        } else {
            i30 = i22 & 196608;
            i31 = i22;
            function1 = function3;
            if (i30 == 0) {
                i28 |= c0691n2.h(function1) ? 131072 : 65536;
            }
        }
        if ((i31 & 1572864) == 0) {
            if ((i40 & DataUtil.SIZE_64K) == 0) {
                function2 = function1;
                b10 = b13;
                if (c0691n2.f(b10)) {
                    i47 = 1048576;
                }
            } else {
                function2 = function1;
                b10 = b13;
            }
            i28 |= i47;
        } else {
            function2 = function1;
            b10 = b13;
        }
        b11 = b10;
        map2 = map;
        if ((i10 & 306783379) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i41 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i42 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j15;
                }
                if (i11 != 0) {
                    j16 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i45 != 0) {
                    sVar2 = null;
                }
                if (i46 != 0) {
                    kVar2 = null;
                }
                if (i48 != 0) {
                    j17 = T.m.c;
                }
                if (i50 != 0) {
                    iVar2 = null;
                }
                if (i52 != 0) {
                    hVar2 = null;
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z11 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    mapJ = kotlin.collections.E.J();
                } else {
                    mapJ = map2;
                }
                if (i29 != 0) {
                    function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function2 = function2;
                }
                if ((i40 & DataUtil.SIZE_64K) != 0) {
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i32 = i28 & (-3670017);
                } else {
                    i32 = i28;
                    b12 = b11;
                }
                j9 = j2;
                z10 = z11;
                i33 = i19;
                i34 = i25;
                j10 = j3;
            } else {
                if (i41 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i42 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j15;
                }
                if (i11 != 0) {
                    j16 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i45 != 0) {
                    sVar2 = null;
                }
                if (i46 != 0) {
                    kVar2 = null;
                }
                if (i48 != 0) {
                    j17 = T.m.c;
                }
                if (i50 != 0) {
                    iVar2 = null;
                }
                if (i52 != 0) {
                    hVar2 = null;
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z11 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    mapJ = kotlin.collections.E.J();
                } else {
                    mapJ = map2;
                }
                if (i29 != 0) {
                    function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function2 = function2;
                }
                if ((i40 & DataUtil.SIZE_64K) != 0) {
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i32 = i28 & (-3670017);
                } else {
                    i32 = i28;
                    b12 = b11;
                }
                j9 = j2;
                z10 = z11;
                i33 = i19;
                i34 = i25;
                j10 = j3;
            }
            c0691n2.r();
            int i511113 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
            int i511114 = i32 << 3;
            int i511115 = i511113 | (i511114 & 458752) | (i511114 & 3670016) | (i511114 & 29360128);
            fVar2 = fVar;
            i35 = iV;
            c0691n = c0691n2;
            z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i511115, 0);
            i36 = i34;
            z11 = z10;
            i37 = i33;
            j11 = j9;
            hVar3 = hVar2;
            iVar = iVar2;
            j12 = j17;
            kVar = kVar2;
            sVar = sVar2;
            pVar2 = pVar5;
            j13 = j16;
            j14 = j10;
            pVar3 = pVar;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i41 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i42 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j15;
                }
                if (i11 != 0) {
                    j16 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i45 != 0) {
                    sVar2 = null;
                }
                if (i46 != 0) {
                    kVar2 = null;
                }
                if (i48 != 0) {
                    j17 = T.m.c;
                }
                if (i50 != 0) {
                    iVar2 = null;
                }
                if (i52 != 0) {
                    hVar2 = null;
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z11 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    mapJ = kotlin.collections.E.J();
                } else {
                    mapJ = map2;
                }
                if (i29 != 0) {
                    function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function2 = function2;
                }
                if ((i40 & DataUtil.SIZE_64K) != 0) {
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i32 = i28 & (-3670017);
                } else {
                    i32 = i28;
                    b12 = b11;
                }
                j9 = j2;
                z10 = z11;
                i33 = i19;
                i34 = i25;
                j10 = j3;
            } else {
                if (i41 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar4;
                }
                if (i42 != 0) {
                    j3 = C0737u.f11263f;
                } else {
                    j3 = j15;
                }
                if (i11 != 0) {
                    j16 = T.m.c;
                }
                if (i12 != 0) {
                    pVar5 = null;
                }
                if (i45 != 0) {
                    sVar2 = null;
                }
                if (i46 != 0) {
                    kVar2 = null;
                }
                if (i48 != 0) {
                    j17 = T.m.c;
                }
                if (i50 != 0) {
                    iVar2 = null;
                }
                if (i52 != 0) {
                    hVar2 = null;
                }
                if (i14 != 0) {
                    j2 = T.m.c;
                }
                if (i16 != 0) {
                    i19 = 1;
                }
                if (i21 != 0) {
                    z11 = true;
                }
                if (i24 != 0) {
                    i25 = Integer.MAX_VALUE;
                }
                if (i26 != 0) {
                    mapJ = kotlin.collections.E.J();
                } else {
                    mapJ = map2;
                }
                if (i29 != 0) {
                    function2 = new Function1() { // from class: androidx.compose.material3.TextKt$Text$6
                        public final void invoke(androidx.compose.ui.text.z zVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.text.z) obj);
                            return kotlin.m.f33901a;
                        }
                    };
                } else {
                    function2 = function2;
                }
                if ((i40 & DataUtil.SIZE_64K) != 0) {
                    b12 = (androidx.compose.ui.text.B) c0691n2.k(z3.f10598a);
                    i32 = i28 & (-3670017);
                } else {
                    i32 = i28;
                    b12 = b11;
                }
                j9 = j2;
                z10 = z11;
                i33 = i19;
                i34 = i25;
                j10 = j3;
            }
            c0691n2.r();
            int i511116 = (i32 & 14) | 24576 | (i32 & 112) | (i32 & 896) | (i32 & 7168);
            int i511117 = i32 << 3;
            int i511118 = i511116 | (i511117 & 458752) | (i511117 & 3670016) | (i511117 & 29360128);
            fVar2 = fVar;
            i35 = iV;
            c0691n = c0691n2;
            z3.c(fVar2, pVar, j10, j16, pVar5, sVar2, kVar2, j17, iVar2, hVar2, j9, i33, z10, i34, 1, mapJ, function2, b12, c0691n, i10 & 2147483646, i511118, 0);
            i36 = i34;
            z11 = z10;
            i37 = i33;
            j11 = j9;
            hVar3 = hVar2;
            iVar = iVar2;
            j12 = j17;
            kVar = kVar2;
            sVar = sVar2;
            pVar2 = pVar5;
            j13 = j16;
            j14 = j10;
            pVar3 = pVar;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextKt$Text$7(fVar2, pVar3, j14, j13, pVar2, sVar, kVar, j12, iVar, hVar3, j11, i37, z11, i36, mapJ, function2, b12, i35, i31, i40);
        }
    }
}
