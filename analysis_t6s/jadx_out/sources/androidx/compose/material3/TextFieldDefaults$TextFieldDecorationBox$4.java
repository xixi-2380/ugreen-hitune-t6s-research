package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TextFieldDefaults$TextFieldDecorationBox$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0624r3 $colors;
    final /* synthetic */ Function2 $container;
    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $innerTextField;
    final /* synthetic */ androidx.compose.foundation.interaction.l $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ Function2 $label;
    final /* synthetic */ Function2 $leadingIcon;
    final /* synthetic */ Function2 $placeholder;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2 $supportingText;
    final /* synthetic */ C0629s3 $tmp0_rcvr;
    final /* synthetic */ Function2 $trailingIcon;
    final /* synthetic */ String $value;
    final /* synthetic */ androidx.compose.ui.text.input.G $visualTransformation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$TextFieldDecorationBox$4(C0629s3 c0629s3, String str, Function2 function2, boolean z10, boolean z11, androidx.compose.ui.text.input.G g3, androidx.compose.foundation.interaction.l lVar, boolean z12, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, androidx.compose.ui.graphics.W w, C0624r3 c0624r3, androidx.compose.foundation.layout.U u3, Function2 function8, int i3, int i10, int i11) {
        super(2);
        this.$tmp0_rcvr = c0629s3;
        this.$value = str;
        this.$innerTextField = function2;
        this.$enabled = z10;
        this.$singleLine = z11;
        this.$visualTransformation = g3;
        this.$interactionSource = lVar;
        this.$isError = z12;
        this.$label = function3;
        this.$placeholder = function4;
        this.$leadingIcon = function5;
        this.$trailingIcon = function6;
        this.$supportingText = function7;
        this.$shape = w;
        this.$colors = c0624r3;
        this.$contentPadding = u3;
        this.$container = function8;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0270  */
    /* JADX WARN: Code duplicated, block: B:180:0x027a  */
    /* JADX WARN: Code duplicated, block: B:193:0x02a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:198:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:200:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:201:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:203:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:204:0x02be  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:208:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:211:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:212:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:215:0x02da  */
    /* JADX WARN: Code duplicated, block: B:216:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:221:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:223:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:226:0x0304  */
    /* JADX WARN: Code duplicated, block: B:227:0x0325  */
    /* JADX WARN: Code duplicated, block: B:231:0x0396  */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        String str;
        int i11;
        androidx.compose.ui.graphics.W w;
        C0624r3 c0624r3;
        androidx.compose.foundation.layout.U u3;
        int i12;
        Function2 function2;
        int i13;
        androidx.compose.foundation.layout.U u5;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        final androidx.compose.ui.graphics.W wG;
        final C0624r3 c0624r4;
        int i14;
        androidx.compose.foundation.layout.U u9;
        final boolean z10;
        C0624r3 c0624r5;
        Function2 function2B;
        Function2 function6;
        androidx.compose.foundation.layout.U u10;
        boolean z11;
        Function2 function7;
        androidx.compose.ui.graphics.W w3;
        Function2 function8;
        androidx.compose.foundation.layout.W wD;
        C0691n c0691n;
        C0629s3 c0629s3;
        String str2;
        Function2 function9;
        int i15;
        androidx.compose.ui.text.input.G g3;
        boolean z12;
        Function2 function10;
        Function2 function11;
        androidx.compose.ui.graphics.W w10;
        C0624r3 c0624r6;
        androidx.compose.foundation.layout.U u11;
        Function2 function12;
        Function2 function13;
        Function2 function14;
        boolean z13;
        C0699r0 c0699r0S;
        C0629s3 c0629s4 = this.$tmp0_rcvr;
        String str3 = this.$value;
        Function2 function15 = this.$innerTextField;
        final boolean z14 = this.$enabled;
        boolean z15 = this.$singleLine;
        androidx.compose.ui.text.input.G g10 = this.$visualTransformation;
        final androidx.compose.foundation.interaction.l lVar = this.$interactionSource;
        boolean z16 = this.$isError;
        Function2 function16 = this.$label;
        Function2 function17 = this.$placeholder;
        Function2 function18 = this.$leadingIcon;
        Function2 function19 = this.$trailingIcon;
        Function2 function20 = this.$supportingText;
        androidx.compose.ui.graphics.W w11 = this.$shape;
        C0624r3 c0624r7 = this.$colors;
        C0629s3 c0629s5 = c0629s4;
        androidx.compose.foundation.layout.U u12 = this.$contentPadding;
        Function2 function21 = this.$container;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        int i16 = this.$$default;
        c0629s5.getClass();
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1224712461);
        if ((i16 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(str3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i16 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function15) ? 32 : 16;
        }
        int i17 = 128;
        if ((i16 & 4) != 0) {
            i10 |= 384;
            str = str3;
        } else {
            str = str3;
            if ((iV & 384) == 0) {
                i10 |= c0691n2.g(z14) ? 256 : 128;
            }
        }
        int i18 = 1024;
        if ((i16 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z15) ? 2048 : 1024;
        }
        int i19 = 8192;
        if ((i16 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.f(g10) ? 16384 : 8192;
        }
        int i20 = 131072;
        if ((i16 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.f(lVar) ? 131072 : 65536;
        }
        int i21 = i16 & 64;
        if (i21 != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.g(z16) ? 1048576 : 524288;
        }
        int i22 = i16 & 128;
        int i23 = 12582912;
        if (i22 != 0) {
            i10 |= i23;
        } else if ((iV & 12582912) == 0) {
            i23 = c0691n2.h(function16) ? 8388608 : 4194304;
            i10 |= i23;
        }
        int i24 = i16 & 256;
        int i25 = 100663296;
        if (i24 != 0) {
            i10 |= i25;
        } else if ((iV & 100663296) == 0) {
            i25 = c0691n2.h(function17) ? 67108864 : 33554432;
            i10 |= i25;
        }
        int i26 = i16 & 512;
        int i27 = 805306368;
        if (i26 != 0) {
            i10 |= i27;
        } else if ((iV & 805306368) == 0) {
            i27 = c0691n2.h(function18) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i27;
        }
        int i28 = i16 & 1024;
        if (i28 != 0) {
            i11 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i11 = iV2 | (c0691n2.h(function19) ? 4 : 2);
        } else {
            i11 = iV2;
        }
        int i29 = i16 & 2048;
        if (i29 != 0) {
            i11 |= 48;
        } else if ((iV2 & 48) == 0) {
            i11 |= c0691n2.h(function20) ? 32 : 16;
        }
        if ((iV2 & 384) == 0) {
            if ((i16 & 4096) == 0) {
                w = w11;
                if (c0691n2.f(w)) {
                    i17 = 256;
                }
            } else {
                w = w11;
            }
            i11 |= i17;
        } else {
            w = w11;
        }
        androidx.compose.ui.graphics.W w12 = w;
        if ((iV2 & 3072) == 0) {
            if ((i16 & 8192) == 0) {
                c0624r3 = c0624r7;
                if (c0691n2.f(c0624r3)) {
                    i18 = 2048;
                }
            } else {
                c0624r3 = c0624r7;
            }
            i11 |= i18;
        } else {
            c0624r3 = c0624r7;
        }
        C0624r3 c0624r8 = c0624r3;
        if ((iV2 & 24576) == 0) {
            if ((i16 & 16384) == 0) {
                u3 = u12;
                if (c0691n2.f(u3)) {
                    i19 = 16384;
                }
            } else {
                u3 = u12;
            }
            i11 |= i19;
        } else {
            u3 = u12;
        }
        int i30 = i16 & 32768;
        if (i30 != 0) {
            i11 |= 196608;
            i12 = iV2;
            function2 = function21;
        } else {
            i12 = iV2;
            if ((iV2 & 196608) == 0) {
                if (!c0691n2.h(function2)) {
                    function2 = function21;
                    i20 = 65536;
                }
                function2 = function21;
                i11 |= i20;
            }
        }
        function2 = function21;
        if ((i16 & DataUtil.SIZE_64K) == 0) {
            if ((i12 & 1572864) == 0) {
                i11 |= c0691n2.f(c0629s5) ? 1048576 : 524288;
                c0629s5 = c0629s5;
            }
            i13 = i11;
            u5 = u3;
            if ((i10 & 306783379) != 306783378 && (599187 & i13) == 599186 && c0691n2.z()) {
                c0691n2.N();
                function14 = function16;
                z12 = z15;
                i15 = i16;
                c0629s3 = c0629s5;
                c0624r6 = c0624r8;
                w10 = w12;
                function9 = function15;
                str2 = str;
                u11 = u5;
                c0691n = c0691n2;
                function11 = function20;
                function10 = function19;
                function12 = function18;
                z13 = z16;
                g3 = g10;
                function13 = function17;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0 || c0691n2.y()) {
                    if (i21 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function3 = null;
                    } else {
                        function3 = function16;
                    }
                    if (i24 != 0) {
                        function4 = null;
                    } else {
                        function4 = function17;
                    }
                    if (i26 != 0) {
                        function5 = null;
                    } else {
                        function5 = function18;
                    }
                    if (i28 != 0) {
                        function19 = null;
                    }
                    if (i29 != 0) {
                        function20 = null;
                    }
                    if ((i16 & 4096) != 0) {
                        C0629s3 c0629s6 = C0629s3.f10489a;
                        i13 &= -897;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = w12;
                    }
                    if ((i16 & 8192) != 0) {
                        C0624r3 c0624r3C = C0629s3.c(c0691n2, (i13 >> 18) & 14);
                        i13 &= -7169;
                        c0624r4 = c0624r3C;
                    } else {
                        c0624r4 = c0624r8;
                    }
                    if ((i16 & 16384) != 0) {
                        if (function3 == null) {
                            wD = C0629s3.e(c0629s5);
                        } else {
                            wD = C0629s3.d(c0629s5);
                        }
                        androidx.compose.foundation.layout.W w13 = wD;
                        i14 = i13 & (-57345);
                        u9 = w13;
                    } else {
                        i14 = i13;
                        u9 = u5;
                    }
                    z10 = z16;
                    if (i30 != 0) {
                        u10 = u9;
                        i13 = i14;
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1171460386, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i31) {
                                if ((i31 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                        c0624r5 = c0624r4;
                        function6 = function5;
                        z11 = z10;
                        w3 = wG;
                        function8 = function3;
                        function7 = function4;
                    } else {
                        c0624r5 = c0624r4;
                        function2B = function2;
                        function6 = function5;
                        u10 = u9;
                        i13 = i14;
                        z11 = z10;
                        function7 = function4;
                        w3 = wG;
                        function8 = function3;
                    }
                } else {
                    c0691n2.N();
                    if ((i16 & 4096) != 0) {
                        i13 &= -897;
                    }
                    if ((i16 & 8192) != 0) {
                        i13 &= -7169;
                    }
                    if ((i16 & 16384) != 0) {
                        i13 &= -57345;
                    }
                    c0624r5 = c0624r8;
                    w3 = w12;
                    function6 = function18;
                    function2B = function2;
                    u10 = u5;
                    function8 = function16;
                    function7 = function17;
                    z11 = z16;
                }
                c0691n2.r();
                int i31 = 2147483646 & i10;
                int i32 = (i13 & 14) | 432;
                int i33 = i13 << 6;
                c0691n = c0691n2;
                int i34 = (i33 & 7168) | i32 | (57344 & i33) | (458752 & i33) | (3670016 & i33) | (29360128 & i33) | (i33 & 234881024);
                c0629s3 = c0629s5;
                str2 = str;
                Function2 function22 = function20;
                function9 = function15;
                i15 = i16;
                c0629s3.b(str2, function9, z14, z15, g10, lVar, z11, function8, function7, function6, function19, null, null, function22, w3, c0624r5, u10, function2B, c0691n, i31, i34, 0);
                z14 = z14;
                g3 = g10;
                z12 = z15;
                function10 = function19;
                function11 = function22;
                w10 = w3;
                c0624r6 = c0624r5;
                u11 = u10;
                function2 = function2B;
                function12 = function6;
                function13 = function7;
                function14 = function8;
                z13 = z11;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextFieldDefaults$TextFieldDecorationBox$4(c0629s3, str2, function9, z14, z12, g3, lVar, z13, function14, function13, function12, function10, function11, w10, c0624r6, u11, function2, iV, i12, i15);
            }
        }
        i11 |= 1572864;
        i13 = i11;
        u5 = u3;
        if ((i10 & 306783379) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i21 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function3 = null;
                } else {
                    function3 = function16;
                }
                if (i24 != 0) {
                    function4 = null;
                } else {
                    function4 = function17;
                }
                if (i26 != 0) {
                    function5 = null;
                } else {
                    function5 = function18;
                }
                if (i28 != 0) {
                    function19 = null;
                }
                if (i29 != 0) {
                    function20 = null;
                }
                if ((i16 & 4096) != 0) {
                    C0629s3 c0629s7 = C0629s3.f10489a;
                    i13 &= -897;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = w12;
                }
                if ((i16 & 8192) != 0) {
                    C0624r3 c0624r3C2 = C0629s3.c(c0691n2, (i13 >> 18) & 14);
                    i13 &= -7169;
                    c0624r4 = c0624r3C2;
                } else {
                    c0624r4 = c0624r8;
                }
                if ((i16 & 16384) != 0) {
                    if (function3 == null) {
                        wD = C0629s3.e(c0629s5);
                    } else {
                        wD = C0629s3.d(c0629s5);
                    }
                    androidx.compose.foundation.layout.W w14 = wD;
                    i14 = i13 & (-57345);
                    u9 = w14;
                } else {
                    i14 = i13;
                    u9 = u5;
                }
                z10 = z16;
                if (i30 != 0) {
                    u10 = u9;
                    i13 = i14;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1171460386, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i35) {
                            if ((i35 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                    c0624r5 = c0624r4;
                    function6 = function5;
                    z11 = z10;
                    w3 = wG;
                    function8 = function3;
                    function7 = function4;
                } else {
                    c0624r5 = c0624r4;
                    function2B = function2;
                    function6 = function5;
                    u10 = u9;
                    i13 = i14;
                    z11 = z10;
                    function7 = function4;
                    w3 = wG;
                    function8 = function3;
                }
            } else {
                if (i21 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function3 = null;
                } else {
                    function3 = function16;
                }
                if (i24 != 0) {
                    function4 = null;
                } else {
                    function4 = function17;
                }
                if (i26 != 0) {
                    function5 = null;
                } else {
                    function5 = function18;
                }
                if (i28 != 0) {
                    function19 = null;
                }
                if (i29 != 0) {
                    function20 = null;
                }
                if ((i16 & 4096) != 0) {
                    C0629s3 c0629s8 = C0629s3.f10489a;
                    i13 &= -897;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = w12;
                }
                if ((i16 & 8192) != 0) {
                    C0624r3 c0624r3C3 = C0629s3.c(c0691n2, (i13 >> 18) & 14);
                    i13 &= -7169;
                    c0624r4 = c0624r3C3;
                } else {
                    c0624r4 = c0624r8;
                }
                if ((i16 & 16384) != 0) {
                    if (function3 == null) {
                        wD = C0629s3.e(c0629s5);
                    } else {
                        wD = C0629s3.d(c0629s5);
                    }
                    androidx.compose.foundation.layout.W w15 = wD;
                    i14 = i13 & (-57345);
                    u9 = w15;
                } else {
                    i14 = i13;
                    u9 = u5;
                }
                z10 = z16;
                if (i30 != 0) {
                    u10 = u9;
                    i13 = i14;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1171460386, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i35) {
                            if ((i35 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                    c0624r5 = c0624r4;
                    function6 = function5;
                    z11 = z10;
                    w3 = wG;
                    function8 = function3;
                    function7 = function4;
                } else {
                    c0624r5 = c0624r4;
                    function2B = function2;
                    function6 = function5;
                    u10 = u9;
                    i13 = i14;
                    z11 = z10;
                    function7 = function4;
                    w3 = wG;
                    function8 = function3;
                }
            }
            c0691n2.r();
            int i35 = 2147483646 & i10;
            int i36 = (i13 & 14) | 432;
            int i37 = i13 << 6;
            c0691n = c0691n2;
            int i38 = (i37 & 7168) | i36 | (57344 & i37) | (458752 & i37) | (3670016 & i37) | (29360128 & i37) | (i37 & 234881024);
            c0629s3 = c0629s5;
            str2 = str;
            Function2 function23 = function20;
            function9 = function15;
            i15 = i16;
            c0629s3.b(str2, function9, z14, z15, g10, lVar, z11, function8, function7, function6, function19, null, null, function23, w3, c0624r5, u10, function2B, c0691n, i35, i38, 0);
            z14 = z14;
            g3 = g10;
            z12 = z15;
            function10 = function19;
            function11 = function23;
            w10 = w3;
            c0624r6 = c0624r5;
            u11 = u10;
            function2 = function2B;
            function12 = function6;
            function13 = function7;
            function14 = function8;
            z13 = z11;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i21 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function3 = null;
                } else {
                    function3 = function16;
                }
                if (i24 != 0) {
                    function4 = null;
                } else {
                    function4 = function17;
                }
                if (i26 != 0) {
                    function5 = null;
                } else {
                    function5 = function18;
                }
                if (i28 != 0) {
                    function19 = null;
                }
                if (i29 != 0) {
                    function20 = null;
                }
                if ((i16 & 4096) != 0) {
                    C0629s3 c0629s9 = C0629s3.f10489a;
                    i13 &= -897;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = w12;
                }
                if ((i16 & 8192) != 0) {
                    C0624r3 c0624r3C4 = C0629s3.c(c0691n2, (i13 >> 18) & 14);
                    i13 &= -7169;
                    c0624r4 = c0624r3C4;
                } else {
                    c0624r4 = c0624r8;
                }
                if ((i16 & 16384) != 0) {
                    if (function3 == null) {
                        wD = C0629s3.e(c0629s5);
                    } else {
                        wD = C0629s3.d(c0629s5);
                    }
                    androidx.compose.foundation.layout.W w16 = wD;
                    i14 = i13 & (-57345);
                    u9 = w16;
                } else {
                    i14 = i13;
                    u9 = u5;
                }
                z10 = z16;
                if (i30 != 0) {
                    u10 = u9;
                    i13 = i14;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1171460386, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i39) {
                            if ((i39 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                    c0624r5 = c0624r4;
                    function6 = function5;
                    z11 = z10;
                    w3 = wG;
                    function8 = function3;
                    function7 = function4;
                } else {
                    c0624r5 = c0624r4;
                    function2B = function2;
                    function6 = function5;
                    u10 = u9;
                    i13 = i14;
                    z11 = z10;
                    function7 = function4;
                    w3 = wG;
                    function8 = function3;
                }
            } else {
                if (i21 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function3 = null;
                } else {
                    function3 = function16;
                }
                if (i24 != 0) {
                    function4 = null;
                } else {
                    function4 = function17;
                }
                if (i26 != 0) {
                    function5 = null;
                } else {
                    function5 = function18;
                }
                if (i28 != 0) {
                    function19 = null;
                }
                if (i29 != 0) {
                    function20 = null;
                }
                if ((i16 & 4096) != 0) {
                    C0629s3 c0629s10 = C0629s3.f10489a;
                    i13 &= -897;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = w12;
                }
                if ((i16 & 8192) != 0) {
                    C0624r3 c0624r3C5 = C0629s3.c(c0691n2, (i13 >> 18) & 14);
                    i13 &= -7169;
                    c0624r4 = c0624r3C5;
                } else {
                    c0624r4 = c0624r8;
                }
                if ((i16 & 16384) != 0) {
                    if (function3 == null) {
                        wD = C0629s3.e(c0629s5);
                    } else {
                        wD = C0629s3.d(c0629s5);
                    }
                    androidx.compose.foundation.layout.W w17 = wD;
                    i14 = i13 & (-57345);
                    u9 = w17;
                } else {
                    i14 = i13;
                    u9 = u5;
                }
                z10 = z16;
                if (i30 != 0) {
                    u10 = u9;
                    i13 = i14;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1171460386, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i39) {
                            if ((i39 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                    c0624r5 = c0624r4;
                    function6 = function5;
                    z11 = z10;
                    w3 = wG;
                    function8 = function3;
                    function7 = function4;
                } else {
                    c0624r5 = c0624r4;
                    function2B = function2;
                    function6 = function5;
                    u10 = u9;
                    i13 = i14;
                    z11 = z10;
                    function7 = function4;
                    w3 = wG;
                    function8 = function3;
                }
            }
            c0691n2.r();
            int i39 = 2147483646 & i10;
            int i310 = (i13 & 14) | 432;
            int i311 = i13 << 6;
            c0691n = c0691n2;
            int i312 = (i311 & 7168) | i310 | (57344 & i311) | (458752 & i311) | (3670016 & i311) | (29360128 & i311) | (i311 & 234881024);
            c0629s3 = c0629s5;
            str2 = str;
            Function2 function24 = function20;
            function9 = function15;
            i15 = i16;
            c0629s3.b(str2, function9, z14, z15, g10, lVar, z11, function8, function7, function6, function19, null, null, function24, w3, c0624r5, u10, function2B, c0691n, i39, i312, 0);
            z14 = z14;
            g3 = g10;
            z12 = z15;
            function10 = function19;
            function11 = function24;
            w10 = w3;
            c0624r6 = c0624r5;
            u11 = u10;
            function2 = function2B;
            function12 = function6;
            function13 = function7;
            function14 = function8;
            z13 = z11;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextFieldDefaults$TextFieldDecorationBox$4(c0629s3, str2, function9, z14, z12, g3, lVar, z13, function14, function13, function12, function10, function11, w10, c0624r6, u11, function2, iV, i12, i15);
        }
    }
}
