package androidx.compose.foundation.text;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicTextKt$BasicText$9 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Map<String, Object> $inlineContent;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ int $minLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ androidx.compose.ui.text.f $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$BasicText$9(androidx.compose.ui.text.f fVar, androidx.compose.ui.p pVar, androidx.compose.ui.text.B b10, Function1 function1, int i3, boolean z10, int i10, int i11, Map<String, Object> map, int i12, int i13) {
        super(2);
        this.$text = fVar;
        this.$modifier = pVar;
        this.$style = b10;
        this.$onTextLayout = function1;
        this.$overflow = i3;
        this.$softWrap = z10;
        this.$maxLines = i10;
        this.$minLines = i11;
        this.$inlineContent = map;
        this.$$changed = i12;
        this.$$default = i13;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0130  */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x013e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0141  */
    /* JADX WARN: Code duplicated, block: B:115:0x016e  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.text.f fVar;
        Map<String, Object> map;
        int i18;
        int i19;
        boolean z10;
        int i20;
        Function1 function1;
        androidx.compose.ui.text.B b10;
        androidx.compose.ui.p pVar;
        C0699r0 c0699r0S;
        androidx.compose.ui.text.f fVar2 = this.$text;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.text.B b11 = this.$style;
        Function1 function2 = this.$onTextLayout;
        int i21 = this.$overflow;
        boolean z11 = this.$softWrap;
        int i22 = this.$maxLines;
        int i23 = this.$minLines;
        Map<String, Object> mapJ = this.$inlineContent;
        int iV = C0663c.V(this.$$changed | 1);
        int i24 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(851408699);
        if ((i24 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(fVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i25 = i24 & 2;
        if (i25 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        int i26 = i24 & 4;
        if (i26 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(b11) ? 256 : 128;
        }
        int i27 = i24 & 8;
        if (i27 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.h(function2) ? 2048 : 1024;
        }
        int i28 = i24 & 16;
        if (i28 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n.d(i21) ? 16384 : 8192;
        }
        int i29 = i24 & 32;
        if (i29 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n.g(z11) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i24 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n.d(i22)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                i14 = i24 & 128;
                if (i14 != 0) {
                    if ((iV & 29360128) == 0) {
                        if (c0691n.d(i23)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                    }
                    i16 = i24 & 256;
                    if (i16 != 0) {
                        i10 |= 33554432;
                    }
                    if (i16 == 256) {
                        i17 = i16;
                        if ((191739611 & i10) != 38347922 && c0691n.z()) {
                            c0691n.N();
                            fVar = fVar2;
                        }
                        map = mapJ;
                        i18 = i23;
                        i19 = i22;
                        z10 = z11;
                        i20 = i21;
                        function1 = function2;
                        b10 = b11;
                        pVar = pVar2;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                        }
                    }
                    i17 = i16;
                    if (i25 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i26 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i27 != 0) {
                        function2 = null;
                    }
                    if (i28 != 0) {
                        i21 = 1;
                    }
                    if (i29 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i22 = Integer.MAX_VALUE;
                    }
                    if (i14 != 0) {
                        i23 = 1;
                    }
                    if (i17 != 0) {
                        mapJ = kotlin.collections.E.J();
                    }
                    fVar = fVar2;
                    AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
                    map = mapJ;
                    i18 = i23;
                    i19 = i22;
                    z10 = z11;
                    i20 = i21;
                    function1 = function2;
                    b10 = b11;
                    pVar = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                    }
                }
                i15 = 12582912;
                i10 |= i15;
                i16 = i24 & 256;
                if (i16 != 0) {
                    i10 |= 33554432;
                }
                if (i16 == 256) {
                    i17 = i16;
                    if ((191739611 & i10) != 38347922) {
                    }
                    map = mapJ;
                    i18 = i23;
                    i19 = i22;
                    z10 = z11;
                    i20 = i21;
                    function1 = function2;
                    b10 = b11;
                    pVar = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                    }
                }
                i17 = i16;
                if (i25 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i26 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i27 != 0) {
                    function2 = null;
                }
                if (i28 != 0) {
                    i21 = 1;
                }
                if (i29 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i22 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i23 = 1;
                }
                if (i17 != 0) {
                    mapJ = kotlin.collections.E.J();
                }
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
                map = mapJ;
                i18 = i23;
                i19 = i22;
                z10 = z11;
                i20 = i21;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            i14 = i24 & 128;
            if (i14 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n.d(i23)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                i16 = i24 & 256;
                if (i16 != 0) {
                    i10 |= 33554432;
                }
                if (i16 == 256) {
                    i17 = i16;
                    if ((191739611 & i10) != 38347922) {
                    }
                    map = mapJ;
                    i18 = i23;
                    i19 = i22;
                    z10 = z11;
                    i20 = i21;
                    function1 = function2;
                    b10 = b11;
                    pVar = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                    }
                }
                i17 = i16;
                if (i25 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i26 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i27 != 0) {
                    function2 = null;
                }
                if (i28 != 0) {
                    i21 = 1;
                }
                if (i29 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i22 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i23 = 1;
                }
                if (i17 != 0) {
                    mapJ = kotlin.collections.E.J();
                }
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
                map = mapJ;
                i18 = i23;
                i19 = i22;
                z10 = z11;
                i20 = i21;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                }
            }
            i15 = 12582912;
            i10 |= i15;
            i16 = i24 & 256;
            if (i16 != 0) {
                i10 |= 33554432;
            }
            if (i16 == 256) {
                i17 = i16;
                if ((191739611 & i10) != 38347922) {
                }
                map = mapJ;
                i18 = i23;
                i19 = i22;
                z10 = z11;
                i20 = i21;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                }
            }
            i17 = i16;
            if (i25 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i26 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i27 != 0) {
                function2 = null;
            }
            if (i28 != 0) {
                i21 = 1;
            }
            if (i29 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i22 = Integer.MAX_VALUE;
            }
            if (i14 != 0) {
                i23 = 1;
            }
            if (i17 != 0) {
                mapJ = kotlin.collections.E.J();
            }
            fVar = fVar2;
            AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
            map = mapJ;
            i18 = i23;
            i19 = i22;
            z10 = z11;
            i20 = i21;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i24 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n.d(i22)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            i14 = i24 & 128;
            if (i14 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n.d(i23)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                i16 = i24 & 256;
                if (i16 != 0) {
                    i10 |= 33554432;
                }
                if (i16 == 256) {
                    i17 = i16;
                    if ((191739611 & i10) != 38347922) {
                    }
                    map = mapJ;
                    i18 = i23;
                    i19 = i22;
                    z10 = z11;
                    i20 = i21;
                    function1 = function2;
                    b10 = b11;
                    pVar = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                    }
                }
                i17 = i16;
                if (i25 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i26 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i27 != 0) {
                    function2 = null;
                }
                if (i28 != 0) {
                    i21 = 1;
                }
                if (i29 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i22 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i23 = 1;
                }
                if (i17 != 0) {
                    mapJ = kotlin.collections.E.J();
                }
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
                map = mapJ;
                i18 = i23;
                i19 = i22;
                z10 = z11;
                i20 = i21;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                }
            }
            i15 = 12582912;
            i10 |= i15;
            i16 = i24 & 256;
            if (i16 != 0) {
                i10 |= 33554432;
            }
            if (i16 == 256) {
                i17 = i16;
                if ((191739611 & i10) != 38347922) {
                }
                map = mapJ;
                i18 = i23;
                i19 = i22;
                z10 = z11;
                i20 = i21;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                }
            }
            i17 = i16;
            if (i25 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i26 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i27 != 0) {
                function2 = null;
            }
            if (i28 != 0) {
                i21 = 1;
            }
            if (i29 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i22 = Integer.MAX_VALUE;
            }
            if (i14 != 0) {
                i23 = 1;
            }
            if (i17 != 0) {
                mapJ = kotlin.collections.E.J();
            }
            fVar = fVar2;
            AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
            map = mapJ;
            i18 = i23;
            i19 = i22;
            z10 = z11;
            i20 = i21;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        i14 = i24 & 128;
        if (i14 != 0) {
            if ((iV & 29360128) == 0) {
                if (c0691n.d(i23)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
            }
            i16 = i24 & 256;
            if (i16 != 0) {
                i10 |= 33554432;
            }
            if (i16 == 256) {
                i17 = i16;
                if ((191739611 & i10) != 38347922) {
                }
                map = mapJ;
                i18 = i23;
                i19 = i22;
                z10 = z11;
                i20 = i21;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
                }
            }
            i17 = i16;
            if (i25 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i26 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i27 != 0) {
                function2 = null;
            }
            if (i28 != 0) {
                i21 = 1;
            }
            if (i29 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i22 = Integer.MAX_VALUE;
            }
            if (i14 != 0) {
                i23 = 1;
            }
            if (i17 != 0) {
                mapJ = kotlin.collections.E.J();
            }
            fVar = fVar2;
            AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
            map = mapJ;
            i18 = i23;
            i19 = i22;
            z10 = z11;
            i20 = i21;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
            }
        }
        i15 = 12582912;
        i10 |= i15;
        i16 = i24 & 256;
        if (i16 != 0) {
            i10 |= 33554432;
        }
        if (i16 == 256) {
            i17 = i16;
            if ((191739611 & i10) != 38347922) {
            }
            map = mapJ;
            i18 = i23;
            i19 = i22;
            z10 = z11;
            i20 = i21;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
            }
        }
        i17 = i16;
        if (i25 != 0) {
            pVar2 = androidx.compose.ui.m.f11532a;
        }
        if (i26 != 0) {
            b11 = androidx.compose.ui.text.B.f12169d;
        }
        if (i27 != 0) {
            function2 = null;
        }
        if (i28 != 0) {
            i21 = 1;
        }
        if (i29 != 0) {
            z11 = true;
        }
        if (i12 != 0) {
            i22 = Integer.MAX_VALUE;
        }
        if (i14 != 0) {
            i23 = 1;
        }
        if (i17 != 0) {
            mapJ = kotlin.collections.E.J();
        }
        fVar = fVar2;
        AbstractC0498e.a(fVar, pVar2, b11, function2, i21, z11, i22, i23, mapJ, c0691n, 134217728 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | (i10 & 29360128), 512);
        map = mapJ;
        i18 = i23;
        i19 = i22;
        z10 = z11;
        i20 = i21;
        function1 = function2;
        b10 = b11;
        pVar = pVar2;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTextKt$BasicText$9(fVar, pVar, b10, function1, i20, z10, i19, i18, map, iV, i24);
        }
    }
}
