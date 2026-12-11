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
final class TextFieldDefaults$OutlinedTextFieldDecorationBox$4 extends Lambda implements Function2 {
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
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2 $supportingText;
    final /* synthetic */ C0629s3 $tmp0_rcvr;
    final /* synthetic */ Function2 $trailingIcon;
    final /* synthetic */ String $value;
    final /* synthetic */ androidx.compose.ui.text.input.G $visualTransformation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDefaults$OutlinedTextFieldDecorationBox$4(C0629s3 c0629s3, String str, Function2 function2, boolean z10, boolean z11, androidx.compose.ui.text.input.G g3, androidx.compose.foundation.interaction.l lVar, boolean z12, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, C0624r3 c0624r3, androidx.compose.foundation.layout.U u3, Function2 function8, int i3, int i10, int i11) {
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

    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        String str;
        int i11;
        C0624r3 c0624r3;
        Function2 function2;
        int i12;
        final boolean z10;
        Function2 function3;
        androidx.compose.foundation.layout.U u3;
        Function2 function4;
        Function2 function5;
        C0691n c0691n;
        String str2;
        boolean z11;
        Function2 function6;
        Function2 function7;
        Function2 function8;
        Function2 function9;
        Function2 function10;
        androidx.compose.foundation.layout.U u5;
        androidx.compose.foundation.layout.U u9;
        C0629s3 c0629s3 = this.$tmp0_rcvr;
        String str3 = this.$value;
        Function2 function11 = this.$innerTextField;
        final boolean z12 = this.$enabled;
        boolean z13 = this.$singleLine;
        androidx.compose.ui.text.input.G g3 = this.$visualTransformation;
        final androidx.compose.foundation.interaction.l lVar = this.$interactionSource;
        boolean z14 = this.$isError;
        Function2 function12 = this.$label;
        Function2 function13 = this.$placeholder;
        Function2 function14 = this.$leadingIcon;
        Function2 function15 = this.$trailingIcon;
        Function2 function16 = this.$supportingText;
        C0624r3 c0624r4 = this.$colors;
        androidx.compose.foundation.layout.U u10 = this.$contentPadding;
        Function2 function17 = this.$container;
        int iV = C0663c.V(this.$$changed | 1);
        androidx.compose.foundation.layout.U uD = u10;
        int iV2 = C0663c.V(this.$$changed1);
        int i13 = this.$$default;
        c0629s3.getClass();
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(508645792);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(str3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i13 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.h(function11) ? 32 : 16;
        }
        int i14 = 128;
        if ((i13 & 4) != 0) {
            i10 |= 384;
            str = str3;
        } else {
            str = str3;
            if ((iV & 384) == 0) {
                i10 |= c0691n2.g(z12) ? 256 : 128;
            }
        }
        int i15 = 1024;
        if ((i13 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z13) ? 2048 : 1024;
        }
        int i16 = 16384;
        if ((i13 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.f(g3) ? 16384 : 8192;
        }
        if ((i13 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.f(lVar) ? 131072 : DataUtil.SIZE_64K;
        }
        int i17 = i13 & 64;
        int i18 = 1572864;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 1572864) == 0) {
            i18 = c0691n2.g(z14) ? 1048576 : 524288;
            i10 |= i18;
        }
        int i19 = i13 & 128;
        int i20 = 12582912;
        if (i19 != 0) {
            i10 |= i20;
        } else if ((iV & 12582912) == 0) {
            i20 = c0691n2.h(function12) ? 8388608 : 4194304;
            i10 |= i20;
        }
        int i21 = i13 & 256;
        int i22 = 100663296;
        if (i21 != 0) {
            i10 |= i22;
        } else if ((iV & 100663296) == 0) {
            i22 = c0691n2.h(function13) ? 67108864 : 33554432;
            i10 |= i22;
        }
        int i23 = i13 & 512;
        int i24 = 805306368;
        if (i23 != 0) {
            i10 |= i24;
        } else if ((iV & 805306368) == 0) {
            i24 = c0691n2.h(function14) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
            i10 |= i24;
        }
        int i25 = i13 & 1024;
        if (i25 != 0) {
            i11 = iV2 | 6;
        } else if ((iV2 & 6) == 0) {
            i11 = iV2 | (c0691n2.h(function15) ? 4 : 2);
        } else {
            i11 = iV2;
        }
        int i26 = i13 & 2048;
        if (i26 != 0) {
            i11 |= 48;
        } else if ((iV2 & 48) == 0) {
            i11 |= c0691n2.h(function16) ? 32 : 16;
        }
        if ((iV2 & 384) == 0) {
            if ((i13 & 4096) == 0) {
                c0624r3 = c0624r4;
                if (c0691n2.f(c0624r3)) {
                    i14 = 256;
                }
            } else {
                c0624r3 = c0624r4;
            }
            i11 |= i14;
        } else {
            c0624r3 = c0624r4;
        }
        C0624r3 c0624r3C = c0624r3;
        if ((iV2 & 3072) == 0) {
            if ((i13 & 8192) == 0) {
                u9 = uD;
                if (c0691n2.f(u9)) {
                    i15 = 2048;
                }
            } else {
                u9 = uD;
            }
            i11 |= i15;
            uD = u9;
        }
        int i27 = i11;
        int i28 = i13 & 16384;
        if (i28 != 0) {
            i12 = i27 | 24576;
            function2 = function17;
        } else if ((iV2 & 24576) == 0) {
            if (!c0691n2.h(function2)) {
                function2 = function17;
                i16 = 8192;
            }
            function2 = function17;
            i12 = i27 | i16;
        } else {
            function2 = function17;
            i12 = i27;
        }
        Function2 function2B = function2;
        if ((i10 & 306783379) == 306783378 && (i12 & 9363) == 9362 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            i13 = i13;
            u5 = uD;
            str2 = str;
            function10 = function16;
            function9 = function15;
            function8 = function14;
            function7 = function13;
            function6 = function12;
            z11 = z14;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                z10 = i17 != 0 ? false : z14;
                if (i19 != 0) {
                    function12 = null;
                }
                if (i21 != 0) {
                    function13 = null;
                }
                if (i23 != 0) {
                    function14 = null;
                }
                if (i25 != 0) {
                    function15 = null;
                }
                if (i26 != 0) {
                    function16 = null;
                }
                if ((i13 & 4096) != 0) {
                    C0574h2 c0574h2 = C0574h2.f10255a;
                    c0624r3C = C0574h2.c(c0691n2, 6);
                    i12 &= -897;
                }
                final C0624r3 c0624r5 = c0624r3C;
                if ((i13 & 8192) != 0) {
                    i12 &= -7169;
                    uD = C0574h2.d(C0574h2.f10255a);
                }
                if (i28 != 0) {
                    function3 = function13;
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, 144282315, new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i29) {
                            if ((i29 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0574h2.f10255a.a(z12, z10, lVar, c0624r5, null, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j2, 12582912, 112);
                        }
                    });
                } else {
                    function3 = function13;
                }
                function11 = function11;
                i12 = i12;
                c0624r3C = c0624r5;
                u3 = uD;
                function4 = function16;
                function5 = function14;
            } else {
                c0691n2.N();
                if ((i13 & 4096) != 0) {
                    i12 &= -897;
                }
                if ((i13 & 8192) != 0) {
                    i12 &= -7169;
                }
                i13 = i13;
                u3 = uD;
                function15 = function15;
                function4 = function16;
                function3 = function13;
                function5 = function14;
                z10 = z14;
            }
            Function2 function18 = function12;
            c0691n2.r();
            int i29 = 2147483646 & i10;
            int i30 = (i12 & 14) | 12583344;
            int i31 = i12 << 6;
            c0691n = c0691n2;
            Function2 function19 = function11;
            String str4 = str;
            C0574h2.f10255a.b(str4, function19, z12, z13, g3, lVar, z10, function18, function3, function5, function15, null, null, function4, c0624r3C, u3, function2B, c0691n, i29, (i31 & 7168) | i30 | (57344 & i31) | (458752 & i31) | (i31 & 3670016), 0);
            str2 = str4;
            function11 = function19;
            z12 = z12;
            z13 = z13;
            g3 = g3;
            lVar = lVar;
            z11 = z10;
            function6 = function18;
            function7 = function3;
            function8 = function5;
            function9 = function15;
            function10 = function4;
            u5 = u3;
        }
        C0624r3 c0624r6 = c0624r3C;
        Function2 function20 = function2B;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new TextFieldDefaults$OutlinedTextFieldDecorationBox$4(c0629s3, str2, function11, z12, z13, g3, lVar, z11, function6, function7, function8, function9, function10, c0624r6, u5, function20, iV, iV2, i13);
        }
    }
}
