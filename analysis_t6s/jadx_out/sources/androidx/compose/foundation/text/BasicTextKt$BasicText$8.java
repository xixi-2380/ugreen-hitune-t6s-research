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
final class BasicTextKt$BasicText$8 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ int $minLines;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ androidx.compose.ui.text.B $style;
    final /* synthetic */ String $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$BasicText$8(String str, androidx.compose.ui.p pVar, androidx.compose.ui.text.B b10, Function1 function1, int i3, boolean z10, int i10, int i11, int i12, int i13) {
        super(2);
        this.$text = str;
        this.$modifier = pVar;
        this.$style = b10;
        this.$onTextLayout = function1;
        this.$overflow = i3;
        this.$softWrap = z10;
        this.$maxLines = i10;
        this.$minLines = i11;
        this.$$changed = i12;
        this.$$default = i13;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x012b  */
    /* JADX WARN: Code duplicated, block: B:107:0x013f  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x0119  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0120  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str;
        int i16;
        int i17;
        boolean z10;
        int i18;
        Function1 function1;
        androidx.compose.ui.text.B b10;
        androidx.compose.ui.p pVar;
        C0699r0 c0699r0S;
        String str2 = this.$text;
        androidx.compose.ui.p pVar2 = this.$modifier;
        androidx.compose.ui.text.B b11 = this.$style;
        Function1 function2 = this.$onTextLayout;
        int i19 = this.$overflow;
        boolean z11 = this.$softWrap;
        int i20 = this.$maxLines;
        int i21 = this.$minLines;
        int iV = C0663c.V(this.$$changed | 1);
        int i22 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1542716361);
        if ((i22 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.f(str2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i23 = i22 & 2;
        if (i23 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.f(pVar2) ? 32 : 16;
        }
        int i24 = i22 & 4;
        if (i24 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(b11) ? 256 : 128;
        }
        int i25 = i22 & 8;
        if (i25 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.h(function2) ? 2048 : 1024;
        }
        int i26 = i22 & 16;
        if (i26 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n.d(i19) ? 16384 : 8192;
        }
        int i27 = i22 & 32;
        if (i27 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n.g(z11) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i22 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n.d(i20)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                i14 = i22 & 128;
                if (i14 != 0) {
                    if ((iV & 29360128) == 0) {
                        if (c0691n.d(i21)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                    }
                    if ((i10 & 23967451) == 4793490 || !c0691n.z()) {
                        if (i23 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i24 != 0) {
                            b11 = androidx.compose.ui.text.B.f12169d;
                        }
                        if (i25 != 0) {
                            function2 = null;
                        }
                        if (i26 != 0) {
                            i19 = 1;
                        }
                        if (i27 != 0) {
                            z11 = true;
                        }
                        if (i12 != 0) {
                            i20 = Integer.MAX_VALUE;
                        }
                        if (i14 != 0) {
                            i21 = 1;
                        }
                        str = str2;
                        AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
                    } else {
                        c0691n.N();
                        str = str2;
                    }
                    i16 = i21;
                    i17 = i20;
                    z10 = z11;
                    i18 = i19;
                    function1 = function2;
                    b10 = b11;
                    pVar = pVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
                    }
                }
                i15 = 12582912;
                i10 |= i15;
                if ((i10 & 23967451) == 4793490) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i25 != 0) {
                        function2 = null;
                    }
                    if (i26 != 0) {
                        i19 = 1;
                    }
                    if (i27 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if (i14 != 0) {
                        i21 = 1;
                    }
                    str = str2;
                    AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i25 != 0) {
                        function2 = null;
                    }
                    if (i26 != 0) {
                        i19 = 1;
                    }
                    if (i27 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if (i14 != 0) {
                        i21 = 1;
                    }
                    str = str2;
                    AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
                }
                i16 = i21;
                i17 = i20;
                z10 = z11;
                i18 = i19;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            i14 = i22 & 128;
            if (i14 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n.d(i21)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                if ((i10 & 23967451) == 4793490) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i25 != 0) {
                        function2 = null;
                    }
                    if (i26 != 0) {
                        i19 = 1;
                    }
                    if (i27 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if (i14 != 0) {
                        i21 = 1;
                    }
                    str = str2;
                    AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i25 != 0) {
                        function2 = null;
                    }
                    if (i26 != 0) {
                        i19 = 1;
                    }
                    if (i27 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if (i14 != 0) {
                        i21 = 1;
                    }
                    str = str2;
                    AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
                }
                i16 = i21;
                i17 = i20;
                z10 = z11;
                i18 = i19;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
                }
            }
            i15 = 12582912;
            i10 |= i15;
            if ((i10 & 23967451) == 4793490) {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i25 != 0) {
                    function2 = null;
                }
                if (i26 != 0) {
                    i19 = 1;
                }
                if (i27 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i21 = 1;
                }
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
            } else {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i25 != 0) {
                    function2 = null;
                }
                if (i26 != 0) {
                    i19 = 1;
                }
                if (i27 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i21 = 1;
                }
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
            }
            i16 = i21;
            i17 = i20;
            z10 = z11;
            i18 = i19;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i22 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n.d(i20)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            i14 = i22 & 128;
            if (i14 != 0) {
                if ((iV & 29360128) == 0) {
                    if (c0691n.d(i21)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                if ((i10 & 23967451) == 4793490) {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i25 != 0) {
                        function2 = null;
                    }
                    if (i26 != 0) {
                        i19 = 1;
                    }
                    if (i27 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if (i14 != 0) {
                        i21 = 1;
                    }
                    str = str2;
                    AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
                } else {
                    if (i23 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i24 != 0) {
                        b11 = androidx.compose.ui.text.B.f12169d;
                    }
                    if (i25 != 0) {
                        function2 = null;
                    }
                    if (i26 != 0) {
                        i19 = 1;
                    }
                    if (i27 != 0) {
                        z11 = true;
                    }
                    if (i12 != 0) {
                        i20 = Integer.MAX_VALUE;
                    }
                    if (i14 != 0) {
                        i21 = 1;
                    }
                    str = str2;
                    AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
                }
                i16 = i21;
                i17 = i20;
                z10 = z11;
                i18 = i19;
                function1 = function2;
                b10 = b11;
                pVar = pVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
                }
            }
            i15 = 12582912;
            i10 |= i15;
            if ((i10 & 23967451) == 4793490) {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i25 != 0) {
                    function2 = null;
                }
                if (i26 != 0) {
                    i19 = 1;
                }
                if (i27 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i21 = 1;
                }
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
            } else {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i25 != 0) {
                    function2 = null;
                }
                if (i26 != 0) {
                    i19 = 1;
                }
                if (i27 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i21 = 1;
                }
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
            }
            i16 = i21;
            i17 = i20;
            z10 = z11;
            i18 = i19;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        i14 = i22 & 128;
        if (i14 != 0) {
            if ((iV & 29360128) == 0) {
                if (c0691n.d(i21)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
            }
            if ((i10 & 23967451) == 4793490) {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i25 != 0) {
                    function2 = null;
                }
                if (i26 != 0) {
                    i19 = 1;
                }
                if (i27 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i21 = 1;
                }
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
            } else {
                if (i23 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i24 != 0) {
                    b11 = androidx.compose.ui.text.B.f12169d;
                }
                if (i25 != 0) {
                    function2 = null;
                }
                if (i26 != 0) {
                    i19 = 1;
                }
                if (i27 != 0) {
                    z11 = true;
                }
                if (i12 != 0) {
                    i20 = Integer.MAX_VALUE;
                }
                if (i14 != 0) {
                    i21 = 1;
                }
                str = str2;
                AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
            }
            i16 = i21;
            i17 = i20;
            z10 = z11;
            i18 = i19;
            function1 = function2;
            b10 = b11;
            pVar = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
            }
        }
        i15 = 12582912;
        i10 |= i15;
        if ((i10 & 23967451) == 4793490) {
            if (i23 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i24 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i25 != 0) {
                function2 = null;
            }
            if (i26 != 0) {
                i19 = 1;
            }
            if (i27 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i20 = Integer.MAX_VALUE;
            }
            if (i14 != 0) {
                i21 = 1;
            }
            str = str2;
            AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
        } else {
            if (i23 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i24 != 0) {
                b11 = androidx.compose.ui.text.B.f12169d;
            }
            if (i25 != 0) {
                function2 = null;
            }
            if (i26 != 0) {
                i19 = 1;
            }
            if (i27 != 0) {
                z11 = true;
            }
            if (i12 != 0) {
                i20 = Integer.MAX_VALUE;
            }
            if (i14 != 0) {
                i21 = 1;
            }
            str = str2;
            AbstractC0498e.b(str, pVar2, b11, function2, i19, z11, i20, i21, c0691n, i10 & 33554430, 256);
        }
        i16 = i21;
        i17 = i20;
        z10 = z11;
        i18 = i19;
        function1 = function2;
        b10 = b11;
        pVar = pVar2;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTextKt$BasicText$8(str, pVar, b10, function1, i18, z10, i17, i16, iV, i22);
        }
    }
}
