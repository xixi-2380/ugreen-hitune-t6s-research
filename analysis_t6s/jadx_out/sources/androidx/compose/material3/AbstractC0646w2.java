package androidx.compose.material3;

import androidx.compose.animation.core.C0388p;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: renamed from: androidx.compose.material3.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0646w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10531a = AbstractC0642v2.c / 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10532b = 240;
    public static final float c = 360;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10533d = 720;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f10534e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f10535f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.compose.animation.core.Y f10536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.compose.animation.core.Y f10537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.compose.animation.B f10538i;
    public static final androidx.compose.animation.D j;

    static {
        C0388p c0388p = p285y.C.f38525b;
        C0388p c0388p2 = new C0388p(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        androidx.compose.animation.core.Y y6 = new androidx.compose.animation.core.Y(600, 100, c0388p);
        f10536g = y6;
        androidx.compose.animation.core.Y y10 = new androidx.compose.animation.core.Y(350, 100, c0388p2);
        f10537h = y10;
        androidx.compose.animation.core.Y y11 = new androidx.compose.animation.core.Y(600, 100, c0388p);
        androidx.compose.animation.core.Y y12 = new androidx.compose.animation.core.Y(350, 100, c0388p2);
        f10538i = androidx.compose.animation.x.f(y6, 2).a(androidx.compose.animation.x.e(y11, 14));
        j = androidx.compose.animation.x.g(y10, 2).a(androidx.compose.animation.x.l(y12, 14));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:102:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x0123  */
    /* JADX WARN: Code duplicated, block: B:107:0x012b  */
    /* JADX WARN: Code duplicated, block: B:109:0x012f  */
    /* JADX WARN: Code duplicated, block: B:112:0x013a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x0141  */
    /* JADX WARN: Code duplicated, block: B:118:0x0149  */
    /* JADX WARN: Code duplicated, block: B:120:0x0150  */
    /* JADX WARN: Code duplicated, block: B:122:0x0154  */
    /* JADX WARN: Code duplicated, block: B:124:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0161  */
    /* JADX WARN: Code duplicated, block: B:129:0x016f  */
    /* JADX WARN: Code duplicated, block: B:135:0x018e  */
    /* JADX WARN: Code duplicated, block: B:137:0x019b  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b1 A[PHI: r9 r11 r12 r13 r14 r15 r25
  0x01b1: PHI (r9v17 kotlin.jvm.functions.Function2) = (r9v2 kotlin.jvm.functions.Function2), (r9v19 kotlin.jvm.functions.Function2) binds: [B:161:0x01d9, B:143:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01b1: PHI (r11v11 androidx.compose.ui.p) = (r11v2 androidx.compose.ui.p), (r11v1 androidx.compose.ui.p) binds: [B:161:0x01d9, B:143:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01b1: PHI (r12v10 boolean) = (r12v2 boolean), (r12v1 boolean) binds: [B:161:0x01d9, B:143:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01b1: PHI (r13v31 kotlin.jvm.functions.Function2) = (r13v24 kotlin.jvm.functions.Function2), (r13v32 kotlin.jvm.functions.Function2) binds: [B:161:0x01d9, B:143:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01b1: PHI (r14v6 kotlin.jvm.functions.Function2) = (r14v2 kotlin.jvm.functions.Function2), (r14v1 kotlin.jvm.functions.Function2) binds: [B:161:0x01d9, B:143:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01b1: PHI (r15v7 androidx.compose.material3.r3) = (r15v3 androidx.compose.material3.r3), (r15v8 androidx.compose.material3.r3) binds: [B:161:0x01d9, B:143:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01b1: PHI (r25v12 int) = (r25v9 int), (r25v13 int) binds: [B:161:0x01d9, B:143:0x01ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:145:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:148:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01db  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:168:0x0205  */
    /* JADX WARN: Code duplicated, block: B:171:0x023d  */
    /* JADX WARN: Code duplicated, block: B:173:0x024a  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:180:0x02b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:188:0x02e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:192:0x0338  */
    /* JADX WARN: Code duplicated, block: B:193:0x033b  */
    /* JADX WARN: Code duplicated, block: B:197:0x0342  */
    /* JADX WARN: Code duplicated, block: B:200:0x034c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0352  */
    /* JADX WARN: Code duplicated, block: B:207:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    /* JADX WARN: Instruction removed from duplicated block: B:135:0x018e, please report this as an issue */
    /* JADX WARN: Type inference failed for: r9v13, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5, kotlin.jvm.internal.Lambda] */
    public static final void a(final String str, final Function1 function1, final Function1 function2, final boolean z10, final Function1 function3, androidx.compose.ui.p pVar, boolean z11, Function2 function4, Function2 function5, Function2 function6, C0624r3 c0624r3, androidx.compose.foundation.interaction.m mVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.p pVar2;
        int i17;
        int i18;
        boolean z12;
        int i19;
        int i20;
        final Function2 function7;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        androidx.compose.runtime.T t3;
        Function2 function8;
        Function2 function9;
        C0624r3 c0624r3C;
        Object objJ;
        androidx.compose.ui.p pVar3;
        androidx.compose.foundation.interaction.m mVar2;
        Object objJ2;
        final androidx.compose.ui.focus.p pVar4;
        final String strL;
        final String strL2;
        final androidx.compose.foundation.interaction.m mVar3;
        long jB;
        boolean z13;
        C0691n c0691n;
        long j2;
        boolean z14;
        Object objJ3;
        boolean z15;
        boolean zF;
        Object objJ4;
        boolean z16;
        boolean z17;
        Object objJ5;
        final String str2;
        C0691n c0691n2;
        final boolean z18;
        final C0624r3 c0624r4;
        final Function2 function10;
        final Function2 function11;
        final Function2 function12;
        final androidx.compose.foundation.interaction.m mVar4;
        final androidx.compose.ui.p pVar5;
        C0699r0 c0699r0S;
        C0691n c0691n3 = (C0691n) interfaceC0683j;
        c0691n3.V(496394889);
        if ((i11 & 1) != 0) {
            i12 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i12 = (c0691n3.f(str) ? 4 : 2) | i3;
        } else {
            i12 = i3;
        }
        if ((i11 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i12 |= c0691n3.h(function1) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i3 & 384) == 0) {
                if (c0691n3.h(function2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (c0691n3.g(z10)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (c0691n3.h(function3)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            i16 = i11 & 32;
            if (i16 != 0) {
                i12 |= 196608;
                pVar2 = pVar;
            } else {
                pVar2 = pVar;
                if ((i3 & 196608) == 0) {
                    if (c0691n3.f(pVar2)) {
                        i17 = 131072;
                    } else {
                        i17 = DataUtil.SIZE_64K;
                    }
                    i12 |= i17;
                }
            }
            i18 = i11 & 64;
            if (i18 != 0) {
                i12 |= 1572864;
                z12 = z11;
            } else {
                z12 = z11;
                if ((i3 & 1572864) == 0) {
                    if (c0691n3.g(z12)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i12 |= i19;
                }
            }
            i20 = i11 & 128;
            if (i20 != 0) {
                i12 |= 12582912;
                function7 = function4;
            } else {
                function7 = function4;
                if ((i3 & 12582912) == 0) {
                    if (c0691n3.h(function7)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i12 |= i21;
                }
            }
            i22 = i11 & 256;
            if (i22 != 0) {
                i12 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (c0691n3.h(function5)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i12 |= i23;
            }
            i24 = i11 & 512;
            if (i24 != 0) {
                if ((i3 & 805306368) == 0) {
                    if (c0691n3.h(function6)) {
                        i25 = 536870912;
                    } else {
                        i25 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i12 |= i25;
                }
                if ((i10 & 6) == 0) {
                    i26 = i10 | (((i11 & 1024) == 0 || !c0691n3.f(c0624r3)) ? 2 : 4);
                } else {
                    i26 = i10;
                }
                i27 = i11 & 2048;
                if (i27 != 0) {
                    if ((i10 & 48) == 0) {
                        if (c0691n3.f(mVar)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i26 |= i28;
                    }
                    if ((i12 & 306783379) != 306783378 && (i26 & 19) == 18 && c0691n3.z()) {
                        c0691n3.N();
                        function11 = function5;
                        function12 = function6;
                        c0691n2 = c0691n3;
                        pVar5 = pVar2;
                        z18 = z12;
                        function10 = function7;
                        c0624r4 = c0624r3;
                        mVar4 = mVar;
                    } else {
                        c0691n3.P();
                        i29 = i3 & 1;
                        t3 = C0681i.f10754a;
                        if (i29 != 0 || c0691n3.y()) {
                            if (i16 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            }
                            if (i18 != 0) {
                                z12 = true;
                            }
                            if (i20 != 0) {
                                function7 = null;
                            }
                            if (i22 != 0) {
                                function8 = null;
                            } else {
                                function8 = function5;
                            }
                            if (i24 != 0) {
                                function9 = null;
                            } else {
                                function9 = function6;
                            }
                            if ((i11 & 1024) != 0) {
                                c0624r3C = AbstractC0642v2.c(c0691n3);
                                i26 &= -15;
                            } else {
                                c0624r3C = c0624r3;
                            }
                            if (i27 != 0) {
                                c0691n3.U(462567468);
                                objJ = c0691n3.J();
                                if (objJ == t3) {
                                    objJ = androidx.appcompat.widget.d1.g(c0691n3);
                                }
                                androidx.compose.foundation.interaction.m mVar5 = (androidx.compose.foundation.interaction.m) objJ;
                                c0691n3.q(false);
                                pVar3 = pVar2;
                                mVar2 = mVar5;
                            }
                            c0691n3.r();
                            c0691n3.U(462567538);
                            objJ2 = c0691n3.J();
                            if (objJ2 == t3) {
                                objJ2 = new androidx.compose.ui.focus.p();
                                c0691n3.d0(objJ2);
                            }
                            pVar4 = (androidx.compose.ui.focus.p) objJ2;
                            final Function2 function13 = function8;
                            c0691n3.q(false);
                            strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                            strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                            mVar3 = mVar2;
                            c0691n3.U(462567758);
                            androidx.compose.runtime.H h10 = z3.f10598a;
                            jB = ((androidx.compose.ui.text.B) c0691n3.k(h10)).b();
                            if (jB != C0737u.f11263f) {
                                z13 = z12;
                                j2 = jB;
                                c0691n = c0691n3;
                            } else {
                                boolean z19 = z12;
                                z13 = z19;
                                c0691n = c0691n3;
                                j2 = ((C0737u) c0624r3C.e(z19, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                            }
                            c0691n.q(false);
                            androidx.compose.ui.p pVar6 = pVar3;
                            androidx.compose.ui.p pVarJ = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                            c0691n.U(462568122);
                            if ((57344 & i12) == 16384) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            objJ3 = c0691n.J();
                            if (z14 || objJ3 == t3) {
                                objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.focus.t) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.focus.t tVar) {
                                        if (tVar.isFocused()) {
                                            function3.invoke(Boolean.TRUE);
                                        }
                                    }
                                };
                                c0691n.d0(objJ3);
                            }
                            c0691n.q(false);
                            androidx.compose.ui.p pVarU = AbstractC0716a.u(pVarJ, (Function1) objJ3);
                            c0691n.U(462568188);
                            boolean zF2 = c0691n.f(strL);
                            if ((i12 & 7168) == 2048) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            zF = z15 | zF2 | c0691n.f(strL2);
                            objJ4 = c0691n.J();
                            if (zF || objJ4 == t3) {
                                objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.semantics.v) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                        androidx.compose.ui.semantics.t.k(vVar, strL);
                                        if (z10) {
                                            String str3 = strL2;
                                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                            uVar.a(vVar, str3);
                                        }
                                        final androidx.compose.ui.focus.p pVar7 = pVar4;
                                        androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public final Boolean invoke() {
                                                pVar7.a();
                                                return Boolean.TRUE;
                                            }
                                        });
                                    }
                                };
                                c0691n.d0(objJ4);
                            }
                            c0691n.q(false);
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVarU, false, (Function1) objJ4);
                            androidx.compose.ui.text.B bD = ((androidx.compose.ui.text.B) c0691n.k(h10)).d(new androidx.compose.ui.text.B(j2, 16777214));
                            androidx.compose.ui.graphics.Y y6 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                            androidx.compose.foundation.text.w wVar = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                            c0691n.U(462568831);
                            if ((i12 & 896) == 256) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            int i30 = i12 & 14;
                            z17 = z16 | (i30 == 4);
                            objJ5 = c0691n.J();
                            if (!z17 || objJ5 == t3) {
                                str2 = str;
                                objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.foundation.text.u) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.foundation.text.u uVar) {
                                        function2.invoke(str2);
                                    }
                                };
                                c0691n.d0(objJ5);
                            } else {
                                str2 = str;
                            }
                            c0691n.q(false);
                            int i31 = i12;
                            final String str3 = str2;
                            final C0624r3 c0624r5 = c0624r3C;
                            final boolean z20 = z13;
                            final Function2 function14 = function9;
                            c0691n2 = c0691n;
                            boolean z21 = z13;
                            AbstractC0498e.d(str, function1, pVarB, z21, false, bD, wVar, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y6, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // p051dc.o
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                    return kotlin.m.f33901a;
                                }

                                /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                                /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                                public final void invoke(Function2 function15, InterfaceC0683j interfaceC0683j2, int i32) {
                                    Function2 function16;
                                    int i33;
                                    if ((i32 & 6) == 0) {
                                        function16 = function15;
                                        i33 = i32 | (((C0691n) interfaceC0683j2).h(function16) ? 4 : 2);
                                    } else {
                                        function16 = function15;
                                        i33 = i32;
                                    }
                                    if ((i33 & 19) == 18) {
                                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                        if (c0691n4.z()) {
                                            c0691n4.N();
                                            return;
                                        }
                                    }
                                    C0629s3 c0629s3 = C0629s3.f10489a;
                                    int i34 = i33;
                                    String str4 = str3;
                                    boolean z22 = z20;
                                    androidx.compose.foundation.interaction.m mVar6 = mVar3;
                                    Function2 function17 = function7;
                                    final Function2 function18 = function13;
                                    androidx.compose.runtime.internal.a aVarB = function18 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i35) {
                                            if ((i35 & 3) == 2) {
                                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                                if (c0691n5.z()) {
                                                    c0691n5.N();
                                                    return;
                                                }
                                            }
                                            androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                            Function2 function19 = function18;
                                            C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                            c0691n6.U(733328855);
                                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                            c0691n6.U(-1323940314);
                                            int i36 = c0691n6.f10798P;
                                            InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                            InterfaceC0776h.f11724n1.getClass();
                                            p051dc.a aVar = C0775g.f11719b;
                                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                            c0691n6.X();
                                            if (c0691n6.f10797O) {
                                                c0691n6.l(aVar);
                                            } else {
                                                c0691n6.g0();
                                            }
                                            C0663c.R(c0691n6, hC, C0775g.f11722f);
                                            C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                            Function2 function20 = C0775g.f11723g;
                                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i36))) {
                                                androidx.appcompat.widget.d1.v(i36, c0691n6, i36, function20);
                                            }
                                            androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                            androidx.appcompat.widget.d1.D(function19, c0691n6, 0, false, true);
                                            c0691n6.q(false);
                                            c0691n6.q(false);
                                        }
                                    }) : null;
                                    final Function2 function19 = function14;
                                    c0629s3.b(str4, function16, z22, true, androidx.compose.ui.text.input.F.f12295a, mVar6, false, null, function17, aVarB, function19 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i35) {
                                            if ((i35 & 3) == 2) {
                                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                                if (c0691n5.z()) {
                                                    c0691n5.N();
                                                    return;
                                                }
                                            }
                                            androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                            Function2 function20 = function19;
                                            C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                            c0691n6.U(733328855);
                                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                            c0691n6.U(-1323940314);
                                            int i36 = c0691n6.f10798P;
                                            InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                            InterfaceC0776h.f11724n1.getClass();
                                            p051dc.a aVar = C0775g.f11719b;
                                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                            c0691n6.X();
                                            if (c0691n6.f10797O) {
                                                c0691n6.l(aVar);
                                            } else {
                                                c0691n6.g0();
                                            }
                                            C0663c.R(c0691n6, hC, C0775g.f11722f);
                                            C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                            Function2 function21 = C0775g.f11723g;
                                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i36))) {
                                                androidx.appcompat.widget.d1.v(i36, c0691n6, i36, function21);
                                            }
                                            androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                            androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                            c0691n6.q(false);
                                            c0691n6.q(false);
                                        }
                                    }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r5, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i34 << 3) & 112) | 27648, 113246208, 14528);
                                }
                            }), c0691n2, i30 | 102236160 | (i31 & 112) | ((i31 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                            z18 = z21;
                            c0624r4 = c0624r5;
                            function10 = function7;
                            function11 = function13;
                            function12 = function14;
                            mVar4 = mVar3;
                            pVar5 = pVar6;
                        } else {
                            c0691n3.N();
                            if ((i11 & 1024) != 0) {
                                i26 &= -15;
                            }
                            function8 = function5;
                            function9 = function6;
                            c0624r3C = c0624r3;
                        }
                        pVar3 = pVar2;
                        mVar2 = mVar;
                        c0691n3.r();
                        c0691n3.U(462567538);
                        objJ2 = c0691n3.J();
                        if (objJ2 == t3) {
                            objJ2 = new androidx.compose.ui.focus.p();
                            c0691n3.d0(objJ2);
                        }
                        pVar4 = (androidx.compose.ui.focus.p) objJ2;
                        final Function2 function15 = function8;
                        c0691n3.q(false);
                        strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                        strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                        mVar3 = mVar2;
                        c0691n3.U(462567758);
                        androidx.compose.runtime.H h11 = z3.f10598a;
                        jB = ((androidx.compose.ui.text.B) c0691n3.k(h11)).b();
                        if (jB != C0737u.f11263f) {
                            z13 = z12;
                            j2 = jB;
                            c0691n = c0691n3;
                        } else {
                            boolean z110 = z12;
                            z13 = z110;
                            c0691n = c0691n3;
                            j2 = ((C0737u) c0624r3C.e(z110, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVar7 = pVar3;
                        androidx.compose.ui.p pVarJ2 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                        c0691n.U(462568122);
                        if ((57344 & i12) == 16384) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objJ3 = c0691n.J();
                        if (z14) {
                            objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.focus.t) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.focus.t tVar) {
                                    if (tVar.isFocused()) {
                                        function3.invoke(Boolean.TRUE);
                                    }
                                }
                            };
                            c0691n.d0(objJ3);
                        } else {
                            objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.focus.t) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.focus.t tVar) {
                                    if (tVar.isFocused()) {
                                        function3.invoke(Boolean.TRUE);
                                    }
                                }
                            };
                            c0691n.d0(objJ3);
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVarU2 = AbstractC0716a.u(pVarJ2, (Function1) objJ3);
                        c0691n.U(462568188);
                        boolean zF3 = c0691n.f(strL);
                        if ((i12 & 7168) == 2048) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zF = z15 | zF3 | c0691n.f(strL2);
                        objJ4 = c0691n.J();
                        if (zF) {
                            objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.semantics.v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    androidx.compose.ui.semantics.t.k(vVar, strL);
                                    if (z10) {
                                        String str4 = strL2;
                                        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                        kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                        uVar.a(vVar, str4);
                                    }
                                    final androidx.compose.ui.focus.p pVar8 = pVar4;
                                    androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            pVar8.a();
                                            return Boolean.TRUE;
                                        }
                                    });
                                }
                            };
                            c0691n.d0(objJ4);
                        } else {
                            objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.semantics.v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    androidx.compose.ui.semantics.t.k(vVar, strL);
                                    if (z10) {
                                        String str4 = strL2;
                                        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                        kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                        uVar.a(vVar, str4);
                                    }
                                    final androidx.compose.ui.focus.p pVar8 = pVar4;
                                    androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            pVar8.a();
                                            return Boolean.TRUE;
                                        }
                                    });
                                }
                            };
                            c0691n.d0(objJ4);
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarU2, false, (Function1) objJ4);
                        androidx.compose.ui.text.B bD2 = ((androidx.compose.ui.text.B) c0691n.k(h11)).d(new androidx.compose.ui.text.B(j2, 16777214));
                        androidx.compose.ui.graphics.Y y10 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                        androidx.compose.foundation.text.w wVar2 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                        c0691n.U(462568831);
                        if ((i12 & 896) == 256) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        int i32 = i12 & 14;
                        z17 = z16 | (i32 == 4);
                        objJ5 = c0691n.J();
                        if (z17) {
                            str2 = str;
                            objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.foundation.text.u) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.foundation.text.u uVar) {
                                    function2.invoke(str2);
                                }
                            };
                            c0691n.d0(objJ5);
                        } else {
                            str2 = str;
                            objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.foundation.text.u) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.foundation.text.u uVar) {
                                    function2.invoke(str2);
                                }
                            };
                            c0691n.d0(objJ5);
                        }
                        c0691n.q(false);
                        int i33 = i12;
                        final String str4 = str2;
                        final C0624r3 c0624r6 = c0624r3C;
                        final boolean z22 = z13;
                        final Function2 function16 = function9;
                        c0691n2 = c0691n;
                        boolean z23 = z13;
                        AbstractC0498e.d(str, function1, pVarB2, z23, false, bD2, wVar2, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y10, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }

                            /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                            /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                            public final void invoke(Function2 function17, InterfaceC0683j interfaceC0683j2, int i34) {
                                Function2 function18;
                                int i35;
                                if ((i34 & 6) == 0) {
                                    function18 = function17;
                                    i35 = i34 | (((C0691n) interfaceC0683j2).h(function18) ? 4 : 2);
                                } else {
                                    function18 = function17;
                                    i35 = i34;
                                }
                                if ((i35 & 19) == 18) {
                                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                    if (c0691n4.z()) {
                                        c0691n4.N();
                                        return;
                                    }
                                }
                                C0629s3 c0629s3 = C0629s3.f10489a;
                                int i36 = i35;
                                String str5 = str4;
                                boolean z24 = z22;
                                androidx.compose.foundation.interaction.m mVar6 = mVar3;
                                Function2 function19 = function7;
                                final Function2 function110 = function15;
                                androidx.compose.runtime.internal.a aVarB = function110 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(InterfaceC0683j interfaceC0683j3, int i37) {
                                        if ((i37 & 3) == 2) {
                                            C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                            if (c0691n5.z()) {
                                                c0691n5.N();
                                                return;
                                            }
                                        }
                                        androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                        Function2 function111 = function110;
                                        C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                        c0691n6.U(733328855);
                                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                        c0691n6.U(-1323940314);
                                        int i38 = c0691n6.f10798P;
                                        InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                        InterfaceC0776h.f11724n1.getClass();
                                        p051dc.a aVar = C0775g.f11719b;
                                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                        c0691n6.X();
                                        if (c0691n6.f10797O) {
                                            c0691n6.l(aVar);
                                        } else {
                                            c0691n6.g0();
                                        }
                                        C0663c.R(c0691n6, hC, C0775g.f11722f);
                                        C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                        Function2 function20 = C0775g.f11723g;
                                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i38))) {
                                            androidx.appcompat.widget.d1.v(i38, c0691n6, i38, function20);
                                        }
                                        androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                        androidx.appcompat.widget.d1.D(function111, c0691n6, 0, false, true);
                                        c0691n6.q(false);
                                        c0691n6.q(false);
                                    }
                                }) : null;
                                final Function2 function111 = function16;
                                c0629s3.b(str5, function18, z24, true, androidx.compose.ui.text.input.F.f12295a, mVar6, false, null, function19, aVarB, function111 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(InterfaceC0683j interfaceC0683j3, int i37) {
                                        if ((i37 & 3) == 2) {
                                            C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                            if (c0691n5.z()) {
                                                c0691n5.N();
                                                return;
                                            }
                                        }
                                        androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                        Function2 function20 = function111;
                                        C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                        c0691n6.U(733328855);
                                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                        c0691n6.U(-1323940314);
                                        int i38 = c0691n6.f10798P;
                                        InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                        InterfaceC0776h.f11724n1.getClass();
                                        p051dc.a aVar = C0775g.f11719b;
                                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                        c0691n6.X();
                                        if (c0691n6.f10797O) {
                                            c0691n6.l(aVar);
                                        } else {
                                            c0691n6.g0();
                                        }
                                        C0663c.R(c0691n6, hC, C0775g.f11722f);
                                        C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                        Function2 function21 = C0775g.f11723g;
                                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i38))) {
                                            androidx.appcompat.widget.d1.v(i38, c0691n6, i38, function21);
                                        }
                                        androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                        androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                        c0691n6.q(false);
                                        c0691n6.q(false);
                                    }
                                }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r6, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i36 << 3) & 112) | 27648, 113246208, 14528);
                            }
                        }), c0691n2, i32 | 102236160 | (i33 & 112) | ((i33 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                        z18 = z23;
                        c0624r4 = c0624r6;
                        function10 = function7;
                        function11 = function15;
                        function12 = function16;
                        mVar4 = mVar3;
                        pVar5 = pVar7;
                    }
                    c0699r0S = c0691n2.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i34) {
                                AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                            }
                        };
                    }
                }
                i26 |= 48;
                if ((i12 & 306783379) != 306783378) {
                    c0691n3.P();
                    i29 = i3 & 1;
                    t3 = C0681i.f10754a;
                    if (i29 != 0) {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar6 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar6;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar7 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar7;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    }
                    c0691n3.r();
                    c0691n3.U(462567538);
                    objJ2 = c0691n3.J();
                    if (objJ2 == t3) {
                        objJ2 = new androidx.compose.ui.focus.p();
                        c0691n3.d0(objJ2);
                    }
                    pVar4 = (androidx.compose.ui.focus.p) objJ2;
                    final Function2 function17 = function8;
                    c0691n3.q(false);
                    strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                    strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                    mVar3 = mVar2;
                    c0691n3.U(462567758);
                    androidx.compose.runtime.H h12 = z3.f10598a;
                    jB = ((androidx.compose.ui.text.B) c0691n3.k(h12)).b();
                    if (jB != C0737u.f11263f) {
                        z13 = z12;
                        j2 = jB;
                        c0691n = c0691n3;
                    } else {
                        boolean z111 = z12;
                        z13 = z111;
                        c0691n = c0691n3;
                        j2 = ((C0737u) c0624r3C.e(z111, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVar8 = pVar3;
                    androidx.compose.ui.p pVarJ3 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                    c0691n.U(462568122);
                    if ((57344 & i12) == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objJ3 = c0691n.J();
                    if (z14) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarU3 = AbstractC0716a.u(pVarJ3, (Function1) objJ3);
                    c0691n.U(462568188);
                    boolean zF4 = c0691n.f(strL);
                    if ((i12 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zF = z15 | zF4 | c0691n.f(strL2);
                    objJ4 = c0691n.J();
                    if (zF) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str5 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str5);
                                }
                                final androidx.compose.ui.focus.p pVar9 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar9.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str5 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str5);
                                }
                                final androidx.compose.ui.focus.p pVar9 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar9.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVarU3, false, (Function1) objJ4);
                    androidx.compose.ui.text.B bD3 = ((androidx.compose.ui.text.B) c0691n.k(h12)).d(new androidx.compose.ui.text.B(j2, 16777214));
                    androidx.compose.ui.graphics.Y y11 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                    androidx.compose.foundation.text.w wVar3 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                    c0691n.U(462568831);
                    if ((i12 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    int i34 = i12 & 14;
                    z17 = z16 | (i34 == 4);
                    objJ5 = c0691n.J();
                    if (z17) {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    int i35 = i12;
                    final String str5 = str2;
                    final C0624r3 c0624r7 = c0624r3C;
                    final boolean z24 = z13;
                    final Function2 function18 = function9;
                    c0691n2 = c0691n;
                    boolean z25 = z13;
                    AbstractC0498e.d(str, function1, pVarB3, z25, false, bD3, wVar3, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y11, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(Function2 function19, InterfaceC0683j interfaceC0683j2, int i36) {
                            Function2 function110;
                            int i37;
                            if ((i36 & 6) == 0) {
                                function110 = function19;
                                i37 = i36 | (((C0691n) interfaceC0683j2).h(function110) ? 4 : 2);
                            } else {
                                function110 = function19;
                                i37 = i36;
                            }
                            if ((i37 & 19) == 18) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            C0629s3 c0629s3 = C0629s3.f10489a;
                            int i38 = i37;
                            String str6 = str5;
                            boolean z26 = z24;
                            androidx.compose.foundation.interaction.m mVar8 = mVar3;
                            Function2 function111 = function7;
                            final Function2 function112 = function17;
                            androidx.compose.runtime.internal.a aVarB = function112 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i39) {
                                    if ((i39 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                    Function2 function113 = function112;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i310 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function20 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i310))) {
                                        androidx.appcompat.widget.d1.v(i310, c0691n6, i310, function20);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function113, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null;
                            final Function2 function113 = function18;
                            c0629s3.b(str6, function110, z26, true, androidx.compose.ui.text.input.F.f12295a, mVar8, false, null, function111, aVarB, function113 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i39) {
                                    if ((i39 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                    Function2 function20 = function113;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i310 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function21 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i310))) {
                                        androidx.appcompat.widget.d1.v(i310, c0691n6, i310, function21);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r7, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i38 << 3) & 112) | 27648, 113246208, 14528);
                        }
                    }), c0691n2, i34 | 102236160 | (i35 & 112) | ((i35 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                    z18 = z25;
                    c0624r4 = c0624r7;
                    function10 = function7;
                    function11 = function17;
                    function12 = function18;
                    mVar4 = mVar3;
                    pVar5 = pVar8;
                } else {
                    c0691n3.P();
                    i29 = i3 & 1;
                    t3 = C0681i.f10754a;
                    if (i29 != 0) {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar8 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar8;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar9 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar9;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    }
                    c0691n3.r();
                    c0691n3.U(462567538);
                    objJ2 = c0691n3.J();
                    if (objJ2 == t3) {
                        objJ2 = new androidx.compose.ui.focus.p();
                        c0691n3.d0(objJ2);
                    }
                    pVar4 = (androidx.compose.ui.focus.p) objJ2;
                    final Function2 function19 = function8;
                    c0691n3.q(false);
                    strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                    strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                    mVar3 = mVar2;
                    c0691n3.U(462567758);
                    androidx.compose.runtime.H h13 = z3.f10598a;
                    jB = ((androidx.compose.ui.text.B) c0691n3.k(h13)).b();
                    if (jB != C0737u.f11263f) {
                        z13 = z12;
                        j2 = jB;
                        c0691n = c0691n3;
                    } else {
                        boolean z112 = z12;
                        z13 = z112;
                        c0691n = c0691n3;
                        j2 = ((C0737u) c0624r3C.e(z112, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVar9 = pVar3;
                    androidx.compose.ui.p pVarJ4 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                    c0691n.U(462568122);
                    if ((57344 & i12) == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objJ3 = c0691n.J();
                    if (z14) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarU4 = AbstractC0716a.u(pVarJ4, (Function1) objJ3);
                    c0691n.U(462568188);
                    boolean zF5 = c0691n.f(strL);
                    if ((i12 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zF = z15 | zF5 | c0691n.f(strL2);
                    objJ4 = c0691n.J();
                    if (zF) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str6 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str6);
                                }
                                final androidx.compose.ui.focus.p pVar10 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar10.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str6 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str6);
                                }
                                final androidx.compose.ui.focus.p pVar10 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar10.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB4 = androidx.compose.ui.semantics.n.b(pVarU4, false, (Function1) objJ4);
                    androidx.compose.ui.text.B bD4 = ((androidx.compose.ui.text.B) c0691n.k(h13)).d(new androidx.compose.ui.text.B(j2, 16777214));
                    androidx.compose.ui.graphics.Y y12 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                    androidx.compose.foundation.text.w wVar4 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                    c0691n.U(462568831);
                    if ((i12 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    int i36 = i12 & 14;
                    z17 = z16 | (i36 == 4);
                    objJ5 = c0691n.J();
                    if (z17) {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    int i37 = i12;
                    final String str6 = str2;
                    final C0624r3 c0624r8 = c0624r3C;
                    final boolean z26 = z13;
                    final Function2 function110 = function9;
                    c0691n2 = c0691n;
                    boolean z27 = z13;
                    AbstractC0498e.d(str, function1, pVarB4, z27, false, bD4, wVar4, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y12, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(Function2 function111, InterfaceC0683j interfaceC0683j2, int i38) {
                            Function2 function112;
                            int i39;
                            if ((i38 & 6) == 0) {
                                function112 = function111;
                                i39 = i38 | (((C0691n) interfaceC0683j2).h(function112) ? 4 : 2);
                            } else {
                                function112 = function111;
                                i39 = i38;
                            }
                            if ((i39 & 19) == 18) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            C0629s3 c0629s3 = C0629s3.f10489a;
                            int i310 = i39;
                            String str7 = str6;
                            boolean z28 = z26;
                            androidx.compose.foundation.interaction.m mVar10 = mVar3;
                            Function2 function113 = function7;
                            final Function2 function114 = function19;
                            androidx.compose.runtime.internal.a aVarB = function114 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i311) {
                                    if ((i311 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                    Function2 function115 = function114;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i312 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function20 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i312))) {
                                        androidx.appcompat.widget.d1.v(i312, c0691n6, i312, function20);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function115, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null;
                            final Function2 function115 = function110;
                            c0629s3.b(str7, function112, z28, true, androidx.compose.ui.text.input.F.f12295a, mVar10, false, null, function113, aVarB, function115 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i311) {
                                    if ((i311 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                    Function2 function20 = function115;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i312 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function21 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i312))) {
                                        androidx.appcompat.widget.d1.v(i312, c0691n6, i312, function21);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r8, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i310 << 3) & 112) | 27648, 113246208, 14528);
                        }
                    }), c0691n2, i36 | 102236160 | (i37 & 112) | ((i37 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                    z18 = z27;
                    c0624r4 = c0624r8;
                    function10 = function7;
                    function11 = function19;
                    function12 = function110;
                    mVar4 = mVar3;
                    pVar5 = pVar9;
                }
                c0699r0S = c0691n2.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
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
                            AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                        }
                    };
                }
            }
            i12 |= 805306368;
            if ((i10 & 6) == 0) {
                i26 = i10 | (((i11 & 1024) == 0 || !c0691n3.f(c0624r3)) ? 2 : 4);
            } else {
                i26 = i10;
            }
            i27 = i11 & 2048;
            if (i27 != 0) {
                if ((i10 & 48) == 0) {
                    if (c0691n3.f(mVar)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i26 |= i28;
                }
                if ((i12 & 306783379) != 306783378) {
                    c0691n3.P();
                    i29 = i3 & 1;
                    t3 = C0681i.f10754a;
                    if (i29 != 0) {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar10 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar10;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar11 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar11;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    }
                    c0691n3.r();
                    c0691n3.U(462567538);
                    objJ2 = c0691n3.J();
                    if (objJ2 == t3) {
                        objJ2 = new androidx.compose.ui.focus.p();
                        c0691n3.d0(objJ2);
                    }
                    pVar4 = (androidx.compose.ui.focus.p) objJ2;
                    final Function2 function111 = function8;
                    c0691n3.q(false);
                    strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                    strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                    mVar3 = mVar2;
                    c0691n3.U(462567758);
                    androidx.compose.runtime.H h14 = z3.f10598a;
                    jB = ((androidx.compose.ui.text.B) c0691n3.k(h14)).b();
                    if (jB != C0737u.f11263f) {
                        z13 = z12;
                        j2 = jB;
                        c0691n = c0691n3;
                    } else {
                        boolean z113 = z12;
                        z13 = z113;
                        c0691n = c0691n3;
                        j2 = ((C0737u) c0624r3C.e(z113, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVar10 = pVar3;
                    androidx.compose.ui.p pVarJ5 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                    c0691n.U(462568122);
                    if ((57344 & i12) == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objJ3 = c0691n.J();
                    if (z14) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarU5 = AbstractC0716a.u(pVarJ5, (Function1) objJ3);
                    c0691n.U(462568188);
                    boolean zF6 = c0691n.f(strL);
                    if ((i12 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zF = z15 | zF6 | c0691n.f(strL2);
                    objJ4 = c0691n.J();
                    if (zF) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str7 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str7);
                                }
                                final androidx.compose.ui.focus.p pVar11 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar11.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str7 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str7);
                                }
                                final androidx.compose.ui.focus.p pVar11 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar11.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB5 = androidx.compose.ui.semantics.n.b(pVarU5, false, (Function1) objJ4);
                    androidx.compose.ui.text.B bD5 = ((androidx.compose.ui.text.B) c0691n.k(h14)).d(new androidx.compose.ui.text.B(j2, 16777214));
                    androidx.compose.ui.graphics.Y y13 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                    androidx.compose.foundation.text.w wVar5 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                    c0691n.U(462568831);
                    if ((i12 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    int i38 = i12 & 14;
                    z17 = z16 | (i38 == 4);
                    objJ5 = c0691n.J();
                    if (z17) {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    int i39 = i12;
                    final String str7 = str2;
                    final C0624r3 c0624r9 = c0624r3C;
                    final boolean z28 = z13;
                    final Function2 function112 = function9;
                    c0691n2 = c0691n;
                    boolean z29 = z13;
                    AbstractC0498e.d(str, function1, pVarB5, z29, false, bD5, wVar5, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y13, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(Function2 function113, InterfaceC0683j interfaceC0683j2, int i310) {
                            Function2 function114;
                            int i311;
                            if ((i310 & 6) == 0) {
                                function114 = function113;
                                i311 = i310 | (((C0691n) interfaceC0683j2).h(function114) ? 4 : 2);
                            } else {
                                function114 = function113;
                                i311 = i310;
                            }
                            if ((i311 & 19) == 18) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            C0629s3 c0629s3 = C0629s3.f10489a;
                            int i312 = i311;
                            String str8 = str7;
                            boolean z210 = z28;
                            androidx.compose.foundation.interaction.m mVar12 = mVar3;
                            Function2 function115 = function7;
                            final Function2 function116 = function111;
                            androidx.compose.runtime.internal.a aVarB = function116 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i313) {
                                    if ((i313 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                    Function2 function117 = function116;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i314 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function20 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i314))) {
                                        androidx.appcompat.widget.d1.v(i314, c0691n6, i314, function20);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function117, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null;
                            final Function2 function117 = function112;
                            c0629s3.b(str8, function114, z210, true, androidx.compose.ui.text.input.F.f12295a, mVar12, false, null, function115, aVarB, function117 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i313) {
                                    if ((i313 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                    Function2 function20 = function117;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i314 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function21 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i314))) {
                                        androidx.appcompat.widget.d1.v(i314, c0691n6, i314, function21);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r9, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i312 << 3) & 112) | 27648, 113246208, 14528);
                        }
                    }), c0691n2, i38 | 102236160 | (i39 & 112) | ((i39 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                    z18 = z29;
                    c0624r4 = c0624r9;
                    function10 = function7;
                    function11 = function111;
                    function12 = function112;
                    mVar4 = mVar3;
                    pVar5 = pVar10;
                } else {
                    c0691n3.P();
                    i29 = i3 & 1;
                    t3 = C0681i.f10754a;
                    if (i29 != 0) {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar12 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar12;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar13 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar13;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    }
                    c0691n3.r();
                    c0691n3.U(462567538);
                    objJ2 = c0691n3.J();
                    if (objJ2 == t3) {
                        objJ2 = new androidx.compose.ui.focus.p();
                        c0691n3.d0(objJ2);
                    }
                    pVar4 = (androidx.compose.ui.focus.p) objJ2;
                    final Function2 function113 = function8;
                    c0691n3.q(false);
                    strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                    strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                    mVar3 = mVar2;
                    c0691n3.U(462567758);
                    androidx.compose.runtime.H h15 = z3.f10598a;
                    jB = ((androidx.compose.ui.text.B) c0691n3.k(h15)).b();
                    if (jB != C0737u.f11263f) {
                        z13 = z12;
                        j2 = jB;
                        c0691n = c0691n3;
                    } else {
                        boolean z114 = z12;
                        z13 = z114;
                        c0691n = c0691n3;
                        j2 = ((C0737u) c0624r3C.e(z114, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVar11 = pVar3;
                    androidx.compose.ui.p pVarJ6 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                    c0691n.U(462568122);
                    if ((57344 & i12) == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objJ3 = c0691n.J();
                    if (z14) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarU6 = AbstractC0716a.u(pVarJ6, (Function1) objJ3);
                    c0691n.U(462568188);
                    boolean zF7 = c0691n.f(strL);
                    if ((i12 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zF = z15 | zF7 | c0691n.f(strL2);
                    objJ4 = c0691n.J();
                    if (zF) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str8 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str8);
                                }
                                final androidx.compose.ui.focus.p pVar12 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar12.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str8 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str8);
                                }
                                final androidx.compose.ui.focus.p pVar12 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar12.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB6 = androidx.compose.ui.semantics.n.b(pVarU6, false, (Function1) objJ4);
                    androidx.compose.ui.text.B bD6 = ((androidx.compose.ui.text.B) c0691n.k(h15)).d(new androidx.compose.ui.text.B(j2, 16777214));
                    androidx.compose.ui.graphics.Y y14 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                    androidx.compose.foundation.text.w wVar6 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                    c0691n.U(462568831);
                    if ((i12 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    int i310 = i12 & 14;
                    z17 = z16 | (i310 == 4);
                    objJ5 = c0691n.J();
                    if (z17) {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    int i311 = i12;
                    final String str8 = str2;
                    final C0624r3 c0624r10 = c0624r3C;
                    final boolean z210 = z13;
                    final Function2 function114 = function9;
                    c0691n2 = c0691n;
                    boolean z211 = z13;
                    AbstractC0498e.d(str, function1, pVarB6, z211, false, bD6, wVar6, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y14, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(Function2 function115, InterfaceC0683j interfaceC0683j2, int i312) {
                            Function2 function116;
                            int i313;
                            if ((i312 & 6) == 0) {
                                function116 = function115;
                                i313 = i312 | (((C0691n) interfaceC0683j2).h(function116) ? 4 : 2);
                            } else {
                                function116 = function115;
                                i313 = i312;
                            }
                            if ((i313 & 19) == 18) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            C0629s3 c0629s3 = C0629s3.f10489a;
                            int i314 = i313;
                            String str9 = str8;
                            boolean z212 = z210;
                            androidx.compose.foundation.interaction.m mVar14 = mVar3;
                            Function2 function117 = function7;
                            final Function2 function118 = function113;
                            androidx.compose.runtime.internal.a aVarB = function118 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i315) {
                                    if ((i315 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                    Function2 function119 = function118;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i316 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function20 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i316))) {
                                        androidx.appcompat.widget.d1.v(i316, c0691n6, i316, function20);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function119, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null;
                            final Function2 function119 = function114;
                            c0629s3.b(str9, function116, z212, true, androidx.compose.ui.text.input.F.f12295a, mVar14, false, null, function117, aVarB, function119 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i315) {
                                    if ((i315 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                    Function2 function20 = function119;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i316 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function21 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i316))) {
                                        androidx.appcompat.widget.d1.v(i316, c0691n6, i316, function21);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r10, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i314 << 3) & 112) | 27648, 113246208, 14528);
                        }
                    }), c0691n2, i310 | 102236160 | (i311 & 112) | ((i311 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                    z18 = z211;
                    c0624r4 = c0624r10;
                    function10 = function7;
                    function11 = function113;
                    function12 = function114;
                    mVar4 = mVar3;
                    pVar5 = pVar11;
                }
                c0699r0S = c0691n2.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i312) {
                            AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                        }
                    };
                }
            }
            i26 |= 48;
            if ((i12 & 306783379) != 306783378) {
                c0691n3.P();
                i29 = i3 & 1;
                t3 = C0681i.f10754a;
                if (i29 != 0) {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar14 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar14;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar15 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar15;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                }
                c0691n3.r();
                c0691n3.U(462567538);
                objJ2 = c0691n3.J();
                if (objJ2 == t3) {
                    objJ2 = new androidx.compose.ui.focus.p();
                    c0691n3.d0(objJ2);
                }
                pVar4 = (androidx.compose.ui.focus.p) objJ2;
                final Function2 function115 = function8;
                c0691n3.q(false);
                strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                mVar3 = mVar2;
                c0691n3.U(462567758);
                androidx.compose.runtime.H h16 = z3.f10598a;
                jB = ((androidx.compose.ui.text.B) c0691n3.k(h16)).b();
                if (jB != C0737u.f11263f) {
                    z13 = z12;
                    j2 = jB;
                    c0691n = c0691n3;
                } else {
                    boolean z115 = z12;
                    z13 = z115;
                    c0691n = c0691n3;
                    j2 = ((C0737u) c0624r3C.e(z115, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                }
                c0691n.q(false);
                androidx.compose.ui.p pVar12 = pVar3;
                androidx.compose.ui.p pVarJ7 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                c0691n.U(462568122);
                if ((57344 & i12) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objJ3 = c0691n.J();
                if (z14) {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarU7 = AbstractC0716a.u(pVarJ7, (Function1) objJ3);
                c0691n.U(462568188);
                boolean zF8 = c0691n.f(strL);
                if ((i12 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zF = z15 | zF8 | c0691n.f(strL2);
                objJ4 = c0691n.J();
                if (zF) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str9 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str9);
                            }
                            final androidx.compose.ui.focus.p pVar13 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar13.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str9 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str9);
                            }
                            final androidx.compose.ui.focus.p pVar13 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar13.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB7 = androidx.compose.ui.semantics.n.b(pVarU7, false, (Function1) objJ4);
                androidx.compose.ui.text.B bD7 = ((androidx.compose.ui.text.B) c0691n.k(h16)).d(new androidx.compose.ui.text.B(j2, 16777214));
                androidx.compose.ui.graphics.Y y15 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                androidx.compose.foundation.text.w wVar7 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                c0691n.U(462568831);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                int i312 = i12 & 14;
                z17 = z16 | (i312 == 4);
                objJ5 = c0691n.J();
                if (z17) {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                int i313 = i12;
                final String str9 = str2;
                final C0624r3 c0624r11 = c0624r3C;
                final boolean z212 = z13;
                final Function2 function116 = function9;
                c0691n2 = c0691n;
                boolean z213 = z13;
                AbstractC0498e.d(str, function1, pVarB7, z213, false, bD7, wVar7, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y15, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(Function2 function117, InterfaceC0683j interfaceC0683j2, int i314) {
                        Function2 function118;
                        int i315;
                        if ((i314 & 6) == 0) {
                            function118 = function117;
                            i315 = i314 | (((C0691n) interfaceC0683j2).h(function118) ? 4 : 2);
                        } else {
                            function118 = function117;
                            i315 = i314;
                        }
                        if ((i315 & 19) == 18) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        C0629s3 c0629s3 = C0629s3.f10489a;
                        int i316 = i315;
                        String str10 = str9;
                        boolean z214 = z212;
                        androidx.compose.foundation.interaction.m mVar16 = mVar3;
                        Function2 function119 = function7;
                        final Function2 function1110 = function115;
                        androidx.compose.runtime.internal.a aVarB = function1110 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i317) {
                                if ((i317 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                Function2 function1111 = function1110;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i318 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function20 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i318))) {
                                    androidx.appcompat.widget.d1.v(i318, c0691n6, i318, function20);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function1111, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null;
                        final Function2 function1111 = function116;
                        c0629s3.b(str10, function118, z214, true, androidx.compose.ui.text.input.F.f12295a, mVar16, false, null, function119, aVarB, function1111 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i317) {
                                if ((i317 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                Function2 function20 = function1111;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i318 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function21 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i318))) {
                                    androidx.appcompat.widget.d1.v(i318, c0691n6, i318, function21);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r11, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i316 << 3) & 112) | 27648, 113246208, 14528);
                    }
                }), c0691n2, i312 | 102236160 | (i313 & 112) | ((i313 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                z18 = z213;
                c0624r4 = c0624r11;
                function10 = function7;
                function11 = function115;
                function12 = function116;
                mVar4 = mVar3;
                pVar5 = pVar12;
            } else {
                c0691n3.P();
                i29 = i3 & 1;
                t3 = C0681i.f10754a;
                if (i29 != 0) {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar16 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar16;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar17 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar17;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                }
                c0691n3.r();
                c0691n3.U(462567538);
                objJ2 = c0691n3.J();
                if (objJ2 == t3) {
                    objJ2 = new androidx.compose.ui.focus.p();
                    c0691n3.d0(objJ2);
                }
                pVar4 = (androidx.compose.ui.focus.p) objJ2;
                final Function2 function117 = function8;
                c0691n3.q(false);
                strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                mVar3 = mVar2;
                c0691n3.U(462567758);
                androidx.compose.runtime.H h17 = z3.f10598a;
                jB = ((androidx.compose.ui.text.B) c0691n3.k(h17)).b();
                if (jB != C0737u.f11263f) {
                    z13 = z12;
                    j2 = jB;
                    c0691n = c0691n3;
                } else {
                    boolean z116 = z12;
                    z13 = z116;
                    c0691n = c0691n3;
                    j2 = ((C0737u) c0624r3C.e(z116, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                }
                c0691n.q(false);
                androidx.compose.ui.p pVar13 = pVar3;
                androidx.compose.ui.p pVarJ8 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                c0691n.U(462568122);
                if ((57344 & i12) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objJ3 = c0691n.J();
                if (z14) {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarU8 = AbstractC0716a.u(pVarJ8, (Function1) objJ3);
                c0691n.U(462568188);
                boolean zF9 = c0691n.f(strL);
                if ((i12 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zF = z15 | zF9 | c0691n.f(strL2);
                objJ4 = c0691n.J();
                if (zF) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str10 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str10);
                            }
                            final androidx.compose.ui.focus.p pVar14 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar14.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str10 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str10);
                            }
                            final androidx.compose.ui.focus.p pVar14 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar14.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB8 = androidx.compose.ui.semantics.n.b(pVarU8, false, (Function1) objJ4);
                androidx.compose.ui.text.B bD8 = ((androidx.compose.ui.text.B) c0691n.k(h17)).d(new androidx.compose.ui.text.B(j2, 16777214));
                androidx.compose.ui.graphics.Y y16 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                androidx.compose.foundation.text.w wVar8 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                c0691n.U(462568831);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                int i314 = i12 & 14;
                z17 = z16 | (i314 == 4);
                objJ5 = c0691n.J();
                if (z17) {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                int i315 = i12;
                final String str10 = str2;
                final C0624r3 c0624r12 = c0624r3C;
                final boolean z214 = z13;
                final Function2 function118 = function9;
                c0691n2 = c0691n;
                boolean z215 = z13;
                AbstractC0498e.d(str, function1, pVarB8, z215, false, bD8, wVar8, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y16, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(Function2 function119, InterfaceC0683j interfaceC0683j2, int i316) {
                        Function2 function1110;
                        int i317;
                        if ((i316 & 6) == 0) {
                            function1110 = function119;
                            i317 = i316 | (((C0691n) interfaceC0683j2).h(function1110) ? 4 : 2);
                        } else {
                            function1110 = function119;
                            i317 = i316;
                        }
                        if ((i317 & 19) == 18) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        C0629s3 c0629s3 = C0629s3.f10489a;
                        int i318 = i317;
                        String str11 = str10;
                        boolean z216 = z214;
                        androidx.compose.foundation.interaction.m mVar18 = mVar3;
                        Function2 function1111 = function7;
                        final Function2 function1112 = function117;
                        androidx.compose.runtime.internal.a aVarB = function1112 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i319) {
                                if ((i319 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                Function2 function1113 = function1112;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i3110 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function20 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3110))) {
                                    androidx.appcompat.widget.d1.v(i3110, c0691n6, i3110, function20);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function1113, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null;
                        final Function2 function1113 = function118;
                        c0629s3.b(str11, function1110, z216, true, androidx.compose.ui.text.input.F.f12295a, mVar18, false, null, function1111, aVarB, function1113 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i319) {
                                if ((i319 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                Function2 function20 = function1113;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i3110 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function21 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3110))) {
                                    androidx.appcompat.widget.d1.v(i3110, c0691n6, i3110, function21);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r12, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i318 << 3) & 112) | 27648, 113246208, 14528);
                    }
                }), c0691n2, i314 | 102236160 | (i315 & 112) | ((i315 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                z18 = z215;
                c0624r4 = c0624r12;
                function10 = function7;
                function11 = function117;
                function12 = function118;
                mVar4 = mVar3;
                pVar5 = pVar13;
            }
            c0699r0S = c0691n2.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i316) {
                        AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                    }
                };
            }
        }
        i12 |= 48;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i3 & 384) == 0) {
            if (c0691n3.h(function2)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (c0691n3.g(z10)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (c0691n3.h(function3)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i12 |= i15;
        }
        i16 = i11 & 32;
        if (i16 != 0) {
            i12 |= 196608;
            pVar2 = pVar;
        } else {
            pVar2 = pVar;
            if ((i3 & 196608) == 0) {
                if (c0691n3.f(pVar2)) {
                    i17 = 131072;
                } else {
                    i17 = DataUtil.SIZE_64K;
                }
                i12 |= i17;
            }
        }
        i18 = i11 & 64;
        if (i18 != 0) {
            i12 |= 1572864;
            z12 = z11;
        } else {
            z12 = z11;
            if ((i3 & 1572864) == 0) {
                if (c0691n3.g(z12)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i12 |= i19;
            }
        }
        i20 = i11 & 128;
        if (i20 != 0) {
            i12 |= 12582912;
            function7 = function4;
        } else {
            function7 = function4;
            if ((i3 & 12582912) == 0) {
                if (c0691n3.h(function7)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i12 |= i21;
            }
        }
        i22 = i11 & 256;
        if (i22 != 0) {
            i12 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (c0691n3.h(function5)) {
                i23 = 67108864;
            } else {
                i23 = 33554432;
            }
            i12 |= i23;
        }
        i24 = i11 & 512;
        if (i24 != 0) {
            if ((i3 & 805306368) == 0) {
                if (c0691n3.h(function6)) {
                    i25 = 536870912;
                } else {
                    i25 = ClientDefaults.MAX_MSG_SIZE;
                }
                i12 |= i25;
            }
            if ((i10 & 6) == 0) {
                i26 = i10 | (((i11 & 1024) == 0 || !c0691n3.f(c0624r3)) ? 2 : 4);
            } else {
                i26 = i10;
            }
            i27 = i11 & 2048;
            if (i27 != 0) {
                if ((i10 & 48) == 0) {
                    if (c0691n3.f(mVar)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i26 |= i28;
                }
                if ((i12 & 306783379) != 306783378) {
                    c0691n3.P();
                    i29 = i3 & 1;
                    t3 = C0681i.f10754a;
                    if (i29 != 0) {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar18 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar18;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar19 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar19;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    }
                    c0691n3.r();
                    c0691n3.U(462567538);
                    objJ2 = c0691n3.J();
                    if (objJ2 == t3) {
                        objJ2 = new androidx.compose.ui.focus.p();
                        c0691n3.d0(objJ2);
                    }
                    pVar4 = (androidx.compose.ui.focus.p) objJ2;
                    final Function2 function119 = function8;
                    c0691n3.q(false);
                    strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                    strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                    mVar3 = mVar2;
                    c0691n3.U(462567758);
                    androidx.compose.runtime.H h18 = z3.f10598a;
                    jB = ((androidx.compose.ui.text.B) c0691n3.k(h18)).b();
                    if (jB != C0737u.f11263f) {
                        z13 = z12;
                        j2 = jB;
                        c0691n = c0691n3;
                    } else {
                        boolean z117 = z12;
                        z13 = z117;
                        c0691n = c0691n3;
                        j2 = ((C0737u) c0624r3C.e(z117, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVar14 = pVar3;
                    androidx.compose.ui.p pVarJ9 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                    c0691n.U(462568122);
                    if ((57344 & i12) == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objJ3 = c0691n.J();
                    if (z14) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarU9 = AbstractC0716a.u(pVarJ9, (Function1) objJ3);
                    c0691n.U(462568188);
                    boolean zF10 = c0691n.f(strL);
                    if ((i12 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zF = z15 | zF10 | c0691n.f(strL2);
                    objJ4 = c0691n.J();
                    if (zF) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str11 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str11);
                                }
                                final androidx.compose.ui.focus.p pVar15 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar15.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str11 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str11);
                                }
                                final androidx.compose.ui.focus.p pVar15 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar15.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB9 = androidx.compose.ui.semantics.n.b(pVarU9, false, (Function1) objJ4);
                    androidx.compose.ui.text.B bD9 = ((androidx.compose.ui.text.B) c0691n.k(h18)).d(new androidx.compose.ui.text.B(j2, 16777214));
                    androidx.compose.ui.graphics.Y y17 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                    androidx.compose.foundation.text.w wVar9 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                    c0691n.U(462568831);
                    if ((i12 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    int i316 = i12 & 14;
                    z17 = z16 | (i316 == 4);
                    objJ5 = c0691n.J();
                    if (z17) {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    int i317 = i12;
                    final String str11 = str2;
                    final C0624r3 c0624r13 = c0624r3C;
                    final boolean z216 = z13;
                    final Function2 function1110 = function9;
                    c0691n2 = c0691n;
                    boolean z217 = z13;
                    AbstractC0498e.d(str, function1, pVarB9, z217, false, bD9, wVar9, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y17, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(Function2 function1111, InterfaceC0683j interfaceC0683j2, int i318) {
                            Function2 function1112;
                            int i319;
                            if ((i318 & 6) == 0) {
                                function1112 = function1111;
                                i319 = i318 | (((C0691n) interfaceC0683j2).h(function1112) ? 4 : 2);
                            } else {
                                function1112 = function1111;
                                i319 = i318;
                            }
                            if ((i319 & 19) == 18) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            C0629s3 c0629s3 = C0629s3.f10489a;
                            int i3110 = i319;
                            String str12 = str11;
                            boolean z218 = z216;
                            androidx.compose.foundation.interaction.m mVar110 = mVar3;
                            Function2 function1113 = function7;
                            final Function2 function1114 = function119;
                            androidx.compose.runtime.internal.a aVarB = function1114 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i3111) {
                                    if ((i3111 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                    Function2 function1115 = function1114;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i3112 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function20 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3112))) {
                                        androidx.appcompat.widget.d1.v(i3112, c0691n6, i3112, function20);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function1115, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null;
                            final Function2 function1115 = function1110;
                            c0629s3.b(str12, function1112, z218, true, androidx.compose.ui.text.input.F.f12295a, mVar110, false, null, function1113, aVarB, function1115 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i3111) {
                                    if ((i3111 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                    Function2 function20 = function1115;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i3112 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function21 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3112))) {
                                        androidx.appcompat.widget.d1.v(i3112, c0691n6, i3112, function21);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r13, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i3110 << 3) & 112) | 27648, 113246208, 14528);
                        }
                    }), c0691n2, i316 | 102236160 | (i317 & 112) | ((i317 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                    z18 = z217;
                    c0624r4 = c0624r13;
                    function10 = function7;
                    function11 = function119;
                    function12 = function1110;
                    mVar4 = mVar3;
                    pVar5 = pVar14;
                } else {
                    c0691n3.P();
                    i29 = i3 & 1;
                    t3 = C0681i.f10754a;
                    if (i29 != 0) {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar110 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar110;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        }
                        if (i18 != 0) {
                            z12 = true;
                        }
                        if (i20 != 0) {
                            function7 = null;
                        }
                        if (i22 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i24 != 0) {
                            function9 = null;
                        } else {
                            function9 = function6;
                        }
                        if ((i11 & 1024) != 0) {
                            c0624r3C = AbstractC0642v2.c(c0691n3);
                            i26 &= -15;
                        } else {
                            c0624r3C = c0624r3;
                        }
                        if (i27 != 0) {
                            c0691n3.U(462567468);
                            objJ = c0691n3.J();
                            if (objJ == t3) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n3);
                            }
                            androidx.compose.foundation.interaction.m mVar111 = (androidx.compose.foundation.interaction.m) objJ;
                            c0691n3.q(false);
                            pVar3 = pVar2;
                            mVar2 = mVar111;
                        } else {
                            pVar3 = pVar2;
                            mVar2 = mVar;
                        }
                    }
                    c0691n3.r();
                    c0691n3.U(462567538);
                    objJ2 = c0691n3.J();
                    if (objJ2 == t3) {
                        objJ2 = new androidx.compose.ui.focus.p();
                        c0691n3.d0(objJ2);
                    }
                    pVar4 = (androidx.compose.ui.focus.p) objJ2;
                    final Function2 function1111 = function8;
                    c0691n3.q(false);
                    strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                    strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                    mVar3 = mVar2;
                    c0691n3.U(462567758);
                    androidx.compose.runtime.H h19 = z3.f10598a;
                    jB = ((androidx.compose.ui.text.B) c0691n3.k(h19)).b();
                    if (jB != C0737u.f11263f) {
                        z13 = z12;
                        j2 = jB;
                        c0691n = c0691n3;
                    } else {
                        boolean z118 = z12;
                        z13 = z118;
                        c0691n = c0691n3;
                        j2 = ((C0737u) c0624r3C.e(z118, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVar15 = pVar3;
                    androidx.compose.ui.p pVarJ10 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                    c0691n.U(462568122);
                    if ((57344 & i12) == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objJ3 = c0691n.J();
                    if (z14) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    } else {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.focus.t) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.focus.t tVar) {
                                if (tVar.isFocused()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }
                        };
                        c0691n.d0(objJ3);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarU10 = AbstractC0716a.u(pVarJ10, (Function1) objJ3);
                    c0691n.U(462568188);
                    boolean zF11 = c0691n.f(strL);
                    if ((i12 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zF = z15 | zF11 | c0691n.f(strL2);
                    objJ4 = c0691n.J();
                    if (zF) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str12 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str12);
                                }
                                final androidx.compose.ui.focus.p pVar16 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar16.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, strL);
                                if (z10) {
                                    String str12 = strL2;
                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                    uVar.a(vVar, str12);
                                }
                                final androidx.compose.ui.focus.p pVar16 = pVar4;
                                androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        pVar16.a();
                                        return Boolean.TRUE;
                                    }
                                });
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB10 = androidx.compose.ui.semantics.n.b(pVarU10, false, (Function1) objJ4);
                    androidx.compose.ui.text.B bD10 = ((androidx.compose.ui.text.B) c0691n.k(h19)).d(new androidx.compose.ui.text.B(j2, 16777214));
                    androidx.compose.ui.graphics.Y y18 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                    androidx.compose.foundation.text.w wVar10 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                    c0691n.U(462568831);
                    if ((i12 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    int i318 = i12 & 14;
                    z17 = z16 | (i318 == 4);
                    objJ5 = c0691n.J();
                    if (z17) {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        str2 = str;
                        objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                function2.invoke(str2);
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    int i319 = i12;
                    final String str12 = str2;
                    final C0624r3 c0624r14 = c0624r3C;
                    final boolean z218 = z13;
                    final Function2 function1112 = function9;
                    c0691n2 = c0691n;
                    boolean z219 = z13;
                    AbstractC0498e.d(str, function1, pVarB10, z219, false, bD10, wVar10, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y18, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(Function2 function1113, InterfaceC0683j interfaceC0683j2, int i3110) {
                            Function2 function1114;
                            int i3111;
                            if ((i3110 & 6) == 0) {
                                function1114 = function1113;
                                i3111 = i3110 | (((C0691n) interfaceC0683j2).h(function1114) ? 4 : 2);
                            } else {
                                function1114 = function1113;
                                i3111 = i3110;
                            }
                            if ((i3111 & 19) == 18) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            C0629s3 c0629s3 = C0629s3.f10489a;
                            int i3112 = i3111;
                            String str13 = str12;
                            boolean z2110 = z218;
                            androidx.compose.foundation.interaction.m mVar112 = mVar3;
                            Function2 function1115 = function7;
                            final Function2 function1116 = function1111;
                            androidx.compose.runtime.internal.a aVarB = function1116 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i3113) {
                                    if ((i3113 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                    Function2 function1117 = function1116;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i3114 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function20 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3114))) {
                                        androidx.appcompat.widget.d1.v(i3114, c0691n6, i3114, function20);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function1117, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null;
                            final Function2 function1117 = function1112;
                            c0629s3.b(str13, function1114, z2110, true, androidx.compose.ui.text.input.F.f12295a, mVar112, false, null, function1115, aVarB, function1117 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i3113) {
                                    if ((i3113 & 3) == 2) {
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        if (c0691n5.z()) {
                                            c0691n5.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                    Function2 function20 = function1117;
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    c0691n6.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                    c0691n6.U(-1323940314);
                                    int i3114 = c0691n6.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                    c0691n6.X();
                                    if (c0691n6.f10797O) {
                                        c0691n6.l(aVar);
                                    } else {
                                        c0691n6.g0();
                                    }
                                    C0663c.R(c0691n6, hC, C0775g.f11722f);
                                    C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function21 = C0775g.f11723g;
                                    if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3114))) {
                                        androidx.appcompat.widget.d1.v(i3114, c0691n6, i3114, function21);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                    c0691n6.q(false);
                                    c0691n6.q(false);
                                }
                            }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r14, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i3112 << 3) & 112) | 27648, 113246208, 14528);
                        }
                    }), c0691n2, i318 | 102236160 | (i319 & 112) | ((i319 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                    z18 = z219;
                    c0624r4 = c0624r14;
                    function10 = function7;
                    function11 = function1111;
                    function12 = function1112;
                    mVar4 = mVar3;
                    pVar5 = pVar15;
                }
                c0699r0S = c0691n2.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i3110) {
                            AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                        }
                    };
                }
            }
            i26 |= 48;
            if ((i12 & 306783379) != 306783378) {
                c0691n3.P();
                i29 = i3 & 1;
                t3 = C0681i.f10754a;
                if (i29 != 0) {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar112 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar112;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar113 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar113;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                }
                c0691n3.r();
                c0691n3.U(462567538);
                objJ2 = c0691n3.J();
                if (objJ2 == t3) {
                    objJ2 = new androidx.compose.ui.focus.p();
                    c0691n3.d0(objJ2);
                }
                pVar4 = (androidx.compose.ui.focus.p) objJ2;
                final Function2 function1113 = function8;
                c0691n3.q(false);
                strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                mVar3 = mVar2;
                c0691n3.U(462567758);
                androidx.compose.runtime.H h110 = z3.f10598a;
                jB = ((androidx.compose.ui.text.B) c0691n3.k(h110)).b();
                if (jB != C0737u.f11263f) {
                    z13 = z12;
                    j2 = jB;
                    c0691n = c0691n3;
                } else {
                    boolean z119 = z12;
                    z13 = z119;
                    c0691n = c0691n3;
                    j2 = ((C0737u) c0624r3C.e(z119, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                }
                c0691n.q(false);
                androidx.compose.ui.p pVar16 = pVar3;
                androidx.compose.ui.p pVarJ11 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                c0691n.U(462568122);
                if ((57344 & i12) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objJ3 = c0691n.J();
                if (z14) {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarU11 = AbstractC0716a.u(pVarJ11, (Function1) objJ3);
                c0691n.U(462568188);
                boolean zF12 = c0691n.f(strL);
                if ((i12 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zF = z15 | zF12 | c0691n.f(strL2);
                objJ4 = c0691n.J();
                if (zF) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str13 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str13);
                            }
                            final androidx.compose.ui.focus.p pVar17 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar17.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str13 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str13);
                            }
                            final androidx.compose.ui.focus.p pVar17 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar17.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB11 = androidx.compose.ui.semantics.n.b(pVarU11, false, (Function1) objJ4);
                androidx.compose.ui.text.B bD11 = ((androidx.compose.ui.text.B) c0691n.k(h110)).d(new androidx.compose.ui.text.B(j2, 16777214));
                androidx.compose.ui.graphics.Y y19 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                androidx.compose.foundation.text.w wVar11 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                c0691n.U(462568831);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                int i3110 = i12 & 14;
                z17 = z16 | (i3110 == 4);
                objJ5 = c0691n.J();
                if (z17) {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                int i3111 = i12;
                final String str13 = str2;
                final C0624r3 c0624r15 = c0624r3C;
                final boolean z2110 = z13;
                final Function2 function1114 = function9;
                c0691n2 = c0691n;
                boolean z2111 = z13;
                AbstractC0498e.d(str, function1, pVarB11, z2111, false, bD11, wVar11, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y19, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(Function2 function1115, InterfaceC0683j interfaceC0683j2, int i3112) {
                        Function2 function1116;
                        int i3113;
                        if ((i3112 & 6) == 0) {
                            function1116 = function1115;
                            i3113 = i3112 | (((C0691n) interfaceC0683j2).h(function1116) ? 4 : 2);
                        } else {
                            function1116 = function1115;
                            i3113 = i3112;
                        }
                        if ((i3113 & 19) == 18) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        C0629s3 c0629s3 = C0629s3.f10489a;
                        int i3114 = i3113;
                        String str14 = str13;
                        boolean z2112 = z2110;
                        androidx.compose.foundation.interaction.m mVar114 = mVar3;
                        Function2 function1117 = function7;
                        final Function2 function1118 = function1113;
                        androidx.compose.runtime.internal.a aVarB = function1118 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i3115) {
                                if ((i3115 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                Function2 function1119 = function1118;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i3116 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function20 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3116))) {
                                    androidx.appcompat.widget.d1.v(i3116, c0691n6, i3116, function20);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function1119, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null;
                        final Function2 function1119 = function1114;
                        c0629s3.b(str14, function1116, z2112, true, androidx.compose.ui.text.input.F.f12295a, mVar114, false, null, function1117, aVarB, function1119 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i3115) {
                                if ((i3115 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                Function2 function20 = function1119;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i3116 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function21 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3116))) {
                                    androidx.appcompat.widget.d1.v(i3116, c0691n6, i3116, function21);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r15, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i3114 << 3) & 112) | 27648, 113246208, 14528);
                    }
                }), c0691n2, i3110 | 102236160 | (i3111 & 112) | ((i3111 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                z18 = z2111;
                c0624r4 = c0624r15;
                function10 = function7;
                function11 = function1113;
                function12 = function1114;
                mVar4 = mVar3;
                pVar5 = pVar16;
            } else {
                c0691n3.P();
                i29 = i3 & 1;
                t3 = C0681i.f10754a;
                if (i29 != 0) {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar114 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar114;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar115 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar115;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                }
                c0691n3.r();
                c0691n3.U(462567538);
                objJ2 = c0691n3.J();
                if (objJ2 == t3) {
                    objJ2 = new androidx.compose.ui.focus.p();
                    c0691n3.d0(objJ2);
                }
                pVar4 = (androidx.compose.ui.focus.p) objJ2;
                final Function2 function1115 = function8;
                c0691n3.q(false);
                strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                mVar3 = mVar2;
                c0691n3.U(462567758);
                androidx.compose.runtime.H h111 = z3.f10598a;
                jB = ((androidx.compose.ui.text.B) c0691n3.k(h111)).b();
                if (jB != C0737u.f11263f) {
                    z13 = z12;
                    j2 = jB;
                    c0691n = c0691n3;
                } else {
                    boolean z1110 = z12;
                    z13 = z1110;
                    c0691n = c0691n3;
                    j2 = ((C0737u) c0624r3C.e(z1110, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                }
                c0691n.q(false);
                androidx.compose.ui.p pVar17 = pVar3;
                androidx.compose.ui.p pVarJ12 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                c0691n.U(462568122);
                if ((57344 & i12) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objJ3 = c0691n.J();
                if (z14) {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarU12 = AbstractC0716a.u(pVarJ12, (Function1) objJ3);
                c0691n.U(462568188);
                boolean zF13 = c0691n.f(strL);
                if ((i12 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zF = z15 | zF13 | c0691n.f(strL2);
                objJ4 = c0691n.J();
                if (zF) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str14 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str14);
                            }
                            final androidx.compose.ui.focus.p pVar18 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar18.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str14 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str14);
                            }
                            final androidx.compose.ui.focus.p pVar18 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar18.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB12 = androidx.compose.ui.semantics.n.b(pVarU12, false, (Function1) objJ4);
                androidx.compose.ui.text.B bD12 = ((androidx.compose.ui.text.B) c0691n.k(h111)).d(new androidx.compose.ui.text.B(j2, 16777214));
                androidx.compose.ui.graphics.Y y110 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                androidx.compose.foundation.text.w wVar12 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                c0691n.U(462568831);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                int i3112 = i12 & 14;
                z17 = z16 | (i3112 == 4);
                objJ5 = c0691n.J();
                if (z17) {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                int i3113 = i12;
                final String str14 = str2;
                final C0624r3 c0624r16 = c0624r3C;
                final boolean z2112 = z13;
                final Function2 function1116 = function9;
                c0691n2 = c0691n;
                boolean z2113 = z13;
                AbstractC0498e.d(str, function1, pVarB12, z2113, false, bD12, wVar12, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y110, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(Function2 function1117, InterfaceC0683j interfaceC0683j2, int i3114) {
                        Function2 function1118;
                        int i3115;
                        if ((i3114 & 6) == 0) {
                            function1118 = function1117;
                            i3115 = i3114 | (((C0691n) interfaceC0683j2).h(function1118) ? 4 : 2);
                        } else {
                            function1118 = function1117;
                            i3115 = i3114;
                        }
                        if ((i3115 & 19) == 18) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        C0629s3 c0629s3 = C0629s3.f10489a;
                        int i3116 = i3115;
                        String str15 = str14;
                        boolean z2114 = z2112;
                        androidx.compose.foundation.interaction.m mVar116 = mVar3;
                        Function2 function1119 = function7;
                        final Function2 function11110 = function1115;
                        androidx.compose.runtime.internal.a aVarB = function11110 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i3117) {
                                if ((i3117 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                Function2 function11111 = function11110;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i3118 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function20 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3118))) {
                                    androidx.appcompat.widget.d1.v(i3118, c0691n6, i3118, function20);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function11111, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null;
                        final Function2 function11111 = function1116;
                        c0629s3.b(str15, function1118, z2114, true, androidx.compose.ui.text.input.F.f12295a, mVar116, false, null, function1119, aVarB, function11111 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i3117) {
                                if ((i3117 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                Function2 function20 = function11111;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i3118 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function21 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i3118))) {
                                    androidx.appcompat.widget.d1.v(i3118, c0691n6, i3118, function21);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r16, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i3116 << 3) & 112) | 27648, 113246208, 14528);
                    }
                }), c0691n2, i3112 | 102236160 | (i3113 & 112) | ((i3113 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                z18 = z2113;
                c0624r4 = c0624r16;
                function10 = function7;
                function11 = function1115;
                function12 = function1116;
                mVar4 = mVar3;
                pVar5 = pVar17;
            }
            c0699r0S = c0691n2.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i3114) {
                        AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                    }
                };
            }
        }
        i12 |= 805306368;
        if ((i10 & 6) == 0) {
            i26 = i10 | (((i11 & 1024) == 0 || !c0691n3.f(c0624r3)) ? 2 : 4);
        } else {
            i26 = i10;
        }
        i27 = i11 & 2048;
        if (i27 != 0) {
            if ((i10 & 48) == 0) {
                if (c0691n3.f(mVar)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i26 |= i28;
            }
            if ((i12 & 306783379) != 306783378) {
                c0691n3.P();
                i29 = i3 & 1;
                t3 = C0681i.f10754a;
                if (i29 != 0) {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar116 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar116;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar117 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar117;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                }
                c0691n3.r();
                c0691n3.U(462567538);
                objJ2 = c0691n3.J();
                if (objJ2 == t3) {
                    objJ2 = new androidx.compose.ui.focus.p();
                    c0691n3.d0(objJ2);
                }
                pVar4 = (androidx.compose.ui.focus.p) objJ2;
                final Function2 function1117 = function8;
                c0691n3.q(false);
                strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                mVar3 = mVar2;
                c0691n3.U(462567758);
                androidx.compose.runtime.H h112 = z3.f10598a;
                jB = ((androidx.compose.ui.text.B) c0691n3.k(h112)).b();
                if (jB != C0737u.f11263f) {
                    z13 = z12;
                    j2 = jB;
                    c0691n = c0691n3;
                } else {
                    boolean z1111 = z12;
                    z13 = z1111;
                    c0691n = c0691n3;
                    j2 = ((C0737u) c0624r3C.e(z1111, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                }
                c0691n.q(false);
                androidx.compose.ui.p pVar18 = pVar3;
                androidx.compose.ui.p pVarJ13 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                c0691n.U(462568122);
                if ((57344 & i12) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objJ3 = c0691n.J();
                if (z14) {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarU13 = AbstractC0716a.u(pVarJ13, (Function1) objJ3);
                c0691n.U(462568188);
                boolean zF14 = c0691n.f(strL);
                if ((i12 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zF = z15 | zF14 | c0691n.f(strL2);
                objJ4 = c0691n.J();
                if (zF) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str15 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str15);
                            }
                            final androidx.compose.ui.focus.p pVar19 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar19.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str15 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str15);
                            }
                            final androidx.compose.ui.focus.p pVar19 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar19.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB13 = androidx.compose.ui.semantics.n.b(pVarU13, false, (Function1) objJ4);
                androidx.compose.ui.text.B bD13 = ((androidx.compose.ui.text.B) c0691n.k(h112)).d(new androidx.compose.ui.text.B(j2, 16777214));
                androidx.compose.ui.graphics.Y y111 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                androidx.compose.foundation.text.w wVar13 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                c0691n.U(462568831);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                int i3114 = i12 & 14;
                z17 = z16 | (i3114 == 4);
                objJ5 = c0691n.J();
                if (z17) {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                int i3115 = i12;
                final String str15 = str2;
                final C0624r3 c0624r17 = c0624r3C;
                final boolean z2114 = z13;
                final Function2 function1118 = function9;
                c0691n2 = c0691n;
                boolean z2115 = z13;
                AbstractC0498e.d(str, function1, pVarB13, z2115, false, bD13, wVar13, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y111, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(Function2 function1119, InterfaceC0683j interfaceC0683j2, int i3116) {
                        Function2 function11110;
                        int i3117;
                        if ((i3116 & 6) == 0) {
                            function11110 = function1119;
                            i3117 = i3116 | (((C0691n) interfaceC0683j2).h(function11110) ? 4 : 2);
                        } else {
                            function11110 = function1119;
                            i3117 = i3116;
                        }
                        if ((i3117 & 19) == 18) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        C0629s3 c0629s3 = C0629s3.f10489a;
                        int i3118 = i3117;
                        String str16 = str15;
                        boolean z2116 = z2114;
                        androidx.compose.foundation.interaction.m mVar118 = mVar3;
                        Function2 function11111 = function7;
                        final Function2 function11112 = function1117;
                        androidx.compose.runtime.internal.a aVarB = function11112 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i3119) {
                                if ((i3119 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                Function2 function11113 = function11112;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i31110 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function20 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31110))) {
                                    androidx.appcompat.widget.d1.v(i31110, c0691n6, i31110, function20);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function11113, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null;
                        final Function2 function11113 = function1118;
                        c0629s3.b(str16, function11110, z2116, true, androidx.compose.ui.text.input.F.f12295a, mVar118, false, null, function11111, aVarB, function11113 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i3119) {
                                if ((i3119 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                Function2 function20 = function11113;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i31110 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function21 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31110))) {
                                    androidx.appcompat.widget.d1.v(i31110, c0691n6, i31110, function21);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r17, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i3118 << 3) & 112) | 27648, 113246208, 14528);
                    }
                }), c0691n2, i3114 | 102236160 | (i3115 & 112) | ((i3115 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                z18 = z2115;
                c0624r4 = c0624r17;
                function10 = function7;
                function11 = function1117;
                function12 = function1118;
                mVar4 = mVar3;
                pVar5 = pVar18;
            } else {
                c0691n3.P();
                i29 = i3 & 1;
                t3 = C0681i.f10754a;
                if (i29 != 0) {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar118 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar118;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    }
                    if (i18 != 0) {
                        z12 = true;
                    }
                    if (i20 != 0) {
                        function7 = null;
                    }
                    if (i22 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i24 != 0) {
                        function9 = null;
                    } else {
                        function9 = function6;
                    }
                    if ((i11 & 1024) != 0) {
                        c0624r3C = AbstractC0642v2.c(c0691n3);
                        i26 &= -15;
                    } else {
                        c0624r3C = c0624r3;
                    }
                    if (i27 != 0) {
                        c0691n3.U(462567468);
                        objJ = c0691n3.J();
                        if (objJ == t3) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n3);
                        }
                        androidx.compose.foundation.interaction.m mVar119 = (androidx.compose.foundation.interaction.m) objJ;
                        c0691n3.q(false);
                        pVar3 = pVar2;
                        mVar2 = mVar119;
                    } else {
                        pVar3 = pVar2;
                        mVar2 = mVar;
                    }
                }
                c0691n3.r();
                c0691n3.U(462567538);
                objJ2 = c0691n3.J();
                if (objJ2 == t3) {
                    objJ2 = new androidx.compose.ui.focus.p();
                    c0691n3.d0(objJ2);
                }
                pVar4 = (androidx.compose.ui.focus.p) objJ2;
                final Function2 function1119 = function8;
                c0691n3.q(false);
                strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
                strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
                mVar3 = mVar2;
                c0691n3.U(462567758);
                androidx.compose.runtime.H h113 = z3.f10598a;
                jB = ((androidx.compose.ui.text.B) c0691n3.k(h113)).b();
                if (jB != C0737u.f11263f) {
                    z13 = z12;
                    j2 = jB;
                    c0691n = c0691n3;
                } else {
                    boolean z1112 = z12;
                    z13 = z1112;
                    c0691n = c0691n3;
                    j2 = ((C0737u) c0624r3C.e(z1112, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
                }
                c0691n.q(false);
                androidx.compose.ui.p pVar19 = pVar3;
                androidx.compose.ui.p pVarJ14 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
                c0691n.U(462568122);
                if ((57344 & i12) == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objJ3 = c0691n.J();
                if (z14) {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                } else {
                    objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (tVar.isFocused()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarU14 = AbstractC0716a.u(pVarJ14, (Function1) objJ3);
                c0691n.U(462568188);
                boolean zF15 = c0691n.f(strL);
                if ((i12 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zF = z15 | zF15 | c0691n.f(strL2);
                objJ4 = c0691n.J();
                if (zF) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str16 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str16);
                            }
                            final androidx.compose.ui.focus.p pVar110 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar110.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, strL);
                            if (z10) {
                                String str16 = strL2;
                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                                uVar.a(vVar, str16);
                            }
                            final androidx.compose.ui.focus.p pVar110 = pVar4;
                            androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    pVar110.a();
                                    return Boolean.TRUE;
                                }
                            });
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB14 = androidx.compose.ui.semantics.n.b(pVarU14, false, (Function1) objJ4);
                androidx.compose.ui.text.B bD14 = ((androidx.compose.ui.text.B) c0691n.k(h113)).d(new androidx.compose.ui.text.B(j2, 16777214));
                androidx.compose.ui.graphics.Y y112 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
                androidx.compose.foundation.text.w wVar14 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
                c0691n.U(462568831);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                int i3116 = i12 & 14;
                z17 = z16 | (i3116 == 4);
                objJ5 = c0691n.J();
                if (z17) {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    str2 = str;
                    objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.foundation.text.u) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.text.u uVar) {
                            function2.invoke(str2);
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                int i3117 = i12;
                final String str16 = str2;
                final C0624r3 c0624r18 = c0624r3C;
                final boolean z2116 = z13;
                final Function2 function11110 = function9;
                c0691n2 = c0691n;
                boolean z2117 = z13;
                AbstractC0498e.d(str, function1, pVarB14, z2117, false, bD14, wVar14, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y112, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(Function2 function11111, InterfaceC0683j interfaceC0683j2, int i3118) {
                        Function2 function11112;
                        int i3119;
                        if ((i3118 & 6) == 0) {
                            function11112 = function11111;
                            i3119 = i3118 | (((C0691n) interfaceC0683j2).h(function11112) ? 4 : 2);
                        } else {
                            function11112 = function11111;
                            i3119 = i3118;
                        }
                        if ((i3119 & 19) == 18) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        C0629s3 c0629s3 = C0629s3.f10489a;
                        int i31110 = i3119;
                        String str17 = str16;
                        boolean z2118 = z2116;
                        androidx.compose.foundation.interaction.m mVar1110 = mVar3;
                        Function2 function11113 = function7;
                        final Function2 function11114 = function1119;
                        androidx.compose.runtime.internal.a aVarB = function11114 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i31111) {
                                if ((i31111 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                                Function2 function11115 = function11114;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i31112 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function20 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31112))) {
                                    androidx.appcompat.widget.d1.v(i31112, c0691n6, i31112, function20);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function11115, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null;
                        final Function2 function11115 = function11110;
                        c0629s3.b(str17, function11112, z2118, true, androidx.compose.ui.text.input.F.f12295a, mVar1110, false, null, function11113, aVarB, function11115 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i31111) {
                                if ((i31111 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                                Function2 function20 = function11115;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i31112 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function21 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31112))) {
                                    androidx.appcompat.widget.d1.v(i31112, c0691n6, i31112, function21);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r18, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i31110 << 3) & 112) | 27648, 113246208, 14528);
                    }
                }), c0691n2, i3116 | 102236160 | (i3117 & 112) | ((i3117 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
                z18 = z2117;
                c0624r4 = c0624r18;
                function10 = function7;
                function11 = function1119;
                function12 = function11110;
                mVar4 = mVar3;
                pVar5 = pVar19;
            }
            c0699r0S = c0691n2.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i3118) {
                        AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                    }
                };
            }
        }
        i26 |= 48;
        if ((i12 & 306783379) != 306783378) {
            c0691n3.P();
            i29 = i3 & 1;
            t3 = C0681i.f10754a;
            if (i29 != 0) {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i18 != 0) {
                    z12 = true;
                }
                if (i20 != 0) {
                    function7 = null;
                }
                if (i22 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i24 != 0) {
                    function9 = null;
                } else {
                    function9 = function6;
                }
                if ((i11 & 1024) != 0) {
                    c0624r3C = AbstractC0642v2.c(c0691n3);
                    i26 &= -15;
                } else {
                    c0624r3C = c0624r3;
                }
                if (i27 != 0) {
                    c0691n3.U(462567468);
                    objJ = c0691n3.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n3);
                    }
                    androidx.compose.foundation.interaction.m mVar1110 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n3.q(false);
                    pVar3 = pVar2;
                    mVar2 = mVar1110;
                } else {
                    pVar3 = pVar2;
                    mVar2 = mVar;
                }
            } else {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i18 != 0) {
                    z12 = true;
                }
                if (i20 != 0) {
                    function7 = null;
                }
                if (i22 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i24 != 0) {
                    function9 = null;
                } else {
                    function9 = function6;
                }
                if ((i11 & 1024) != 0) {
                    c0624r3C = AbstractC0642v2.c(c0691n3);
                    i26 &= -15;
                } else {
                    c0624r3C = c0624r3;
                }
                if (i27 != 0) {
                    c0691n3.U(462567468);
                    objJ = c0691n3.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n3);
                    }
                    androidx.compose.foundation.interaction.m mVar1111 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n3.q(false);
                    pVar3 = pVar2;
                    mVar2 = mVar1111;
                } else {
                    pVar3 = pVar2;
                    mVar2 = mVar;
                }
            }
            c0691n3.r();
            c0691n3.U(462567538);
            objJ2 = c0691n3.J();
            if (objJ2 == t3) {
                objJ2 = new androidx.compose.ui.focus.p();
                c0691n3.d0(objJ2);
            }
            pVar4 = (androidx.compose.ui.focus.p) objJ2;
            final Function2 function11111 = function8;
            c0691n3.q(false);
            strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
            strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
            mVar3 = mVar2;
            c0691n3.U(462567758);
            androidx.compose.runtime.H h114 = z3.f10598a;
            jB = ((androidx.compose.ui.text.B) c0691n3.k(h114)).b();
            if (jB != C0737u.f11263f) {
                z13 = z12;
                j2 = jB;
                c0691n = c0691n3;
            } else {
                boolean z1113 = z12;
                z13 = z1113;
                c0691n = c0691n3;
                j2 = ((C0737u) c0624r3C.e(z1113, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
            }
            c0691n.q(false);
            androidx.compose.ui.p pVar110 = pVar3;
            androidx.compose.ui.p pVarJ15 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
            c0691n.U(462568122);
            if ((57344 & i12) == 16384) {
                z14 = true;
            } else {
                z14 = false;
            }
            objJ3 = c0691n.J();
            if (z14) {
                objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.focus.t) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.focus.t tVar) {
                        if (tVar.isFocused()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.focus.t) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.focus.t tVar) {
                        if (tVar.isFocused()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarU15 = AbstractC0716a.u(pVarJ15, (Function1) objJ3);
            c0691n.U(462568188);
            boolean zF16 = c0691n.f(strL);
            if ((i12 & 7168) == 2048) {
                z15 = true;
            } else {
                z15 = false;
            }
            zF = z15 | zF16 | c0691n.f(strL2);
            objJ4 = c0691n.J();
            if (zF) {
                objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.k(vVar, strL);
                        if (z10) {
                            String str17 = strL2;
                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                            uVar.a(vVar, str17);
                        }
                        final androidx.compose.ui.focus.p pVar111 = pVar4;
                        androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Boolean invoke() {
                                pVar111.a();
                                return Boolean.TRUE;
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            } else {
                objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.k(vVar, strL);
                        if (z10) {
                            String str17 = strL2;
                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                            uVar.a(vVar, str17);
                        }
                        final androidx.compose.ui.focus.p pVar111 = pVar4;
                        androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Boolean invoke() {
                                pVar111.a();
                                return Boolean.TRUE;
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarB15 = androidx.compose.ui.semantics.n.b(pVarU15, false, (Function1) objJ4);
            androidx.compose.ui.text.B bD15 = ((androidx.compose.ui.text.B) c0691n.k(h114)).d(new androidx.compose.ui.text.B(j2, 16777214));
            androidx.compose.ui.graphics.Y y113 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
            androidx.compose.foundation.text.w wVar15 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
            c0691n.U(462568831);
            if ((i12 & 896) == 256) {
                z16 = true;
            } else {
                z16 = false;
            }
            int i3118 = i12 & 14;
            z17 = z16 | (i3118 == 4);
            objJ5 = c0691n.J();
            if (z17) {
                str2 = str;
                objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.foundation.text.u) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.text.u uVar) {
                        function2.invoke(str2);
                    }
                };
                c0691n.d0(objJ5);
            } else {
                str2 = str;
                objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.foundation.text.u) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.text.u uVar) {
                        function2.invoke(str2);
                    }
                };
                c0691n.d0(objJ5);
            }
            c0691n.q(false);
            int i3119 = i12;
            final String str17 = str2;
            final C0624r3 c0624r19 = c0624r3C;
            final boolean z2118 = z13;
            final Function2 function11112 = function9;
            c0691n2 = c0691n;
            boolean z2119 = z13;
            AbstractC0498e.d(str, function1, pVarB15, z2119, false, bD15, wVar15, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y113, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(Function2 function11113, InterfaceC0683j interfaceC0683j2, int i31110) {
                    Function2 function11114;
                    int i31111;
                    if ((i31110 & 6) == 0) {
                        function11114 = function11113;
                        i31111 = i31110 | (((C0691n) interfaceC0683j2).h(function11114) ? 4 : 2);
                    } else {
                        function11114 = function11113;
                        i31111 = i31110;
                    }
                    if ((i31111 & 19) == 18) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    C0629s3 c0629s3 = C0629s3.f10489a;
                    int i31112 = i31111;
                    String str18 = str17;
                    boolean z21110 = z2118;
                    androidx.compose.foundation.interaction.m mVar1112 = mVar3;
                    Function2 function11115 = function7;
                    final Function2 function11116 = function11111;
                    androidx.compose.runtime.internal.a aVarB = function11116 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i31113) {
                            if ((i31113 & 3) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                            Function2 function11117 = function11116;
                            C0691n c0691n6 = (C0691n) interfaceC0683j3;
                            c0691n6.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                            c0691n6.U(-1323940314);
                            int i31114 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, hC, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function20 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31114))) {
                                androidx.appcompat.widget.d1.v(i31114, c0691n6, i31114, function20);
                            }
                            androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function11117, c0691n6, 0, false, true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }) : null;
                    final Function2 function11117 = function11112;
                    c0629s3.b(str18, function11114, z21110, true, androidx.compose.ui.text.input.F.f12295a, mVar1112, false, null, function11115, aVarB, function11117 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i31113) {
                            if ((i31113 & 3) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                            Function2 function20 = function11117;
                            C0691n c0691n6 = (C0691n) interfaceC0683j3;
                            c0691n6.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                            c0691n6.U(-1323940314);
                            int i31114 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, hC, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function21 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31114))) {
                                androidx.appcompat.widget.d1.v(i31114, c0691n6, i31114, function21);
                            }
                            androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r19, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i31112 << 3) & 112) | 27648, 113246208, 14528);
                }
            }), c0691n2, i3118 | 102236160 | (i3119 & 112) | ((i3119 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
            z18 = z2119;
            c0624r4 = c0624r19;
            function10 = function7;
            function11 = function11111;
            function12 = function11112;
            mVar4 = mVar3;
            pVar5 = pVar110;
        } else {
            c0691n3.P();
            i29 = i3 & 1;
            t3 = C0681i.f10754a;
            if (i29 != 0) {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i18 != 0) {
                    z12 = true;
                }
                if (i20 != 0) {
                    function7 = null;
                }
                if (i22 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i24 != 0) {
                    function9 = null;
                } else {
                    function9 = function6;
                }
                if ((i11 & 1024) != 0) {
                    c0624r3C = AbstractC0642v2.c(c0691n3);
                    i26 &= -15;
                } else {
                    c0624r3C = c0624r3;
                }
                if (i27 != 0) {
                    c0691n3.U(462567468);
                    objJ = c0691n3.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n3);
                    }
                    androidx.compose.foundation.interaction.m mVar1112 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n3.q(false);
                    pVar3 = pVar2;
                    mVar2 = mVar1112;
                } else {
                    pVar3 = pVar2;
                    mVar2 = mVar;
                }
            } else {
                if (i16 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i18 != 0) {
                    z12 = true;
                }
                if (i20 != 0) {
                    function7 = null;
                }
                if (i22 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i24 != 0) {
                    function9 = null;
                } else {
                    function9 = function6;
                }
                if ((i11 & 1024) != 0) {
                    c0624r3C = AbstractC0642v2.c(c0691n3);
                    i26 &= -15;
                } else {
                    c0624r3C = c0624r3;
                }
                if (i27 != 0) {
                    c0691n3.U(462567468);
                    objJ = c0691n3.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n3);
                    }
                    androidx.compose.foundation.interaction.m mVar1113 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n3.q(false);
                    pVar3 = pVar2;
                    mVar2 = mVar1113;
                } else {
                    pVar3 = pVar2;
                    mVar2 = mVar;
                }
            }
            c0691n3.r();
            c0691n3.U(462567538);
            objJ2 = c0691n3.J();
            if (objJ2 == t3) {
                objJ2 = new androidx.compose.ui.focus.p();
                c0691n3.d0(objJ2);
            }
            pVar4 = (androidx.compose.ui.focus.p) objJ2;
            final Function2 function11113 = function8;
            c0691n3.q(false);
            strL = AbstractC0581j.L(c0691n3, R.string.m3c_search_bar_search);
            strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_suggestions_available);
            mVar3 = mVar2;
            c0691n3.U(462567758);
            androidx.compose.runtime.H h115 = z3.f10598a;
            jB = ((androidx.compose.ui.text.B) c0691n3.k(h115)).b();
            if (jB != C0737u.f11263f) {
                z13 = z12;
                j2 = jB;
                c0691n = c0691n3;
            } else {
                boolean z1114 = z12;
                z13 = z1114;
                c0691n = c0691n3;
                j2 = ((C0737u) c0624r3C.e(z1114, false, mVar3, c0691n3, ((i12 >> 18) & 14) | 48 | ((i26 << 3) & 896) | ((i26 << 9) & 7168)).getValue()).f11265a;
            }
            c0691n.q(false);
            androidx.compose.ui.p pVar111 = pVar3;
            androidx.compose.ui.p pVarJ16 = AbstractC0716a.j(androidx.compose.foundation.layout.j0.c(pVar3, AbstractC0642v2.c).f0(androidx.compose.foundation.layout.j0.f8717a), pVar4);
            c0691n.U(462568122);
            if ((57344 & i12) == 16384) {
                z14 = true;
            } else {
                z14 = false;
            }
            objJ3 = c0691n.J();
            if (z14) {
                objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.focus.t) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.focus.t tVar) {
                        if (tVar.isFocused()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.focus.t) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.focus.t tVar) {
                        if (tVar.isFocused()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarU16 = AbstractC0716a.u(pVarJ16, (Function1) objJ3);
            c0691n.U(462568188);
            boolean zF17 = c0691n.f(strL);
            if ((i12 & 7168) == 2048) {
                z15 = true;
            } else {
                z15 = false;
            }
            zF = z15 | zF17 | c0691n.f(strL2);
            objJ4 = c0691n.J();
            if (zF) {
                objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.k(vVar, strL);
                        if (z10) {
                            String str18 = strL2;
                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                            uVar.a(vVar, str18);
                        }
                        final androidx.compose.ui.focus.p pVar112 = pVar4;
                        androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Boolean invoke() {
                                pVar112.a();
                                return Boolean.TRUE;
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            } else {
                objJ4 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.k(vVar, strL);
                        if (z10) {
                            String str18 = strL2;
                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12143b;
                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[0];
                            uVar.a(vVar, str18);
                        }
                        final androidx.compose.ui.focus.p pVar112 = pVar4;
                        androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Boolean invoke() {
                                pVar112.a();
                                return Boolean.TRUE;
                            }
                        });
                    }
                };
                c0691n.d0(objJ4);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarB16 = androidx.compose.ui.semantics.n.b(pVarU16, false, (Function1) objJ4);
            androidx.compose.ui.text.B bD16 = ((androidx.compose.ui.text.B) c0691n.k(h115)).d(new androidx.compose.ui.text.B(j2, 16777214));
            androidx.compose.ui.graphics.Y y114 = new androidx.compose.ui.graphics.Y(((C0737u) c0624r3C.c(false, c0691n).getValue()).f11265a);
            androidx.compose.foundation.text.w wVar16 = new androidx.compose.foundation.text.w(0, 0, 3, 23, false);
            c0691n.U(462568831);
            if ((i12 & 896) == 256) {
                z16 = true;
            } else {
                z16 = false;
            }
            int i31110 = i12 & 14;
            z17 = z16 | (i31110 == 4);
            objJ5 = c0691n.J();
            if (z17) {
                str2 = str;
                objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.foundation.text.u) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.text.u uVar) {
                        function2.invoke(str2);
                    }
                };
                c0691n.d0(objJ5);
            } else {
                str2 = str;
                objJ5 = new Function1() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.foundation.text.u) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.text.u uVar) {
                        function2.invoke(str2);
                    }
                };
                c0691n.d0(objJ5);
            }
            c0691n.q(false);
            int i31111 = i12;
            final String str18 = str2;
            final C0624r3 c0624r110 = c0624r3C;
            final boolean z21110 = z13;
            final Function2 function11114 = function9;
            c0691n2 = c0691n;
            boolean z21111 = z13;
            AbstractC0498e.d(str, function1, pVarB16, z21111, false, bD16, wVar16, new androidx.compose.foundation.text.v(null, (Function1) objJ5, 47), true, 0, 0, null, null, mVar3, y114, androidx.compose.runtime.internal.b.b(c0691n, -951844929, new p051dc.o() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(Function2 function11115, InterfaceC0683j interfaceC0683j2, int i31112) {
                    Function2 function11116;
                    int i31113;
                    if ((i31112 & 6) == 0) {
                        function11116 = function11115;
                        i31113 = i31112 | (((C0691n) interfaceC0683j2).h(function11116) ? 4 : 2);
                    } else {
                        function11116 = function11115;
                        i31113 = i31112;
                    }
                    if ((i31113 & 19) == 18) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    C0629s3 c0629s3 = C0629s3.f10489a;
                    int i31114 = i31113;
                    String str19 = str18;
                    boolean z21112 = z21110;
                    androidx.compose.foundation.interaction.m mVar1114 = mVar3;
                    Function2 function11117 = function7;
                    final Function2 function11118 = function11113;
                    androidx.compose.runtime.internal.a aVarB = function11118 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1030845367, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i31115) {
                            if ((i31115 & 3) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, AbstractC0646w2.f10535f, 2);
                            Function2 function11119 = function11118;
                            C0691n c0691n6 = (C0691n) interfaceC0683j3;
                            c0691n6.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                            c0691n6.U(-1323940314);
                            int i31116 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, hC, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function20 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31116))) {
                                androidx.appcompat.widget.d1.v(i31116, c0691n6, i31116, function20);
                            }
                            androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function11119, c0691n6, 0, false, true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }) : null;
                    final Function2 function11119 = function11114;
                    c0629s3.b(str19, function11116, z21112, true, androidx.compose.ui.text.input.F.f12295a, mVar1114, false, null, function11117, aVarB, function11119 != null ? androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1558904811, new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i31115) {
                            if ((i31115 & 3) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarL = AbstractC0451b.l(androidx.compose.ui.m.f11532a, -AbstractC0646w2.f10535f, 2);
                            Function2 function20 = function11119;
                            C0691n c0691n6 = (C0691n) interfaceC0683j3;
                            c0691n6.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                            c0691n6.U(-1323940314);
                            int i31116 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, hC, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function21 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i31116))) {
                                androidx.appcompat.widget.d1.v(i31116, c0691n6, i31116, function21);
                            }
                            androidx.appcompat.widget.d1.y(c0691n6, aVarL, c0691n6, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function20, c0691n6, 0, false, true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }) : null, null, null, null, AbstractC0642v2.b(interfaceC0683j2), c0624r110, C0629s3.e(c0629s3), AbstractC0612p0.f10389a, interfaceC0683j2, ((i31114 << 3) & 112) | 27648, 113246208, 14528);
                }
            }), c0691n2, i31110 | 102236160 | (i31111 & 112) | ((i31111 >> 9) & 7168), ((i26 << 6) & 7168) | 196608, 7696);
            z18 = z21111;
            c0624r4 = c0624r110;
            function10 = function7;
            function11 = function11113;
            function12 = function11114;
            mVar4 = mVar3;
            pVar5 = pVar111;
        }
        c0699r0S = c0691n2.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i31112) {
                    AbstractC0646w2.a(str, function1, function2, z10, function3, pVar5, z18, function10, function11, function12, c0624r4, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                }
            };
        }
    }
}
