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
final class TextFieldDefaults$TextFieldDecorationBox$2 extends Lambda implements Function2 {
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
    final /* synthetic */ Function2 $prefix;
    final /* synthetic */ androidx.compose.ui.graphics.W $shape;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2 $suffix;
    final /* synthetic */ Function2 $supportingText;
    final /* synthetic */ C0629s3 $tmp0_rcvr;
    final /* synthetic */ Function2 $trailingIcon;
    final /* synthetic */ String $value;
    final /* synthetic */ androidx.compose.ui.text.input.G $visualTransformation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$TextFieldDecorationBox$2(C0629s3 c0629s3, String str, Function2 function2, boolean z10, boolean z11, androidx.compose.ui.text.input.G g3, androidx.compose.foundation.interaction.l lVar, boolean z12, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, androidx.compose.ui.graphics.W w, C0624r3 c0624r3, androidx.compose.foundation.layout.U u3, Function2 function10, int i3, int i10, int i11) {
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
        this.$prefix = function7;
        this.$suffix = function8;
        this.$supportingText = function9;
        this.$shape = w;
        this.$colors = c0624r3;
        this.$contentPadding = u3;
        this.$container = function10;
        this.$$changed = i3;
        this.$$changed1 = i10;
        this.$$default = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x027d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0284  */
    /* JADX WARN: Code duplicated, block: B:187:0x0288  */
    /* JADX WARN: Code duplicated, block: B:189:0x0292  */
    /* JADX WARN: Code duplicated, block: B:193:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:214:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x0317  */
    /* JADX WARN: Code duplicated, block: B:218:0x031b  */
    /* JADX WARN: Code duplicated, block: B:219:0x031e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0322  */
    /* JADX WARN: Code duplicated, block: B:222:0x0325  */
    /* JADX WARN: Code duplicated, block: B:224:0x0329  */
    /* JADX WARN: Code duplicated, block: B:225:0x032c  */
    /* JADX WARN: Code duplicated, block: B:227:0x0330  */
    /* JADX WARN: Code duplicated, block: B:229:0x0333  */
    /* JADX WARN: Code duplicated, block: B:231:0x0336  */
    /* JADX WARN: Code duplicated, block: B:234:0x033b  */
    /* JADX WARN: Code duplicated, block: B:237:0x0341  */
    /* JADX WARN: Code duplicated, block: B:238:0x034b  */
    /* JADX WARN: Code duplicated, block: B:241:0x0351  */
    /* JADX WARN: Code duplicated, block: B:242:0x035d  */
    /* JADX WARN: Code duplicated, block: B:245:0x0363 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x0365  */
    /* JADX WARN: Code duplicated, block: B:247:0x036a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0373  */
    /* JADX WARN: Code duplicated, block: B:252:0x0378  */
    /* JADX WARN: Code duplicated, block: B:254:0x039b  */
    /* JADX WARN: Code duplicated, block: B:258:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        String str;
        int i11;
        int i12;
        int i13;
        int i14;
        Function2 function2;
        int i15;
        androidx.compose.ui.graphics.W w;
        C0624r3 c0624r3;
        androidx.compose.foundation.layout.U u3;
        Function2 function3;
        C0629s3 c0629s3;
        C0629s3 c0629s4;
        final androidx.compose.ui.graphics.W wG;
        Function2 function4;
        Function2 function5;
        Function2 function6;
        final C0624r3 c0624r4;
        androidx.compose.foundation.layout.U uD;
        final boolean z10;
        Function2 function2B;
        Function2 function7;
        Function2 function8;
        Function2 function9;
        boolean z11;
        Function2 function10;
        Function2 function11;
        int i16;
        String str2;
        C0629s3 c0629s5;
        Function2 function12;
        androidx.compose.ui.text.input.G g3;
        boolean z12;
        boolean z13;
        C0691n c0691n;
        androidx.compose.ui.graphics.W w3;
        Function2 function13;
        Function2 function14;
        Function2 function15;
        Function2 function16;
        Function2 function17;
        Function2 function18;
        Function2 function19;
        C0699r0 c0699r0S;
        int i17;
        C0629s3 c0629s6 = this.$tmp0_rcvr;
        String str3 = this.$value;
        Function2 function20 = this.$innerTextField;
        final boolean z14 = this.$enabled;
        boolean z15 = this.$singleLine;
        androidx.compose.ui.text.input.G g10 = this.$visualTransformation;
        final androidx.compose.foundation.interaction.l lVar = this.$interactionSource;
        boolean z16 = this.$isError;
        Function2 function21 = this.$label;
        Function2 function22 = this.$placeholder;
        Function2 function23 = this.$leadingIcon;
        Function2 function24 = this.$trailingIcon;
        Function2 function25 = this.$prefix;
        Function2 function26 = this.$suffix;
        Function2 function27 = this.$supportingText;
        androidx.compose.ui.graphics.W w10 = this.$shape;
        C0624r3 c0624r5 = this.$colors;
        androidx.compose.foundation.layout.U u5 = this.$contentPadding;
        Function2 function28 = this.$container;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        Function2 function29 = function26;
        int i18 = this.$$default;
        c0629s6.getClass();
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1042273141);
        if ((i18 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(str3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i18 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function20) ? 32 : 16;
        }
        if ((i18 & 4) != 0) {
            i10 |= 384;
            str = str3;
        } else {
            str = str3;
            if ((iV & 384) == 0) {
                i10 |= c0691n2.g(z14) ? 256 : 128;
            }
        }
        if ((i18 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z15) ? 2048 : 1024;
        }
        int i19 = 8192;
        if ((i18 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.f(g10) ? 16384 : 8192;
        }
        if ((i18 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.f(lVar) ? 131072 : 65536;
        }
        int i20 = i18 & 64;
        int i21 = 524288;
        if (i20 != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.g(z16) ? 1048576 : 524288;
        }
        int i22 = i18 & 128;
        int i23 = 4194304;
        if (i22 != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n2.h(function21) ? 8388608 : 4194304;
        }
        int i24 = i18 & 256;
        int i25 = 33554432;
        if (i24 != 0) {
            i10 |= 100663296;
        } else if ((iV & 100663296) == 0) {
            i10 |= c0691n2.h(function22) ? 67108864 : 33554432;
        }
        int i26 = i18 & 512;
        int i27 = 805306368;
        if (i26 != 0) {
            i10 |= i27;
        } else if ((iV & 805306368) == 0) {
            i27 = c0691n2.h(function23) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i27;
        }
        int i28 = i18 & 1024;
        if (i28 != 0) {
            i11 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i11 = iV2 | (c0691n2.h(function24) ? 4 : 2);
        } else {
            i11 = iV2;
        }
        int i29 = i18 & 2048;
        if (i29 != 0) {
            i11 |= 48;
        } else if ((iV2 & 48) == 0) {
            i11 |= c0691n2.h(function25) ? 32 : 16;
        }
        int i30 = i11;
        int i31 = i18 & 4096;
        if (i31 != 0) {
            i12 = i31;
            i14 = i30 | 384;
            i13 = iV2;
        } else {
            i12 = i31;
            i13 = iV2;
            if ((i13 & 384) == 0) {
                int i32 = c0691n2.h(function29) ? 256 : 128;
                function29 = function29;
                i14 = i30 | i32;
            } else {
                i14 = i30;
            }
        }
        int i33 = i18 & 8192;
        if (i33 != 0) {
            i15 = i14 | 3072;
            function2 = function27;
        } else {
            int i34 = i14;
            if ((i13 & 3072) == 0) {
                function2 = function27;
                i15 = i34 | (c0691n2.h(function2) ? 2048 : 1024);
            } else {
                function2 = function27;
                i15 = i34;
            }
        }
        Function2 function30 = function2;
        if ((i13 & 24576) == 0) {
            if ((i18 & 16384) == 0) {
                w = w10;
                if (c0691n2.f(w)) {
                    i19 = 16384;
                }
            } else {
                w = w10;
            }
            i15 |= i19;
        } else {
            w = w10;
        }
        if ((i13 & 196608) == 0) {
            if ((i18 & 32768) == 0 && c0691n2.f(c0624r3)) {
                c0624r3 = c0624r5;
                i17 = 131072;
            } else {
                c0624r3 = c0624r5;
                c0624r3 = c0624r5;
                i17 = 65536;
            }
            i15 |= i17;
        } else {
            c0624r3 = c0624r5;
        }
        if ((i13 & 1572864) == 0) {
            if ((i18 & DataUtil.SIZE_64K) == 0 && c0691n2.f(u3)) {
                u3 = u5;
                i21 = 1048576;
            }
            u3 = u5;
            u3 = u5;
            i15 |= i21;
        } else {
            u3 = u5;
        }
        int i35 = i18 & 131072;
        if (i35 == 0) {
            if ((i13 & 12582912) == 0) {
                if (c0691n2.h(function3)) {
                    function3 = function28;
                    i23 = 8388608;
                }
                function3 = function28;
                i15 |= i23;
            }
            if ((i18 & 262144) != 0) {
                if ((i13 & 100663296) == 0) {
                    if (c0691n2.f(c0629s3)) {
                        c0629s3 = c0629s6;
                        i25 = 67108864;
                    }
                    c0629s3 = c0629s6;
                    i15 |= i25;
                }
                c0629s4 = c0629s3;
                wG = w;
                if ((i10 & 306783379) != 306783378 && (i15 & 38347923) == 38347922 && c0691n2.z()) {
                    c0691n2.N();
                    function19 = function21;
                    z12 = z15;
                    g3 = g10;
                    i16 = i18;
                    w3 = wG;
                    function14 = function29;
                    str2 = str;
                    function13 = function30;
                    c0629s5 = c0629s4;
                    function18 = function22;
                    function15 = function25;
                    c0691n = c0691n2;
                    function16 = function24;
                    function17 = function23;
                    z13 = z16;
                    function12 = function20;
                } else {
                    c0691n2.P();
                    if ((iV & 1) != 0 || c0691n2.y()) {
                        if (i20 != 0) {
                            z16 = false;
                        }
                        if (i22 != 0) {
                            function4 = null;
                        } else {
                            function4 = function21;
                        }
                        if (i24 != 0) {
                            function5 = null;
                        } else {
                            function5 = function22;
                        }
                        if (i26 != 0) {
                            function6 = null;
                        } else {
                            function6 = function23;
                        }
                        if (i28 != 0) {
                            function24 = null;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        }
                        if (i12 != 0) {
                            function29 = null;
                        }
                        Function2 function31 = i33 == 0 ? function30 : null;
                        if ((i18 & 16384) != 0) {
                            C0629s3 c0629s7 = C0629s3.f10489a;
                            i15 &= -57345;
                            wG = C0629s3.g(c0691n2);
                        } else {
                            wG = wG;
                        }
                        if ((i18 & 32768) != 0) {
                            C0624r3 c0624r3C = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                            i15 &= -458753;
                            c0624r4 = c0624r3C;
                        } else {
                            c0624r4 = c0624r3;
                        }
                        if ((i18 & DataUtil.SIZE_64K) != 0) {
                            if (function4 == null) {
                                uD = C0629s3.e(c0629s4);
                            } else {
                                uD = C0629s3.d(c0629s4);
                            }
                            i15 &= -3670017;
                        } else {
                            uD = u3;
                        }
                        z10 = z16;
                        if (i35 != 0) {
                            function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                    if ((i36 & 3) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                                }
                            });
                        } else {
                            function2B = function3;
                        }
                        function7 = function29;
                        function8 = function4;
                        function9 = function31;
                        z11 = z10;
                        function10 = function5;
                        function11 = function6;
                    } else {
                        c0691n2.N();
                        if ((i18 & 16384) != 0) {
                            i15 &= -57345;
                        }
                        if ((i18 & 32768) != 0) {
                            i15 &= -458753;
                        }
                        if ((i18 & DataUtil.SIZE_64K) != 0) {
                            i15 &= -3670017;
                        }
                        i18 = i18;
                        i10 = i10;
                        c0624r4 = c0624r3;
                        uD = u3;
                        function2B = function3;
                        function7 = function29;
                        function9 = function30;
                        function11 = function23;
                        function8 = function21;
                        function10 = function22;
                        z11 = z16;
                    }
                    c0691n2.r();
                    i16 = i18;
                    str2 = str;
                    c0629s5 = c0629s4;
                    c0629s5.b(str2, function20, z14, z15, g10, lVar, z11, function8, function10, function11, function24, function25, function7, function9, wG, c0624r4, uD, function2B, c0691n2, i10 & 2147483646, i15 & 268435454, 0);
                    function12 = function20;
                    g3 = g10;
                    z12 = z15;
                    z14 = z14;
                    Function2 function32 = function8;
                    z13 = z11;
                    c0691n = c0691n2;
                    function3 = function2B;
                    u3 = uD;
                    c0624r3 = c0624r4;
                    w3 = wG;
                    function13 = function9;
                    function14 = function7;
                    function15 = function25;
                    function16 = function24;
                    function17 = function11;
                    function18 = function10;
                    function19 = function32;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new TextFieldDefaults$TextFieldDecorationBox$2(c0629s5, str2, function12, z14, z12, g3, lVar, z13, function19, function18, function17, function16, function15, function14, function13, w3, c0624r3, u3, function3, iV, i13, i16);
                }
            }
            i15 |= 100663296;
            c0629s3 = c0629s6;
            c0629s4 = c0629s3;
            wG = w;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s8 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C2 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C2;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                } else {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s9 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C3 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C3;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                }
                c0691n2.r();
                i16 = i18;
                str2 = str;
                c0629s5 = c0629s4;
                c0629s5.b(str2, function20, z14, z15, g10, lVar, z11, function8, function10, function11, function24, function25, function7, function9, wG, c0624r4, uD, function2B, c0691n2, i10 & 2147483646, i15 & 268435454, 0);
                function12 = function20;
                g3 = g10;
                z12 = z15;
                z14 = z14;
                Function2 function33 = function8;
                z13 = z11;
                c0691n = c0691n2;
                function3 = function2B;
                u3 = uD;
                c0624r3 = c0624r4;
                w3 = wG;
                function13 = function9;
                function14 = function7;
                function15 = function25;
                function16 = function24;
                function17 = function11;
                function18 = function10;
                function19 = function33;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s10 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C4 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C4;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                } else {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s11 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C5 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C5;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                }
                c0691n2.r();
                i16 = i18;
                str2 = str;
                c0629s5 = c0629s4;
                c0629s5.b(str2, function20, z14, z15, g10, lVar, z11, function8, function10, function11, function24, function25, function7, function9, wG, c0624r4, uD, function2B, c0691n2, i10 & 2147483646, i15 & 268435454, 0);
                function12 = function20;
                g3 = g10;
                z12 = z15;
                z14 = z14;
                Function2 function34 = function8;
                z13 = z11;
                c0691n = c0691n2;
                function3 = function2B;
                u3 = uD;
                c0624r3 = c0624r4;
                w3 = wG;
                function13 = function9;
                function14 = function7;
                function15 = function25;
                function16 = function24;
                function17 = function11;
                function18 = function10;
                function19 = function34;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextFieldDefaults$TextFieldDecorationBox$2(c0629s5, str2, function12, z14, z12, g3, lVar, z13, function19, function18, function17, function16, function15, function14, function13, w3, c0624r3, u3, function3, iV, i13, i16);
            }
        }
        i15 |= 12582912;
        function3 = function28;
        if ((i18 & 262144) != 0) {
            if ((i13 & 100663296) == 0) {
                if (c0691n2.f(c0629s3)) {
                    c0629s3 = c0629s6;
                    i25 = 67108864;
                }
                c0629s3 = c0629s6;
                i15 |= i25;
            }
            c0629s4 = c0629s3;
            wG = w;
            if ((i10 & 306783379) != 306783378) {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s12 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C6 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C6;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                } else {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s13 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C7 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C7;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                }
                c0691n2.r();
                i16 = i18;
                str2 = str;
                c0629s5 = c0629s4;
                c0629s5.b(str2, function20, z14, z15, g10, lVar, z11, function8, function10, function11, function24, function25, function7, function9, wG, c0624r4, uD, function2B, c0691n2, i10 & 2147483646, i15 & 268435454, 0);
                function12 = function20;
                g3 = g10;
                z12 = z15;
                z14 = z14;
                Function2 function35 = function8;
                z13 = z11;
                c0691n = c0691n2;
                function3 = function2B;
                u3 = uD;
                c0624r3 = c0624r4;
                w3 = wG;
                function13 = function9;
                function14 = function7;
                function15 = function25;
                function16 = function24;
                function17 = function11;
                function18 = function10;
                function19 = function35;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0) {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s14 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C8 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C8;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                } else {
                    if (i20 != 0) {
                        z16 = false;
                    }
                    if (i22 != 0) {
                        function4 = null;
                    } else {
                        function4 = function21;
                    }
                    if (i24 != 0) {
                        function5 = null;
                    } else {
                        function5 = function22;
                    }
                    if (i26 != 0) {
                        function6 = null;
                    } else {
                        function6 = function23;
                    }
                    if (i28 != 0) {
                        function24 = null;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    }
                    if (i12 != 0) {
                        function29 = null;
                    }
                    if (i33 == 0) {
                    }
                    if ((i18 & 16384) != 0) {
                        C0629s3 c0629s15 = C0629s3.f10489a;
                        i15 &= -57345;
                        wG = C0629s3.g(c0691n2);
                    } else {
                        wG = wG;
                    }
                    if ((i18 & 32768) != 0) {
                        C0624r3 c0624r3C9 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                        i15 &= -458753;
                        c0624r4 = c0624r3C9;
                    } else {
                        c0624r4 = c0624r3;
                    }
                    if ((i18 & DataUtil.SIZE_64K) != 0) {
                        if (function4 == null) {
                            uD = C0629s3.e(c0629s4);
                        } else {
                            uD = C0629s3.d(c0629s4);
                        }
                        i15 &= -3670017;
                    } else {
                        uD = u3;
                    }
                    z10 = z16;
                    if (i35 != 0) {
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                                if ((i36 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                            }
                        });
                    } else {
                        function2B = function3;
                    }
                    function7 = function29;
                    function8 = function4;
                    function9 = function31;
                    z11 = z10;
                    function10 = function5;
                    function11 = function6;
                }
                c0691n2.r();
                i16 = i18;
                str2 = str;
                c0629s5 = c0629s4;
                c0629s5.b(str2, function20, z14, z15, g10, lVar, z11, function8, function10, function11, function24, function25, function7, function9, wG, c0624r4, uD, function2B, c0691n2, i10 & 2147483646, i15 & 268435454, 0);
                function12 = function20;
                g3 = g10;
                z12 = z15;
                z14 = z14;
                Function2 function36 = function8;
                z13 = z11;
                c0691n = c0691n2;
                function3 = function2B;
                u3 = uD;
                c0624r3 = c0624r4;
                w3 = wG;
                function13 = function9;
                function14 = function7;
                function15 = function25;
                function16 = function24;
                function17 = function11;
                function18 = function10;
                function19 = function36;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextFieldDefaults$TextFieldDecorationBox$2(c0629s5, str2, function12, z14, z12, g3, lVar, z13, function19, function18, function17, function16, function15, function14, function13, w3, c0624r3, u3, function3, iV, i13, i16);
            }
        }
        i15 |= 100663296;
        c0629s3 = c0629s6;
        c0629s4 = c0629s3;
        wG = w;
        if ((i10 & 306783379) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i20 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function21;
                }
                if (i24 != 0) {
                    function5 = null;
                } else {
                    function5 = function22;
                }
                if (i26 != 0) {
                    function6 = null;
                } else {
                    function6 = function23;
                }
                if (i28 != 0) {
                    function24 = null;
                }
                if (i29 != 0) {
                    function25 = null;
                }
                if (i12 != 0) {
                    function29 = null;
                }
                if (i33 == 0) {
                }
                if ((i18 & 16384) != 0) {
                    C0629s3 c0629s16 = C0629s3.f10489a;
                    i15 &= -57345;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = wG;
                }
                if ((i18 & 32768) != 0) {
                    C0624r3 c0624r3C10 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                    i15 &= -458753;
                    c0624r4 = c0624r3C10;
                } else {
                    c0624r4 = c0624r3;
                }
                if ((i18 & DataUtil.SIZE_64K) != 0) {
                    if (function4 == null) {
                        uD = C0629s3.e(c0629s4);
                    } else {
                        uD = C0629s3.d(c0629s4);
                    }
                    i15 &= -3670017;
                } else {
                    uD = u3;
                }
                z10 = z16;
                if (i35 != 0) {
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                            if ((i36 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                } else {
                    function2B = function3;
                }
                function7 = function29;
                function8 = function4;
                function9 = function31;
                z11 = z10;
                function10 = function5;
                function11 = function6;
            } else {
                if (i20 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function21;
                }
                if (i24 != 0) {
                    function5 = null;
                } else {
                    function5 = function22;
                }
                if (i26 != 0) {
                    function6 = null;
                } else {
                    function6 = function23;
                }
                if (i28 != 0) {
                    function24 = null;
                }
                if (i29 != 0) {
                    function25 = null;
                }
                if (i12 != 0) {
                    function29 = null;
                }
                if (i33 == 0) {
                }
                if ((i18 & 16384) != 0) {
                    C0629s3 c0629s17 = C0629s3.f10489a;
                    i15 &= -57345;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = wG;
                }
                if ((i18 & 32768) != 0) {
                    C0624r3 c0624r3C11 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                    i15 &= -458753;
                    c0624r4 = c0624r3C11;
                } else {
                    c0624r4 = c0624r3;
                }
                if ((i18 & DataUtil.SIZE_64K) != 0) {
                    if (function4 == null) {
                        uD = C0629s3.e(c0629s4);
                    } else {
                        uD = C0629s3.d(c0629s4);
                    }
                    i15 &= -3670017;
                } else {
                    uD = u3;
                }
                z10 = z16;
                if (i35 != 0) {
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                            if ((i36 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                } else {
                    function2B = function3;
                }
                function7 = function29;
                function8 = function4;
                function9 = function31;
                z11 = z10;
                function10 = function5;
                function11 = function6;
            }
            c0691n2.r();
            i16 = i18;
            str2 = str;
            c0629s5 = c0629s4;
            c0629s5.b(str2, function20, z14, z15, g10, lVar, z11, function8, function10, function11, function24, function25, function7, function9, wG, c0624r4, uD, function2B, c0691n2, i10 & 2147483646, i15 & 268435454, 0);
            function12 = function20;
            g3 = g10;
            z12 = z15;
            z14 = z14;
            Function2 function37 = function8;
            z13 = z11;
            c0691n = c0691n2;
            function3 = function2B;
            u3 = uD;
            c0624r3 = c0624r4;
            w3 = wG;
            function13 = function9;
            function14 = function7;
            function15 = function25;
            function16 = function24;
            function17 = function11;
            function18 = function10;
            function19 = function37;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i20 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function21;
                }
                if (i24 != 0) {
                    function5 = null;
                } else {
                    function5 = function22;
                }
                if (i26 != 0) {
                    function6 = null;
                } else {
                    function6 = function23;
                }
                if (i28 != 0) {
                    function24 = null;
                }
                if (i29 != 0) {
                    function25 = null;
                }
                if (i12 != 0) {
                    function29 = null;
                }
                if (i33 == 0) {
                }
                if ((i18 & 16384) != 0) {
                    C0629s3 c0629s18 = C0629s3.f10489a;
                    i15 &= -57345;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = wG;
                }
                if ((i18 & 32768) != 0) {
                    C0624r3 c0624r3C12 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                    i15 &= -458753;
                    c0624r4 = c0624r3C12;
                } else {
                    c0624r4 = c0624r3;
                }
                if ((i18 & DataUtil.SIZE_64K) != 0) {
                    if (function4 == null) {
                        uD = C0629s3.e(c0629s4);
                    } else {
                        uD = C0629s3.d(c0629s4);
                    }
                    i15 &= -3670017;
                } else {
                    uD = u3;
                }
                z10 = z16;
                if (i35 != 0) {
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                            if ((i36 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                } else {
                    function2B = function3;
                }
                function7 = function29;
                function8 = function4;
                function9 = function31;
                z11 = z10;
                function10 = function5;
                function11 = function6;
            } else {
                if (i20 != 0) {
                    z16 = false;
                }
                if (i22 != 0) {
                    function4 = null;
                } else {
                    function4 = function21;
                }
                if (i24 != 0) {
                    function5 = null;
                } else {
                    function5 = function22;
                }
                if (i26 != 0) {
                    function6 = null;
                } else {
                    function6 = function23;
                }
                if (i28 != 0) {
                    function24 = null;
                }
                if (i29 != 0) {
                    function25 = null;
                }
                if (i12 != 0) {
                    function29 = null;
                }
                if (i33 == 0) {
                }
                if ((i18 & 16384) != 0) {
                    C0629s3 c0629s19 = C0629s3.f10489a;
                    i15 &= -57345;
                    wG = C0629s3.g(c0691n2);
                } else {
                    wG = wG;
                }
                if ((i18 & 32768) != 0) {
                    C0624r3 c0624r3C13 = C0629s3.c(c0691n2, (i15 >> 24) & 14);
                    i15 &= -458753;
                    c0624r4 = c0624r3C13;
                } else {
                    c0624r4 = c0624r3;
                }
                if ((i18 & DataUtil.SIZE_64K) != 0) {
                    if (function4 == null) {
                        uD = C0629s3.e(c0629s4);
                    } else {
                        uD = C0629s3.d(c0629s4);
                    }
                    i15 &= -3670017;
                } else {
                    uD = u3;
                }
                z10 = z16;
                if (i35 != 0) {
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, 2023266550, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$TextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i36) {
                            if ((i36 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0629s3.f10489a.a(z14, z10, lVar, c0624r4, wG, interfaceC0683j2, 196608, 0);
                        }
                    });
                } else {
                    function2B = function3;
                }
                function7 = function29;
                function8 = function4;
                function9 = function31;
                z11 = z10;
                function10 = function5;
                function11 = function6;
            }
            c0691n2.r();
            i16 = i18;
            str2 = str;
            c0629s5 = c0629s4;
            c0629s5.b(str2, function20, z14, z15, g10, lVar, z11, function8, function10, function11, function24, function25, function7, function9, wG, c0624r4, uD, function2B, c0691n2, i10 & 2147483646, i15 & 268435454, 0);
            function12 = function20;
            g3 = g10;
            z12 = z15;
            z14 = z14;
            Function2 function38 = function8;
            z13 = z11;
            c0691n = c0691n2;
            function3 = function2B;
            u3 = uD;
            c0624r3 = c0624r4;
            w3 = wG;
            function13 = function9;
            function14 = function7;
            function15 = function25;
            function16 = function24;
            function17 = function11;
            function18 = function10;
            function19 = function38;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextFieldDefaults$TextFieldDecorationBox$2(c0629s5, str2, function12, z14, z12, g3, lVar, z13, function19, function18, function17, function16, function15, function14, function13, w3, c0624r3, u3, function3, iV, i13, i16);
        }
    }
}
