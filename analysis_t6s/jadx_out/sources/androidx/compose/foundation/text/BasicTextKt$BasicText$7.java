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
final class BasicTextKt$BasicText$7 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Map<String, Object> $inlineContent;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ androidx.compose.ui.text.f $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$BasicText$7(androidx.compose.ui.text.f fVar, androidx.compose.ui.p pVar, androidx.compose.ui.text.B b10, Function1 function1, int i3, boolean z10, int i10, Map<String, Object> map, int i11, int i12) {
        super(2);
        this.$text = fVar;
        this.$modifier = pVar;
        this.$style = b10;
        this.$onTextLayout = function1;
        this.$overflow = i3;
        this.$softWrap = z10;
        this.$maxLines = i10;
        this.$inlineContent = map;
        this.$$changed = i11;
        this.$$default = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x014a  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x0103  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:89:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x010f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:95:0x0115  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        C0691n c0691n;
        Map<String, Object> map;
        androidx.compose.ui.text.f fVar;
        int i16;
        boolean z10;
        int i17;
        Function1 function1;
        androidx.compose.ui.text.B b10;
        androidx.compose.ui.p pVar;
        C0699r0 c0699r0S;
        androidx.compose.ui.text.f fVar2 = this.$text;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.text.B b11 = this.$style;
        Function1 function2 = this.$onTextLayout;
        int i18 = this.$overflow;
        boolean z11 = this.$softWrap;
        int i19 = this.$maxLines;
        Map<String, Object> mapJ = this.$inlineContent;
        int iV = C0663c.V(this.$$changed | 1);
        int i20 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-648605928);
        if ((i20 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(fVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i21 = i20 & 2;
        if (i21 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.f(pVar2) ? 32 : 16;
        }
        int i22 = i20 & 4;
        if (i22 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n2.f(b11) ? 256 : 128;
        }
        int i23 = i20 & 8;
        if (i23 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.h(function2) ? 2048 : 1024;
        }
        int i24 = i20 & 16;
        if (i24 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.d(i18) ? 16384 : 8192;
        }
        int i25 = i20 & 32;
        if (i25 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.g(z11) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i20 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.d(i19)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                i14 = i20 & 128;
                if (i14 != 0) {
                    i10 |= 4194304;
                }
                if (i14 == 128) {
                    i15 = i14;
                    if ((23967451 & i10) != 4793490 && c0691n2.z()) {
                        c0691n2.N();
                        c0691n = c0691n2;
                        fVar = fVar2;
                        map = mapJ;
                    }
                    i16 = i19;
                    z10 = z11;
                    i17 = i18;
                    function1 = function2;
                    b10 = b11;
                    pVar = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
                    }
                }
                i15 = i14;
                if (i21 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i22 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i23 != 0) {
                    function2 = null;
                }
                if (i24 != 0) {
                    i18 = 1;
                }
                if (i25 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i19 = Integer.MAX_VALUE;
                }
                if (i15 != 0) {
                    mapJ = kotlin.collections.E.J();
                }
                c0691n = c0691n2;
                map = mapJ;
                fVar = fVar2;
                AbstractC0498e.a(fVar, pVar2, b11, function2, i18, z11, i19, 1, map, c0691n, 146800640 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 512);
                i16 = i19;
                z10 = z11;
                i17 = i18;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            i14 = i20 & 128;
            if (i14 != 0) {
                i10 |= 4194304;
            }
            if (i14 == 128) {
                i15 = i14;
                if ((23967451 & i10) != 4793490) {
                }
                i16 = i19;
                z10 = z11;
                i17 = i18;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
                }
            }
            i15 = i14;
            if (i21 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i22 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i23 != 0) {
                function2 = null;
            }
            if (i24 != 0) {
                i18 = 1;
            }
            if (i25 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i19 = Integer.MAX_VALUE;
            }
            if (i15 != 0) {
                mapJ = kotlin.collections.E.J();
            }
            c0691n = c0691n2;
            map = mapJ;
            fVar = fVar2;
            AbstractC0498e.a(fVar, pVar2, b11, function2, i18, z11, i19, 1, map, c0691n, 146800640 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 512);
            i16 = i19;
            z10 = z11;
            i17 = i18;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i20 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.d(i19)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            i14 = i20 & 128;
            if (i14 != 0) {
                i10 |= 4194304;
            }
            if (i14 == 128) {
                i15 = i14;
                if ((23967451 & i10) != 4793490) {
                }
                i16 = i19;
                z10 = z11;
                i17 = i18;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
                }
            }
            i15 = i14;
            if (i21 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i22 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i23 != 0) {
                function2 = null;
            }
            if (i24 != 0) {
                i18 = 1;
            }
            if (i25 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i19 = Integer.MAX_VALUE;
            }
            if (i15 != 0) {
                mapJ = kotlin.collections.E.J();
            }
            c0691n = c0691n2;
            map = mapJ;
            fVar = fVar2;
            AbstractC0498e.a(fVar, pVar2, b11, function2, i18, z11, i19, 1, map, c0691n, 146800640 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 512);
            i16 = i19;
            z10 = z11;
            i17 = i18;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        i14 = i20 & 128;
        if (i14 != 0) {
            i10 |= 4194304;
        }
        if (i14 == 128) {
            i15 = i14;
            if ((23967451 & i10) != 4793490) {
            }
            i16 = i19;
            z10 = z11;
            i17 = i18;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
            }
        }
        i15 = i14;
        if (i21 != 0) {
            pVar2 = androidx.compose.ui.m.f11532a;
        }
        if (i22 != 0) {
            b11 = androidx.compose.ui.text.B.f12169d;
        }
        if (i23 != 0) {
            function2 = null;
        }
        if (i24 != 0) {
            i18 = 1;
        }
        if (i25 != 0) {
            z11 = true;
        }
        if (i12 != 0) {
            i19 = Integer.MAX_VALUE;
        }
        if (i15 != 0) {
            mapJ = kotlin.collections.E.J();
        }
        c0691n = c0691n2;
        map = mapJ;
        fVar = fVar2;
        AbstractC0498e.a(fVar, pVar2, b11, function2, i18, z11, i19, 1, map, c0691n, 146800640 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 512);
        i16 = i19;
        z10 = z11;
        i17 = i18;
        function1 = function2;
        b10 = b11;
        pVar = pVar2;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTextKt$BasicText$7(fVar, pVar, b10, function1, i17, z10, i16, map, iV, i20);
        }
    }
}
