package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.C0727j;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.state.ToggleableState;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p285y.AbstractC2189d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10068b = 20;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10069d;

    static {
        float f10 = 2;
        f10067a = f10;
        c = f10;
        f10069d = f10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final boolean z10, final ToggleableState toggleableState, final androidx.compose.ui.p pVar, final W w, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        float f10;
        float f11;
        float f12;
        long j;
        boolean z11;
        androidx.compose.runtime.Q0 q0N;
        long j2;
        boolean z12;
        androidx.compose.runtime.Q0 q0N2;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2007131616);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(toggleableState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.f(pVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.f(w) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.animation.core.W wA = AbstractC0374b.A(toggleableState, null, c0691n, (i10 >> 3) & 14, 2);
            C0682i0 c0682i0 = wA.c;
            CheckboxKt$CheckboxImpl$checkDrawFraction$1 checkboxKt$CheckboxImpl$checkDrawFraction$1 = new p051dc.o() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$checkDrawFraction$1
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i11) {
                    InterfaceC0394w m2;
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(1373301606);
                    Object objB = t3.b();
                    ToggleableState toggleableState2 = ToggleableState.Off;
                    if (objB == toggleableState2) {
                        m2 = AbstractC0374b.x(100, 0, null, 6);
                    } else {
                        m2 = t3.a() == toggleableState2 ? new androidx.compose.animation.core.M(100) : AbstractC0374b.w(7, null);
                    }
                    c0691n2.q(false);
                    return m2;
                }
            };
            c0691n.U(-1338768149);
            androidx.compose.animation.core.a0 a0Var = androidx.compose.animation.core.b0.f8220a;
            c0691n.U(-142660079);
            ToggleableState toggleableState2 = (ToggleableState) wA.b();
            c0691n.U(1800065638);
            int[] iArr = X.f10061a;
            int i11 = iArr[toggleableState2.ordinal()];
            float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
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
            c0691n.q(false);
            Float fValueOf = Float.valueOf(f10);
            ToggleableState toggleableState3 = (ToggleableState) c0682i0.getValue();
            c0691n.U(1800065638);
            int i12 = iArr[toggleableState3.ordinal()];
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
            c0691n.q(false);
            final androidx.compose.animation.core.V vQ = AbstractC0374b.q(wA, fValueOf, Float.valueOf(f11), (InterfaceC0394w) checkboxKt$CheckboxImpl$checkDrawFraction$1.invoke((Object) wA.c(), (Object) c0691n, (Object) 0), a0Var, c0691n);
            c0691n.q(false);
            c0691n.q(false);
            CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1 checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1 = new p051dc.o() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i13) {
                    InterfaceC0394w m2;
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-1324481169);
                    Object objB = t3.b();
                    ToggleableState toggleableState4 = ToggleableState.Off;
                    if (objB == toggleableState4) {
                        m2 = new androidx.compose.animation.core.M(0);
                    } else {
                        m2 = t3.a() == toggleableState4 ? new androidx.compose.animation.core.M(100) : AbstractC0374b.x(100, 0, null, 6);
                    }
                    c0691n2.q(false);
                    return m2;
                }
            };
            c0691n.U(-1338768149);
            c0691n.U(-142660079);
            ToggleableState toggleableState4 = (ToggleableState) wA.b();
            c0691n.U(-1426969489);
            int i13 = iArr[toggleableState4.ordinal()];
            if (i13 == 1 || i13 == 2) {
                f12 = 0.0f;
            } else {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f12 = 1.0f;
            }
            c0691n.q(false);
            Float fValueOf2 = Float.valueOf(f12);
            ToggleableState toggleableState5 = (ToggleableState) c0682i0.getValue();
            c0691n.U(-1426969489);
            int i14 = iArr[toggleableState5.ordinal()];
            if (i14 != 1 && i14 != 2) {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f13 = 1.0f;
            }
            c0691n.q(false);
            final androidx.compose.animation.core.V vQ2 = AbstractC0374b.q(wA, fValueOf2, Float.valueOf(f13), (InterfaceC0394w) checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1.invoke((Object) wA.c(), (Object) c0691n, (Object) 0), a0Var, c0691n);
            c0691n.q(false);
            c0691n.q(false);
            c0691n.U(-661291556);
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = new U();
                c0691n.d0(objJ);
            }
            final U u3 = (U) objJ;
            c0691n.q(false);
            w.getClass();
            c0691n.U(-507585681);
            ToggleableState toggleableState6 = ToggleableState.Off;
            final androidx.compose.runtime.Q0 q0A = androidx.compose.animation.K.a(toggleableState == toggleableState6 ? w.f10042b : w.f10041a, AbstractC0374b.x(toggleableState == toggleableState6 ? 100 : 50, 0, null, 6), c0691n, 0);
            c0691n.q(false);
            c0691n.U(360729865);
            if (z10) {
                int i15 = V.f10038a[toggleableState.ordinal()];
                if (i15 == 1 || i15 == 2) {
                    j = w.c;
                } else {
                    if (i15 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    j = w.f10043d;
                }
            } else {
                int i16 = V.f10038a[toggleableState.ordinal()];
                if (i16 == 1) {
                    j = w.f10044e;
                } else if (i16 == 2) {
                    j = w.f10046g;
                } else {
                    if (i16 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    j = w.f10045f;
                }
            }
            if (z10) {
                c0691n.U(1143723294);
                z11 = false;
                q0N = androidx.compose.animation.K.a(j, AbstractC0374b.x(toggleableState == toggleableState6 ? 100 : 50, 0, null, 6), c0691n, 0);
                c0691n.q(false);
            } else {
                z11 = false;
                c0691n.U(1143723480);
                q0N = C0663c.N(new C0737u(j), c0691n);
                c0691n.q(false);
            }
            c0691n.q(z11);
            c0691n.U(1009643462);
            if (z10) {
                int i17 = V.f10038a[toggleableState.ordinal()];
                if (i17 == 1 || i17 == 2) {
                    j2 = w.f10047h;
                } else {
                    if (i17 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    j2 = w.f10048i;
                }
            } else {
                int i18 = V.f10038a[toggleableState.ordinal()];
                if (i18 == 1) {
                    j2 = w.j;
                } else if (i18 == 2) {
                    j2 = w.f10049l;
                } else {
                    if (i18 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    j2 = w.k;
                }
            }
            if (z10) {
                c0691n.U(1209374481);
                int i19 = toggleableState == toggleableState6 ? 100 : 50;
                z12 = false;
                q0N2 = androidx.compose.animation.K.a(j2, AbstractC0374b.x(i19, 0, null, 6), c0691n, 0);
                c0691n.q(false);
            } else {
                z12 = false;
                c0691n.U(1209374667);
                q0N2 = C0663c.N(new C0737u(j2), c0691n);
                c0691n.q(false);
            }
            c0691n.q(z12);
            androidx.compose.ui.p pVarH = androidx.compose.foundation.layout.j0.h(androidx.compose.foundation.layout.j0.r(pVar, androidx.compose.ui.b.f11019d, 2), f10068b);
            c0691n.U(-661291243);
            boolean zF = c0691n.f(q0N) | c0691n.f(q0N2) | c0691n.f(q0A) | c0691n.f(vQ) | c0691n.f(vQ2);
            Object objJ2 = c0691n.J();
            if (zF || objJ2 == t3) {
                final androidx.compose.runtime.Q0 q3 = q0N2;
                final androidx.compose.runtime.Q0 q6 = q0N;
                objJ2 = new Function1() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((G.e) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(G.e eVar) {
                        float f14;
                        float f15;
                        float fFloor = (float) Math.floor(eVar.k0(Y.c));
                        long j3 = ((C0737u) q6.getValue()).f11265a;
                        long j9 = ((C0737u) q3.getValue()).f11265a;
                        float fK0 = eVar.k0(Y.f10069d);
                        float f16 = fFloor / 2.0f;
                        G.i iVar = new G.i(fFloor, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30);
                        float fD = F.f.d(eVar.c());
                        boolean zC = C0737u.c(j3, j9);
                        G.h hVar = G.h.f2096a;
                        if (zC) {
                            G.e.w(eVar, j3, 0L, com.bumptech.glide.d.a(fD, fD), Q3.l.a(fK0, fK0), hVar, 226);
                            f15 = fFloor;
                            f14 = 0.0f;
                        } else {
                            long jB = p000a.a.b(fFloor, fFloor);
                            float f17 = fD - (2 * fFloor);
                            long jA = com.bumptech.glide.d.a(f17, f17);
                            float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, fK0 - fFloor);
                            f14 = 0.0f;
                            f15 = fFloor;
                            G.e.w(eVar, j3, jB, jA, Q3.l.a(fMax, fMax), hVar, 224);
                            float f18 = fD - f15;
                            float f19 = fK0 - f16;
                            G.e.w(eVar, j9, p000a.a.b(f16, f16), com.bumptech.glide.d.a(f18, f18), Q3.l.a(f19, f19), iVar, 224);
                        }
                        long j10 = ((C0737u) q0A.getValue()).f11265a;
                        float fFloatValue = ((Number) vQ.getValue()).floatValue();
                        float fFloatValue2 = ((Number) vQ2.getValue()).floatValue();
                        U u5 = u3;
                        G.i iVar2 = new G.i(f15, CropImageView.DEFAULT_ASPECT_RATIO, 2, 0, 26);
                        float fD2 = F.f.d(eVar.c());
                        float fK = ve.a.K(0.4f, 0.5f, fFloatValue2);
                        float fK2 = ve.a.K(0.7f, 0.5f, fFloatValue2);
                        float fK3 = ve.a.K(0.5f, 0.5f, fFloatValue2);
                        float fK4 = ve.a.K(0.3f, 0.5f, fFloatValue2);
                        u5.f10020a.e();
                        C0726i c0726i = u5.f10020a;
                        c0726i.f11241a.moveTo(0.2f * fD2, fK3 * fD2);
                        c0726i.c(fK * fD2, fK2 * fD2);
                        c0726i.c(0.8f * fD2, fD2 * fK4);
                        C0727j c0727j = u5.f10021b;
                        c0727j.f11244a.setPath(c0726i != null ? c0726i.f11241a : null, false);
                        C0726i c0726i2 = u5.c;
                        c0726i2.e();
                        c0727j.a(f14, c0727j.f11244a.getLength() * fFloatValue, c0726i2);
                        G.e.s0(eVar, u5.c, j10, CropImageView.DEFAULT_ASPECT_RATIO, iVar2, 52);
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            AbstractC0446i.b(pVarH, (Function1) objJ2, c0691n, 0);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                    Y.a(z10, toggleableState, pVar, w, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0151  */
    /* JADX WARN: Code duplicated, block: B:104:0x015a  */
    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9 A[PHI: r3 r4 r5 r9
  0x00e9: PHI (r3v26 int) = (r3v16 int), (r3v28 int) binds: [B:92:0x0104, B:82:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r4v14 boolean) = (r4v8 boolean), (r4v16 boolean) binds: [B:92:0x0104, B:82:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r5v12 androidx.compose.ui.p) = (r5v3 androidx.compose.ui.p), (r5v2 androidx.compose.ui.p) binds: [B:92:0x0104, B:82:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r9v10 androidx.compose.material3.W) = (r9v7 androidx.compose.material3.W), (r9v6 androidx.compose.material3.W) binds: [B:92:0x0104, B:82:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:99:0x012e  */
    public static final void b(final ToggleableState toggleableState, final p051dc.a aVar, androidx.compose.ui.p pVar, boolean z10, W w, androidx.compose.foundation.interaction.m mVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        ToggleableState toggleableState2;
        int i11;
        androidx.compose.ui.p pVar2;
        int i12;
        boolean z11;
        int i13;
        W wB;
        int i14;
        androidx.compose.foundation.interaction.m mVar2;
        int i15;
        int i16;
        androidx.compose.ui.p pVar3;
        boolean z12;
        Object objJ;
        int i17;
        androidx.compose.foundation.interaction.m mVar3;
        W w3;
        androidx.compose.ui.p pVar4;
        boolean z13;
        boolean z14;
        androidx.compose.ui.p pVarD;
        final boolean z15;
        final W w10;
        final androidx.compose.ui.p pVar5;
        final androidx.compose.foundation.interaction.m mVar4;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1608358065);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            toggleableState2 = toggleableState;
        } else if ((i3 & 6) == 0) {
            toggleableState2 = toggleableState;
            i11 = (c0691n.f(toggleableState2) ? 4 : 2) | i3;
        } else {
            toggleableState2 = toggleableState;
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.h(aVar) ? 32 : 16;
        }
        int i18 = i10 & 4;
        if (i18 == 0) {
            if ((i3 & 384) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i3 & 3072) == 0) {
                    z11 = z10;
                    if (c0691n.g(z11)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        wB = w;
                        int i19 = c0691n.f(wB) ? 16384 : 8192;
                        i11 |= i19;
                    } else {
                        wB = w;
                    }
                    i11 |= i19;
                } else {
                    wB = w;
                }
                i14 = i10 & 32;
                if (i14 != 0) {
                    if ((196608 & i3) == 0) {
                        mVar2 = mVar;
                        if (c0691n.f(mVar2)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    if ((74899 & i11) == 74898 || !c0691n.z()) {
                        c0691n.P();
                        i16 = i3 & 1;
                        pVar3 = androidx.compose.ui.m.f11532a;
                        if (i16 != 0 || c0691n.y()) {
                            if (i18 != 0) {
                                pVar2 = pVar3;
                            }
                            if (i12 != 0) {
                                z12 = true;
                            } else {
                                z12 = z10;
                            }
                            if ((i10 & 16) != 0) {
                                i11 &= -57345;
                                wB = AbstractC0581j.B(c0691n);
                            }
                            if (i14 != 0) {
                                c0691n.U(1797978171);
                                objJ = c0691n.J();
                                if (objJ == C0681i.f10754a) {
                                    objJ = androidx.appcompat.widget.d1.g(c0691n);
                                }
                                c0691n.q(false);
                                i17 = i11;
                                mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                                w3 = wB;
                                pVar4 = pVar2;
                            }
                            c0691n.r();
                            c0691n.U(1797978252);
                            if (aVar != null) {
                                z14 = false;
                                boolean z16 = z12;
                                pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z16, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                                z13 = z16;
                            } else {
                                z13 = z12;
                                z14 = false;
                                pVarD = pVar3;
                            }
                            mVar2 = mVar3;
                            c0691n.q(z14);
                            if (aVar != null) {
                                androidx.compose.runtime.R0 r3 = AbstractC0627s1.f10485a;
                                pVar3 = MinimumInteractiveModifier.f9944a;
                            }
                            W w11 = w3;
                            a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w11, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                            z15 = z13;
                            w10 = w11;
                            pVar5 = pVar4;
                        } else {
                            c0691n.N();
                            if ((i10 & 16) != 0) {
                                i11 &= -57345;
                            }
                            z12 = z10;
                        }
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                        c0691n.r();
                        c0691n.U(1797978252);
                        if (aVar != null) {
                            z14 = false;
                            boolean z17 = z12;
                            pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z17, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                            z13 = z17;
                        } else {
                            z13 = z12;
                            z14 = false;
                            pVarD = pVar3;
                        }
                        mVar2 = mVar3;
                        c0691n.q(z14);
                        if (aVar != null) {
                            androidx.compose.runtime.R0 r5 = AbstractC0627s1.f10485a;
                            pVar3 = MinimumInteractiveModifier.f9944a;
                        }
                        W w12 = w3;
                        a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w12, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                        z15 = z13;
                        w10 = w12;
                        pVar5 = pVar4;
                    } else {
                        c0691n.N();
                        pVar5 = pVar2;
                        z15 = z11;
                        w10 = wB;
                    }
                    mVar4 = mVar2;
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                                Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 196608;
                mVar2 = mVar;
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    i16 = i3 & 1;
                    pVar3 = androidx.compose.ui.m.f11532a;
                    if (i16 != 0) {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(1797978252);
                    if (aVar != null) {
                        z14 = false;
                        boolean z18 = z12;
                        pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z18, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                        z13 = z18;
                    } else {
                        z13 = z12;
                        z14 = false;
                        pVarD = pVar3;
                    }
                    mVar2 = mVar3;
                    c0691n.q(z14);
                    if (aVar != null) {
                        androidx.compose.runtime.R0 r8 = AbstractC0627s1.f10485a;
                        pVar3 = MinimumInteractiveModifier.f9944a;
                    }
                    W w13 = w3;
                    a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w13, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    z15 = z13;
                    w10 = w13;
                    pVar5 = pVar4;
                } else {
                    c0691n.P();
                    i16 = i3 & 1;
                    pVar3 = androidx.compose.ui.m.f11532a;
                    if (i16 != 0) {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(1797978252);
                    if (aVar != null) {
                        z14 = false;
                        boolean z19 = z12;
                        pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z19, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                        z13 = z19;
                    } else {
                        z13 = z12;
                        z14 = false;
                        pVarD = pVar3;
                    }
                    mVar2 = mVar3;
                    c0691n.q(z14);
                    if (aVar != null) {
                        androidx.compose.runtime.R0 r10 = AbstractC0627s1.f10485a;
                        pVar3 = MinimumInteractiveModifier.f9944a;
                    }
                    W w14 = w3;
                    a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w14, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    z15 = z13;
                    w10 = w14;
                    pVar5 = pVar4;
                }
                mVar4 = mVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            z11 = z10;
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    wB = w;
                    if (c0691n.f(wB)) {
                    }
                    i11 |= i19;
                } else {
                    wB = w;
                }
                i11 |= i19;
            } else {
                wB = w;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i3) == 0) {
                    mVar2 = mVar;
                    if (c0691n.f(mVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    i16 = i3 & 1;
                    pVar3 = androidx.compose.ui.m.f11532a;
                    if (i16 != 0) {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(1797978252);
                    if (aVar != null) {
                        z14 = false;
                        boolean z110 = z12;
                        pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z110, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                        z13 = z110;
                    } else {
                        z13 = z12;
                        z14 = false;
                        pVarD = pVar3;
                    }
                    mVar2 = mVar3;
                    c0691n.q(z14);
                    if (aVar != null) {
                        androidx.compose.runtime.R0 r11 = AbstractC0627s1.f10485a;
                        pVar3 = MinimumInteractiveModifier.f9944a;
                    }
                    W w15 = w3;
                    a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w15, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    z15 = z13;
                    w10 = w15;
                    pVar5 = pVar4;
                } else {
                    c0691n.P();
                    i16 = i3 & 1;
                    pVar3 = androidx.compose.ui.m.f11532a;
                    if (i16 != 0) {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(1797978252);
                    if (aVar != null) {
                        z14 = false;
                        boolean z111 = z12;
                        pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z111, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                        z13 = z111;
                    } else {
                        z13 = z12;
                        z14 = false;
                        pVarD = pVar3;
                    }
                    mVar2 = mVar3;
                    c0691n.q(z14);
                    if (aVar != null) {
                        androidx.compose.runtime.R0 r12 = AbstractC0627s1.f10485a;
                        pVar3 = MinimumInteractiveModifier.f9944a;
                    }
                    W w16 = w3;
                    a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w16, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    z15 = z13;
                    w10 = w16;
                    pVar5 = pVar4;
                }
                mVar4 = mVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 196608;
            mVar2 = mVar;
            if ((74899 & i11) == 74898) {
                c0691n.P();
                i16 = i3 & 1;
                pVar3 = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                c0691n.U(1797978252);
                if (aVar != null) {
                    z14 = false;
                    boolean z112 = z12;
                    pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z112, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                    z13 = z112;
                } else {
                    z13 = z12;
                    z14 = false;
                    pVarD = pVar3;
                }
                mVar2 = mVar3;
                c0691n.q(z14);
                if (aVar != null) {
                    androidx.compose.runtime.R0 r13 = AbstractC0627s1.f10485a;
                    pVar3 = MinimumInteractiveModifier.f9944a;
                }
                W w17 = w3;
                a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w17, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                z15 = z13;
                w10 = w17;
                pVar5 = pVar4;
            } else {
                c0691n.P();
                i16 = i3 & 1;
                pVar3 = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                c0691n.U(1797978252);
                if (aVar != null) {
                    z14 = false;
                    boolean z113 = z12;
                    pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z113, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                    z13 = z113;
                } else {
                    z13 = z12;
                    z14 = false;
                    pVarD = pVar3;
                }
                mVar2 = mVar3;
                c0691n.q(z14);
                if (aVar != null) {
                    androidx.compose.runtime.R0 r14 = AbstractC0627s1.f10485a;
                    pVar3 = MinimumInteractiveModifier.f9944a;
                }
                W w18 = w3;
                a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w18, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                z15 = z13;
                w10 = w18;
                pVar5 = pVar4;
            }
            mVar4 = mVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                        Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        pVar2 = pVar;
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i3 & 3072) == 0) {
                z11 = z10;
                if (c0691n.g(z11)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    wB = w;
                    if (c0691n.f(wB)) {
                    }
                    i11 |= i19;
                } else {
                    wB = w;
                }
                i11 |= i19;
            } else {
                wB = w;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i3) == 0) {
                    mVar2 = mVar;
                    if (c0691n.f(mVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                if ((74899 & i11) == 74898) {
                    c0691n.P();
                    i16 = i3 & 1;
                    pVar3 = androidx.compose.ui.m.f11532a;
                    if (i16 != 0) {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(1797978252);
                    if (aVar != null) {
                        z14 = false;
                        boolean z114 = z12;
                        pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z114, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                        z13 = z114;
                    } else {
                        z13 = z12;
                        z14 = false;
                        pVarD = pVar3;
                    }
                    mVar2 = mVar3;
                    c0691n.q(z14);
                    if (aVar != null) {
                        androidx.compose.runtime.R0 r15 = AbstractC0627s1.f10485a;
                        pVar3 = MinimumInteractiveModifier.f9944a;
                    }
                    W w19 = w3;
                    a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w19, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    z15 = z13;
                    w10 = w19;
                    pVar5 = pVar4;
                } else {
                    c0691n.P();
                    i16 = i3 & 1;
                    pVar3 = androidx.compose.ui.m.f11532a;
                    if (i16 != 0) {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    } else {
                        if (i18 != 0) {
                            pVar2 = pVar3;
                        }
                        if (i12 != 0) {
                            z12 = true;
                        } else {
                            z12 = z10;
                        }
                        if ((i10 & 16) != 0) {
                            i11 &= -57345;
                            wB = AbstractC0581j.B(c0691n);
                        }
                        if (i14 != 0) {
                            c0691n.U(1797978171);
                            objJ = c0691n.J();
                            if (objJ == C0681i.f10754a) {
                                objJ = androidx.appcompat.widget.d1.g(c0691n);
                            }
                            c0691n.q(false);
                            i17 = i11;
                            mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                            w3 = wB;
                            pVar4 = pVar2;
                        } else {
                            i17 = i11;
                            pVar4 = pVar2;
                            w3 = wB;
                            mVar3 = mVar2;
                        }
                    }
                    c0691n.r();
                    c0691n.U(1797978252);
                    if (aVar != null) {
                        z14 = false;
                        boolean z115 = z12;
                        pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z115, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                        z13 = z115;
                    } else {
                        z13 = z12;
                        z14 = false;
                        pVarD = pVar3;
                    }
                    mVar2 = mVar3;
                    c0691n.q(z14);
                    if (aVar != null) {
                        androidx.compose.runtime.R0 r16 = AbstractC0627s1.f10485a;
                        pVar3 = MinimumInteractiveModifier.f9944a;
                    }
                    W w110 = w3;
                    a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w110, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    z15 = z13;
                    w10 = w110;
                    pVar5 = pVar4;
                }
                mVar4 = mVar2;
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 196608;
            mVar2 = mVar;
            if ((74899 & i11) == 74898) {
                c0691n.P();
                i16 = i3 & 1;
                pVar3 = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                c0691n.U(1797978252);
                if (aVar != null) {
                    z14 = false;
                    boolean z116 = z12;
                    pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z116, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                    z13 = z116;
                } else {
                    z13 = z12;
                    z14 = false;
                    pVarD = pVar3;
                }
                mVar2 = mVar3;
                c0691n.q(z14);
                if (aVar != null) {
                    androidx.compose.runtime.R0 r17 = AbstractC0627s1.f10485a;
                    pVar3 = MinimumInteractiveModifier.f9944a;
                }
                W w111 = w3;
                a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w111, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                z15 = z13;
                w10 = w111;
                pVar5 = pVar4;
            } else {
                c0691n.P();
                i16 = i3 & 1;
                pVar3 = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                c0691n.U(1797978252);
                if (aVar != null) {
                    z14 = false;
                    boolean z117 = z12;
                    pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z117, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                    z13 = z117;
                } else {
                    z13 = z12;
                    z14 = false;
                    pVarD = pVar3;
                }
                mVar2 = mVar3;
                c0691n.q(z14);
                if (aVar != null) {
                    androidx.compose.runtime.R0 r18 = AbstractC0627s1.f10485a;
                    pVar3 = MinimumInteractiveModifier.f9944a;
                }
                W w112 = w3;
                a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w112, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                z15 = z13;
                w10 = w112;
                pVar5 = pVar4;
            }
            mVar4 = mVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                        Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 3072;
        z11 = z10;
        if ((i3 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                wB = w;
                if (c0691n.f(wB)) {
                }
                i11 |= i19;
            } else {
                wB = w;
            }
            i11 |= i19;
        } else {
            wB = w;
        }
        i14 = i10 & 32;
        if (i14 != 0) {
            if ((196608 & i3) == 0) {
                mVar2 = mVar;
                if (c0691n.f(mVar2)) {
                    i15 = 131072;
                } else {
                    i15 = DataUtil.SIZE_64K;
                }
                i11 |= i15;
            }
            if ((74899 & i11) == 74898) {
                c0691n.P();
                i16 = i3 & 1;
                pVar3 = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                c0691n.U(1797978252);
                if (aVar != null) {
                    z14 = false;
                    boolean z118 = z12;
                    pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z118, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                    z13 = z118;
                } else {
                    z13 = z12;
                    z14 = false;
                    pVarD = pVar3;
                }
                mVar2 = mVar3;
                c0691n.q(z14);
                if (aVar != null) {
                    androidx.compose.runtime.R0 r19 = AbstractC0627s1.f10485a;
                    pVar3 = MinimumInteractiveModifier.f9944a;
                }
                W w113 = w3;
                a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w113, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                z15 = z13;
                w10 = w113;
                pVar5 = pVar4;
            } else {
                c0691n.P();
                i16 = i3 & 1;
                pVar3 = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                } else {
                    if (i18 != 0) {
                        pVar2 = pVar3;
                    }
                    if (i12 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if ((i10 & 16) != 0) {
                        i11 &= -57345;
                        wB = AbstractC0581j.B(c0691n);
                    }
                    if (i14 != 0) {
                        c0691n.U(1797978171);
                        objJ = c0691n.J();
                        if (objJ == C0681i.f10754a) {
                            objJ = androidx.appcompat.widget.d1.g(c0691n);
                        }
                        c0691n.q(false);
                        i17 = i11;
                        mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                        w3 = wB;
                        pVar4 = pVar2;
                    } else {
                        i17 = i11;
                        pVar4 = pVar2;
                        w3 = wB;
                        mVar3 = mVar2;
                    }
                }
                c0691n.r();
                c0691n.U(1797978252);
                if (aVar != null) {
                    z14 = false;
                    boolean z119 = z12;
                    pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z119, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                    z13 = z119;
                } else {
                    z13 = z12;
                    z14 = false;
                    pVarD = pVar3;
                }
                mVar2 = mVar3;
                c0691n.q(z14);
                if (aVar != null) {
                    androidx.compose.runtime.R0 r110 = AbstractC0627s1.f10485a;
                    pVar3 = MinimumInteractiveModifier.f9944a;
                }
                W w114 = w3;
                a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w114, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                z15 = z13;
                w10 = w114;
                pVar5 = pVar4;
            }
            mVar4 = mVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                        Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 196608;
        mVar2 = mVar;
        if ((74899 & i11) == 74898) {
            c0691n.P();
            i16 = i3 & 1;
            pVar3 = androidx.compose.ui.m.f11532a;
            if (i16 != 0) {
                if (i18 != 0) {
                    pVar2 = pVar3;
                }
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    wB = AbstractC0581j.B(c0691n);
                }
                if (i14 != 0) {
                    c0691n.U(1797978171);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    i17 = i11;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    w3 = wB;
                    pVar4 = pVar2;
                } else {
                    i17 = i11;
                    pVar4 = pVar2;
                    w3 = wB;
                    mVar3 = mVar2;
                }
            } else {
                if (i18 != 0) {
                    pVar2 = pVar3;
                }
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    wB = AbstractC0581j.B(c0691n);
                }
                if (i14 != 0) {
                    c0691n.U(1797978171);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    i17 = i11;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    w3 = wB;
                    pVar4 = pVar2;
                } else {
                    i17 = i11;
                    pVar4 = pVar2;
                    w3 = wB;
                    mVar3 = mVar2;
                }
            }
            c0691n.r();
            c0691n.U(1797978252);
            if (aVar != null) {
                z14 = false;
                boolean z1110 = z12;
                pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z1110, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                z13 = z1110;
            } else {
                z13 = z12;
                z14 = false;
                pVarD = pVar3;
            }
            mVar2 = mVar3;
            c0691n.q(z14);
            if (aVar != null) {
                androidx.compose.runtime.R0 r111 = AbstractC0627s1.f10485a;
                pVar3 = MinimumInteractiveModifier.f9944a;
            }
            W w115 = w3;
            a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w115, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
            z15 = z13;
            w10 = w115;
            pVar5 = pVar4;
        } else {
            c0691n.P();
            i16 = i3 & 1;
            pVar3 = androidx.compose.ui.m.f11532a;
            if (i16 != 0) {
                if (i18 != 0) {
                    pVar2 = pVar3;
                }
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    wB = AbstractC0581j.B(c0691n);
                }
                if (i14 != 0) {
                    c0691n.U(1797978171);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    i17 = i11;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    w3 = wB;
                    pVar4 = pVar2;
                } else {
                    i17 = i11;
                    pVar4 = pVar2;
                    w3 = wB;
                    mVar3 = mVar2;
                }
            } else {
                if (i18 != 0) {
                    pVar2 = pVar3;
                }
                if (i12 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if ((i10 & 16) != 0) {
                    i11 &= -57345;
                    wB = AbstractC0581j.B(c0691n);
                }
                if (i14 != 0) {
                    c0691n.U(1797978171);
                    objJ = c0691n.J();
                    if (objJ == C0681i.f10754a) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    c0691n.q(false);
                    i17 = i11;
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    w3 = wB;
                    pVar4 = pVar2;
                } else {
                    i17 = i11;
                    pVar4 = pVar2;
                    w3 = wB;
                    mVar3 = mVar2;
                }
            }
            c0691n.r();
            c0691n.U(1797978252);
            if (aVar != null) {
                z14 = false;
                boolean z1111 = z12;
                pVarD = androidx.compose.foundation.selection.a.d(toggleableState2, z1111, new androidx.compose.ui.semantics.h(1), mVar3, androidx.compose.material.ripple.m.a(false, AbstractC2189d.f38765d / 2, 0L, c0691n, 54, 4), aVar);
                z13 = z1111;
            } else {
                z13 = z12;
                z14 = false;
                pVarD = pVar3;
            }
            mVar2 = mVar3;
            c0691n.q(z14);
            if (aVar != null) {
                androidx.compose.runtime.R0 r112 = AbstractC0627s1.f10485a;
                pVar3 = MinimumInteractiveModifier.f9944a;
            }
            W w116 = w3;
            a(z13, toggleableState, AbstractC0451b.n(pVar4.f0(pVar3).f0(pVarD), f10067a), w116, c0691n, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
            z15 = z13;
            w10 = w116;
            pVar5 = pVar4;
        }
        mVar4 = mVar2;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                    Y.b(toggleableState, aVar, pVar5, z15, w10, mVar4, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
