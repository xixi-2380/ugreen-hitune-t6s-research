package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0470v;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.realsil.sdk.dfu.DfuException;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9924a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9925b = 12;
    public static final float c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f9926d = 112;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f9927e = DfuException.ERROR_ENTER_OTA_MODE_FAILED;

    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144  */
    /* JADX WARN: Code duplicated, block: B:78:0x0148  */
    /* JADX WARN: Code duplicated, block: B:82:0x0166  */
    /* JADX WARN: Code duplicated, block: B:85:0x019f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.material3.MenuKt$DropdownMenuContent$2, kotlin.jvm.internal.Lambda] */
    public static final void a(final androidx.compose.animation.core.I i3, final InterfaceC0662b0 interfaceC0662b0, final androidx.compose.foundation.k0 k0Var, androidx.compose.ui.p pVar, final p051dc.o oVar, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.p pVar2;
        int i13;
        int i14;
        androidx.compose.ui.m mVar;
        boolean zBooleanValue;
        float f10;
        final androidx.compose.animation.core.V vQ;
        boolean zBooleanValue2;
        float f11;
        final androidx.compose.animation.core.V vQ2;
        boolean z10;
        boolean z11;
        Object objJ;
        final androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1289304092);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c0691n.f(i3) : c0691n.h(i3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c0691n.f(interfaceC0662b0) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= c0691n.f(k0Var) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 == 0) {
            if ((i10 & 3072) == 0) {
                pVar2 = pVar;
                i12 |= c0691n.f(pVar2) ? 2048 : 1024;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (c0691n.h(oVar)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i12 |= i13;
            }
            i14 = i12;
            if ((i14 & 9363) == 9362 || !c0691n.z()) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i15 != 0) {
                    pVar2 = mVar;
                }
                androidx.compose.animation.core.W wZ = AbstractC0374b.z(i3, "DropDownMenu", c0691n);
                C0682i0 c0682i0 = wZ.c;
                MenuKt$DropdownMenuContent$scale$2 menuKt$DropdownMenuContent$scale$2 = new p051dc.o() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$scale$2
                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    }

                    public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i16) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        c0691n2.U(-952455731);
                        androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(120, 0, AbstractC0393v.f8274b, 2) : AbstractC0374b.x(1, 74, null, 4);
                        c0691n2.q(false);
                        return yX;
                    }
                };
                c0691n.U(-1338768149);
                androidx.compose.animation.core.a0 a0Var = androidx.compose.animation.core.b0.f8220a;
                c0691n.U(-142660079);
                zBooleanValue = ((Boolean) wZ.b()).booleanValue();
                c0691n.U(2092995144);
                if (zBooleanValue) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.8f;
                }
                c0691n.q(false);
                Float fValueOf = Float.valueOf(f10);
                boolean zBooleanValue3 = ((Boolean) c0682i0.getValue()).booleanValue();
                c0691n.U(2092995144);
                float f12 = zBooleanValue3 ? 1.0f : 0.8f;
                c0691n.q(false);
                final androidx.compose.ui.p pVar4 = pVar2;
                vQ = AbstractC0374b.q(wZ, fValueOf, Float.valueOf(f12), (InterfaceC0394w) menuKt$DropdownMenuContent$scale$2.invoke((Object) wZ.c(), (Object) c0691n, (Object) 0), a0Var, c0691n);
                c0691n.q(false);
                c0691n.q(false);
                MenuKt$DropdownMenuContent$alpha$2 menuKt$DropdownMenuContent$alpha$2 = new p051dc.o() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$alpha$2
                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    }

                    public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i16) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        c0691n2.U(-1498621383);
                        androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(30, 0, null, 6) : AbstractC0374b.x(75, 0, null, 6);
                        c0691n2.q(false);
                        return yX;
                    }
                };
                c0691n.U(-1338768149);
                c0691n.U(-142660079);
                zBooleanValue2 = ((Boolean) wZ.b()).booleanValue();
                c0691n.U(1546829492);
                if (zBooleanValue2) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.0f;
                }
                c0691n.q(false);
                Float fValueOf2 = Float.valueOf(f11);
                boolean zBooleanValue4 = ((Boolean) c0682i0.getValue()).booleanValue();
                c0691n.U(1546829492);
                float f13 = zBooleanValue4 ? 1.0f : 0.0f;
                c0691n.q(false);
                vQ2 = AbstractC0374b.q(wZ, fValueOf2, Float.valueOf(f13), (InterfaceC0394w) menuKt$DropdownMenuContent$alpha$2.invoke((Object) wZ.c(), (Object) c0691n, (Object) 0), a0Var, c0691n);
                c0691n.q(false);
                c0691n.q(false);
                c0691n.U(1402453378);
                boolean zF = c0691n.f(vQ) | c0691n.f(vQ2);
                if ((i14 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zF | z10;
                objJ = c0691n.J();
                if (z11 || objJ == C0681i.f10754a) {
                    objJ = new Function1() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.graphics.D) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.graphics.D d10) {
                            androidx.compose.runtime.Q0 q3 = vQ;
                            float f14 = K1.f9924a;
                            androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                            t3.i(((Number) q3.getValue()).floatValue());
                            t3.j(((Number) vQ.getValue()).floatValue());
                            t3.a(((Number) vQ2.getValue()).floatValue());
                            t3.q(((androidx.compose.ui.graphics.c0) interfaceC0662b0.getValue()).f11163a);
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarL = androidx.compose.ui.graphics.C.l(mVar, (Function1) objJ);
                androidx.compose.ui.graphics.W wA = J2.a(p285y.B.c, c0691n);
                long jC = AbstractC0572h0.c((C0562f0) c0691n.k(AbstractC0572h0.f10251a), p285y.B.f38514a);
                float f14 = p285y.B.f38515b;
                AbstractC0550c3.a(pVarL, wA, jC, 0L, f14, f14, null, androidx.compose.runtime.internal.b.b(c0691n, -1266256833, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                        if ((i16 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarN = AbstractC0446i.n(AbstractC0451b.v(AbstractC0451b.p(pVar4, CropImageView.DEFAULT_ASPECT_RATIO, K1.c, 1), IntrinsicSize.Max), k0Var, true);
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n3);
                        c0691n3.U(-1323940314);
                        int i17 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarN);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hA, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i17))) {
                            androidx.appcompat.widget.d1.v(i17, c0691n3, i17, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                        oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                        c0691n3.q(false);
                        androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                    }
                }), c0691n, 12804096, 72);
                c0691n = c0691n;
                pVar3 = pVar4;
            } else {
                c0691n.N();
                pVar3 = pVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                        K1.a(i3, interfaceC0662b0, k0Var, pVar3, oVar, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 3072;
        pVar2 = pVar;
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (c0691n.h(oVar)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i12 |= i13;
        }
        i14 = i12;
        if ((i14 & 9363) == 9362) {
            mVar = androidx.compose.ui.m.f11532a;
            if (i15 != 0) {
                pVar2 = mVar;
            }
            androidx.compose.animation.core.W wZ2 = AbstractC0374b.z(i3, "DropDownMenu", c0691n);
            C0682i0 c0682i1 = wZ2.c;
            MenuKt$DropdownMenuContent$scale$2 menuKt$DropdownMenuContent$scale$3 = new p051dc.o() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$scale$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i16) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-952455731);
                    androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(120, 0, AbstractC0393v.f8274b, 2) : AbstractC0374b.x(1, 74, null, 4);
                    c0691n2.q(false);
                    return yX;
                }
            };
            c0691n.U(-1338768149);
            androidx.compose.animation.core.a0 a0Var2 = androidx.compose.animation.core.b0.f8220a;
            c0691n.U(-142660079);
            zBooleanValue = ((Boolean) wZ2.b()).booleanValue();
            c0691n.U(2092995144);
            if (zBooleanValue) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            c0691n.q(false);
            Float fValueOf3 = Float.valueOf(f10);
            boolean zBooleanValue5 = ((Boolean) c0682i1.getValue()).booleanValue();
            c0691n.U(2092995144);
            if (zBooleanValue5) {
            }
            c0691n.q(false);
            final androidx.compose.ui.p pVar5 = pVar2;
            vQ = AbstractC0374b.q(wZ2, fValueOf3, Float.valueOf(f12), (InterfaceC0394w) menuKt$DropdownMenuContent$scale$3.invoke((Object) wZ2.c(), (Object) c0691n, (Object) 0), a0Var2, c0691n);
            c0691n.q(false);
            c0691n.q(false);
            MenuKt$DropdownMenuContent$alpha$2 menuKt$DropdownMenuContent$alpha$3 = new p051dc.o() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$alpha$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i16) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-1498621383);
                    androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(30, 0, null, 6) : AbstractC0374b.x(75, 0, null, 6);
                    c0691n2.q(false);
                    return yX;
                }
            };
            c0691n.U(-1338768149);
            c0691n.U(-142660079);
            zBooleanValue2 = ((Boolean) wZ2.b()).booleanValue();
            c0691n.U(1546829492);
            if (zBooleanValue2) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            c0691n.q(false);
            Float fValueOf4 = Float.valueOf(f11);
            boolean zBooleanValue6 = ((Boolean) c0682i1.getValue()).booleanValue();
            c0691n.U(1546829492);
            if (zBooleanValue6) {
            }
            c0691n.q(false);
            vQ2 = AbstractC0374b.q(wZ2, fValueOf4, Float.valueOf(f13), (InterfaceC0394w) menuKt$DropdownMenuContent$alpha$3.invoke((Object) wZ2.c(), (Object) c0691n, (Object) 0), a0Var2, c0691n);
            c0691n.q(false);
            c0691n.q(false);
            c0691n.U(1402453378);
            boolean zF2 = c0691n.f(vQ) | c0691n.f(vQ2);
            if ((i14 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zF2 | z10;
            objJ = c0691n.J();
            if (z11) {
                objJ = new Function1() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.graphics.D) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.graphics.D d10) {
                        androidx.compose.runtime.Q0 q3 = vQ;
                        float f15 = K1.f9924a;
                        androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                        t3.i(((Number) q3.getValue()).floatValue());
                        t3.j(((Number) vQ.getValue()).floatValue());
                        t3.a(((Number) vQ2.getValue()).floatValue());
                        t3.q(((androidx.compose.ui.graphics.c0) interfaceC0662b0.getValue()).f11163a);
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new Function1() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.graphics.D) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.graphics.D d10) {
                        androidx.compose.runtime.Q0 q3 = vQ;
                        float f15 = K1.f9924a;
                        androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                        t3.i(((Number) q3.getValue()).floatValue());
                        t3.j(((Number) vQ.getValue()).floatValue());
                        t3.a(((Number) vQ2.getValue()).floatValue());
                        t3.q(((androidx.compose.ui.graphics.c0) interfaceC0662b0.getValue()).f11163a);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarL2 = androidx.compose.ui.graphics.C.l(mVar, (Function1) objJ);
            androidx.compose.ui.graphics.W wA2 = J2.a(p285y.B.c, c0691n);
            long jC2 = AbstractC0572h0.c((C0562f0) c0691n.k(AbstractC0572h0.f10251a), p285y.B.f38514a);
            float f15 = p285y.B.f38515b;
            AbstractC0550c3.a(pVarL2, wA2, jC2, 0L, f15, f15, null, androidx.compose.runtime.internal.b.b(c0691n, -1266256833, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    if ((i16 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarN = AbstractC0446i.n(AbstractC0451b.v(AbstractC0451b.p(pVar5, CropImageView.DEFAULT_ASPECT_RATIO, K1.c, 1), IntrinsicSize.Max), k0Var, true);
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n3);
                    c0691n3.U(-1323940314);
                    int i17 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarN);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i17))) {
                        androidx.appcompat.widget.d1.v(i17, c0691n3, i17, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                    c0691n3.q(false);
                    androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                }
            }), c0691n, 12804096, 72);
            c0691n = c0691n;
            pVar3 = pVar5;
        } else {
            mVar = androidx.compose.ui.m.f11532a;
            if (i15 != 0) {
                pVar2 = mVar;
            }
            androidx.compose.animation.core.W wZ3 = AbstractC0374b.z(i3, "DropDownMenu", c0691n);
            C0682i0 c0682i2 = wZ3.c;
            MenuKt$DropdownMenuContent$scale$2 menuKt$DropdownMenuContent$scale$4 = new p051dc.o() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$scale$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i16) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-952455731);
                    androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(120, 0, AbstractC0393v.f8274b, 2) : AbstractC0374b.x(1, 74, null, 4);
                    c0691n2.q(false);
                    return yX;
                }
            };
            c0691n.U(-1338768149);
            androidx.compose.animation.core.a0 a0Var3 = androidx.compose.animation.core.b0.f8220a;
            c0691n.U(-142660079);
            zBooleanValue = ((Boolean) wZ3.b()).booleanValue();
            c0691n.U(2092995144);
            if (zBooleanValue) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            c0691n.q(false);
            Float fValueOf5 = Float.valueOf(f10);
            boolean zBooleanValue7 = ((Boolean) c0682i2.getValue()).booleanValue();
            c0691n.U(2092995144);
            if (zBooleanValue7) {
            }
            c0691n.q(false);
            final androidx.compose.ui.p pVar6 = pVar2;
            vQ = AbstractC0374b.q(wZ3, fValueOf5, Float.valueOf(f12), (InterfaceC0394w) menuKt$DropdownMenuContent$scale$4.invoke((Object) wZ3.c(), (Object) c0691n, (Object) 0), a0Var3, c0691n);
            c0691n.q(false);
            c0691n.q(false);
            MenuKt$DropdownMenuContent$alpha$2 menuKt$DropdownMenuContent$alpha$4 = new p051dc.o() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$alpha$2
                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.animation.core.T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }

                public final InterfaceC0394w invoke(androidx.compose.animation.core.T t3, InterfaceC0683j interfaceC0683j2, int i16) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-1498621383);
                    androidx.compose.animation.core.Y yX = t3.c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0374b.x(30, 0, null, 6) : AbstractC0374b.x(75, 0, null, 6);
                    c0691n2.q(false);
                    return yX;
                }
            };
            c0691n.U(-1338768149);
            c0691n.U(-142660079);
            zBooleanValue2 = ((Boolean) wZ3.b()).booleanValue();
            c0691n.U(1546829492);
            if (zBooleanValue2) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            c0691n.q(false);
            Float fValueOf6 = Float.valueOf(f11);
            boolean zBooleanValue8 = ((Boolean) c0682i2.getValue()).booleanValue();
            c0691n.U(1546829492);
            if (zBooleanValue8) {
            }
            c0691n.q(false);
            vQ2 = AbstractC0374b.q(wZ3, fValueOf6, Float.valueOf(f13), (InterfaceC0394w) menuKt$DropdownMenuContent$alpha$4.invoke((Object) wZ3.c(), (Object) c0691n, (Object) 0), a0Var3, c0691n);
            c0691n.q(false);
            c0691n.q(false);
            c0691n.U(1402453378);
            boolean zF3 = c0691n.f(vQ) | c0691n.f(vQ2);
            if ((i14 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zF3 | z10;
            objJ = c0691n.J();
            if (z11) {
                objJ = new Function1() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.graphics.D) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.graphics.D d10) {
                        androidx.compose.runtime.Q0 q3 = vQ;
                        float f16 = K1.f9924a;
                        androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                        t3.i(((Number) q3.getValue()).floatValue());
                        t3.j(((Number) vQ.getValue()).floatValue());
                        t3.a(((Number) vQ2.getValue()).floatValue());
                        t3.q(((androidx.compose.ui.graphics.c0) interfaceC0662b0.getValue()).f11163a);
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new Function1() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.graphics.D) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.graphics.D d10) {
                        androidx.compose.runtime.Q0 q3 = vQ;
                        float f16 = K1.f9924a;
                        androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                        t3.i(((Number) q3.getValue()).floatValue());
                        t3.j(((Number) vQ.getValue()).floatValue());
                        t3.a(((Number) vQ2.getValue()).floatValue());
                        t3.q(((androidx.compose.ui.graphics.c0) interfaceC0662b0.getValue()).f11163a);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarL3 = androidx.compose.ui.graphics.C.l(mVar, (Function1) objJ);
            androidx.compose.ui.graphics.W wA3 = J2.a(p285y.B.c, c0691n);
            long jC3 = AbstractC0572h0.c((C0562f0) c0691n.k(AbstractC0572h0.f10251a), p285y.B.f38514a);
            float f16 = p285y.B.f38515b;
            AbstractC0550c3.a(pVarL3, wA3, jC3, 0L, f16, f16, null, androidx.compose.runtime.internal.b.b(c0691n, -1266256833, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    if ((i16 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarN = AbstractC0446i.n(AbstractC0451b.v(AbstractC0451b.p(pVar6, CropImageView.DEFAULT_ASPECT_RATIO, K1.c, 1), IntrinsicSize.Max), k0Var, true);
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n3);
                    c0691n3.U(-1323940314);
                    int i17 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarN);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i17))) {
                        androidx.appcompat.widget.d1.v(i17, c0691n3, i17, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    oVar2.invoke(C0470v.f8785a, c0691n3, 6);
                    c0691n3.q(false);
                    androidx.appcompat.widget.d1.z(c0691n3, true, false, false);
                }
            }), c0691n, 12804096, 72);
            c0691n = c0691n;
            pVar3 = pVar6;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    K1.a(i3, interfaceC0662b0, k0Var, pVar3, oVar, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1, kotlin.jvm.internal.Lambda] */
    public static final void b(final Function2 function2, final p051dc.a aVar, final androidx.compose.ui.p pVar, final Function2 function3, final Function2 function4, final boolean z10, final J1 j2, final androidx.compose.foundation.layout.U u3, final androidx.compose.foundation.interaction.m mVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1564716777);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(function2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.f(pVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.h(function3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.h(function4) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.g(z10) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n.f(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n.f(u3) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i10 |= c0691n.f(mVar) ? 67108864 : 33554432;
        }
        if ((i10 & 38347923) == 38347922 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.n(AbstractC0446i.e(pVar, mVar, androidx.compose.material.ripple.m.a(true, CropImageView.DEFAULT_ASPECT_RATIO, 0L, c0691n, 6, 6), z10, null, aVar, 24).f0(androidx.compose.foundation.layout.j0.f8717a), f9926d, p285y.B.f38516d, f9927e, 8), u3);
            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, hVar, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar2 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar2);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function5 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function5);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            androidx.compose.ui.text.B bA = Q3.a((O3) c0691n.k(Q3.f9996a), p285y.B.f38519g);
            final androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.f8707a;
            z3.a(bA, androidx.compose.runtime.internal.b.b(c0691n, 1065051884, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1$3, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r2v17, types: [androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1$1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1$2, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    if ((i12 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(1426260804);
                    if (function3 != null) {
                        androidx.compose.runtime.H h10 = AbstractC0640v0.f10525a;
                        J1 j3 = j2;
                        boolean z11 = z10;
                        j3.getClass();
                        c0691n3.U(-395881771);
                        long j = z11 ? j3.f9908b : j3.f9910e;
                        c0691n3.q(false);
                        C0698q0 c0698q0B = h10.b(new C0737u(j));
                        final Function2 function6 = function3;
                        C0663c.a(c0698q0B, androidx.compose.runtime.internal.b.b(c0691n3, 2035552199, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i13) {
                                if ((i13 & 3) == 2) {
                                    C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                    if (c0691n4.z()) {
                                        c0691n4.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarB = androidx.compose.foundation.layout.j0.b(androidx.compose.ui.m.f11532a, p285y.B.j, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                                Function2 function7 = function6;
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                c0691n5.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n5);
                                c0691n5.U(-1323940314);
                                int i14 = c0691n5.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n5.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar3 = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarB);
                                c0691n5.X();
                                if (c0691n5.f10797O) {
                                    c0691n5.l(aVar3);
                                } else {
                                    c0691n5.g0();
                                }
                                C0663c.R(c0691n5, hC, C0775g.f11722f);
                                C0663c.R(c0691n5, interfaceC0688l0M2, C0775g.f11721e);
                                Function2 function8 = C0775g.f11723g;
                                if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i14))) {
                                    androidx.appcompat.widget.d1.v(i14, c0691n5, i14, function8);
                                }
                                androidx.appcompat.widget.d1.y(c0691n5, aVarL2, c0691n5, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function7, c0691n5, 0, false, true);
                                c0691n5.q(false);
                                c0691n5.q(false);
                            }
                        }), c0691n3, 56);
                    }
                    c0691n3.q(false);
                    androidx.compose.runtime.H h11 = AbstractC0640v0.f10525a;
                    J1 j9 = j2;
                    boolean z12 = z10;
                    j9.getClass();
                    c0691n3.U(-1023108655);
                    InterfaceC0662b0 interfaceC0662b0N = C0663c.N(new C0737u(z12 ? j9.f9907a : j9.f9909d), c0691n3);
                    c0691n3.q(false);
                    C0698q0 c0698q0B2 = h11.b(interfaceC0662b0N.getValue());
                    final androidx.compose.foundation.layout.e0 e0Var = f0Var;
                    final Function2 function7 = function3;
                    final Function2 function8 = function4;
                    final Function2 function9 = function2;
                    C0663c.a(c0698q0B2, androidx.compose.runtime.internal.b.b(c0691n3, -1728894036, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i13) {
                            if ((i13 & 3) == 2) {
                                C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                if (c0691n4.z()) {
                                    c0691n4.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarQ = AbstractC0451b.q(e0Var.a(androidx.compose.ui.m.f11532a, 1.0f), function7 != null ? K1.f9925b : 0, CropImageView.DEFAULT_ASPECT_RATIO, function8 != null ? K1.f9925b : 0, CropImageView.DEFAULT_ASPECT_RATIO, 10);
                            Function2 function10 = function9;
                            C0691n c0691n5 = (C0691n) interfaceC0683j3;
                            c0691n5.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n5);
                            c0691n5.U(-1323940314);
                            int i14 = c0691n5.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n5.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar3 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                            c0691n5.X();
                            if (c0691n5.f10797O) {
                                c0691n5.l(aVar3);
                            } else {
                                c0691n5.g0();
                            }
                            C0663c.R(c0691n5, hC, C0775g.f11722f);
                            C0663c.R(c0691n5, interfaceC0688l0M2, C0775g.f11721e);
                            Function2 function11 = C0775g.f11723g;
                            if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i14))) {
                                androidx.appcompat.widget.d1.v(i14, c0691n5, i14, function11);
                            }
                            androidx.appcompat.widget.d1.y(c0691n5, aVarL2, c0691n5, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function10, c0691n5, 0, false, true);
                            c0691n5.q(false);
                            c0691n5.q(false);
                        }
                    }), c0691n3, 56);
                    if (function4 != null) {
                        J1 j10 = j2;
                        boolean z13 = z10;
                        j10.getClass();
                        c0691n3.U(-892832569);
                        long j11 = z13 ? j10.c : j10.f9911f;
                        c0691n3.q(false);
                        C0698q0 c0698q0B3 = h11.b(new C0737u(j11));
                        final Function2 function10 = function4;
                        C0663c.a(c0698q0B3, androidx.compose.runtime.internal.b.b(c0691n3, 580312062, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.3
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i13) {
                                if ((i13 & 3) == 2) {
                                    C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                    if (c0691n4.z()) {
                                        c0691n4.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarB = androidx.compose.foundation.layout.j0.b(androidx.compose.ui.m.f11532a, p285y.B.f38523m, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                                Function2 function11 = function10;
                                C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                c0691n5.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n5);
                                c0691n5.U(-1323940314);
                                int i14 = c0691n5.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n5.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar3 = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarB);
                                c0691n5.X();
                                if (c0691n5.f10797O) {
                                    c0691n5.l(aVar3);
                                } else {
                                    c0691n5.g0();
                                }
                                C0663c.R(c0691n5, hC, C0775g.f11722f);
                                C0663c.R(c0691n5, interfaceC0688l0M2, C0775g.f11721e);
                                Function2 function12 = C0775g.f11723g;
                                if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i14))) {
                                    androidx.appcompat.widget.d1.v(i14, c0691n5, i14, function12);
                                }
                                androidx.appcompat.widget.d1.y(c0691n5, aVarL2, c0691n5, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function11, c0691n5, 0, false, true);
                                c0691n5.q(false);
                                c0691n5.q(false);
                            }
                        }), c0691n3, 56);
                    }
                }
            }), c0691n, 48);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    K1.b(function2, aVar, pVar, function3, function4, z10, j2, u3, mVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    /* JADX WARN: Code duplicated, block: B:4:0x0015  */
    public static final long c(T.j jVar, T.j jVar2) {
        float fMin;
        int i3 = jVar2.f4793a;
        int i10 = jVar2.f4795d;
        int i11 = jVar2.c;
        int i12 = jVar2.f4794b;
        int i13 = jVar.c;
        int i14 = jVar.f4794b;
        int i15 = jVar.f4795d;
        int i16 = jVar.f4793a;
        float fMin2 = 1.0f;
        if (i3 >= i13) {
            fMin = 0.0f;
        } else if (i11 <= i16) {
            fMin = 1.0f;
        } else if (jVar2.a() == 0) {
            fMin = 0.0f;
        } else {
            fMin = (((Math.min(jVar.c, i11) + Math.max(i16, i3)) / 2) - i3) / jVar2.a();
        }
        if (i12 >= i15) {
            fMin2 = 0.0f;
        } else if (i10 > i14) {
            if (i10 - i12 == 0) {
                fMin2 = 0.0f;
            } else {
                fMin2 = (((Math.min(i15, i10) + Math.max(i14, i12)) / 2) - i12) / (i10 - i12);
            }
        }
        return androidx.compose.ui.graphics.C.h(fMin, fMin2);
    }
}
