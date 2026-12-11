package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.Q;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.InterfaceC0457h;
import androidx.compose.foundation.layout.InterfaceC0459j;
import androidx.compose.foundation.layout.U;
import androidx.compose.foundation.layout.W;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class LazyGridDslKt$LazyHorizontalGrid$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1 $content;
    final /* synthetic */ U $contentPadding;
    final /* synthetic */ J $flingBehavior;
    final /* synthetic */ InterfaceC0457h $horizontalArrangement;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ InterfaceC0476b $rows;
    final /* synthetic */ A $state;
    final /* synthetic */ boolean $userScrollEnabled;
    final /* synthetic */ InterfaceC0459j $verticalArrangement;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$LazyHorizontalGrid$1(InterfaceC0476b interfaceC0476b, androidx.compose.ui.p pVar, A a2, U u3, boolean z10, InterfaceC0457h interfaceC0457h, InterfaceC0459j interfaceC0459j, J j, boolean z11, Function1 function1, int i3, int i10) {
        super(2);
        this.$rows = interfaceC0476b;
        this.$modifier = pVar;
        this.$state = a2;
        this.$contentPadding = u3;
        this.$reverseLayout = z10;
        this.$horizontalArrangement = interfaceC0457h;
        this.$verticalArrangement = interfaceC0459j;
        this.$flingBehavior = j;
        this.$userScrollEnabled = z11;
        this.$content = function1;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0149  */
    /* JADX WARN: Code duplicated, block: B:109:0x015b  */
    /* JADX WARN: Code duplicated, block: B:122:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x017d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0180  */
    /* JADX WARN: Code duplicated, block: B:127:0x0186  */
    /* JADX WARN: Code duplicated, block: B:129:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0198  */
    /* JADX WARN: Code duplicated, block: B:134:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x019f  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:153:0x020e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0213  */
    /* JADX WARN: Code duplicated, block: B:160:0x0278  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0117  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.p pVar;
        androidx.compose.animation.core.r rVarA;
        boolean zF;
        Object objJ;
        boolean zF2;
        Object objJ2;
        Function1 function1;
        C0691n c0691n;
        androidx.compose.ui.p pVar2;
        A a2;
        U u3;
        boolean z10;
        J j;
        boolean z11;
        InterfaceC0459j interfaceC0459j;
        InterfaceC0457h interfaceC0457h;
        C0699r0 c0699r0S;
        int i16;
        final InterfaceC0476b interfaceC0476b = this.$rows;
        androidx.compose.ui.p pVar3 = this.$modifier;
        A a10 = this.$state;
        final U w = this.$contentPadding;
        boolean z12 = this.$reverseLayout;
        InterfaceC0457h interfaceC0457h2 = this.$horizontalArrangement;
        final InterfaceC0459j interfaceC0459j2 = this.$verticalArrangement;
        J j2 = this.$flingBehavior;
        boolean z13 = this.$userScrollEnabled;
        Function1 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i17 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(2123608858);
        if ((i17 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(interfaceC0476b) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i18 = i17 & 2;
        if (i18 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.f(pVar3) ? 32 : 16;
        }
        if ((iV & 896) == 0) {
            i10 |= ((i17 & 4) == 0 && c0691n2.f(a10)) ? 256 : 128;
        }
        int i19 = i17 & 8;
        if (i19 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.f(w) ? 2048 : 1024;
        }
        int i20 = i17 & 16;
        if (i20 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.g(z12) ? 16384 : 8192;
        }
        if ((iV & 458752) == 0) {
            i10 |= ((i17 & 32) == 0 && c0691n2.f(interfaceC0457h2)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i21 = i17 & 64;
        if (i21 == 0) {
            if ((iV & 3670016) == 0) {
                i11 = c0691n2.f(interfaceC0459j2) ? 1048576 : 524288;
            }
            if ((iV & 29360128) != 0) {
                if ((i17 & 128) == 0 || !c0691n2.f(j2)) {
                    i16 = 4194304;
                } else {
                    i16 = 8388608;
                }
                i10 |= i16;
            }
            i12 = i17 & 256;
            if (i12 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z13)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                }
                if ((i17 & 512) != 0) {
                    if ((iV & 1879048192) == 0) {
                        if (c0691n2.h(function2)) {
                            i14 = 536870912;
                        } else {
                            i14 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    if ((1533916891 & i10) == 306783378 || !c0691n2.z()) {
                        c0691n2.P();
                        i15 = iV & 1;
                        T t3 = C0681i.f10754a;
                        if (i15 != 0 || c0691n2.y()) {
                            if (i18 != 0) {
                                pVar = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar = pVar3;
                            }
                            if ((i17 & 4) != 0) {
                                a10 = B.a(0, c0691n2, 3);
                                i10 &= -897;
                            }
                            if (i19 != 0) {
                                float f10 = 0;
                                w = new W(f10, f10, f10, f10);
                            }
                            if (i20 != 0) {
                                z12 = false;
                            }
                            if ((i17 & 32) != 0) {
                                if (z12) {
                                    interfaceC0457h2 = AbstractC0460k.f8724b;
                                } else {
                                    interfaceC0457h2 = AbstractC0460k.f8723a;
                                }
                                i10 &= -458753;
                            }
                            if (i21 != 0) {
                                interfaceC0459j2 = AbstractC0460k.c;
                            }
                            if ((i17 & 128) != 0) {
                                c0691n2.U(1107739818);
                                rVarA = Q.a(c0691n2);
                                c0691n2.U(1157296644);
                                zF = c0691n2.f(rVarA);
                                objJ = c0691n2.J();
                                if (zF || objJ == t3) {
                                    objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                    c0691n2.d0(objJ);
                                }
                                c0691n2.q(false);
                                c0691n2.q(false);
                                i10 &= -29360129;
                                j2 = (androidx.compose.foundation.gestures.r) objJ;
                            }
                            if (i12 != 0) {
                                z13 = true;
                            }
                        } else {
                            c0691n2.N();
                            if ((i17 & 4) != 0) {
                                i10 &= -897;
                            }
                            if ((i17 & 32) != 0) {
                                i10 &= -458753;
                            }
                            if ((i17 & 128) != 0) {
                                i10 &= -29360129;
                            }
                            pVar = pVar3;
                        }
                        c0691n2.r();
                        int i22 = i10 >> 3;
                        c0691n2.U(-741512409);
                        c0691n2.U(1618982084);
                        zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                        objJ2 = c0691n2.J();
                        if (zF2 || objJ2 == t3) {
                            objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final u m104invoke0kLqBqw(T.b bVar, long j3) {
                                    if (T.a.h(j3) == Integer.MAX_VALUE) {
                                        throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                    }
                                    int iH = T.a.h(j3) - bVar.L(w.a() + w.d());
                                    InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                    InterfaceC0459j interfaceC0459j3 = interfaceC0459j2;
                                    int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j3.a())));
                                    int[] iArr = new int[iArrD1.length];
                                    interfaceC0459j3.c(bVar, iH, iArrD1, iArr);
                                    return new u(iArrD1, iArr);
                                }
                            });
                            c0691n2.d0(objJ2);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        InterfaceC0457h interfaceC0457h3 = interfaceC0457h2;
                        InterfaceC0459j interfaceC0459j3 = interfaceC0459j2;
                        boolean z14 = z13;
                        function1 = function2;
                        c0691n = c0691n2;
                        androidx.compose.ui.p pVar4 = pVar;
                        A a11 = a10;
                        U u5 = w;
                        boolean z15 = z12;
                        J j3 = j2;
                        g.a(pVar4, a11, (v) objJ2, u5, z15, false, j3, z14, interfaceC0459j3, interfaceC0457h3, function1, c0691n, (i22 & 14) | 196608 | (i22 & 112) | (i10 & 7168) | (i10 & 57344) | (i22 & 3670016) | (i22 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                        pVar2 = pVar4;
                        a2 = a11;
                        u3 = u5;
                        z10 = z15;
                        j = j3;
                        z11 = z14;
                        interfaceC0459j = interfaceC0459j3;
                        interfaceC0457h = interfaceC0457h3;
                    } else {
                        c0691n2.N();
                        function1 = function2;
                        c0691n = c0691n2;
                        z11 = z13;
                        j = j2;
                        interfaceC0459j = interfaceC0459j2;
                        interfaceC0457h = interfaceC0457h2;
                        z10 = z12;
                        u3 = w;
                        a2 = a10;
                        pVar2 = pVar3;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
                    }
                }
                i14 = 805306368;
                i10 |= i14;
                if ((1533916891 & i10) == 306783378) {
                    c0691n2.P();
                    i15 = iV & 1;
                    T t8 = C0681i.f10754a;
                    if (i15 != 0) {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f11 = 0;
                            w = new W(f11, f11, f11, f11);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f12 = 0;
                            w = new W(f12, f12, f12, f12);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    }
                    c0691n2.r();
                    int i23 = i10 >> 3;
                    c0691n2.U(-741512409);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.h(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j9) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j4 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j4.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j4.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.h(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j9) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j4 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j4.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j4.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    InterfaceC0457h interfaceC0457h4 = interfaceC0457h2;
                    InterfaceC0459j interfaceC0459j4 = interfaceC0459j2;
                    boolean z16 = z13;
                    function1 = function2;
                    c0691n = c0691n2;
                    androidx.compose.ui.p pVar5 = pVar;
                    A a12 = a10;
                    U u9 = w;
                    boolean z17 = z12;
                    J j9 = j2;
                    g.a(pVar5, a12, (v) objJ2, u9, z17, false, j9, z16, interfaceC0459j4, interfaceC0457h4, function1, c0691n, (i23 & 14) | 196608 | (i23 & 112) | (i10 & 7168) | (i10 & 57344) | (i23 & 3670016) | (i23 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                    pVar2 = pVar5;
                    a2 = a12;
                    u3 = u9;
                    z10 = z17;
                    j = j9;
                    z11 = z16;
                    interfaceC0459j = interfaceC0459j4;
                    interfaceC0457h = interfaceC0457h4;
                } else {
                    c0691n2.P();
                    i15 = iV & 1;
                    T t10 = C0681i.f10754a;
                    if (i15 != 0) {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f13 = 0;
                            w = new W(f13, f13, f13, f13);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f14 = 0;
                            w = new W(f14, f14, f14, f14);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    }
                    c0691n2.r();
                    int i24 = i10 >> 3;
                    c0691n2.U(-741512409);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j10) {
                                if (T.a.h(j10) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j10) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j5 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j5.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j5.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j10) {
                                if (T.a.h(j10) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j10) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j5 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j5.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j5.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    InterfaceC0457h interfaceC0457h5 = interfaceC0457h2;
                    InterfaceC0459j interfaceC0459j5 = interfaceC0459j2;
                    boolean z18 = z13;
                    function1 = function2;
                    c0691n = c0691n2;
                    androidx.compose.ui.p pVar6 = pVar;
                    A a13 = a10;
                    U u10 = w;
                    boolean z19 = z12;
                    J j10 = j2;
                    g.a(pVar6, a13, (v) objJ2, u10, z19, false, j10, z18, interfaceC0459j5, interfaceC0457h5, function1, c0691n, (i24 & 14) | 196608 | (i24 & 112) | (i10 & 7168) | (i10 & 57344) | (i24 & 3670016) | (i24 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                    pVar2 = pVar6;
                    a2 = a13;
                    u3 = u10;
                    z10 = z19;
                    j = j10;
                    z11 = z18;
                    interfaceC0459j = interfaceC0459j5;
                    interfaceC0457h = interfaceC0457h5;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
                }
            }
            i13 = 100663296;
            i10 |= i13;
            if ((i17 & 512) != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.h(function2)) {
                        i14 = 536870912;
                    } else {
                        i14 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                if ((1533916891 & i10) == 306783378) {
                    c0691n2.P();
                    i15 = iV & 1;
                    T t11 = C0681i.f10754a;
                    if (i15 != 0) {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f15 = 0;
                            w = new W(f15, f15, f15, f15);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f16 = 0;
                            w = new W(f16, f16, f16, f16);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    }
                    c0691n2.r();
                    int i25 = i10 >> 3;
                    c0691n2.U(-741512409);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j11) {
                                if (T.a.h(j11) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j11) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j6 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j6.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j6.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j11) {
                                if (T.a.h(j11) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j11) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j6 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j6.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j6.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    InterfaceC0457h interfaceC0457h6 = interfaceC0457h2;
                    InterfaceC0459j interfaceC0459j6 = interfaceC0459j2;
                    boolean z110 = z13;
                    function1 = function2;
                    c0691n = c0691n2;
                    androidx.compose.ui.p pVar7 = pVar;
                    A a14 = a10;
                    U u11 = w;
                    boolean z111 = z12;
                    J j11 = j2;
                    g.a(pVar7, a14, (v) objJ2, u11, z111, false, j11, z110, interfaceC0459j6, interfaceC0457h6, function1, c0691n, (i25 & 14) | 196608 | (i25 & 112) | (i10 & 7168) | (i10 & 57344) | (i25 & 3670016) | (i25 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                    pVar2 = pVar7;
                    a2 = a14;
                    u3 = u11;
                    z10 = z111;
                    j = j11;
                    z11 = z110;
                    interfaceC0459j = interfaceC0459j6;
                    interfaceC0457h = interfaceC0457h6;
                } else {
                    c0691n2.P();
                    i15 = iV & 1;
                    T t12 = C0681i.f10754a;
                    if (i15 != 0) {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f17 = 0;
                            w = new W(f17, f17, f17, f17);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f18 = 0;
                            w = new W(f18, f18, f18, f18);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    }
                    c0691n2.r();
                    int i26 = i10 >> 3;
                    c0691n2.U(-741512409);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j12) {
                                if (T.a.h(j12) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j12) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j7 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j7.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j7.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j12) {
                                if (T.a.h(j12) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j12) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j7 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j7.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j7.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    InterfaceC0457h interfaceC0457h7 = interfaceC0457h2;
                    InterfaceC0459j interfaceC0459j7 = interfaceC0459j2;
                    boolean z112 = z13;
                    function1 = function2;
                    c0691n = c0691n2;
                    androidx.compose.ui.p pVar8 = pVar;
                    A a15 = a10;
                    U u12 = w;
                    boolean z113 = z12;
                    J j12 = j2;
                    g.a(pVar8, a15, (v) objJ2, u12, z113, false, j12, z112, interfaceC0459j7, interfaceC0457h7, function1, c0691n, (i26 & 14) | 196608 | (i26 & 112) | (i10 & 7168) | (i10 & 57344) | (i26 & 3670016) | (i26 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                    pVar2 = pVar8;
                    a2 = a15;
                    u3 = u12;
                    z10 = z113;
                    j = j12;
                    z11 = z112;
                    interfaceC0459j = interfaceC0459j7;
                    interfaceC0457h = interfaceC0457h7;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
                }
            }
            i14 = 805306368;
            i10 |= i14;
            if ((1533916891 & i10) == 306783378) {
                c0691n2.P();
                i15 = iV & 1;
                T t13 = C0681i.f10754a;
                if (i15 != 0) {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f19 = 0;
                        w = new W(f19, f19, f19, f19);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                } else {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f110 = 0;
                        w = new W(f110, f110, f110, f110);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                }
                c0691n2.r();
                int i27 = i10 >> 3;
                c0691n2.U(-741512409);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j13) {
                            if (T.a.h(j13) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j13) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j8 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j8.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j8.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j13) {
                            if (T.a.h(j13) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j13) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j8 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j8.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j8.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                InterfaceC0457h interfaceC0457h8 = interfaceC0457h2;
                InterfaceC0459j interfaceC0459j8 = interfaceC0459j2;
                boolean z114 = z13;
                function1 = function2;
                c0691n = c0691n2;
                androidx.compose.ui.p pVar9 = pVar;
                A a16 = a10;
                U u13 = w;
                boolean z115 = z12;
                J j13 = j2;
                g.a(pVar9, a16, (v) objJ2, u13, z115, false, j13, z114, interfaceC0459j8, interfaceC0457h8, function1, c0691n, (i27 & 14) | 196608 | (i27 & 112) | (i10 & 7168) | (i10 & 57344) | (i27 & 3670016) | (i27 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                pVar2 = pVar9;
                a2 = a16;
                u3 = u13;
                z10 = z115;
                j = j13;
                z11 = z114;
                interfaceC0459j = interfaceC0459j8;
                interfaceC0457h = interfaceC0457h8;
            } else {
                c0691n2.P();
                i15 = iV & 1;
                T t14 = C0681i.f10754a;
                if (i15 != 0) {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f111 = 0;
                        w = new W(f111, f111, f111, f111);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                } else {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f112 = 0;
                        w = new W(f112, f112, f112, f112);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                }
                c0691n2.r();
                int i28 = i10 >> 3;
                c0691n2.U(-741512409);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j14) {
                            if (T.a.h(j14) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j14) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j9 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j9.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j9.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j14) {
                            if (T.a.h(j14) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j14) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j9 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j9.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j9.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                InterfaceC0457h interfaceC0457h9 = interfaceC0457h2;
                InterfaceC0459j interfaceC0459j9 = interfaceC0459j2;
                boolean z116 = z13;
                function1 = function2;
                c0691n = c0691n2;
                androidx.compose.ui.p pVar10 = pVar;
                A a17 = a10;
                U u14 = w;
                boolean z117 = z12;
                J j14 = j2;
                g.a(pVar10, a17, (v) objJ2, u14, z117, false, j14, z116, interfaceC0459j9, interfaceC0457h9, function1, c0691n, (i28 & 14) | 196608 | (i28 & 112) | (i10 & 7168) | (i10 & 57344) | (i28 & 3670016) | (i28 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                pVar2 = pVar10;
                a2 = a17;
                u3 = u14;
                z10 = z117;
                j = j14;
                z11 = z116;
                interfaceC0459j = interfaceC0459j9;
                interfaceC0457h = interfaceC0457h9;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
            }
        }
        i11 = 1572864;
        i10 |= i11;
        if ((iV & 29360128) != 0) {
            if ((i17 & 128) == 0) {
                i16 = 4194304;
            } else {
                i16 = 4194304;
            }
            i10 |= i16;
        }
        i12 = i17 & 256;
        if (i12 != 0) {
            if ((iV & 234881024) == 0) {
                if (c0691n2.g(z13)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
            }
            if ((i17 & 512) != 0) {
                if ((iV & 1879048192) == 0) {
                    if (c0691n2.h(function2)) {
                        i14 = 536870912;
                    } else {
                        i14 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                if ((1533916891 & i10) == 306783378) {
                    c0691n2.P();
                    i15 = iV & 1;
                    T t15 = C0681i.f10754a;
                    if (i15 != 0) {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f113 = 0;
                            w = new W(f113, f113, f113, f113);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f114 = 0;
                            w = new W(f114, f114, f114, f114);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    }
                    c0691n2.r();
                    int i29 = i10 >> 3;
                    c0691n2.U(-741512409);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j15) {
                                if (T.a.h(j15) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j15) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j10 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j10.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j10.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j15) {
                                if (T.a.h(j15) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j15) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j10 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j10.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j10.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    InterfaceC0457h interfaceC0457h10 = interfaceC0457h2;
                    InterfaceC0459j interfaceC0459j10 = interfaceC0459j2;
                    boolean z118 = z13;
                    function1 = function2;
                    c0691n = c0691n2;
                    androidx.compose.ui.p pVar11 = pVar;
                    A a18 = a10;
                    U u15 = w;
                    boolean z119 = z12;
                    J j15 = j2;
                    g.a(pVar11, a18, (v) objJ2, u15, z119, false, j15, z118, interfaceC0459j10, interfaceC0457h10, function1, c0691n, (i29 & 14) | 196608 | (i29 & 112) | (i10 & 7168) | (i10 & 57344) | (i29 & 3670016) | (i29 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                    pVar2 = pVar11;
                    a2 = a18;
                    u3 = u15;
                    z10 = z119;
                    j = j15;
                    z11 = z118;
                    interfaceC0459j = interfaceC0459j10;
                    interfaceC0457h = interfaceC0457h10;
                } else {
                    c0691n2.P();
                    i15 = iV & 1;
                    T t16 = C0681i.f10754a;
                    if (i15 != 0) {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f115 = 0;
                            w = new W(f115, f115, f115, f115);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar = pVar3;
                        }
                        if ((i17 & 4) != 0) {
                            a10 = B.a(0, c0691n2, 3);
                            i10 &= -897;
                        }
                        if (i19 != 0) {
                            float f116 = 0;
                            w = new W(f116, f116, f116, f116);
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if ((i17 & 32) != 0) {
                            if (z12) {
                                interfaceC0457h2 = AbstractC0460k.f8723a;
                            } else {
                                interfaceC0457h2 = AbstractC0460k.f8724b;
                            }
                            i10 &= -458753;
                        }
                        if (i21 != 0) {
                            interfaceC0459j2 = AbstractC0460k.c;
                        }
                        if ((i17 & 128) != 0) {
                            c0691n2.U(1107739818);
                            rVarA = Q.a(c0691n2);
                            c0691n2.U(1157296644);
                            zF = c0691n2.f(rVarA);
                            objJ = c0691n2.J();
                            if (zF) {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            } else {
                                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            c0691n2.q(false);
                            i10 &= -29360129;
                            j2 = (androidx.compose.foundation.gestures.r) objJ;
                        }
                        if (i12 != 0) {
                            z13 = true;
                        }
                    }
                    c0691n2.r();
                    int i210 = i10 >> 3;
                    c0691n2.U(-741512409);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j16) {
                                if (T.a.h(j16) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j16) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j11 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j11.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j11.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final u m104invoke0kLqBqw(T.b bVar, long j16) {
                                if (T.a.h(j16) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                                }
                                int iH = T.a.h(j16) - bVar.L(w.a() + w.d());
                                InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                                InterfaceC0459j interfaceC0459j11 = interfaceC0459j2;
                                int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j11.a())));
                                int[] iArr = new int[iArrD1.length];
                                interfaceC0459j11.c(bVar, iH, iArrD1, iArr);
                                return new u(iArrD1, iArr);
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    InterfaceC0457h interfaceC0457h11 = interfaceC0457h2;
                    InterfaceC0459j interfaceC0459j11 = interfaceC0459j2;
                    boolean z1110 = z13;
                    function1 = function2;
                    c0691n = c0691n2;
                    androidx.compose.ui.p pVar12 = pVar;
                    A a19 = a10;
                    U u16 = w;
                    boolean z1111 = z12;
                    J j16 = j2;
                    g.a(pVar12, a19, (v) objJ2, u16, z1111, false, j16, z1110, interfaceC0459j11, interfaceC0457h11, function1, c0691n, (i210 & 14) | 196608 | (i210 & 112) | (i10 & 7168) | (i10 & 57344) | (i210 & 3670016) | (i210 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                    pVar2 = pVar12;
                    a2 = a19;
                    u3 = u16;
                    z10 = z1111;
                    j = j16;
                    z11 = z1110;
                    interfaceC0459j = interfaceC0459j11;
                    interfaceC0457h = interfaceC0457h11;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
                }
            }
            i14 = 805306368;
            i10 |= i14;
            if ((1533916891 & i10) == 306783378) {
                c0691n2.P();
                i15 = iV & 1;
                T t17 = C0681i.f10754a;
                if (i15 != 0) {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f117 = 0;
                        w = new W(f117, f117, f117, f117);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                } else {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f118 = 0;
                        w = new W(f118, f118, f118, f118);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                }
                c0691n2.r();
                int i211 = i10 >> 3;
                c0691n2.U(-741512409);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j17) {
                            if (T.a.h(j17) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j17) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j12 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j12.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j12.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j17) {
                            if (T.a.h(j17) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j17) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j12 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j12.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j12.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                InterfaceC0457h interfaceC0457h12 = interfaceC0457h2;
                InterfaceC0459j interfaceC0459j12 = interfaceC0459j2;
                boolean z1112 = z13;
                function1 = function2;
                c0691n = c0691n2;
                androidx.compose.ui.p pVar13 = pVar;
                A a110 = a10;
                U u17 = w;
                boolean z1113 = z12;
                J j17 = j2;
                g.a(pVar13, a110, (v) objJ2, u17, z1113, false, j17, z1112, interfaceC0459j12, interfaceC0457h12, function1, c0691n, (i211 & 14) | 196608 | (i211 & 112) | (i10 & 7168) | (i10 & 57344) | (i211 & 3670016) | (i211 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                pVar2 = pVar13;
                a2 = a110;
                u3 = u17;
                z10 = z1113;
                j = j17;
                z11 = z1112;
                interfaceC0459j = interfaceC0459j12;
                interfaceC0457h = interfaceC0457h12;
            } else {
                c0691n2.P();
                i15 = iV & 1;
                T t18 = C0681i.f10754a;
                if (i15 != 0) {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f119 = 0;
                        w = new W(f119, f119, f119, f119);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                } else {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f1110 = 0;
                        w = new W(f1110, f1110, f1110, f1110);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                }
                c0691n2.r();
                int i212 = i10 >> 3;
                c0691n2.U(-741512409);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j18) {
                            if (T.a.h(j18) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j18) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j13 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j13.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j13.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j18) {
                            if (T.a.h(j18) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j18) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j13 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j13.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j13.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                InterfaceC0457h interfaceC0457h13 = interfaceC0457h2;
                InterfaceC0459j interfaceC0459j13 = interfaceC0459j2;
                boolean z1114 = z13;
                function1 = function2;
                c0691n = c0691n2;
                androidx.compose.ui.p pVar14 = pVar;
                A a111 = a10;
                U u18 = w;
                boolean z1115 = z12;
                J j18 = j2;
                g.a(pVar14, a111, (v) objJ2, u18, z1115, false, j18, z1114, interfaceC0459j13, interfaceC0457h13, function1, c0691n, (i212 & 14) | 196608 | (i212 & 112) | (i10 & 7168) | (i10 & 57344) | (i212 & 3670016) | (i212 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                pVar2 = pVar14;
                a2 = a111;
                u3 = u18;
                z10 = z1115;
                j = j18;
                z11 = z1114;
                interfaceC0459j = interfaceC0459j13;
                interfaceC0457h = interfaceC0457h13;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
            }
        }
        i13 = 100663296;
        i10 |= i13;
        if ((i17 & 512) != 0) {
            if ((iV & 1879048192) == 0) {
                if (c0691n2.h(function2)) {
                    i14 = 536870912;
                } else {
                    i14 = ClientDefaults.MAX_MSG_SIZE;
                }
            }
            if ((1533916891 & i10) == 306783378) {
                c0691n2.P();
                i15 = iV & 1;
                T t19 = C0681i.f10754a;
                if (i15 != 0) {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f1111 = 0;
                        w = new W(f1111, f1111, f1111, f1111);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                } else {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f1112 = 0;
                        w = new W(f1112, f1112, f1112, f1112);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                }
                c0691n2.r();
                int i213 = i10 >> 3;
                c0691n2.U(-741512409);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j19) {
                            if (T.a.h(j19) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j19) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j14 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j14.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j14.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j19) {
                            if (T.a.h(j19) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j19) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j14 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j14.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j14.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                InterfaceC0457h interfaceC0457h14 = interfaceC0457h2;
                InterfaceC0459j interfaceC0459j14 = interfaceC0459j2;
                boolean z1116 = z13;
                function1 = function2;
                c0691n = c0691n2;
                androidx.compose.ui.p pVar15 = pVar;
                A a112 = a10;
                U u19 = w;
                boolean z1117 = z12;
                J j19 = j2;
                g.a(pVar15, a112, (v) objJ2, u19, z1117, false, j19, z1116, interfaceC0459j14, interfaceC0457h14, function1, c0691n, (i213 & 14) | 196608 | (i213 & 112) | (i10 & 7168) | (i10 & 57344) | (i213 & 3670016) | (i213 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                pVar2 = pVar15;
                a2 = a112;
                u3 = u19;
                z10 = z1117;
                j = j19;
                z11 = z1116;
                interfaceC0459j = interfaceC0459j14;
                interfaceC0457h = interfaceC0457h14;
            } else {
                c0691n2.P();
                i15 = iV & 1;
                T t110 = C0681i.f10754a;
                if (i15 != 0) {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f1113 = 0;
                        w = new W(f1113, f1113, f1113, f1113);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                } else {
                    if (i18 != 0) {
                        pVar = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar = pVar3;
                    }
                    if ((i17 & 4) != 0) {
                        a10 = B.a(0, c0691n2, 3);
                        i10 &= -897;
                    }
                    if (i19 != 0) {
                        float f1114 = 0;
                        w = new W(f1114, f1114, f1114, f1114);
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if ((i17 & 32) != 0) {
                        if (z12) {
                            interfaceC0457h2 = AbstractC0460k.f8723a;
                        } else {
                            interfaceC0457h2 = AbstractC0460k.f8724b;
                        }
                        i10 &= -458753;
                    }
                    if (i21 != 0) {
                        interfaceC0459j2 = AbstractC0460k.c;
                    }
                    if ((i17 & 128) != 0) {
                        c0691n2.U(1107739818);
                        rVarA = Q.a(c0691n2);
                        c0691n2.U(1157296644);
                        zF = c0691n2.f(rVarA);
                        objJ = c0691n2.J();
                        if (zF) {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        } else {
                            objJ = new androidx.compose.foundation.gestures.r(rVarA);
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        i10 &= -29360129;
                        j2 = (androidx.compose.foundation.gestures.r) objJ;
                    }
                    if (i12 != 0) {
                        z13 = true;
                    }
                }
                c0691n2.r();
                int i214 = i10 >> 3;
                c0691n2.U(-741512409);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j110) {
                            if (T.a.h(j110) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j110) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j15 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j15.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j15.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final u m104invoke0kLqBqw(T.b bVar, long j110) {
                            if (T.a.h(j110) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                            }
                            int iH = T.a.h(j110) - bVar.L(w.a() + w.d());
                            InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                            InterfaceC0459j interfaceC0459j15 = interfaceC0459j2;
                            int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j15.a())));
                            int[] iArr = new int[iArrD1.length];
                            interfaceC0459j15.c(bVar, iH, iArrD1, iArr);
                            return new u(iArrD1, iArr);
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                InterfaceC0457h interfaceC0457h15 = interfaceC0457h2;
                InterfaceC0459j interfaceC0459j15 = interfaceC0459j2;
                boolean z1118 = z13;
                function1 = function2;
                c0691n = c0691n2;
                androidx.compose.ui.p pVar16 = pVar;
                A a113 = a10;
                U u110 = w;
                boolean z1119 = z12;
                J j110 = j2;
                g.a(pVar16, a113, (v) objJ2, u110, z1119, false, j110, z1118, interfaceC0459j15, interfaceC0457h15, function1, c0691n, (i214 & 14) | 196608 | (i214 & 112) | (i10 & 7168) | (i10 & 57344) | (i214 & 3670016) | (i214 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
                pVar2 = pVar16;
                a2 = a113;
                u3 = u110;
                z10 = z1119;
                j = j110;
                z11 = z1118;
                interfaceC0459j = interfaceC0459j15;
                interfaceC0457h = interfaceC0457h15;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
            }
        }
        i14 = 805306368;
        i10 |= i14;
        if ((1533916891 & i10) == 306783378) {
            c0691n2.P();
            i15 = iV & 1;
            T t111 = C0681i.f10754a;
            if (i15 != 0) {
                if (i18 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if ((i17 & 4) != 0) {
                    a10 = B.a(0, c0691n2, 3);
                    i10 &= -897;
                }
                if (i19 != 0) {
                    float f1115 = 0;
                    w = new W(f1115, f1115, f1115, f1115);
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if ((i17 & 32) != 0) {
                    if (z12) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -458753;
                }
                if (i21 != 0) {
                    interfaceC0459j2 = AbstractC0460k.c;
                }
                if ((i17 & 128) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -29360129;
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                }
                if (i12 != 0) {
                    z13 = true;
                }
            } else {
                if (i18 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if ((i17 & 4) != 0) {
                    a10 = B.a(0, c0691n2, 3);
                    i10 &= -897;
                }
                if (i19 != 0) {
                    float f1116 = 0;
                    w = new W(f1116, f1116, f1116, f1116);
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if ((i17 & 32) != 0) {
                    if (z12) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -458753;
                }
                if (i21 != 0) {
                    interfaceC0459j2 = AbstractC0460k.c;
                }
                if ((i17 & 128) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -29360129;
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                }
                if (i12 != 0) {
                    z13 = true;
                }
            }
            c0691n2.r();
            int i215 = i10 >> 3;
            c0691n2.U(-741512409);
            c0691n2.U(1618982084);
            zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
            objJ2 = c0691n2.J();
            if (zF2) {
                objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final u m104invoke0kLqBqw(T.b bVar, long j111) {
                        if (T.a.h(j111) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                        }
                        int iH = T.a.h(j111) - bVar.L(w.a() + w.d());
                        InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                        InterfaceC0459j interfaceC0459j16 = interfaceC0459j2;
                        int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j16.a())));
                        int[] iArr = new int[iArrD1.length];
                        interfaceC0459j16.c(bVar, iH, iArrD1, iArr);
                        return new u(iArrD1, iArr);
                    }
                });
                c0691n2.d0(objJ2);
            } else {
                objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final u m104invoke0kLqBqw(T.b bVar, long j111) {
                        if (T.a.h(j111) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                        }
                        int iH = T.a.h(j111) - bVar.L(w.a() + w.d());
                        InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                        InterfaceC0459j interfaceC0459j16 = interfaceC0459j2;
                        int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j16.a())));
                        int[] iArr = new int[iArrD1.length];
                        interfaceC0459j16.c(bVar, iH, iArrD1, iArr);
                        return new u(iArrD1, iArr);
                    }
                });
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            c0691n2.q(false);
            InterfaceC0457h interfaceC0457h16 = interfaceC0457h2;
            InterfaceC0459j interfaceC0459j16 = interfaceC0459j2;
            boolean z11110 = z13;
            function1 = function2;
            c0691n = c0691n2;
            androidx.compose.ui.p pVar17 = pVar;
            A a114 = a10;
            U u111 = w;
            boolean z11111 = z12;
            J j111 = j2;
            g.a(pVar17, a114, (v) objJ2, u111, z11111, false, j111, z11110, interfaceC0459j16, interfaceC0457h16, function1, c0691n, (i215 & 14) | 196608 | (i215 & 112) | (i10 & 7168) | (i10 & 57344) | (i215 & 3670016) | (i215 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
            pVar2 = pVar17;
            a2 = a114;
            u3 = u111;
            z10 = z11111;
            j = j111;
            z11 = z11110;
            interfaceC0459j = interfaceC0459j16;
            interfaceC0457h = interfaceC0457h16;
        } else {
            c0691n2.P();
            i15 = iV & 1;
            T t112 = C0681i.f10754a;
            if (i15 != 0) {
                if (i18 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if ((i17 & 4) != 0) {
                    a10 = B.a(0, c0691n2, 3);
                    i10 &= -897;
                }
                if (i19 != 0) {
                    float f1117 = 0;
                    w = new W(f1117, f1117, f1117, f1117);
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if ((i17 & 32) != 0) {
                    if (z12) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -458753;
                }
                if (i21 != 0) {
                    interfaceC0459j2 = AbstractC0460k.c;
                }
                if ((i17 & 128) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -29360129;
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                }
                if (i12 != 0) {
                    z13 = true;
                }
            } else {
                if (i18 != 0) {
                    pVar = androidx.compose.ui.m.f11532a;
                } else {
                    pVar = pVar3;
                }
                if ((i17 & 4) != 0) {
                    a10 = B.a(0, c0691n2, 3);
                    i10 &= -897;
                }
                if (i19 != 0) {
                    float f1118 = 0;
                    w = new W(f1118, f1118, f1118, f1118);
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if ((i17 & 32) != 0) {
                    if (z12) {
                        interfaceC0457h2 = AbstractC0460k.f8723a;
                    } else {
                        interfaceC0457h2 = AbstractC0460k.f8724b;
                    }
                    i10 &= -458753;
                }
                if (i21 != 0) {
                    interfaceC0459j2 = AbstractC0460k.c;
                }
                if ((i17 & 128) != 0) {
                    c0691n2.U(1107739818);
                    rVarA = Q.a(c0691n2);
                    c0691n2.U(1157296644);
                    zF = c0691n2.f(rVarA);
                    objJ = c0691n2.J();
                    if (zF) {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    } else {
                        objJ = new androidx.compose.foundation.gestures.r(rVarA);
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    i10 &= -29360129;
                    j2 = (androidx.compose.foundation.gestures.r) objJ;
                }
                if (i12 != 0) {
                    z13 = true;
                }
            }
            c0691n2.r();
            int i216 = i10 >> 3;
            c0691n2.U(-741512409);
            c0691n2.U(1618982084);
            zF2 = c0691n2.f(interfaceC0476b) | c0691n2.f(interfaceC0459j2) | c0691n2.f(w);
            objJ2 = c0691n2.J();
            if (zF2) {
                objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final u m104invoke0kLqBqw(T.b bVar, long j112) {
                        if (T.a.h(j112) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                        }
                        int iH = T.a.h(j112) - bVar.L(w.a() + w.d());
                        InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                        InterfaceC0459j interfaceC0459j17 = interfaceC0459j2;
                        int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j17.a())));
                        int[] iArr = new int[iArrD1.length];
                        interfaceC0459j17.c(bVar, iH, iArrD1, iArr);
                        return new u(iArrD1, iArr);
                    }
                });
                c0691n2.d0(objJ2);
            } else {
                objJ2 = new d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberRowHeightSums$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m104invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final u m104invoke0kLqBqw(T.b bVar, long j112) {
                        if (T.a.h(j112) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                        }
                        int iH = T.a.h(j112) - bVar.L(w.a() + w.d());
                        InterfaceC0476b interfaceC0476b2 = interfaceC0476b;
                        InterfaceC0459j interfaceC0459j17 = interfaceC0459j2;
                        int[] iArrD1 = kotlin.collections.s.d1(((C0475a) interfaceC0476b2).a(iH, bVar.L(interfaceC0459j17.a())));
                        int[] iArr = new int[iArrD1.length];
                        interfaceC0459j17.c(bVar, iH, iArrD1, iArr);
                        return new u(iArrD1, iArr);
                    }
                });
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            c0691n2.q(false);
            InterfaceC0457h interfaceC0457h17 = interfaceC0457h2;
            InterfaceC0459j interfaceC0459j17 = interfaceC0459j2;
            boolean z11112 = z13;
            function1 = function2;
            c0691n = c0691n2;
            androidx.compose.ui.p pVar18 = pVar;
            A a115 = a10;
            U u112 = w;
            boolean z11113 = z12;
            J j112 = j2;
            g.a(pVar18, a115, (v) objJ2, u112, z11113, false, j112, z11112, interfaceC0459j17, interfaceC0457h17, function1, c0691n, (i216 & 14) | 196608 | (i216 & 112) | (i10 & 7168) | (i10 & 57344) | (i216 & 3670016) | (i216 & 29360128) | ((i10 << 6) & 234881024) | ((i10 << 12) & 1879048192), (i10 >> 27) & 14, 0);
            pVar2 = pVar18;
            a2 = a115;
            u3 = u112;
            z10 = z11113;
            j = j112;
            z11 = z11112;
            interfaceC0459j = interfaceC0459j17;
            interfaceC0457h = interfaceC0457h17;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new LazyGridDslKt$LazyHorizontalGrid$1(interfaceC0476b, pVar2, a2, u3, z10, interfaceC0457h, interfaceC0459j, j, z11, function1, iV, i17);
        }
    }
}
