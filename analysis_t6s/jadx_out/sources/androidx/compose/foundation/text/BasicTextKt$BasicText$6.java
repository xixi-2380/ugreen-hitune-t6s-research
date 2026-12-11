package androidx.compose.foundation.text;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicTextKt$BasicText$6 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ String $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$BasicText$6(String str, androidx.compose.ui.p pVar, androidx.compose.ui.text.B b10, Function1 function1, int i3, boolean z10, int i10, int i11, int i12) {
        super(2);
        this.$text = str;
        this.$modifier = pVar;
        this.$style = b10;
        this.$onTextLayout = function1;
        this.$overflow = i3;
        this.$softWrap = z10;
        this.$maxLines = i10;
        this.$$changed = i11;
        this.$$default = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x012f  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        C0691n c0691n;
        String str;
        int i14;
        boolean z10;
        int i15;
        Function1 function1;
        androidx.compose.ui.text.B b10;
        androidx.compose.ui.p pVar;
        C0699r0 c0699r0S;
        String str2 = this.$text;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.text.B b11 = this.$style;
        Function1 function2 = this.$onTextLayout;
        int i16 = this.$overflow;
        boolean z11 = this.$softWrap;
        int i17 = this.$maxLines;
        int iV = C0663c.V(this.$$changed | 1);
        int i18 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1022429478);
        if ((i18 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(str2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i19 = i18 & 2;
        if (i19 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.f(pVar2) ? 32 : 16;
        }
        int i20 = i18 & 4;
        if (i20 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n2.f(b11) ? 256 : 128;
        }
        int i21 = i18 & 8;
        if (i21 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.h(function2) ? 2048 : 1024;
        }
        int i22 = i18 & 16;
        if (i22 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.d(i16) ? 16384 : 8192;
        }
        int i23 = i18 & 32;
        if (i23 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.g(z11) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i18 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.d(i17)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                if ((i10 & 2995931) == 599186 || !c0691n2.z()) {
                    if (i19 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i20 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i21 != 0) {
                        function2 = null;
                    }
                    if (i22 != 0) {
                        i16 = 1;
                    }
                    if (i23 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i17 = Integer.MAX_VALUE;
                    }
                    c0691n = c0691n2;
                    str = str2;
                    AbstractC0498e.b(str, pVar2, b11, function2, i16, z11, i17, 1, c0691n, 12582912 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 256);
                } else {
                    c0691n2.N();
                    c0691n = c0691n2;
                    str = str2;
                }
                i14 = i17;
                z10 = z11;
                i15 = i16;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$6(str, pVar, b10, function1, i15, z10, i14, iV, i18);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            if ((i10 & 2995931) == 599186) {
                if (i19 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i20 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i21 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    i16 = 1;
                }
                if (i23 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i17 = Integer.MAX_VALUE;
                }
                c0691n = c0691n2;
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i16, z11, i17, 1, c0691n, 12582912 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 256);
            } else {
                if (i19 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i20 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i21 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    i16 = 1;
                }
                if (i23 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i17 = Integer.MAX_VALUE;
                }
                c0691n = c0691n2;
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i16, z11, i17, 1, c0691n, 12582912 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 256);
            }
            i14 = i17;
            z10 = z11;
            i15 = i16;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$6(str, pVar, b10, function1, i15, z10, i14, iV, i18);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i18 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.d(i17)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            if ((i10 & 2995931) == 599186) {
                if (i19 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i20 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i21 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    i16 = 1;
                }
                if (i23 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i17 = Integer.MAX_VALUE;
                }
                c0691n = c0691n2;
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i16, z11, i17, 1, c0691n, 12582912 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 256);
            } else {
                if (i19 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i20 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i21 != 0) {
                    function2 = null;
                }
                if (i22 != 0) {
                    i16 = 1;
                }
                if (i23 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i17 = Integer.MAX_VALUE;
                }
                c0691n = c0691n2;
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i16, z11, i17, 1, c0691n, 12582912 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 256);
            }
            i14 = i17;
            z10 = z11;
            i15 = i16;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$6(str, pVar, b10, function1, i15, z10, i14, iV, i18);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        if ((i10 & 2995931) == 599186) {
            if (i19 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i20 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i21 != 0) {
                function2 = null;
            }
            if (i22 != 0) {
                i16 = 1;
            }
            if (i23 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i17 = Integer.MAX_VALUE;
            }
            c0691n = c0691n2;
            str = str2;
            AbstractC0498e.b(str, pVar2, b11, function2, i16, z11, i17, 1, c0691n, 12582912 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 256);
        } else {
            if (i19 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i20 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i21 != 0) {
                function2 = null;
            }
            if (i22 != 0) {
                i16 = 1;
            }
            if (i23 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i17 = Integer.MAX_VALUE;
            }
            c0691n = c0691n2;
            str = str2;
            AbstractC0498e.b(str, pVar2, b11, function2, i16, z11, i17, 1, c0691n, 12582912 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016), 256);
        }
        i14 = i17;
        z10 = z11;
        i15 = i16;
        function1 = function2;
        b10 = b11;
        pVar = pVar2;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTextKt$BasicText$6(str, pVar, b10, function1, i15, z10, i14, iV, i18);
        }
    }
}
