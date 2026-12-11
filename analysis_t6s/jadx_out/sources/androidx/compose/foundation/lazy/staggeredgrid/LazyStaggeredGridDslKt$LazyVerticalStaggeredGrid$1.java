package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.Q;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.InterfaceC0457h;
import androidx.compose.foundation.layout.U;
import androidx.compose.foundation.layout.W;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.ui.unit.LayoutDirection;
import com.iflytek.sparkchain.utils.DataUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ s $columns;
    final /* synthetic */ Function1 $content;
    final /* synthetic */ U $contentPadding;
    final /* synthetic */ J $flingBehavior;
    final /* synthetic */ InterfaceC0457h $horizontalArrangement;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ r $state;
    final /* synthetic */ boolean $userScrollEnabled;
    final /* synthetic */ float $verticalItemSpacing;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(s sVar, androidx.compose.ui.p pVar, r rVar, U u3, boolean z10, float f10, InterfaceC0457h interfaceC0457h, J j, boolean z11, Function1 function1, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$state = rVar;
        this.$contentPadding = u3;
        this.$reverseLayout = z10;
        this.$verticalItemSpacing = f10;
        this.$horizontalArrangement = interfaceC0457h;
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

    /* JADX WARN: Code duplicated, block: B:104:0x013f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0150  */
    /* JADX WARN: Code duplicated, block: B:117:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0170  */
    /* JADX WARN: Code duplicated, block: B:119:0x0173  */
    /* JADX WARN: Code duplicated, block: B:121:0x0177  */
    /* JADX WARN: Code duplicated, block: B:123:0x017f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0188  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:129:0x018e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0197  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:142:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x020a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0262  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x0120  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.p pVar;
        int i17;
        androidx.compose.ui.p pVar2;
        boolean z10;
        int i18;
        float f10;
        J j;
        androidx.compose.animation.core.r rVarA;
        boolean zF;
        Object objJ;
        boolean zF2;
        Object objJ2;
        final s sVar;
        Function1 function1;
        int i19;
        C0691n c0691n;
        U u3;
        J j2;
        float f11;
        androidx.compose.ui.p pVar3;
        boolean z11;
        r rVar;
        InterfaceC0457h interfaceC0457h;
        C0699r0 c0699r0S;
        int i20;
        androidx.compose.ui.p pVar4 = this.$modifier;
        r rVarB = this.$state;
        final U w = this.$contentPadding;
        boolean z12 = this.$reverseLayout;
        float f12 = this.$verticalItemSpacing;
        final InterfaceC0457h interfaceC0457hG = this.$horizontalArrangement;
        J j3 = this.$flingBehavior;
        boolean z13 = this.$userScrollEnabled;
        Function1 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i21 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1695323794);
        if ((i21 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(null) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i22 = i21 & 2;
        if (i22 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.f(pVar4) ? 32 : 16;
        }
        int i23 = i21 & 4;
        if (i23 != 0) {
            i10 |= 128;
        }
        int i24 = i21 & 8;
        if (i24 != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n2.f(w) ? 2048 : 1024;
        }
        int i25 = i21 & 16;
        if (i25 != 0) {
            i10 |= 24576;
        } else if ((iV & 57344) == 0) {
            i10 |= c0691n2.g(z12) ? 16384 : 8192;
        }
        int i26 = i21 & 32;
        if (i26 == 0) {
            if ((iV & 458752) == 0) {
                i11 = c0691n2.c(f12) ? 131072 : DataUtil.SIZE_64K;
            }
            i12 = i21 & 64;
            if (i12 != 0) {
                if ((iV & 3670016) == 0) {
                    if (c0691n2.f(interfaceC0457hG)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                }
                if ((iV & 29360128) == 0) {
                    if ((i21 & 128) == 0 || !c0691n2.f(j3)) {
                        i20 = 4194304;
                    } else {
                        i20 = 8388608;
                    }
                    i10 |= i20;
                }
                i14 = i21 & 256;
                if (i14 != 0) {
                    if ((iV & 234881024) == 0) {
                        if (c0691n2.g(z13)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                    }
                    if ((i21 & 512) != 0) {
                        if ((1879048192 & iV) == 0) {
                            if (c0691n2.h(function2)) {
                                i16 = 536870912;
                            } else {
                                i16 = ClientDefaults.MAX_MSG_SIZE;
                            }
                        }
                        if (i23 == 4) {
                            pVar = pVar4;
                            if ((1533916891 & i10) != 306783378 && c0691n2.z()) {
                                c0691n2.N();
                                z10 = z12;
                                f11 = f12;
                                j2 = j3;
                                function1 = function2;
                                i19 = iV;
                                c0691n = c0691n2;
                                pVar3 = pVar;
                                sVar = null;
                                rVar = rVarB;
                                u3 = w;
                                z11 = z13;
                            }
                            interfaceC0457h = interfaceC0457hG;
                            c0699r0S = c0691n.s();
                            if (c0699r0S != null) {
                                c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                            }
                        }
                        pVar = pVar4;
                        c0691n2.P();
                        i17 = iV & 1;
                        T t3 = C0681i.f10754a;
                        if (i17 != 0 || c0691n2.y()) {
                            if (i22 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i23 != 0) {
                                rVarB = g.b(c0691n2);
                                i10 &= -897;
                            }
                            if (i24 != 0) {
                                float f13 = 0;
                                w = new W(f13, f13, f13, f13);
                            }
                            if (i25 != 0) {
                                z12 = false;
                            }
                            if (i26 != 0) {
                                f12 = 0;
                            }
                            if (i12 != 0) {
                                interfaceC0457hG = AbstractC0460k.g(0);
                            }
                            if ((i21 & 128) != 0) {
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
                                j3 = (androidx.compose.foundation.gestures.r) objJ;
                                c0691n2.q(false);
                                i10 &= -29360129;
                            }
                            if (i14 != 0) {
                                int i27 = i10;
                                z10 = z12;
                                i18 = i27;
                                f10 = f12;
                                j = j3;
                                z13 = true;
                            } else {
                                int i28 = i10;
                                z10 = z12;
                                i18 = i28;
                                f10 = f12;
                                j = j3;
                            }
                        } else {
                            c0691n2.N();
                            if (i23 != 0) {
                                i10 &= -897;
                            }
                            if ((i21 & 128) != 0) {
                                i10 &= -29360129;
                            }
                            int i29 = i10;
                            z10 = z12;
                            i18 = i29;
                            f10 = f12;
                            j = j3;
                            pVar2 = pVar;
                        }
                        c0691n2.r();
                        Orientation orientation = Orientation.Vertical;
                        float fA = interfaceC0457hG.a();
                        int i30 = i18 >> 3;
                        c0691n2.U(-1267076841);
                        c0691n2.U(1618982084);
                        zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                        objJ2 = c0691n2.J();
                        if (!zF2 || objJ2 == t3) {
                            sVar = null;
                            objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                                final /* synthetic */ s $columns;
                                final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                    this.$horizontalArrangement = interfaceC0457hG;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                                }

                                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                    if (T.a.i(j9) == Integer.MAX_VALUE) {
                                        throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                    }
                                    U u5 = this.$contentPadding;
                                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                    float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                    T.a.i(j9);
                                    bVar.L(fG);
                                    bVar.L(this.$horizontalArrangement.a());
                                    throw null;
                                }
                            });
                            c0691n2.d0(objJ2);
                        } else {
                            sVar = null;
                        }
                        c0691n2.q(false);
                        c0691n2.q(false);
                        int i31 = i18 << 3;
                        function1 = function2;
                        androidx.compose.ui.p pVar5 = pVar2;
                        i19 = iV;
                        r rVar2 = rVarB;
                        boolean z14 = z13;
                        c0691n = c0691n2;
                        u3 = w;
                        g.a(rVar2, orientation, (a) objJ2, pVar5, u3, z10, j, z14, f10, fA, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i31 & 57344) | (i31 & 458752) | (i30 & 3670016) | (i30 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                        float f14 = f10;
                        j2 = j;
                        f11 = f14;
                        pVar3 = pVar5;
                        z11 = z14;
                        rVar = rVar2;
                        interfaceC0457h = interfaceC0457hG;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                        }
                    }
                    i16 = 805306368;
                    i10 |= i16;
                    if (i23 == 4) {
                        pVar = pVar4;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        interfaceC0457h = interfaceC0457hG;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                        }
                    }
                    pVar = pVar4;
                    c0691n2.P();
                    i17 = iV & 1;
                    T t8 = C0681i.f10754a;
                    if (i17 != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f15 = 0;
                            w = new W(f15, f15, f15, f15);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i210 = i10;
                            z10 = z12;
                            i18 = i210;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i211 = i10;
                            z10 = z12;
                            i18 = i211;
                            f10 = f12;
                            j = j3;
                        }
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f16 = 0;
                            w = new W(f16, f16, f16, f16);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i212 = i10;
                            z10 = z12;
                            i18 = i212;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i213 = i10;
                            z10 = z12;
                            i18 = i213;
                            f10 = f12;
                            j = j3;
                        }
                    }
                    c0691n2.r();
                    Orientation orientation2 = Orientation.Vertical;
                    float fA2 = interfaceC0457hG.a();
                    int i32 = i18 >> 3;
                    c0691n2.U(-1267076841);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    int i33 = i18 << 3;
                    function1 = function2;
                    androidx.compose.ui.p pVar6 = pVar2;
                    i19 = iV;
                    r rVar3 = rVarB;
                    boolean z15 = z13;
                    c0691n = c0691n2;
                    u3 = w;
                    g.a(rVar3, orientation2, (a) objJ2, pVar6, u3, z10, j, z15, f10, fA2, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i33 & 57344) | (i33 & 458752) | (i32 & 3670016) | (i32 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                    float f17 = f10;
                    j2 = j;
                    f11 = f17;
                    pVar3 = pVar6;
                    z11 = z15;
                    rVar = rVar3;
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                i15 = 100663296;
                i10 |= i15;
                if ((i21 & 512) != 0) {
                    if ((1879048192 & iV) == 0) {
                        if (c0691n2.h(function2)) {
                            i16 = 536870912;
                        } else {
                            i16 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    if (i23 == 4) {
                        pVar = pVar4;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        interfaceC0457h = interfaceC0457hG;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                        }
                    }
                    pVar = pVar4;
                    c0691n2.P();
                    i17 = iV & 1;
                    T t10 = C0681i.f10754a;
                    if (i17 != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f18 = 0;
                            w = new W(f18, f18, f18, f18);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i214 = i10;
                            z10 = z12;
                            i18 = i214;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i215 = i10;
                            z10 = z12;
                            i18 = i215;
                            f10 = f12;
                            j = j3;
                        }
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f19 = 0;
                            w = new W(f19, f19, f19, f19);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i216 = i10;
                            z10 = z12;
                            i18 = i216;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i217 = i10;
                            z10 = z12;
                            i18 = i217;
                            f10 = f12;
                            j = j3;
                        }
                    }
                    c0691n2.r();
                    Orientation orientation3 = Orientation.Vertical;
                    float fA3 = interfaceC0457hG.a();
                    int i34 = i18 >> 3;
                    c0691n2.U(-1267076841);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    int i35 = i18 << 3;
                    function1 = function2;
                    androidx.compose.ui.p pVar7 = pVar2;
                    i19 = iV;
                    r rVar4 = rVarB;
                    boolean z16 = z13;
                    c0691n = c0691n2;
                    u3 = w;
                    g.a(rVar4, orientation3, (a) objJ2, pVar7, u3, z10, j, z16, f10, fA3, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i35 & 57344) | (i35 & 458752) | (i34 & 3670016) | (i34 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                    float f110 = f10;
                    j2 = j;
                    f11 = f110;
                    pVar3 = pVar7;
                    z11 = z16;
                    rVar = rVar4;
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                i16 = 805306368;
                i10 |= i16;
                if (i23 == 4) {
                    pVar = pVar4;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                pVar = pVar4;
                c0691n2.P();
                i17 = iV & 1;
                T t11 = C0681i.f10754a;
                if (i17 != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f111 = 0;
                        w = new W(f111, f111, f111, f111);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i218 = i10;
                        z10 = z12;
                        i18 = i218;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i219 = i10;
                        z10 = z12;
                        i18 = i219;
                        f10 = f12;
                        j = j3;
                    }
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f112 = 0;
                        w = new W(f112, f112, f112, f112);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i2110 = i10;
                        z10 = z12;
                        i18 = i2110;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i2111 = i10;
                        z10 = z12;
                        i18 = i2111;
                        f10 = f12;
                        j = j3;
                    }
                }
                c0691n2.r();
                Orientation orientation4 = Orientation.Vertical;
                float fA4 = interfaceC0457hG.a();
                int i36 = i18 >> 3;
                c0691n2.U(-1267076841);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                int i37 = i18 << 3;
                function1 = function2;
                androidx.compose.ui.p pVar8 = pVar2;
                i19 = iV;
                r rVar5 = rVarB;
                boolean z17 = z13;
                c0691n = c0691n2;
                u3 = w;
                g.a(rVar5, orientation4, (a) objJ2, pVar8, u3, z10, j, z17, f10, fA4, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i37 & 57344) | (i37 & 458752) | (i36 & 3670016) | (i36 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                float f113 = f10;
                j2 = j;
                f11 = f113;
                pVar3 = pVar8;
                z11 = z17;
                rVar = rVar5;
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            i13 = 1572864;
            i10 |= i13;
            if ((iV & 29360128) == 0) {
                if ((i21 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i10 |= i20;
            }
            i14 = i21 & 256;
            if (i14 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z13)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                }
                if ((i21 & 512) != 0) {
                    if ((1879048192 & iV) == 0) {
                        if (c0691n2.h(function2)) {
                            i16 = 536870912;
                        } else {
                            i16 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    if (i23 == 4) {
                        pVar = pVar4;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        interfaceC0457h = interfaceC0457hG;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                        }
                    }
                    pVar = pVar4;
                    c0691n2.P();
                    i17 = iV & 1;
                    T t12 = C0681i.f10754a;
                    if (i17 != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f114 = 0;
                            w = new W(f114, f114, f114, f114);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i2112 = i10;
                            z10 = z12;
                            i18 = i2112;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i2113 = i10;
                            z10 = z12;
                            i18 = i2113;
                            f10 = f12;
                            j = j3;
                        }
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f115 = 0;
                            w = new W(f115, f115, f115, f115);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i2114 = i10;
                            z10 = z12;
                            i18 = i2114;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i2115 = i10;
                            z10 = z12;
                            i18 = i2115;
                            f10 = f12;
                            j = j3;
                        }
                    }
                    c0691n2.r();
                    Orientation orientation5 = Orientation.Vertical;
                    float fA5 = interfaceC0457hG.a();
                    int i38 = i18 >> 3;
                    c0691n2.U(-1267076841);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    int i39 = i18 << 3;
                    function1 = function2;
                    androidx.compose.ui.p pVar9 = pVar2;
                    i19 = iV;
                    r rVar6 = rVarB;
                    boolean z18 = z13;
                    c0691n = c0691n2;
                    u3 = w;
                    g.a(rVar6, orientation5, (a) objJ2, pVar9, u3, z10, j, z18, f10, fA5, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i39 & 57344) | (i39 & 458752) | (i38 & 3670016) | (i38 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                    float f116 = f10;
                    j2 = j;
                    f11 = f116;
                    pVar3 = pVar9;
                    z11 = z18;
                    rVar = rVar6;
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                i16 = 805306368;
                i10 |= i16;
                if (i23 == 4) {
                    pVar = pVar4;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                pVar = pVar4;
                c0691n2.P();
                i17 = iV & 1;
                T t13 = C0681i.f10754a;
                if (i17 != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f117 = 0;
                        w = new W(f117, f117, f117, f117);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i2116 = i10;
                        z10 = z12;
                        i18 = i2116;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i2117 = i10;
                        z10 = z12;
                        i18 = i2117;
                        f10 = f12;
                        j = j3;
                    }
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f118 = 0;
                        w = new W(f118, f118, f118, f118);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i2118 = i10;
                        z10 = z12;
                        i18 = i2118;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i2119 = i10;
                        z10 = z12;
                        i18 = i2119;
                        f10 = f12;
                        j = j3;
                    }
                }
                c0691n2.r();
                Orientation orientation6 = Orientation.Vertical;
                float fA6 = interfaceC0457hG.a();
                int i310 = i18 >> 3;
                c0691n2.U(-1267076841);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                int i311 = i18 << 3;
                function1 = function2;
                androidx.compose.ui.p pVar10 = pVar2;
                i19 = iV;
                r rVar7 = rVarB;
                boolean z19 = z13;
                c0691n = c0691n2;
                u3 = w;
                g.a(rVar7, orientation6, (a) objJ2, pVar10, u3, z10, j, z19, f10, fA6, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i311 & 57344) | (i311 & 458752) | (i310 & 3670016) | (i310 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                float f119 = f10;
                j2 = j;
                f11 = f119;
                pVar3 = pVar10;
                z11 = z19;
                rVar = rVar7;
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            i15 = 100663296;
            i10 |= i15;
            if ((i21 & 512) != 0) {
                if ((1879048192 & iV) == 0) {
                    if (c0691n2.h(function2)) {
                        i16 = 536870912;
                    } else {
                        i16 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                if (i23 == 4) {
                    pVar = pVar4;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                pVar = pVar4;
                c0691n2.P();
                i17 = iV & 1;
                T t14 = C0681i.f10754a;
                if (i17 != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f1110 = 0;
                        w = new W(f1110, f1110, f1110, f1110);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i21110 = i10;
                        z10 = z12;
                        i18 = i21110;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i21111 = i10;
                        z10 = z12;
                        i18 = i21111;
                        f10 = f12;
                        j = j3;
                    }
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f1111 = 0;
                        w = new W(f1111, f1111, f1111, f1111);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i21112 = i10;
                        z10 = z12;
                        i18 = i21112;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i21113 = i10;
                        z10 = z12;
                        i18 = i21113;
                        f10 = f12;
                        j = j3;
                    }
                }
                c0691n2.r();
                Orientation orientation7 = Orientation.Vertical;
                float fA7 = interfaceC0457hG.a();
                int i312 = i18 >> 3;
                c0691n2.U(-1267076841);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                int i313 = i18 << 3;
                function1 = function2;
                androidx.compose.ui.p pVar11 = pVar2;
                i19 = iV;
                r rVar8 = rVarB;
                boolean z110 = z13;
                c0691n = c0691n2;
                u3 = w;
                g.a(rVar8, orientation7, (a) objJ2, pVar11, u3, z10, j, z110, f10, fA7, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i313 & 57344) | (i313 & 458752) | (i312 & 3670016) | (i312 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                float f1112 = f10;
                j2 = j;
                f11 = f1112;
                pVar3 = pVar11;
                z11 = z110;
                rVar = rVar8;
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            i16 = 805306368;
            i10 |= i16;
            if (i23 == 4) {
                pVar = pVar4;
                if ((1533916891 & i10) != 306783378) {
                }
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            pVar = pVar4;
            c0691n2.P();
            i17 = iV & 1;
            T t15 = C0681i.f10754a;
            if (i17 != 0) {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f1113 = 0;
                    w = new W(f1113, f1113, f1113, f1113);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i21114 = i10;
                    z10 = z12;
                    i18 = i21114;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i21115 = i10;
                    z10 = z12;
                    i18 = i21115;
                    f10 = f12;
                    j = j3;
                }
            } else {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f1114 = 0;
                    w = new W(f1114, f1114, f1114, f1114);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i21116 = i10;
                    z10 = z12;
                    i18 = i21116;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i21117 = i10;
                    z10 = z12;
                    i18 = i21117;
                    f10 = f12;
                    j = j3;
                }
            }
            c0691n2.r();
            Orientation orientation8 = Orientation.Vertical;
            float fA8 = interfaceC0457hG.a();
            int i314 = i18 >> 3;
            c0691n2.U(-1267076841);
            c0691n2.U(1618982084);
            zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
            objJ2 = c0691n2.J();
            if (zF2) {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            } else {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            c0691n2.q(false);
            int i315 = i18 << 3;
            function1 = function2;
            androidx.compose.ui.p pVar12 = pVar2;
            i19 = iV;
            r rVar9 = rVarB;
            boolean z111 = z13;
            c0691n = c0691n2;
            u3 = w;
            g.a(rVar9, orientation8, (a) objJ2, pVar12, u3, z10, j, z111, f10, fA8, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i315 & 57344) | (i315 & 458752) | (i314 & 3670016) | (i314 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
            float f1115 = f10;
            j2 = j;
            f11 = f1115;
            pVar3 = pVar12;
            z11 = z111;
            rVar = rVar9;
            interfaceC0457h = interfaceC0457hG;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
            }
        }
        i11 = 196608;
        i10 |= i11;
        i12 = i21 & 64;
        if (i12 != 0) {
            if ((iV & 3670016) == 0) {
                if (c0691n2.f(interfaceC0457hG)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
            }
            if ((iV & 29360128) == 0) {
                if ((i21 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i10 |= i20;
            }
            i14 = i21 & 256;
            if (i14 != 0) {
                if ((iV & 234881024) == 0) {
                    if (c0691n2.g(z13)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                }
                if ((i21 & 512) != 0) {
                    if ((1879048192 & iV) == 0) {
                        if (c0691n2.h(function2)) {
                            i16 = 536870912;
                        } else {
                            i16 = ClientDefaults.MAX_MSG_SIZE;
                        }
                    }
                    if (i23 == 4) {
                        pVar = pVar4;
                        if ((1533916891 & i10) != 306783378) {
                        }
                        interfaceC0457h = interfaceC0457hG;
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                        }
                    }
                    pVar = pVar4;
                    c0691n2.P();
                    i17 = iV & 1;
                    T t16 = C0681i.f10754a;
                    if (i17 != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f1116 = 0;
                            w = new W(f1116, f1116, f1116, f1116);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i21118 = i10;
                            z10 = z12;
                            i18 = i21118;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i21119 = i10;
                            z10 = z12;
                            i18 = i21119;
                            f10 = f12;
                            j = j3;
                        }
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i23 != 0) {
                            rVarB = g.b(c0691n2);
                            i10 &= -897;
                        }
                        if (i24 != 0) {
                            float f1117 = 0;
                            w = new W(f1117, f1117, f1117, f1117);
                        }
                        if (i25 != 0) {
                            z12 = false;
                        }
                        if (i26 != 0) {
                            f12 = 0;
                        }
                        if (i12 != 0) {
                            interfaceC0457hG = AbstractC0460k.g(0);
                        }
                        if ((i21 & 128) != 0) {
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
                            j3 = (androidx.compose.foundation.gestures.r) objJ;
                            c0691n2.q(false);
                            i10 &= -29360129;
                        }
                        if (i14 != 0) {
                            int i211110 = i10;
                            z10 = z12;
                            i18 = i211110;
                            f10 = f12;
                            j = j3;
                            z13 = true;
                        } else {
                            int i211111 = i10;
                            z10 = z12;
                            i18 = i211111;
                            f10 = f12;
                            j = j3;
                        }
                    }
                    c0691n2.r();
                    Orientation orientation9 = Orientation.Vertical;
                    float fA9 = interfaceC0457hG.a();
                    int i316 = i18 >> 3;
                    c0691n2.U(-1267076841);
                    c0691n2.U(1618982084);
                    zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                    objJ2 = c0691n2.J();
                    if (zF2) {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    } else {
                        sVar = null;
                        objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                            final /* synthetic */ s $columns;
                            final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$horizontalArrangement = interfaceC0457hG;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                            public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                                if (T.a.i(j9) == Integer.MAX_VALUE) {
                                    throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                                }
                                U u5 = this.$contentPadding;
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                                T.a.i(j9);
                                bVar.L(fG);
                                bVar.L(this.$horizontalArrangement.a());
                                throw null;
                            }
                        });
                        c0691n2.d0(objJ2);
                    }
                    c0691n2.q(false);
                    c0691n2.q(false);
                    int i317 = i18 << 3;
                    function1 = function2;
                    androidx.compose.ui.p pVar13 = pVar2;
                    i19 = iV;
                    r rVar10 = rVarB;
                    boolean z112 = z13;
                    c0691n = c0691n2;
                    u3 = w;
                    g.a(rVar10, orientation9, (a) objJ2, pVar13, u3, z10, j, z112, f10, fA9, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i317 & 57344) | (i317 & 458752) | (i316 & 3670016) | (i316 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                    float f1118 = f10;
                    j2 = j;
                    f11 = f1118;
                    pVar3 = pVar13;
                    z11 = z112;
                    rVar = rVar10;
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                i16 = 805306368;
                i10 |= i16;
                if (i23 == 4) {
                    pVar = pVar4;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                pVar = pVar4;
                c0691n2.P();
                i17 = iV & 1;
                T t17 = C0681i.f10754a;
                if (i17 != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f1119 = 0;
                        w = new W(f1119, f1119, f1119, f1119);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i211112 = i10;
                        z10 = z12;
                        i18 = i211112;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i211113 = i10;
                        z10 = z12;
                        i18 = i211113;
                        f10 = f12;
                        j = j3;
                    }
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f11110 = 0;
                        w = new W(f11110, f11110, f11110, f11110);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i211114 = i10;
                        z10 = z12;
                        i18 = i211114;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i211115 = i10;
                        z10 = z12;
                        i18 = i211115;
                        f10 = f12;
                        j = j3;
                    }
                }
                c0691n2.r();
                Orientation orientation10 = Orientation.Vertical;
                float fA10 = interfaceC0457hG.a();
                int i318 = i18 >> 3;
                c0691n2.U(-1267076841);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                int i319 = i18 << 3;
                function1 = function2;
                androidx.compose.ui.p pVar14 = pVar2;
                i19 = iV;
                r rVar11 = rVarB;
                boolean z113 = z13;
                c0691n = c0691n2;
                u3 = w;
                g.a(rVar11, orientation10, (a) objJ2, pVar14, u3, z10, j, z113, f10, fA10, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i319 & 57344) | (i319 & 458752) | (i318 & 3670016) | (i318 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                float f11111 = f10;
                j2 = j;
                f11 = f11111;
                pVar3 = pVar14;
                z11 = z113;
                rVar = rVar11;
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            i15 = 100663296;
            i10 |= i15;
            if ((i21 & 512) != 0) {
                if ((1879048192 & iV) == 0) {
                    if (c0691n2.h(function2)) {
                        i16 = 536870912;
                    } else {
                        i16 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                if (i23 == 4) {
                    pVar = pVar4;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                pVar = pVar4;
                c0691n2.P();
                i17 = iV & 1;
                T t18 = C0681i.f10754a;
                if (i17 != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f11112 = 0;
                        w = new W(f11112, f11112, f11112, f11112);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i211116 = i10;
                        z10 = z12;
                        i18 = i211116;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i211117 = i10;
                        z10 = z12;
                        i18 = i211117;
                        f10 = f12;
                        j = j3;
                    }
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f11113 = 0;
                        w = new W(f11113, f11113, f11113, f11113);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i211118 = i10;
                        z10 = z12;
                        i18 = i211118;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i211119 = i10;
                        z10 = z12;
                        i18 = i211119;
                        f10 = f12;
                        j = j3;
                    }
                }
                c0691n2.r();
                Orientation orientation11 = Orientation.Vertical;
                float fA11 = interfaceC0457hG.a();
                int i3110 = i18 >> 3;
                c0691n2.U(-1267076841);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                int i3111 = i18 << 3;
                function1 = function2;
                androidx.compose.ui.p pVar15 = pVar2;
                i19 = iV;
                r rVar12 = rVarB;
                boolean z114 = z13;
                c0691n = c0691n2;
                u3 = w;
                g.a(rVar12, orientation11, (a) objJ2, pVar15, u3, z10, j, z114, f10, fA11, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i3111 & 57344) | (i3111 & 458752) | (i3110 & 3670016) | (i3110 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                float f11114 = f10;
                j2 = j;
                f11 = f11114;
                pVar3 = pVar15;
                z11 = z114;
                rVar = rVar12;
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            i16 = 805306368;
            i10 |= i16;
            if (i23 == 4) {
                pVar = pVar4;
                if ((1533916891 & i10) != 306783378) {
                }
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            pVar = pVar4;
            c0691n2.P();
            i17 = iV & 1;
            T t19 = C0681i.f10754a;
            if (i17 != 0) {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f11115 = 0;
                    w = new W(f11115, f11115, f11115, f11115);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i2111110 = i10;
                    z10 = z12;
                    i18 = i2111110;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i2111111 = i10;
                    z10 = z12;
                    i18 = i2111111;
                    f10 = f12;
                    j = j3;
                }
            } else {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f11116 = 0;
                    w = new W(f11116, f11116, f11116, f11116);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i2111112 = i10;
                    z10 = z12;
                    i18 = i2111112;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i2111113 = i10;
                    z10 = z12;
                    i18 = i2111113;
                    f10 = f12;
                    j = j3;
                }
            }
            c0691n2.r();
            Orientation orientation12 = Orientation.Vertical;
            float fA12 = interfaceC0457hG.a();
            int i3112 = i18 >> 3;
            c0691n2.U(-1267076841);
            c0691n2.U(1618982084);
            zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
            objJ2 = c0691n2.J();
            if (zF2) {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            } else {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            c0691n2.q(false);
            int i3113 = i18 << 3;
            function1 = function2;
            androidx.compose.ui.p pVar16 = pVar2;
            i19 = iV;
            r rVar13 = rVarB;
            boolean z115 = z13;
            c0691n = c0691n2;
            u3 = w;
            g.a(rVar13, orientation12, (a) objJ2, pVar16, u3, z10, j, z115, f10, fA12, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i3113 & 57344) | (i3113 & 458752) | (i3112 & 3670016) | (i3112 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
            float f11117 = f10;
            j2 = j;
            f11 = f11117;
            pVar3 = pVar16;
            z11 = z115;
            rVar = rVar13;
            interfaceC0457h = interfaceC0457hG;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
            }
        }
        i13 = 1572864;
        i10 |= i13;
        if ((iV & 29360128) == 0) {
            if ((i21 & 128) == 0) {
                i20 = 4194304;
            } else {
                i20 = 4194304;
            }
            i10 |= i20;
        }
        i14 = i21 & 256;
        if (i14 != 0) {
            if ((iV & 234881024) == 0) {
                if (c0691n2.g(z13)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
            }
            if ((i21 & 512) != 0) {
                if ((1879048192 & iV) == 0) {
                    if (c0691n2.h(function2)) {
                        i16 = 536870912;
                    } else {
                        i16 = ClientDefaults.MAX_MSG_SIZE;
                    }
                }
                if (i23 == 4) {
                    pVar = pVar4;
                    if ((1533916891 & i10) != 306783378) {
                    }
                    interfaceC0457h = interfaceC0457hG;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                    }
                }
                pVar = pVar4;
                c0691n2.P();
                i17 = iV & 1;
                T t110 = C0681i.f10754a;
                if (i17 != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f11118 = 0;
                        w = new W(f11118, f11118, f11118, f11118);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i2111114 = i10;
                        z10 = z12;
                        i18 = i2111114;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i2111115 = i10;
                        z10 = z12;
                        i18 = i2111115;
                        f10 = f12;
                        j = j3;
                    }
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i23 != 0) {
                        rVarB = g.b(c0691n2);
                        i10 &= -897;
                    }
                    if (i24 != 0) {
                        float f11119 = 0;
                        w = new W(f11119, f11119, f11119, f11119);
                    }
                    if (i25 != 0) {
                        z12 = false;
                    }
                    if (i26 != 0) {
                        f12 = 0;
                    }
                    if (i12 != 0) {
                        interfaceC0457hG = AbstractC0460k.g(0);
                    }
                    if ((i21 & 128) != 0) {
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
                        j3 = (androidx.compose.foundation.gestures.r) objJ;
                        c0691n2.q(false);
                        i10 &= -29360129;
                    }
                    if (i14 != 0) {
                        int i2111116 = i10;
                        z10 = z12;
                        i18 = i2111116;
                        f10 = f12;
                        j = j3;
                        z13 = true;
                    } else {
                        int i2111117 = i10;
                        z10 = z12;
                        i18 = i2111117;
                        f10 = f12;
                        j = j3;
                    }
                }
                c0691n2.r();
                Orientation orientation13 = Orientation.Vertical;
                float fA13 = interfaceC0457hG.a();
                int i3114 = i18 >> 3;
                c0691n2.U(-1267076841);
                c0691n2.U(1618982084);
                zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
                objJ2 = c0691n2.J();
                if (zF2) {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                } else {
                    sVar = null;
                    objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                        final /* synthetic */ s $columns;
                        final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$horizontalArrangement = interfaceC0457hG;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                            if (T.a.i(j9) == Integer.MAX_VALUE) {
                                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                            }
                            U u5 = this.$contentPadding;
                            LayoutDirection layoutDirection = LayoutDirection.Ltr;
                            float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                            T.a.i(j9);
                            bVar.L(fG);
                            bVar.L(this.$horizontalArrangement.a());
                            throw null;
                        }
                    });
                    c0691n2.d0(objJ2);
                }
                c0691n2.q(false);
                c0691n2.q(false);
                int i3115 = i18 << 3;
                function1 = function2;
                androidx.compose.ui.p pVar17 = pVar2;
                i19 = iV;
                r rVar14 = rVarB;
                boolean z116 = z13;
                c0691n = c0691n2;
                u3 = w;
                g.a(rVar14, orientation13, (a) objJ2, pVar17, u3, z10, j, z116, f10, fA13, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i3115 & 57344) | (i3115 & 458752) | (i3114 & 3670016) | (i3114 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
                float f111110 = f10;
                j2 = j;
                f11 = f111110;
                pVar3 = pVar17;
                z11 = z116;
                rVar = rVar14;
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            i16 = 805306368;
            i10 |= i16;
            if (i23 == 4) {
                pVar = pVar4;
                if ((1533916891 & i10) != 306783378) {
                }
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            pVar = pVar4;
            c0691n2.P();
            i17 = iV & 1;
            T t111 = C0681i.f10754a;
            if (i17 != 0) {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f111111 = 0;
                    w = new W(f111111, f111111, f111111, f111111);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i2111118 = i10;
                    z10 = z12;
                    i18 = i2111118;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i2111119 = i10;
                    z10 = z12;
                    i18 = i2111119;
                    f10 = f12;
                    j = j3;
                }
            } else {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f111112 = 0;
                    w = new W(f111112, f111112, f111112, f111112);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i21111110 = i10;
                    z10 = z12;
                    i18 = i21111110;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i21111111 = i10;
                    z10 = z12;
                    i18 = i21111111;
                    f10 = f12;
                    j = j3;
                }
            }
            c0691n2.r();
            Orientation orientation14 = Orientation.Vertical;
            float fA14 = interfaceC0457hG.a();
            int i3116 = i18 >> 3;
            c0691n2.U(-1267076841);
            c0691n2.U(1618982084);
            zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
            objJ2 = c0691n2.J();
            if (zF2) {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            } else {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            c0691n2.q(false);
            int i3117 = i18 << 3;
            function1 = function2;
            androidx.compose.ui.p pVar18 = pVar2;
            i19 = iV;
            r rVar15 = rVarB;
            boolean z117 = z13;
            c0691n = c0691n2;
            u3 = w;
            g.a(rVar15, orientation14, (a) objJ2, pVar18, u3, z10, j, z117, f10, fA14, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i3117 & 57344) | (i3117 & 458752) | (i3116 & 3670016) | (i3116 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
            float f111113 = f10;
            j2 = j;
            f11 = f111113;
            pVar3 = pVar18;
            z11 = z117;
            rVar = rVar15;
            interfaceC0457h = interfaceC0457hG;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
            }
        }
        i15 = 100663296;
        i10 |= i15;
        if ((i21 & 512) != 0) {
            if ((1879048192 & iV) == 0) {
                if (c0691n2.h(function2)) {
                    i16 = 536870912;
                } else {
                    i16 = ClientDefaults.MAX_MSG_SIZE;
                }
            }
            if (i23 == 4) {
                pVar = pVar4;
                if ((1533916891 & i10) != 306783378) {
                }
                interfaceC0457h = interfaceC0457hG;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
                }
            }
            pVar = pVar4;
            c0691n2.P();
            i17 = iV & 1;
            T t112 = C0681i.f10754a;
            if (i17 != 0) {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f111114 = 0;
                    w = new W(f111114, f111114, f111114, f111114);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i21111112 = i10;
                    z10 = z12;
                    i18 = i21111112;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i21111113 = i10;
                    z10 = z12;
                    i18 = i21111113;
                    f10 = f12;
                    j = j3;
                }
            } else {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i23 != 0) {
                    rVarB = g.b(c0691n2);
                    i10 &= -897;
                }
                if (i24 != 0) {
                    float f111115 = 0;
                    w = new W(f111115, f111115, f111115, f111115);
                }
                if (i25 != 0) {
                    z12 = false;
                }
                if (i26 != 0) {
                    f12 = 0;
                }
                if (i12 != 0) {
                    interfaceC0457hG = AbstractC0460k.g(0);
                }
                if ((i21 & 128) != 0) {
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
                    j3 = (androidx.compose.foundation.gestures.r) objJ;
                    c0691n2.q(false);
                    i10 &= -29360129;
                }
                if (i14 != 0) {
                    int i21111114 = i10;
                    z10 = z12;
                    i18 = i21111114;
                    f10 = f12;
                    j = j3;
                    z13 = true;
                } else {
                    int i21111115 = i10;
                    z10 = z12;
                    i18 = i21111115;
                    f10 = f12;
                    j = j3;
                }
            }
            c0691n2.r();
            Orientation orientation15 = Orientation.Vertical;
            float fA15 = interfaceC0457hG.a();
            int i3118 = i18 >> 3;
            c0691n2.U(-1267076841);
            c0691n2.U(1618982084);
            zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
            objJ2 = c0691n2.J();
            if (zF2) {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            } else {
                sVar = null;
                objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                    final /* synthetic */ s $columns;
                    final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$horizontalArrangement = interfaceC0457hG;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                        if (T.a.i(j9) == Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                        }
                        U u5 = this.$contentPadding;
                        LayoutDirection layoutDirection = LayoutDirection.Ltr;
                        float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                        T.a.i(j9);
                        bVar.L(fG);
                        bVar.L(this.$horizontalArrangement.a());
                        throw null;
                    }
                });
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            c0691n2.q(false);
            int i3119 = i18 << 3;
            function1 = function2;
            androidx.compose.ui.p pVar19 = pVar2;
            i19 = iV;
            r rVar16 = rVarB;
            boolean z118 = z13;
            c0691n = c0691n2;
            u3 = w;
            g.a(rVar16, orientation15, (a) objJ2, pVar19, u3, z10, j, z118, f10, fA15, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i3119 & 57344) | (i3119 & 458752) | (i3118 & 3670016) | (i3118 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
            float f111116 = f10;
            j2 = j;
            f11 = f111116;
            pVar3 = pVar19;
            z11 = z118;
            rVar = rVar16;
            interfaceC0457h = interfaceC0457hG;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
            }
        }
        i16 = 805306368;
        i10 |= i16;
        if (i23 == 4) {
            pVar = pVar4;
            if ((1533916891 & i10) != 306783378) {
            }
            interfaceC0457h = interfaceC0457hG;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
            }
        }
        pVar = pVar4;
        c0691n2.P();
        i17 = iV & 1;
        T t113 = C0681i.f10754a;
        if (i17 != 0) {
            if (i22 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            } else {
                pVar2 = pVar;
            }
            if (i23 != 0) {
                rVarB = g.b(c0691n2);
                i10 &= -897;
            }
            if (i24 != 0) {
                float f111117 = 0;
                w = new W(f111117, f111117, f111117, f111117);
            }
            if (i25 != 0) {
                z12 = false;
            }
            if (i26 != 0) {
                f12 = 0;
            }
            if (i12 != 0) {
                interfaceC0457hG = AbstractC0460k.g(0);
            }
            if ((i21 & 128) != 0) {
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
                j3 = (androidx.compose.foundation.gestures.r) objJ;
                c0691n2.q(false);
                i10 &= -29360129;
            }
            if (i14 != 0) {
                int i21111116 = i10;
                z10 = z12;
                i18 = i21111116;
                f10 = f12;
                j = j3;
                z13 = true;
            } else {
                int i21111117 = i10;
                z10 = z12;
                i18 = i21111117;
                f10 = f12;
                j = j3;
            }
        } else {
            if (i22 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            } else {
                pVar2 = pVar;
            }
            if (i23 != 0) {
                rVarB = g.b(c0691n2);
                i10 &= -897;
            }
            if (i24 != 0) {
                float f111118 = 0;
                w = new W(f111118, f111118, f111118, f111118);
            }
            if (i25 != 0) {
                z12 = false;
            }
            if (i26 != 0) {
                f12 = 0;
            }
            if (i12 != 0) {
                interfaceC0457hG = AbstractC0460k.g(0);
            }
            if ((i21 & 128) != 0) {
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
                j3 = (androidx.compose.foundation.gestures.r) objJ;
                c0691n2.q(false);
                i10 &= -29360129;
            }
            if (i14 != 0) {
                int i21111118 = i10;
                z10 = z12;
                i18 = i21111118;
                f10 = f12;
                j = j3;
                z13 = true;
            } else {
                int i21111119 = i10;
                z10 = z12;
                i18 = i21111119;
                f10 = f12;
                j = j3;
            }
        }
        c0691n2.r();
        Orientation orientation16 = Orientation.Vertical;
        float fA16 = interfaceC0457hG.a();
        int i31110 = i18 >> 3;
        c0691n2.U(-1267076841);
        c0691n2.U(1618982084);
        zF2 = c0691n2.f(interfaceC0457hG) | c0691n2.f(null) | c0691n2.f(w);
        objJ2 = c0691n2.J();
        if (zF2) {
            sVar = null;
            objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                final /* synthetic */ s $columns;
                final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$horizontalArrangement = interfaceC0457hG;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                    if (T.a.i(j9) == Integer.MAX_VALUE) {
                        throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                    }
                    U u5 = this.$contentPadding;
                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                    float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                    T.a.i(j9);
                    bVar.L(fG);
                    bVar.L(this.$horizontalArrangement.a());
                    throw null;
                }
            });
            c0691n2.d0(objJ2);
        } else {
            sVar = null;
            objJ2 = new p(new Function2(sVar, interfaceC0457hG) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$rememberColumnSlots$1$1
                final /* synthetic */ s $columns;
                final /* synthetic */ InterfaceC0457h $horizontalArrangement;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$horizontalArrangement = interfaceC0457hG;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m109invoke0kLqBqw((T.b) obj, ((T.a) obj2).f4778a);
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final q m109invoke0kLqBqw(T.b bVar, long j9) {
                    if (T.a.i(j9) == Integer.MAX_VALUE) {
                        throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
                    }
                    U u5 = this.$contentPadding;
                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                    float fG = AbstractC0451b.g(this.$contentPadding, layoutDirection) + AbstractC0451b.h(u5, layoutDirection);
                    T.a.i(j9);
                    bVar.L(fG);
                    bVar.L(this.$horizontalArrangement.a());
                    throw null;
                }
            });
            c0691n2.d0(objJ2);
        }
        c0691n2.q(false);
        c0691n2.q(false);
        int i31111 = i18 << 3;
        function1 = function2;
        androidx.compose.ui.p pVar110 = pVar2;
        i19 = iV;
        r rVar17 = rVarB;
        boolean z119 = z13;
        c0691n = c0691n2;
        u3 = w;
        g.a(rVar17, orientation16, (a) objJ2, pVar110, u3, z10, j, z119, f10, fA16, function1, c0691n, ((i18 << 6) & 7168) | 56 | (i31111 & 57344) | (i31111 & 458752) | (i31110 & 3670016) | (i31110 & 29360128) | ((i18 << 9) & 234881024), (i18 >> 27) & 14, 0);
        float f111119 = f10;
        j2 = j;
        f11 = f111119;
        pVar3 = pVar110;
        z11 = z119;
        rVar = rVar17;
        interfaceC0457h = interfaceC0457hG;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new LazyStaggeredGridDslKt$LazyVerticalStaggeredGrid$1(sVar, pVar3, rVar, u3, z10, f11, interfaceC0457h, j2, z11, function1, i19, i21);
        }
    }
}
