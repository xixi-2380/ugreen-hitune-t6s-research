package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y3 f10572a = new y3();

    /* JADX WARN: Code duplicated, block: B:85:0x016d  */
    /* JADX WARN: Code duplicated, block: B:98:0x019c  */
    public final void a(final InputPhase inputPhase, final long j, final long j2, final p051dc.o oVar, final boolean z10, final p051dc.s sVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-995111872);
        if ((i3 & 6) == 0) {
            i10 = (c0691n2.f(inputPhase) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n2.e(j) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n2.e(j2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n2.h(oVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n2.g(z10) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n2.h(sVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            androidx.compose.animation.core.W wA = AbstractC0374b.A(inputPhase, "TextFieldInputState", c0691n2, (i10 & 14) | 48, 0);
            C0682i0 c0682i0 = wA.c;
            TextFieldTransitionScope$Transition$labelProgress$2 textFieldTransitionScope$Transition$labelProgress$2 = new p051dc.o() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$labelProgress$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i11) {
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-4765522);
                    androidx.compose.animation.core.Y yX = AbstractC0374b.x(150, 0, null, 6);
                    c0691n3.q(false);
                    return yX;
                }
            };
            c0691n2.U(-1338768149);
            androidx.compose.animation.core.a0 a0Var = androidx.compose.animation.core.b0.f8220a;
            c0691n2.U(-142660079);
            InputPhase inputPhase2 = (InputPhase) wA.b();
            c0691n2.U(240378898);
            int[] iArr = x3.f10556a;
            int i11 = iArr[inputPhase2.ordinal()];
            float f15 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (i11 == 1) {
                f10 = 1.0f;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            c0691n2.q(false);
            Float fValueOf = Float.valueOf(f10);
            InputPhase inputPhase3 = (InputPhase) c0682i0.getValue();
            c0691n2.U(240378898);
            int i12 = iArr[inputPhase3.ordinal()];
            if (i12 == 1) {
                f11 = 1.0f;
            } else if (i12 != 2) {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            c0691n2.q(false);
            androidx.compose.animation.core.V vQ = AbstractC0374b.q(wA, fValueOf, Float.valueOf(f11), (InterfaceC0394w) textFieldTransitionScope$Transition$labelProgress$2.invoke((Object) wA.c(), (Object) c0691n2, (Object) 0), a0Var, c0691n2);
            c0691n2.q(false);
            c0691n2.q(false);
            TextFieldTransitionScope$Transition$placeholderOpacity$2 textFieldTransitionScope$Transition$placeholderOpacity$2 = new p051dc.o() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$placeholderOpacity$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i13) {
                    InterfaceC0394w y6;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-1635067817);
                    InputPhase inputPhase4 = InputPhase.Focused;
                    InputPhase inputPhase5 = InputPhase.UnfocusedEmpty;
                    if (t3.c(inputPhase4, inputPhase5)) {
                        y6 = AbstractC0374b.x(67, 0, AbstractC0393v.f8275d, 2);
                    } else {
                        y6 = (t3.c(inputPhase5, inputPhase4) || t3.c(InputPhase.UnfocusedNotEmpty, inputPhase5)) ? new androidx.compose.animation.core.Y(83, 67, AbstractC0393v.f8275d) : AbstractC0374b.w(7, null);
                    }
                    c0691n3.q(false);
                    return y6;
                }
            };
            c0691n2.U(-1338768149);
            c0691n2.U(-142660079);
            InputPhase inputPhase4 = (InputPhase) wA.b();
            c0691n2.U(2067512179);
            int i13 = iArr[inputPhase4.ordinal()];
            if (i13 == 1) {
                f12 = 1.0f;
            } else {
                if (i13 != 2) {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z10) {
                    f12 = 1.0f;
                }
                f12 = 0.0f;
            }
            c0691n2.q(false);
            Float fValueOf2 = Float.valueOf(f12);
            InputPhase inputPhase5 = (InputPhase) c0682i0.getValue();
            c0691n2.U(2067512179);
            int i14 = iArr[inputPhase5.ordinal()];
            if (i14 == 1) {
                f13 = 1.0f;
            } else {
                if (i14 != 2) {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z10) {
                    f13 = 1.0f;
                }
                f13 = 0.0f;
            }
            c0691n2.q(false);
            androidx.compose.animation.core.V vQ2 = AbstractC0374b.q(wA, fValueOf2, Float.valueOf(f13), (InterfaceC0394w) textFieldTransitionScope$Transition$placeholderOpacity$2.invoke((Object) wA.c(), (Object) c0691n2, (Object) 0), a0Var, c0691n2);
            c0691n2.q(false);
            c0691n2.q(false);
            TextFieldTransitionScope$Transition$prefixSuffixOpacity$2 textFieldTransitionScope$Transition$prefixSuffixOpacity$2 = new p051dc.o() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$prefixSuffixOpacity$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i15) {
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(1189967029);
                    androidx.compose.animation.core.Y yX = AbstractC0374b.x(150, 0, null, 6);
                    c0691n3.q(false);
                    return yX;
                }
            };
            c0691n2.U(-1338768149);
            c0691n2.U(-142660079);
            InputPhase inputPhase6 = (InputPhase) wA.b();
            c0691n2.U(5829913);
            int i15 = iArr[inputPhase6.ordinal()];
            if (i15 == 1) {
                f14 = 1.0f;
            } else {
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z10) {
                    f14 = 0.0f;
                }
                f14 = 1.0f;
            }
            c0691n2.q(false);
            Float fValueOf3 = Float.valueOf(f14);
            InputPhase inputPhase7 = (InputPhase) c0682i0.getValue();
            c0691n2.U(5829913);
            int i16 = iArr[inputPhase7.ordinal()];
            if (i16 == 1) {
                f15 = 1.0f;
            } else {
                if (i16 != 2) {
                    if (i16 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z10) {
                }
                f15 = 1.0f;
            }
            c0691n2.q(false);
            androidx.compose.animation.core.V vQ3 = AbstractC0374b.q(wA, fValueOf3, Float.valueOf(f15), (InterfaceC0394w) textFieldTransitionScope$Transition$prefixSuffixOpacity$2.invoke((Object) wA.c(), (Object) c0691n2, (Object) 0), a0Var, c0691n2);
            c0691n2.q(false);
            c0691n2.q(false);
            TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$2 = new p051dc.o() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i17) {
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(2041936647);
                    androidx.compose.animation.core.Y yX = AbstractC0374b.x(150, 0, null, 6);
                    c0691n3.q(false);
                    return yX;
                }
            };
            c0691n2.U(-1939694975);
            InputPhase inputPhase8 = (InputPhase) c0682i0.getValue();
            c0691n2.U(-1468066062);
            long j3 = iArr[inputPhase8.ordinal()] == 1 ? j : j2;
            c0691n2.q(false);
            androidx.compose.ui.graphics.colorspace.c cVarF = C0737u.f(j3);
            c0691n2.U(1157296644);
            boolean zF = c0691n2.f(cVarF);
            Object objJ = c0691n2.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zF || objJ == t3) {
                objJ = (androidx.compose.animation.core.Z) androidx.compose.animation.r.f8295a.invoke(cVarF);
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            androidx.compose.animation.core.Z z11 = (androidx.compose.animation.core.Z) objJ;
            c0691n2.U(-142660079);
            InputPhase inputPhase9 = (InputPhase) wA.b();
            c0691n2.U(-1468066062);
            long j9 = iArr[inputPhase9.ordinal()] == 1 ? j : j2;
            c0691n2.q(false);
            C0737u c0737u = new C0737u(j9);
            InputPhase inputPhase10 = (InputPhase) c0682i0.getValue();
            c0691n2.U(-1468066062);
            long j10 = iArr[inputPhase10.ordinal()] == 1 ? j : j2;
            c0691n2.q(false);
            androidx.compose.animation.core.V vQ4 = AbstractC0374b.q(wA, c0737u, new C0737u(j10), (InterfaceC0394w) textFieldTransitionScope$Transition$labelTextStyleColor$2.invoke((Object) wA.c(), (Object) c0691n2, (Object) 0), z11, c0691n2);
            c0691n2.q(false);
            c0691n2.q(false);
            TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$2 = new p051dc.o() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$labelContentColor$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t8, InterfaceC0683j interfaceC0683j2, int i17) {
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(766065458);
                    androidx.compose.animation.core.Y yX = AbstractC0374b.x(150, 0, null, 6);
                    c0691n3.q(false);
                    return yX;
                }
            };
            int i17 = (i10 & 7168) | 384;
            c0691n2.U(-1939694975);
            androidx.compose.ui.graphics.colorspace.c cVarF2 = C0737u.f(((C0737u) oVar.invoke(c0682i0.getValue(), c0691n2, Integer.valueOf((i17 >> 6) & 112))).f11265a);
            c0691n2.U(1157296644);
            boolean zF2 = c0691n2.f(cVarF2);
            Object objJ2 = c0691n2.J();
            if (zF2 || objJ2 == t3) {
                objJ2 = (androidx.compose.animation.core.Z) androidx.compose.animation.r.f8295a.invoke(cVarF2);
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            c0691n2.U(-142660079);
            int i18 = ((((i17 << 3) & 57344) | 3136) >> 9) & 112;
            androidx.compose.animation.core.V vQ5 = AbstractC0374b.q(wA, oVar.invoke(wA.b(), c0691n2, Integer.valueOf(i18)), oVar.invoke(c0682i0.getValue(), c0691n2, Integer.valueOf(i18)), (InterfaceC0394w) textFieldTransitionScope$Transition$labelContentColor$2.invoke((Object) wA.c(), (Object) c0691n2, (Object) 0), (androidx.compose.animation.core.Z) objJ2, c0691n2);
            c0691n2.q(false);
            c0691n2.q(false);
            sVar.invoke(Float.valueOf(((Number) vQ.f8187h.getValue()).floatValue()), new C0737u(((C0737u) vQ4.f8187h.getValue()).f11265a), new C0737u(((C0737u) vQ5.f8187h.getValue()).f11265a), Float.valueOf(((Number) vQ2.f8187h.getValue()).floatValue()), Float.valueOf(((Number) vQ3.f8187h.getValue()).floatValue()), c0691n2, Integer.valueOf(458752 & i10));
            c0691n = c0691n2;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    this.$tmp0_rcvr.a(inputPhase, j, j2, oVar, z10, sVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
