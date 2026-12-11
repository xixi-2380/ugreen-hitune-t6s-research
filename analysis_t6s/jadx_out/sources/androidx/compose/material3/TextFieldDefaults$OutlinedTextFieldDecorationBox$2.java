package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TextFieldDefaults$OutlinedTextFieldDecorationBox$2 extends Lambda implements Function2 {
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
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2 $suffix;
    final /* synthetic */ Function2 $supportingText;
    final /* synthetic */ C0629s3 $tmp0_rcvr;
    final /* synthetic */ Function2 $trailingIcon;
    final /* synthetic */ String $value;
    final /* synthetic */ androidx.compose.ui.text.input.G $visualTransformation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$OutlinedTextFieldDecorationBox$2(C0629s3 c0629s3, String str, Function2 function2, boolean z10, boolean z11, androidx.compose.ui.text.input.G g3, androidx.compose.foundation.interaction.l lVar, boolean z12, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, C0624r3 c0624r3, androidx.compose.foundation.layout.U u3, Function2 function10, int i3, int i10, int i11) {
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

    /* JADX WARN: Code duplicated, block: B:180:0x0292  */
    /* JADX WARN: Code duplicated, block: B:182:0x029f  */
    /* JADX WARN: Code duplicated, block: B:192:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:199:0x02db  */
    /* JADX WARN: Code duplicated, block: B:201:0x02df  */
    /* JADX WARN: Code duplicated, block: B:203:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:207:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:210:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:213:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:214:0x0300  */
    /* JADX WARN: Code duplicated, block: B:217:0x0306  */
    /* JADX WARN: Code duplicated, block: B:218:0x0313  */
    /* JADX WARN: Code duplicated, block: B:220:0x0317  */
    /* JADX WARN: Code duplicated, block: B:222:0x0340  */
    /* JADX WARN: Code duplicated, block: B:226:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v26, types: [androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$1, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        String str;
        int i11;
        int i12;
        int i13;
        int i14;
        Function2 function2;
        int i15;
        C0624r3 c0624r3;
        int i16;
        androidx.compose.foundation.layout.U u3;
        Function2 function3;
        Function2 function4;
        final C0624r3 c0624r3C;
        final boolean z10;
        Function2 function5;
        androidx.compose.foundation.layout.U uD;
        Function2 function2B;
        androidx.compose.foundation.layout.U u5;
        boolean z11;
        Function2 function6;
        androidx.compose.foundation.interaction.l lVar;
        androidx.compose.ui.text.input.G g3;
        boolean z12;
        boolean z13;
        Function2 function7;
        String str2;
        int i17;
        int i18;
        C0691n c0691n;
        Function2 function8;
        Function2 function9;
        Function2 function10;
        Function2 function11;
        Function2 function12;
        Function2 function13;
        Function2 function14;
        C0624r3 c0624r4;
        androidx.compose.foundation.layout.U u9;
        Function2 function15;
        C0699r0 c0699r0S;
        C0629s3 c0629s3 = this.$tmp0_rcvr;
        String str3 = this.$value;
        Function2 function16 = this.$innerTextField;
        final boolean z14 = this.$enabled;
        boolean z15 = this.$singleLine;
        androidx.compose.ui.text.input.G g10 = this.$visualTransformation;
        final androidx.compose.foundation.interaction.l lVar2 = this.$interactionSource;
        boolean z16 = this.$isError;
        Function2 function17 = this.$label;
        Function2 function18 = this.$placeholder;
        Function2 function19 = this.$leadingIcon;
        Function2 function20 = this.$trailingIcon;
        Function2 function21 = this.$prefix;
        Function2 function22 = this.$suffix;
        Function2 function23 = this.$supportingText;
        C0624r3 c0624r5 = this.$colors;
        androidx.compose.foundation.layout.U u10 = this.$contentPadding;
        Function2 function24 = this.$container;
        int iV = C0663c.V(this.$$changed | 1);
        int iV2 = C0663c.V(this.$$changed1);
        Function2 function25 = function22;
        int i19 = this.$$default;
        c0629s3.getClass();
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-789275592);
        if ((i19 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(str3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i19 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function16) ? 32 : 16;
        }
        if ((i19 & 4) != 0) {
            i10 |= 384;
            str = str3;
        } else {
            str = str3;
            if ((iV & 384) == 0) {
                i10 |= c0691n2.g(z14) ? 256 : 128;
            }
        }
        if ((i19 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z15) ? 2048 : 1024;
        }
        int i20 = 8192;
        if ((i19 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.f(g10) ? 16384 : 8192;
        }
        int i21 = 131072;
        if ((i19 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.f(lVar2) ? 131072 : 65536;
        }
        int i22 = i19 & 64;
        if (i22 != 0) {
            i10 |= 1572864;
        } else if ((iV & 1572864) == 0) {
            i10 |= c0691n2.g(z16) ? 1048576 : 524288;
        }
        boolean z17 = z16;
        int i23 = i19 & 128;
        if (i23 != 0) {
            i10 |= 12582912;
        } else if ((iV & 12582912) == 0) {
            i10 |= c0691n2.h(function17) ? 8388608 : 4194304;
        }
        int i24 = i19 & 256;
        int i25 = 100663296;
        if (i24 != 0) {
            i10 |= i25;
        } else if ((iV & 100663296) == 0) {
            i25 = c0691n2.h(function18) ? 67108864 : 33554432;
            i10 |= i25;
        }
        int i26 = i19 & 512;
        int i27 = 805306368;
        if (i26 != 0) {
            i10 |= i27;
        } else if ((iV & 805306368) == 0) {
            i27 = c0691n2.h(function19) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i27;
        }
        int i28 = i19 & 1024;
        if (i28 != 0) {
            i11 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i11 = iV2 | (c0691n2.h(function20) ? 4 : 2);
        } else {
            i11 = iV2;
        }
        int i29 = i19 & 2048;
        if (i29 != 0) {
            i11 |= 48;
        } else if ((iV2 & 48) == 0) {
            i11 |= c0691n2.h(function21) ? 32 : 16;
        }
        int i30 = i11;
        int i31 = i19 & 4096;
        if (i31 != 0) {
            i14 = i30 | 384;
            i12 = iV2;
            i13 = i31;
        } else {
            i12 = iV2;
            i13 = i31;
            if ((i12 & 384) == 0) {
                int i32 = c0691n2.h(function25) ? 256 : 128;
                function25 = function25;
                i14 = i30 | i32;
            } else {
                i14 = i30;
            }
        }
        int i33 = i19 & 8192;
        if (i33 != 0) {
            i15 = i14 | 3072;
            function2 = function23;
        } else {
            int i34 = i14;
            if ((i12 & 3072) == 0) {
                function2 = function23;
                i15 = i34 | (c0691n2.h(function2) ? 2048 : 1024);
            } else {
                function2 = function23;
                i15 = i34;
            }
        }
        Function2 function26 = function2;
        if ((i12 & 24576) == 0) {
            if ((i19 & 16384) != 0) {
                c0624r3 = c0624r5;
            } else if (c0691n2.f(c0624r3)) {
                c0624r3 = c0624r5;
                i20 = 16384;
            }
            c0624r3 = c0624r5;
            i15 |= i20;
        } else {
            c0624r3 = c0624r5;
        }
        if ((i12 & 196608) == 0) {
            if ((i19 & 32768) == 0) {
                i16 = i12;
                u3 = u10;
                if (!c0691n2.f(u3)) {
                }
                i15 |= i21;
            } else {
                i16 = i12;
                u3 = u10;
            }
            i21 = 65536;
            i15 |= i21;
        } else {
            i16 = i12;
            u3 = u10;
        }
        int i35 = i19 & DataUtil.SIZE_64K;
        if (i35 == 0) {
            if ((i16 & 1572864) == 0) {
                function3 = function24;
                i15 |= c0691n2.h(function3) ? 1048576 : 524288;
            }
            function4 = function3;
            c0624r3C = c0624r3;
            if ((i10 & 306783379) != 306783378 && (i15 & 599187) == 599186 && c0691n2.z()) {
                c0691n2.N();
                c0691n = c0691n2;
                i18 = i19;
                i17 = i16;
                c0624r4 = c0624r3C;
                function13 = function25;
                function14 = function26;
                u9 = u3;
                function15 = function4;
                function12 = function21;
                function11 = function20;
                function10 = function19;
                function9 = function18;
                function8 = function17;
                lVar = lVar2;
                g3 = g10;
                z12 = z15;
                z13 = z14;
                function7 = function16;
                str2 = str;
            } else {
                c0691n2.P();
                if ((iV & 1) != 0 || c0691n2.y()) {
                    if (i22 != 0) {
                        z10 = false;
                    } else {
                        z10 = z17;
                    }
                    if (i23 != 0) {
                        function17 = null;
                    }
                    if (i24 != 0) {
                        function18 = null;
                    }
                    if (i26 != 0) {
                        function19 = null;
                    }
                    if (i28 != 0) {
                        function20 = null;
                    }
                    if (i29 != 0) {
                        function21 = null;
                    }
                    if (i13 != 0) {
                        function25 = null;
                    }
                    function5 = i33 == 0 ? function26 : null;
                    if ((i19 & 16384) != 0) {
                        C0574h2 c0574h2 = C0574h2.f10255a;
                        c0624r3C = C0574h2.c(c0691n2, 6);
                        i15 &= -57345;
                    } else {
                        c0624r3C = c0624r3C;
                    }
                    if ((i19 & 32768) != 0) {
                        i15 &= -458753;
                        uD = C0574h2.d(C0574h2.f10255a);
                    } else {
                        uD = u3;
                    }
                    if (i35 != 0) {
                        u5 = uD;
                        function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1153197597, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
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
                                C0574h2.f10255a.a(z14, z10, lVar2, c0624r3C, null, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j2, 12582912, 112);
                            }
                        });
                        z11 = z10;
                    } else {
                        function2B = function4;
                        u5 = uD;
                        z11 = z10;
                    }
                    function6 = function17;
                } else {
                    c0691n2.N();
                    if ((i19 & 16384) != 0) {
                        i15 &= -57345;
                    }
                    if ((i19 & 32768) != 0) {
                        i15 &= -458753;
                    }
                    i10 = i10;
                    i16 = i16;
                    i15 = i15;
                    function25 = function25;
                    function5 = function26;
                    u5 = u3;
                    function2B = function4;
                    function21 = function21;
                    i19 = i19;
                    function19 = function19;
                    function20 = function20;
                    function6 = function17;
                    function18 = function18;
                    z11 = z17;
                }
                c0691n2.r();
                int i36 = (i15 & 896) | (i15 & 14) | 12582912 | (i15 & 112) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016);
                lVar = lVar2;
                g3 = g10;
                z12 = z15;
                z13 = z14;
                function7 = function16;
                str2 = str;
                i17 = i16;
                i18 = i19;
                c0691n = c0691n2;
                C0574h2.f10255a.b(str2, function7, z13, z12, g3, lVar, z11, function6, function18, function19, function20, function21, function25, function5, c0624r3C, u5, function2B, c0691n, i10 & 2147483646, i36, 0);
                z17 = z11;
                function8 = function6;
                function9 = function18;
                function10 = function19;
                function11 = function20;
                function12 = function21;
                function13 = function25;
                function14 = function5;
                c0624r4 = c0624r3C;
                u9 = u5;
                function15 = function2B;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new TextFieldDefaults$OutlinedTextFieldDecorationBox$2(c0629s3, str2, function7, z13, z12, g3, lVar, z17, function8, function9, function10, function11, function12, function13, function14, c0624r4, u9, function15, iV, i17, i18);
            }
        }
        i15 |= 1572864;
        function3 = function24;
        function4 = function3;
        c0624r3C = c0624r3;
        if ((i10 & 306783379) != 306783378) {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i22 != 0) {
                    z10 = false;
                } else {
                    z10 = z17;
                }
                if (i23 != 0) {
                    function17 = null;
                }
                if (i24 != 0) {
                    function18 = null;
                }
                if (i26 != 0) {
                    function19 = null;
                }
                if (i28 != 0) {
                    function20 = null;
                }
                if (i29 != 0) {
                    function21 = null;
                }
                if (i13 != 0) {
                    function25 = null;
                }
                if (i33 == 0) {
                }
                if ((i19 & 16384) != 0) {
                    C0574h2 c0574h3 = C0574h2.f10255a;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i15 &= -57345;
                } else {
                    c0624r3C = c0624r3C;
                }
                if ((i19 & 32768) != 0) {
                    i15 &= -458753;
                    uD = C0574h2.d(C0574h2.f10255a);
                } else {
                    uD = u3;
                }
                if (i35 != 0) {
                    u5 = uD;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1153197597, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i37) {
                            if ((i37 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0574h2.f10255a.a(z14, z10, lVar2, c0624r3C, null, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j2, 12582912, 112);
                        }
                    });
                    z11 = z10;
                } else {
                    function2B = function4;
                    u5 = uD;
                    z11 = z10;
                }
                function6 = function17;
            } else {
                if (i22 != 0) {
                    z10 = false;
                } else {
                    z10 = z17;
                }
                if (i23 != 0) {
                    function17 = null;
                }
                if (i24 != 0) {
                    function18 = null;
                }
                if (i26 != 0) {
                    function19 = null;
                }
                if (i28 != 0) {
                    function20 = null;
                }
                if (i29 != 0) {
                    function21 = null;
                }
                if (i13 != 0) {
                    function25 = null;
                }
                if (i33 == 0) {
                }
                if ((i19 & 16384) != 0) {
                    C0574h2 c0574h4 = C0574h2.f10255a;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i15 &= -57345;
                } else {
                    c0624r3C = c0624r3C;
                }
                if ((i19 & 32768) != 0) {
                    i15 &= -458753;
                    uD = C0574h2.d(C0574h2.f10255a);
                } else {
                    uD = u3;
                }
                if (i35 != 0) {
                    u5 = uD;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1153197597, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i37) {
                            if ((i37 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0574h2.f10255a.a(z14, z10, lVar2, c0624r3C, null, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j2, 12582912, 112);
                        }
                    });
                    z11 = z10;
                } else {
                    function2B = function4;
                    u5 = uD;
                    z11 = z10;
                }
                function6 = function17;
            }
            c0691n2.r();
            int i37 = (i15 & 896) | (i15 & 14) | 12582912 | (i15 & 112) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016);
            lVar = lVar2;
            g3 = g10;
            z12 = z15;
            z13 = z14;
            function7 = function16;
            str2 = str;
            i17 = i16;
            i18 = i19;
            c0691n = c0691n2;
            C0574h2.f10255a.b(str2, function7, z13, z12, g3, lVar, z11, function6, function18, function19, function20, function21, function25, function5, c0624r3C, u5, function2B, c0691n, i10 & 2147483646, i37, 0);
            z17 = z11;
            function8 = function6;
            function9 = function18;
            function10 = function19;
            function11 = function20;
            function12 = function21;
            function13 = function25;
            function14 = function5;
            c0624r4 = c0624r3C;
            u9 = u5;
            function15 = function2B;
        } else {
            c0691n2.P();
            if ((iV & 1) != 0) {
                if (i22 != 0) {
                    z10 = false;
                } else {
                    z10 = z17;
                }
                if (i23 != 0) {
                    function17 = null;
                }
                if (i24 != 0) {
                    function18 = null;
                }
                if (i26 != 0) {
                    function19 = null;
                }
                if (i28 != 0) {
                    function20 = null;
                }
                if (i29 != 0) {
                    function21 = null;
                }
                if (i13 != 0) {
                    function25 = null;
                }
                if (i33 == 0) {
                }
                if ((i19 & 16384) != 0) {
                    C0574h2 c0574h5 = C0574h2.f10255a;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i15 &= -57345;
                } else {
                    c0624r3C = c0624r3C;
                }
                if ((i19 & 32768) != 0) {
                    i15 &= -458753;
                    uD = C0574h2.d(C0574h2.f10255a);
                } else {
                    uD = u3;
                }
                if (i35 != 0) {
                    u5 = uD;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1153197597, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i38) {
                            if ((i38 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0574h2.f10255a.a(z14, z10, lVar2, c0624r3C, null, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j2, 12582912, 112);
                        }
                    });
                    z11 = z10;
                } else {
                    function2B = function4;
                    u5 = uD;
                    z11 = z10;
                }
                function6 = function17;
            } else {
                if (i22 != 0) {
                    z10 = false;
                } else {
                    z10 = z17;
                }
                if (i23 != 0) {
                    function17 = null;
                }
                if (i24 != 0) {
                    function18 = null;
                }
                if (i26 != 0) {
                    function19 = null;
                }
                if (i28 != 0) {
                    function20 = null;
                }
                if (i29 != 0) {
                    function21 = null;
                }
                if (i13 != 0) {
                    function25 = null;
                }
                if (i33 == 0) {
                }
                if ((i19 & 16384) != 0) {
                    C0574h2 c0574h6 = C0574h2.f10255a;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i15 &= -57345;
                } else {
                    c0624r3C = c0624r3C;
                }
                if ((i19 & 32768) != 0) {
                    i15 &= -458753;
                    uD = C0574h2.d(C0574h2.f10255a);
                } else {
                    uD = u3;
                }
                if (i35 != 0) {
                    u5 = uD;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -1153197597, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i38) {
                            if ((i38 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0574h2.f10255a.a(z14, z10, lVar2, c0624r3C, null, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j2, 12582912, 112);
                        }
                    });
                    z11 = z10;
                } else {
                    function2B = function4;
                    u5 = uD;
                    z11 = z10;
                }
                function6 = function17;
            }
            c0691n2.r();
            int i38 = (i15 & 896) | (i15 & 14) | 12582912 | (i15 & 112) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016);
            lVar = lVar2;
            g3 = g10;
            z12 = z15;
            z13 = z14;
            function7 = function16;
            str2 = str;
            i17 = i16;
            i18 = i19;
            c0691n = c0691n2;
            C0574h2.f10255a.b(str2, function7, z13, z12, g3, lVar, z11, function6, function18, function19, function20, function21, function25, function5, c0624r3C, u5, function2B, c0691n, i10 & 2147483646, i38, 0);
            z17 = z11;
            function8 = function6;
            function9 = function18;
            function10 = function19;
            function11 = function20;
            function12 = function21;
            function13 = function25;
            function14 = function5;
            c0624r4 = c0624r3C;
            u9 = u5;
            function15 = function2B;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextFieldDefaults$OutlinedTextFieldDecorationBox$2(c0629s3, str2, function7, z13, z12, g3, lVar, z17, function8, function9, function10, function11, function12, function13, function14, c0624r4, u9, function15, iV, i17, i18);
        }
    }
}
