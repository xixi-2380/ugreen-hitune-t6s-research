package androidx.compose.ui.graphics.vector;

import android.graphics.Path;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.M;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    /* JADX WARN: Code duplicated, block: B:101:0x0110  */
    /* JADX WARN: Code duplicated, block: B:102:0x0113  */
    /* JADX WARN: Code duplicated, block: B:105:0x0118  */
    /* JADX WARN: Code duplicated, block: B:116:0x014a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0157  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    /* JADX WARN: Code duplicated, block: B:99:0x0108  */
    public static final void a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, final List list, Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        final String str2;
        int i11;
        float f17;
        float f18;
        int i12;
        float f19;
        int i13;
        float f20;
        int i14;
        float f21;
        int i15;
        float f22;
        int i16;
        float f23;
        int i17;
        int i18;
        Function2 function3;
        int i19;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-213417674);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            str2 = str;
        } else if ((i3 & 14) == 0) {
            str2 = str;
            i11 = (c0691n.f(str2) ? 4 : 2) | i3;
        } else {
            str2 = str;
            i11 = i3;
        }
        if ((i10 & 2) == 0) {
            if ((i3 & 112) == 0) {
                f17 = f10;
                i11 |= c0691n.c(f17) ? 32 : 16;
            }
            if ((i10 & 4) != 0) {
                if ((i3 & 896) == 0) {
                    f18 = f11;
                    if (c0691n.c(f18)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i11 |= i12;
                }
                if ((i10 & 8) != 0) {
                    if ((i3 & 7168) == 0) {
                        f19 = f12;
                        if (c0691n.c(f19)) {
                            i13 = 2048;
                        } else {
                            i13 = 1024;
                        }
                        i11 |= i13;
                    }
                    if ((i10 & 16) != 0) {
                        if ((57344 & i3) == 0) {
                            f20 = f13;
                            if (c0691n.c(f20)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i11 |= i14;
                        }
                        if ((i10 & 32) != 0) {
                            if ((458752 & i3) == 0) {
                                f21 = f14;
                                if (c0691n.c(f21)) {
                                    i15 = 131072;
                                } else {
                                    i15 = DataUtil.SIZE_64K;
                                }
                                i11 |= i15;
                            }
                            if ((i10 & 64) != 0) {
                                if ((3670016 & i3) == 0) {
                                    f22 = f15;
                                    if (c0691n.c(f22)) {
                                        i16 = 1048576;
                                    } else {
                                        i16 = 524288;
                                    }
                                    i11 |= i16;
                                }
                                if ((i10 & 128) != 0) {
                                    if ((29360128 & i3) == 0) {
                                        f23 = f16;
                                        if (c0691n.c(f23)) {
                                            i17 = 8388608;
                                        } else {
                                            i17 = 4194304;
                                        }
                                        i11 |= i17;
                                    }
                                    i18 = i10 & 256;
                                    if (i18 != 0) {
                                        i11 |= 33554432;
                                    }
                                    if ((i10 & 512) != 0) {
                                        if ((1879048192 & i3) == 0) {
                                            function3 = function2;
                                            if (c0691n.h(function3)) {
                                                i19 = 536870912;
                                            } else {
                                                i19 = ClientDefaults.MAX_MSG_SIZE;
                                            }
                                            i11 |= i19;
                                        }
                                        if (i18 == 256 || (i11 & 1533916891) != 306783378 || !c0691n.z()) {
                                            c0691n.P();
                                            if ((i3 & 1) == 0 && !c0691n.y()) {
                                                c0691n.N();
                                            } else if (i18 != 0) {
                                                EmptyList emptyList = v.f11349a;
                                            }
                                            c0691n.r();
                                            VectorComposeKt$Group$1 vectorComposeKt$Group$1 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                                @Override // p051dc.a
                                                public final b invoke() {
                                                    return new b();
                                                }
                                            };
                                            c0691n.U(-548224868);
                                            C0663c.E();
                                            throw null;
                                        }
                                        c0691n.N();
                                        C0699r0 c0699r0S = c0691n.s();
                                        if (c0699r0S != null) {
                                            final float f24 = f17;
                                            final float f25 = f18;
                                            final float f26 = f19;
                                            final float f27 = f20;
                                            final float f28 = f21;
                                            final float f29 = f22;
                                            final float f30 = f23;
                                            final Function2 function4 = function3;
                                            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$4
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                                    return kotlin.m.f33901a;
                                                }

                                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                                    r.a(str2, f24, f25, f26, f27, f28, f29, f30, list, function4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                                                }
                                            };
                                            return;
                                        }
                                        return;
                                    }
                                    i11 |= 805306368;
                                    function3 = function2;
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList2 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList3 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$2 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 12582912;
                                f23 = f16;
                                i18 = i10 & 256;
                                if (i18 != 0) {
                                    i11 |= 33554432;
                                }
                                if ((i10 & 512) != 0) {
                                    if ((1879048192 & i3) == 0) {
                                        function3 = function2;
                                        if (c0691n.h(function3)) {
                                            i19 = 536870912;
                                        } else {
                                            i19 = ClientDefaults.MAX_MSG_SIZE;
                                        }
                                        i11 |= i19;
                                    }
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList4 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList5 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$3 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 805306368;
                                function3 = function2;
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList6 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList7 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$4 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 1572864;
                            f22 = f15;
                            if ((i10 & 128) != 0) {
                                if ((29360128 & i3) == 0) {
                                    f23 = f16;
                                    if (c0691n.c(f23)) {
                                        i17 = 8388608;
                                    } else {
                                        i17 = 4194304;
                                    }
                                    i11 |= i17;
                                }
                                i18 = i10 & 256;
                                if (i18 != 0) {
                                    i11 |= 33554432;
                                }
                                if ((i10 & 512) != 0) {
                                    if ((1879048192 & i3) == 0) {
                                        function3 = function2;
                                        if (c0691n.h(function3)) {
                                            i19 = 536870912;
                                        } else {
                                            i19 = ClientDefaults.MAX_MSG_SIZE;
                                        }
                                        i11 |= i19;
                                    }
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList8 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList9 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$5 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 805306368;
                                function3 = function2;
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList10 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$6 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 12582912;
                            f23 = f16;
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList12 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList13 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$7 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList14 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList15 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$8 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 196608;
                        f21 = f14;
                        if ((i10 & 64) != 0) {
                            if ((3670016 & i3) == 0) {
                                f22 = f15;
                                if (c0691n.c(f22)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i11 |= i16;
                            }
                            if ((i10 & 128) != 0) {
                                if ((29360128 & i3) == 0) {
                                    f23 = f16;
                                    if (c0691n.c(f23)) {
                                        i17 = 8388608;
                                    } else {
                                        i17 = 4194304;
                                    }
                                    i11 |= i17;
                                }
                                i18 = i10 & 256;
                                if (i18 != 0) {
                                    i11 |= 33554432;
                                }
                                if ((i10 & 512) != 0) {
                                    if ((1879048192 & i3) == 0) {
                                        function3 = function2;
                                        if (c0691n.h(function3)) {
                                            i19 = 536870912;
                                        } else {
                                            i19 = ClientDefaults.MAX_MSG_SIZE;
                                        }
                                        i11 |= i19;
                                    }
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList16 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList17 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$9 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 805306368;
                                function3 = function2;
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList18 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList19 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$10 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 12582912;
                            f23 = f16;
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList110 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList111 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$12 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 1572864;
                        f22 = f15;
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList114 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList115 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$13 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$14 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$15 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$16 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 24576;
                    f20 = f13;
                    if ((i10 & 32) != 0) {
                        if ((458752 & i3) == 0) {
                            f21 = f14;
                            if (c0691n.c(f21)) {
                                i15 = 131072;
                            } else {
                                i15 = DataUtil.SIZE_64K;
                            }
                            i11 |= i15;
                        }
                        if ((i10 & 64) != 0) {
                            if ((3670016 & i3) == 0) {
                                f22 = f15;
                                if (c0691n.c(f22)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i11 |= i16;
                            }
                            if ((i10 & 128) != 0) {
                                if ((29360128 & i3) == 0) {
                                    f23 = f16;
                                    if (c0691n.c(f23)) {
                                        i17 = 8388608;
                                    } else {
                                        i17 = 4194304;
                                    }
                                    i11 |= i17;
                                }
                                i18 = i10 & 256;
                                if (i18 != 0) {
                                    i11 |= 33554432;
                                }
                                if ((i10 & 512) != 0) {
                                    if ((1879048192 & i3) == 0) {
                                        function3 = function2;
                                        if (c0691n.h(function3)) {
                                            i19 = 536870912;
                                        } else {
                                            i19 = ClientDefaults.MAX_MSG_SIZE;
                                        }
                                        i11 |= i19;
                                    }
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList1112 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList1113 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$17 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 805306368;
                                function3 = function2;
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList1114 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList1115 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$18 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 12582912;
                            f23 = f16;
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList1116 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList1117 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$19 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 1572864;
                        f22 = f15;
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11110 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 196608;
                    f21 = f14;
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11118 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11119 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 3072;
                f19 = f12;
                if ((i10 & 16) != 0) {
                    if ((57344 & i3) == 0) {
                        f20 = f13;
                        if (c0691n.c(f20)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i11 |= i14;
                    }
                    if ((i10 & 32) != 0) {
                        if ((458752 & i3) == 0) {
                            f21 = f14;
                            if (c0691n.c(f21)) {
                                i15 = 131072;
                            } else {
                                i15 = DataUtil.SIZE_64K;
                            }
                            i11 |= i15;
                        }
                        if ((i10 & 64) != 0) {
                            if ((3670016 & i3) == 0) {
                                f22 = f15;
                                if (c0691n.c(f22)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i11 |= i16;
                            }
                            if ((i10 & 128) != 0) {
                                if ((29360128 & i3) == 0) {
                                    f23 = f16;
                                    if (c0691n.c(f23)) {
                                        i17 = 8388608;
                                    } else {
                                        i17 = 4194304;
                                    }
                                    i11 |= i17;
                                }
                                i18 = i10 & 256;
                                if (i18 != 0) {
                                    i11 |= 33554432;
                                }
                                if ((i10 & 512) != 0) {
                                    if ((1879048192 & i3) == 0) {
                                        function3 = function2;
                                        if (c0691n.h(function3)) {
                                            i19 = 536870912;
                                        } else {
                                            i19 = ClientDefaults.MAX_MSG_SIZE;
                                        }
                                        i11 |= i19;
                                    }
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList1111114 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList1111115 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$1113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 805306368;
                                function3 = function2;
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList1111116 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList1111117 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$1114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 12582912;
                            f23 = f16;
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList1111118 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList1111119 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$1115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$1116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 1572864;
                        f22 = f15;
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111112 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111113 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$1117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$1118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$1119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 196608;
                    f21 = f14;
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList111111110 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList111111111 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$11118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 24576;
                f20 = f13;
                if ((i10 & 32) != 0) {
                    if ((458752 & i3) == 0) {
                        f21 = f14;
                        if (c0691n.c(f21)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList1111111116 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList1111111117 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 196608;
                f21 = f14;
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList1111111111116 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList1111111111117 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 384;
            f18 = f11;
            if ((i10 & 8) != 0) {
                if ((i3 & 7168) == 0) {
                    f19 = f12;
                    if (c0691n.c(f19)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                if ((i10 & 16) != 0) {
                    if ((57344 & i3) == 0) {
                        f20 = f13;
                        if (c0691n.c(f20)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i11 |= i14;
                    }
                    if ((i10 & 32) != 0) {
                        if ((458752 & i3) == 0) {
                            f21 = f14;
                            if (c0691n.c(f21)) {
                                i15 = 131072;
                            } else {
                                i15 = DataUtil.SIZE_64K;
                            }
                            i11 |= i15;
                        }
                        if ((i10 & 64) != 0) {
                            if ((3670016 & i3) == 0) {
                                f22 = f15;
                                if (c0691n.c(f22)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i11 |= i16;
                            }
                            if ((i10 & 128) != 0) {
                                if ((29360128 & i3) == 0) {
                                    f23 = f16;
                                    if (c0691n.c(f23)) {
                                        i17 = 8388608;
                                    } else {
                                        i17 = 4194304;
                                    }
                                    i11 |= i17;
                                }
                                i18 = i10 & 256;
                                if (i18 != 0) {
                                    i11 |= 33554432;
                                }
                                if ((i10 & 512) != 0) {
                                    if ((1879048192 & i3) == 0) {
                                        function3 = function2;
                                        if (c0691n.h(function3)) {
                                            i19 = 536870912;
                                        } else {
                                            i19 = ClientDefaults.MAX_MSG_SIZE;
                                        }
                                        i11 |= i19;
                                    }
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList1111111111118 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList1111111111119 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 805306368;
                                function3 = function2;
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111111111110 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111111111111 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$1111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 12582912;
                            f23 = f16;
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111111111112 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111111111113 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$1111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$1111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 1572864;
                        f22 = f15;
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111111111116 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111111111117 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$1111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 196608;
                    f21 = f14;
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList111111111111114 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList111111111111115 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1111111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1111111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 24576;
                f20 = f13;
                if ((i10 & 32) != 0) {
                    if ((458752 & i3) == 0) {
                        f21 = f14;
                        if (c0691n.c(f21)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111111111111110 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111111111111111 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 196608;
                f21 = f14;
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 3072;
            f19 = f12;
            if ((i10 & 16) != 0) {
                if ((57344 & i3) == 0) {
                    f20 = f13;
                    if (c0691n.c(f20)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i11 |= i14;
                }
                if ((i10 & 32) != 0) {
                    if ((458752 & i3) == 0) {
                        f21 = f14;
                        if (c0691n.c(f21)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111111111111111112 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111111111111111113 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$1111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$1111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$11111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 196608;
                f21 = f14;
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$11111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111112 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111113 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 24576;
            f20 = f13;
            if ((i10 & 32) != 0) {
                if ((458752 & i3) == 0) {
                    f21 = f14;
                    if (c0691n.c(f21)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111118 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111119 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 196608;
            f21 = f14;
            if ((i10 & 64) != 0) {
                if ((3670016 & i3) == 0) {
                    f22 = f15;
                    if (c0691n.c(f22)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111116 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList1111111111111111111111117 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 1572864;
            f22 = f15;
            if ((i10 & 128) != 0) {
                if ((29360128 & i3) == 0) {
                    f23 = f16;
                    if (c0691n.c(f23)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 12582912;
            f23 = f16;
            i18 = i10 & 256;
            if (i18 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i3) == 0) {
                    function3 = function2;
                    if (c0691n.h(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i11 |= i19;
                }
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111112 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111113 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 805306368;
            function3 = function2;
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111114 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList11111111111111111111111115 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 48;
        f17 = f10;
        if ((i10 & 4) != 0) {
            if ((i3 & 896) == 0) {
                f18 = f11;
                if (c0691n.c(f18)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i11 |= i12;
            }
            if ((i10 & 8) != 0) {
                if ((i3 & 7168) == 0) {
                    f19 = f12;
                    if (c0691n.c(f19)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                if ((i10 & 16) != 0) {
                    if ((57344 & i3) == 0) {
                        f20 = f13;
                        if (c0691n.c(f20)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i11 |= i14;
                    }
                    if ((i10 & 32) != 0) {
                        if ((458752 & i3) == 0) {
                            f21 = f14;
                            if (c0691n.c(f21)) {
                                i15 = 131072;
                            } else {
                                i15 = DataUtil.SIZE_64K;
                            }
                            i11 |= i15;
                        }
                        if ((i10 & 64) != 0) {
                            if ((3670016 & i3) == 0) {
                                f22 = f15;
                                if (c0691n.c(f22)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i11 |= i16;
                            }
                            if ((i10 & 128) != 0) {
                                if ((29360128 & i3) == 0) {
                                    f23 = f16;
                                    if (c0691n.c(f23)) {
                                        i17 = 8388608;
                                    } else {
                                        i17 = 4194304;
                                    }
                                    i11 |= i17;
                                }
                                i18 = i10 & 256;
                                if (i18 != 0) {
                                    i11 |= 33554432;
                                }
                                if ((i10 & 512) != 0) {
                                    if ((1879048192 & i3) == 0) {
                                        function3 = function2;
                                        if (c0691n.h(function3)) {
                                            i19 = 536870912;
                                        } else {
                                            i19 = ClientDefaults.MAX_MSG_SIZE;
                                        }
                                        i11 |= i19;
                                    }
                                    if (i18 == 256) {
                                    }
                                    c0691n.P();
                                    if ((i3 & 1) == 0) {
                                        if (i18 != 0) {
                                            EmptyList emptyList11111111111111111111111116 = v.f11349a;
                                        }
                                    } else if (i18 != 0) {
                                        EmptyList emptyList11111111111111111111111117 = v.f11349a;
                                    }
                                    c0691n.r();
                                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                        @Override // p051dc.a
                                        public final b invoke() {
                                            return new b();
                                        }
                                    };
                                    c0691n.U(-548224868);
                                    C0663c.E();
                                    throw null;
                                }
                                i11 |= 805306368;
                                function3 = function2;
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111111111111111111111118 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111111111111111111111119 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 12582912;
                            f23 = f16;
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList111111111111111111111111110 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 1572864;
                        f22 = f15;
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList111111111111111111111111114 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111115 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 196608;
                    f21 = f14;
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList1111111111111111111111111112 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList1111111111111111111111111113 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1111111111111111111111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1111111111111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111111111111111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 24576;
                f20 = f13;
                if ((i10 & 32) != 0) {
                    if ((458752 & i3) == 0) {
                        f21 = f14;
                        if (c0691n.c(f21)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList11111111111111111111111111118 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList11111111111111111111111111119 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 196608;
                f21 = f14;
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1111111111111111111111111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111118 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111119 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 3072;
            f19 = f12;
            if ((i10 & 16) != 0) {
                if ((57344 & i3) == 0) {
                    f20 = f13;
                    if (c0691n.c(f20)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i11 |= i14;
                }
                if ((i10 & 32) != 0) {
                    if ((458752 & i3) == 0) {
                        f21 = f14;
                        if (c0691n.c(f21)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList111111111111111111111111111111110 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111111 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111114 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111115 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 196608;
                f21 = f14;
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1111111111111111111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 24576;
            f20 = f13;
            if ((i10 & 32) != 0) {
                if ((458752 & i3) == 0) {
                    f21 = f14;
                    if (c0691n.c(f21)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111116 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList1111111111111111111111111111111111117 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 196608;
            f21 = f14;
            if ((i10 & 64) != 0) {
                if ((3670016 & i3) == 0) {
                    f22 = f15;
                    if (c0691n.c(f22)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111114 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111115 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 1572864;
            f22 = f15;
            if ((i10 & 128) != 0) {
                if ((29360128 & i3) == 0) {
                    f23 = f16;
                    if (c0691n.c(f23)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111118 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111119 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 12582912;
            f23 = f16;
            i18 = i10 & 256;
            if (i18 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i3) == 0) {
                    function3 = function2;
                    if (c0691n.h(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i11 |= i19;
                }
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 805306368;
            function3 = function2;
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111112 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList111111111111111111111111111111111111113 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 384;
        f18 = f11;
        if ((i10 & 8) != 0) {
            if ((i3 & 7168) == 0) {
                f19 = f12;
                if (c0691n.c(f19)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            if ((i10 & 16) != 0) {
                if ((57344 & i3) == 0) {
                    f20 = f13;
                    if (c0691n.c(f20)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i11 |= i14;
                }
                if ((i10 & 32) != 0) {
                    if ((458752 & i3) == 0) {
                        f21 = f14;
                        if (c0691n.c(f21)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 64) != 0) {
                        if ((3670016 & i3) == 0) {
                            f22 = f15;
                            if (c0691n.c(f22)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i11 |= i16;
                        }
                        if ((i10 & 128) != 0) {
                            if ((29360128 & i3) == 0) {
                                f23 = f16;
                                if (c0691n.c(f23)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i11 |= i17;
                            }
                            i18 = i10 & 256;
                            if (i18 != 0) {
                                i11 |= 33554432;
                            }
                            if ((i10 & 512) != 0) {
                                if ((1879048192 & i3) == 0) {
                                    function3 = function2;
                                    if (c0691n.h(function3)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = ClientDefaults.MAX_MSG_SIZE;
                                    }
                                    i11 |= i19;
                                }
                                if (i18 == 256) {
                                }
                                c0691n.P();
                                if ((i3 & 1) == 0) {
                                    if (i18 != 0) {
                                        EmptyList emptyList111111111111111111111111111111111111114 = v.f11349a;
                                    }
                                } else if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111111111115 = v.f11349a;
                                }
                                c0691n.r();
                                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                    @Override // p051dc.a
                                    public final b invoke() {
                                        return new b();
                                    }
                                };
                                c0691n.U(-548224868);
                                C0663c.E();
                                throw null;
                            }
                            i11 |= 805306368;
                            function3 = function2;
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 12582912;
                        f23 = f16;
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 1572864;
                    f22 = f15;
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList1111111111111111111111111111111111111112 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111113 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 196608;
                f21 = f14;
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList11111111111111111111111111111111111111110 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111111111111 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111114 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111115 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 24576;
            f20 = f13;
            if ((i10 & 32) != 0) {
                if ((458752 & i3) == 0) {
                    f21 = f14;
                    if (c0691n.c(f21)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111111111111116 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111111111117 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111111111118 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111111111119 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 196608;
            f21 = f14;
            if ((i10 & 64) != 0) {
                if ((3670016 & i3) == 0) {
                    f22 = f15;
                    if (c0691n.c(f22)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111118 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111111111119 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 1572864;
            f22 = f15;
            if ((i10 & 128) != 0) {
                if ((29360128 & i3) == 0) {
                    f23 = f16;
                    if (c0691n.c(f23)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111112 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111113 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 12582912;
            f23 = f16;
            i18 = i10 & 256;
            if (i18 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i3) == 0) {
                    function3 = function2;
                    if (c0691n.h(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i11 |= i19;
                }
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111114 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111115 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 805306368;
            function3 = function2;
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111116 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList111111111111111111111111111111111111111111117 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 3072;
        f19 = f12;
        if ((i10 & 16) != 0) {
            if ((57344 & i3) == 0) {
                f20 = f13;
                if (c0691n.c(f20)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i11 |= i14;
            }
            if ((i10 & 32) != 0) {
                if ((458752 & i3) == 0) {
                    f21 = f14;
                    if (c0691n.c(f21)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((i10 & 64) != 0) {
                    if ((3670016 & i3) == 0) {
                        f22 = f15;
                        if (c0691n.c(f22)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i10 & 128) != 0) {
                        if ((29360128 & i3) == 0) {
                            f23 = f16;
                            if (c0691n.c(f23)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i11 |= i17;
                        }
                        i18 = i10 & 256;
                        if (i18 != 0) {
                            i11 |= 33554432;
                        }
                        if ((i10 & 512) != 0) {
                            if ((1879048192 & i3) == 0) {
                                function3 = function2;
                                if (c0691n.h(function3)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = ClientDefaults.MAX_MSG_SIZE;
                                }
                                i11 |= i19;
                            }
                            if (i18 == 256) {
                            }
                            c0691n.P();
                            if ((i3 & 1) == 0) {
                                if (i18 != 0) {
                                    EmptyList emptyList111111111111111111111111111111111111111111118 = v.f11349a;
                                }
                            } else if (i18 != 0) {
                                EmptyList emptyList111111111111111111111111111111111111111111119 = v.f11349a;
                            }
                            c0691n.r();
                            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                                @Override // p051dc.a
                                public final b invoke() {
                                    return new b();
                                }
                            };
                            c0691n.U(-548224868);
                            C0663c.E();
                            throw null;
                        }
                        i11 |= 805306368;
                        function3 = function2;
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 12582912;
                    f23 = f16;
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111111111112 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111113 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 1572864;
                f22 = f15;
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111111111116 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111117 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111111110 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111111 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111112 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111111111111113 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 196608;
            f21 = f14;
            if ((i10 & 64) != 0) {
                if ((3670016 & i3) == 0) {
                    f22 = f15;
                    if (c0691n.c(f22)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList11111111111111111111111111111111111111111111114 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111111115 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 1572864;
            f22 = f15;
            if ((i10 & 128) != 0) {
                if ((29360128 & i3) == 0) {
                    f23 = f16;
                    if (c0691n.c(f23)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList111111111111111111111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111111114 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111115 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 12582912;
            f23 = f16;
            i18 = i10 & 256;
            if (i18 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i3) == 0) {
                    function3 = function2;
                    if (c0691n.h(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i11 |= i19;
                }
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111111116 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111117 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$111111111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 805306368;
            function3 = function2;
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111118 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList111111111111111111111111111111111111111111111119 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 24576;
        f20 = f13;
        if ((i10 & 32) != 0) {
            if ((458752 & i3) == 0) {
                f21 = f14;
                if (c0691n.c(f21)) {
                    i15 = 131072;
                } else {
                    i15 = DataUtil.SIZE_64K;
                }
                i11 |= i15;
            }
            if ((i10 & 64) != 0) {
                if ((3670016 & i3) == 0) {
                    f22 = f15;
                    if (c0691n.c(f22)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i10 & 128) != 0) {
                    if ((29360128 & i3) == 0) {
                        f23 = f16;
                        if (c0691n.c(f23)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i11 |= i17;
                    }
                    i18 = i10 & 256;
                    if (i18 != 0) {
                        i11 |= 33554432;
                    }
                    if ((i10 & 512) != 0) {
                        if ((1879048192 & i3) == 0) {
                            function3 = function2;
                            if (c0691n.h(function3)) {
                                i19 = 536870912;
                            } else {
                                i19 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i11 |= i19;
                        }
                        if (i18 == 256) {
                        }
                        c0691n.P();
                        if ((i3 & 1) == 0) {
                            if (i18 != 0) {
                                EmptyList emptyList1111111111111111111111111111111111111111111111110 = v.f11349a;
                            }
                        } else if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111111111 = v.f11349a;
                        }
                        c0691n.r();
                        VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                            @Override // p051dc.a
                            public final b invoke() {
                                return new b();
                            }
                        };
                        c0691n.U(-548224868);
                        C0663c.E();
                        throw null;
                    }
                    i11 |= 805306368;
                    function3 = function2;
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111111112 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111111111113 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 12582912;
                f23 = f16;
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111111114 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111111111115 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111111111116 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList1111111111111111111111111111111111111111111111117 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 1572864;
            f22 = f15;
            if ((i10 & 128) != 0) {
                if ((29360128 & i3) == 0) {
                    f23 = f16;
                    if (c0691n.c(f23)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList1111111111111111111111111111111111111111111111118 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList1111111111111111111111111111111111111111111111119 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 12582912;
            f23 = f16;
            i18 = i10 & 256;
            if (i18 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i3) == 0) {
                    function3 = function2;
                    if (c0691n.h(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i11 |= i19;
                }
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111111112 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111111111111111113 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111117 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 805306368;
            function3 = function2;
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111111111111111114 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList11111111111111111111111111111111111111111111111115 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111118 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 196608;
        f21 = f14;
        if ((i10 & 64) != 0) {
            if ((3670016 & i3) == 0) {
                f22 = f15;
                if (c0691n.c(f22)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((i10 & 128) != 0) {
                if ((29360128 & i3) == 0) {
                    f23 = f16;
                    if (c0691n.c(f23)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i11 |= i17;
                }
                i18 = i10 & 256;
                if (i18 != 0) {
                    i11 |= 33554432;
                }
                if ((i10 & 512) != 0) {
                    if ((1879048192 & i3) == 0) {
                        function3 = function2;
                        if (c0691n.h(function3)) {
                            i19 = 536870912;
                        } else {
                            i19 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i11 |= i19;
                    }
                    if (i18 == 256) {
                    }
                    c0691n.P();
                    if ((i3 & 1) == 0) {
                        if (i18 != 0) {
                            EmptyList emptyList11111111111111111111111111111111111111111111111116 = v.f11349a;
                        }
                    } else if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111111117 = v.f11349a;
                    }
                    c0691n.r();
                    VectorComposeKt$Group$1 vectorComposeKt$Group$1111111111111111111111119 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                        @Override // p051dc.a
                        public final b invoke() {
                            return new b();
                        }
                    };
                    c0691n.U(-548224868);
                    C0663c.E();
                    throw null;
                }
                i11 |= 805306368;
                function3 = function2;
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList11111111111111111111111111111111111111111111111118 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList11111111111111111111111111111111111111111111111119 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111110 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 12582912;
            f23 = f16;
            i18 = i10 & 256;
            if (i18 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i3) == 0) {
                    function3 = function2;
                    if (c0691n.h(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i11 |= i19;
                }
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111111111110 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111111111 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111111 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 805306368;
            function3 = function2;
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111111112 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList111111111111111111111111111111111111111111111111113 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111112 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 1572864;
        f22 = f15;
        if ((i10 & 128) != 0) {
            if ((29360128 & i3) == 0) {
                f23 = f16;
                if (c0691n.c(f23)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i11 |= i17;
            }
            i18 = i10 & 256;
            if (i18 != 0) {
                i11 |= 33554432;
            }
            if ((i10 & 512) != 0) {
                if ((1879048192 & i3) == 0) {
                    function3 = function2;
                    if (c0691n.h(function3)) {
                        i19 = 536870912;
                    } else {
                        i19 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i11 |= i19;
                }
                if (i18 == 256) {
                }
                c0691n.P();
                if ((i3 & 1) == 0) {
                    if (i18 != 0) {
                        EmptyList emptyList111111111111111111111111111111111111111111111111114 = v.f11349a;
                    }
                } else if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111111115 = v.f11349a;
                }
                c0691n.r();
                VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111113 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                    @Override // p051dc.a
                    public final b invoke() {
                        return new b();
                    }
                };
                c0691n.U(-548224868);
                C0663c.E();
                throw null;
            }
            i11 |= 805306368;
            function3 = function2;
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111111116 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList111111111111111111111111111111111111111111111111117 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111114 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 12582912;
        f23 = f16;
        i18 = i10 & 256;
        if (i18 != 0) {
            i11 |= 33554432;
        }
        if ((i10 & 512) != 0) {
            if ((1879048192 & i3) == 0) {
                function3 = function2;
                if (c0691n.h(function3)) {
                    i19 = 536870912;
                } else {
                    i19 = ClientDefaults.MAX_MSG_SIZE;
                }
                i11 |= i19;
            }
            if (i18 == 256) {
            }
            c0691n.P();
            if ((i3 & 1) == 0) {
                if (i18 != 0) {
                    EmptyList emptyList111111111111111111111111111111111111111111111111118 = v.f11349a;
                }
            } else if (i18 != 0) {
                EmptyList emptyList111111111111111111111111111111111111111111111111119 = v.f11349a;
            }
            c0691n.r();
            VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111115 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
                @Override // p051dc.a
                public final b invoke() {
                    return new b();
                }
            };
            c0691n.U(-548224868);
            C0663c.E();
            throw null;
        }
        i11 |= 805306368;
        function3 = function2;
        if (i18 == 256) {
        }
        c0691n.P();
        if ((i3 & 1) == 0) {
            if (i18 != 0) {
                EmptyList emptyList1111111111111111111111111111111111111111111111111110 = v.f11349a;
            }
        } else if (i18 != 0) {
            EmptyList emptyList1111111111111111111111111111111111111111111111111111 = v.f11349a;
        }
        c0691n.r();
        VectorComposeKt$Group$1 vectorComposeKt$Group$11111111111111111111111116 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1
            @Override // p051dc.a
            public final b invoke() {
                return new b();
            }
        };
        c0691n.U(-548224868);
        C0663c.E();
        throw null;
    }

    public static final void b(InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1478270750);
        if ((i3 & 2) != 0) {
            EmptyList emptyList = v.f11349a;
        }
        if ((i3 & 256) != 0) {
            EmptyList emptyList2 = v.f11349a;
        }
        if ((i3 & 512) != 0) {
            EmptyList emptyList3 = v.f11349a;
        }
        VectorComposeKt$Path$1 vectorComposeKt$Path$1 = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1
            @Override // p051dc.a
            public final f invoke() {
                return new f();
            }
        };
        c0691n.U(1886828752);
        C0663c.E();
        throw null;
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1, kotlin.jvm.internal.Lambda] */
    public static final void c(final u uVar, Map map, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        final Map map2;
        Map map3;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-446179233);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = i3 | (c0691n.f(uVar) ? 4 : 2);
        } else {
            i11 = i3;
        }
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 16;
        }
        if (i12 == 2 && (i11 & 91) == 18 && c0691n.z()) {
            c0691n.N();
            map2 = map;
        } else {
            final Map mapJ = i12 != 0 ? E.J() : map;
            uVar.getClass();
            for (final w wVar : uVar.f11348b) {
                if (wVar instanceof y) {
                    c0691n.U(-326282007);
                    b(c0691n, 0);
                    throw null;
                }
                if (wVar instanceof u) {
                    c0691n.U(-326280149);
                    map3 = mapJ;
                    a("", CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ((u) wVar).f11347a, androidx.compose.runtime.internal.b.b(c0691n, 1450046638, new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                            if ((i13 & 11) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            r.c((u) wVar, mapJ, interfaceC0683j2, 64, 0);
                        }
                    }), c0691n, 939524096, 0);
                    c0691n.q(false);
                } else {
                    map3 = mapJ;
                    c0691n.U(-326278679);
                    c0691n.q(false);
                }
                mapJ = map3;
            }
            map2 = mapJ;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    r.c(uVar, map2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void d(b bVar, u uVar) {
        ArrayList arrayList = uVar.f11348b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            w wVar = (w) arrayList.get(i3);
            if (wVar instanceof y) {
                f fVar = new f();
                y yVar = (y) wVar;
                fVar.f11306d = yVar.f11355a;
                fVar.f11314n = true;
                fVar.c();
                fVar.f11319s.f(0);
                fVar.c();
                fVar.c();
                fVar.f11305b = yVar.f11356b;
                fVar.c();
                fVar.c = 1.0f;
                fVar.c();
                fVar.f11309g = null;
                fVar.c();
                fVar.f11307e = 1.0f;
                fVar.c();
                fVar.f11308f = 1.0f;
                fVar.f11315o = true;
                fVar.c();
                fVar.f11310h = 0;
                fVar.f11315o = true;
                fVar.c();
                fVar.f11311i = 2;
                fVar.f11315o = true;
                fVar.c();
                fVar.j = 1.0f;
                fVar.f11315o = true;
                fVar.c();
                fVar.k = CropImageView.DEFAULT_ASPECT_RATIO;
                fVar.f11316p = true;
                fVar.c();
                fVar.f11312l = 1.0f;
                fVar.f11316p = true;
                fVar.c();
                fVar.f11313m = CropImageView.DEFAULT_ASPECT_RATIO;
                fVar.f11316p = true;
                fVar.c();
                bVar.e(i3, fVar);
            } else if (wVar instanceof u) {
                b bVar2 = new b();
                u uVar2 = (u) wVar;
                bVar2.k = "";
                bVar2.c();
                bVar2.f11278l = CropImageView.DEFAULT_ASPECT_RATIO;
                bVar2.f11285s = true;
                bVar2.c();
                bVar2.f11281o = 1.0f;
                bVar2.f11285s = true;
                bVar2.c();
                bVar2.f11282p = 1.0f;
                bVar2.f11285s = true;
                bVar2.c();
                bVar2.f11283q = CropImageView.DEFAULT_ASPECT_RATIO;
                bVar2.f11285s = true;
                bVar2.c();
                bVar2.f11284r = CropImageView.DEFAULT_ASPECT_RATIO;
                bVar2.f11285s = true;
                bVar2.c();
                bVar2.f11279m = CropImageView.DEFAULT_ASPECT_RATIO;
                bVar2.f11285s = true;
                bVar2.c();
                bVar2.f11280n = CropImageView.DEFAULT_ASPECT_RATIO;
                bVar2.f11285s = true;
                bVar2.c();
                bVar2.f11274f = uVar2.f11347a;
                bVar2.f11275g = true;
                bVar2.c();
                d(bVar2, uVar2);
                bVar.e(i3, bVar2);
            }
        }
    }

    public static final void e(List list, M m2) {
        float f10;
        C0726i c0726i = (C0726i) m2;
        Path path = c0726i.f11241a;
        Path path2 = c0726i.f11241a;
        int i3 = path.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        path2.rewind();
        c0726i.f(i3);
        if (!list.isEmpty()) {
        }
        int size = list.size();
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        for (int i10 = 0; i10 < size; i10++) {
            o oVar = (o) list.get(i10);
            if (oVar instanceof g) {
                path2.close();
                path2.moveTo(f11, f12);
            } else {
                if (oVar instanceof i) {
                    i iVar = (i) oVar;
                    f11 = iVar.f11324a;
                    f12 = iVar.f11325b;
                    path2.moveTo(f11, f12);
                } else if (oVar instanceof l) {
                    l lVar = (l) oVar;
                    float f14 = lVar.f11332a;
                    path2.rLineTo(f14, lVar.f11333b);
                    f13 += f14;
                } else if (oVar instanceof h) {
                    h hVar = (h) oVar;
                    float f15 = hVar.f11322a;
                    c0726i.c(f15, hVar.f11323b);
                    f13 = f15;
                } else {
                    if (oVar instanceof k) {
                        f10 = ((k) oVar).f11331a;
                        path2.rLineTo(f10, CropImageView.DEFAULT_ASPECT_RATIO);
                    } else if (oVar instanceof m) {
                        path2.rLineTo(CropImageView.DEFAULT_ASPECT_RATIO, ((m) oVar).f11334a);
                    } else if (oVar instanceof n) {
                        c0726i.c(f13, 21.0f);
                    } else if (oVar instanceof j) {
                        j jVar = (j) oVar;
                        path2.rCubicTo(jVar.f11326a, jVar.f11327b, jVar.c, jVar.f11328d, jVar.f11329e, jVar.f11330f);
                        f10 = jVar.f11329e;
                    }
                    f13 += f10;
                }
            }
            f13 = f11;
        }
    }
}
