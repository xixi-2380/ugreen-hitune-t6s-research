package androidx.compose.foundation.text.selection;

import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.view.KeyEvent;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.U;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.j0;
import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.x0;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.graphics.AbstractC0720c;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.graphics.C0723f;
import androidx.compose.ui.graphics.C0729l;
import androidx.compose.ui.graphics.C0731n;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.AbstractC0825p0;
import androidx.compose.ui.platform.InterfaceC0795a0;
import androidx.compose.ui.platform.J0;
import androidx.compose.ui.platform.R0;
import androidx.compose.ui.text.C0846b;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0508a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.d f9436a = new F.d(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0723f f9437b;
    public static C0721d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static G.b f9438d;

    public static final androidx.compose.ui.p A(N n6) {
        boolean zA = U.a();
        androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
        if (!zA) {
            return mVar;
        }
        return androidx.compose.ui.a.b(mVar, AbstractC0825p0.f11982a, new TextFieldSelectionManager_androidKt$textFieldMagnifier$1(n6));
    }

    public static final androidx.compose.ui.p B(androidx.compose.ui.p pVar, Function1 function1) {
        return androidx.compose.ui.input.pointer.x.a(pVar, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1(function1, null));
    }

    public static final F.d C(InterfaceC0759p interfaceC0759p) {
        F.d dVarE = AbstractC0760q.e(interfaceC0759p);
        long jM = interfaceC0759p.m(dVarE.f());
        long jM2 = interfaceC0759p.m(p000a.a.b(dVarE.c, dVarE.f1557d));
        return new F.d(F.c.d(jM), F.c.e(jM), F.c.d(jM2), F.c.e(jM2));
    }

    public static final void a(final InterfaceC0517j interfaceC0517j, final HandleReferencePoint handleReferencePoint, Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        final Function2 function3;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(345017889);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.f(interfaceC0517j) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 112) == 0) {
            i10 |= c0691n.f(handleReferencePoint) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i10 |= c0691n.h(function2) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && c0691n.z()) {
            c0691n.N();
            function3 = function2;
        } else {
            int i11 = i10 << 3;
            c0691n.U(511388516);
            boolean zF = c0691n.f(handleReferencePoint) | c0691n.f(interfaceC0517j);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new C0512e(handleReferencePoint, interfaceC0517j);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            function3 = function2;
            androidx.compose.ui.window.f.a((C0512e) objJ, null, new androidx.compose.ui.window.s(false, 15), function3, c0691n, (i11 & 7168) | 384, 2);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$HandlePopup$1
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
                    AbstractC0508a.a(interfaceC0517j, handleReferencePoint, function3, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v13, types: [androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1, kotlin.jvm.internal.Lambda] */
    public static final void b(final androidx.compose.ui.p pVar, final C0521n c0521n, final Function1 function1, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2078139907);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 112) == 0) {
            i11 |= c0691n.f(c0521n) ? 32 : 16;
        }
        if ((i10 & 4) != 0) {
            i11 |= 384;
        } else if ((i3 & 896) == 0) {
            i11 |= c0691n.h(function1) ? 256 : 128;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 7168) == 0) {
            i11 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i11 & 5851) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            G g3 = (G) androidx.compose.runtime.saveable.a.d(new Object[0], G.k, new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$registrarImpl$1
                @Override // p051dc.a
                public final G invoke() {
                    return new G(1L);
                }
            }, c0691n, 3144, 4);
            c0691n.U(-492369756);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = new C(g3);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            final C c10 = (C) objJ;
            c10.f9370e = (H.a) c0691n.k(AbstractC0801d0.f11936i);
            c10.f9371f = (InterfaceC0795a0) c0691n.k(AbstractC0801d0.f11931d);
            c10.f9372g = (J0) c0691n.k(AbstractC0801d0.f11939n);
            c10.f9369d = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((C0521n) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(C0521n c0521n2) {
                    c10.k(c0521n2);
                    function1.invoke(c0521n2);
                }
            };
            c10.k(c0521n);
            c0691n.U(605522716);
            C0663c.a(H.f9394a.b(g3), androidx.compose.runtime.internal.b.b(c0691n, 935424596, new Function2() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    androidx.compose.ui.p pVarA;
                    if ((i13 & 11) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVar2 = pVar;
                    final C c11 = c10;
                    c11.getClass();
                    p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m145invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m145invoke() {
                            c11.h();
                        }
                    };
                    boolean zE = c11.e();
                    androidx.compose.ui.p pVarB = androidx.compose.ui.m.f11532a;
                    if (zE) {
                        pVarA = androidx.compose.ui.input.pointer.x.a(pVarB, kotlin.m.f33901a, new SelectionManager$onClearSelectionRequested$1(c11, aVar, null));
                    } else {
                        pVarA = pVarB;
                    }
                    androidx.compose.ui.p pVarA2 = androidx.compose.ui.input.key.a.a(AbstractC0508a.B(androidx.compose.foundation.E.a(null, AbstractC0716a.u(AbstractC0716a.j(AbstractC0760q.m(pVarA, new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((InterfaceC0759p) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0759p interfaceC0759p) {
                            C c12 = c11;
                            c12.k = interfaceC0759p;
                            if (!c12.e() || c12.f() == null) {
                                return;
                            }
                            F.c cVar = interfaceC0759p != null ? new F.c(interfaceC0759p.u(F.c.f1550b)) : null;
                            if (kotlin.jvm.internal.h.b(c12.j, cVar)) {
                                return;
                            }
                            c12.j = cVar;
                            c12.m();
                            c12.o();
                        }
                    }), c11.f9373h), new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.focus.t) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.focus.t tVar) {
                            if (!tVar.isFocused() && c11.e()) {
                                c11.h();
                            }
                            c11.f9374i.setValue(Boolean.valueOf(tVar.isFocused()));
                        }
                    }), true), new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Boolean) obj).booleanValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(boolean z10) {
                            c11.j(z10);
                        }
                    }), new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$5
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return m146invokeZmokQxo(((J.b) obj).f2837a);
                        }

                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        public final Boolean m146invokeZmokQxo(KeyEvent keyEvent) {
                            boolean z10;
                            if (AbstractC0498e.f9233a.a(keyEvent) == KeyCommand.COPY) {
                                c11.b();
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            return Boolean.valueOf(z10);
                        }
                    });
                    if (c11.d() != null && c11.g()) {
                        C0521n c0521nF = c11.f();
                        if (!(c0521nF != null ? kotlin.jvm.internal.h.b(c0521nF.f9461a, c0521nF.f9462b) : true) && U.a()) {
                            pVarB = androidx.compose.ui.a.b(pVarB, AbstractC0825p0.f11982a, new SelectionManager_androidKt$selectionMagnifier$1(c11));
                        }
                    }
                    androidx.compose.ui.p pVarF0 = pVar2.f0(pVarA2.f0(pVarB));
                    final Function2 function3 = function2;
                    final C c12 = c10;
                    AbstractC0508a.e(pVarF0, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 1375295262, new Function2() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i14) {
                            C0521n c0521nF2;
                            if ((i14 & 11) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            function3.invoke(interfaceC0683j3, 0);
                            if (c12.g() && c12.e()) {
                                C0521n c0521nF3 = c12.f();
                                if ((c0521nF3 == null ? true : kotlin.jvm.internal.h.b(c0521nF3.f9461a, c0521nF3.f9462b)) || (c0521nF2 = c12.f()) == null) {
                                    return;
                                }
                                final C c13 = c12;
                                List listB0 = kotlin.collections.t.b0(Boolean.TRUE, Boolean.FALSE);
                                int size = listB0.size();
                                for (int i15 = 0; i15 < size; i15++) {
                                    Boolean bool = (Boolean) listB0.get(i15);
                                    boolean zBooleanValue = bool.booleanValue();
                                    C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                    c0691n4.U(1157296644);
                                    boolean zF = c0691n4.f(bool);
                                    Object objJ2 = c0691n4.J();
                                    androidx.compose.runtime.T t3 = C0681i.f10754a;
                                    if (zF || objJ2 == t3) {
                                        c13.getClass();
                                        objJ2 = new B(zBooleanValue, c13);
                                        c0691n4.d0(objJ2);
                                    }
                                    c0691n4.q(false);
                                    androidx.compose.foundation.text.z zVar = (androidx.compose.foundation.text.z) objJ2;
                                    c0691n4.U(1157296644);
                                    boolean zF2 = c0691n4.f(bool);
                                    Object objJ3 = c0691n4.J();
                                    if (zF2 || objJ3 == t3) {
                                        objJ3 = zBooleanValue ? new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$1
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public /* synthetic */ Object invoke() {
                                                return new F.c(m136invokeF1C5BW0());
                                            }

                                            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                                            public final long m136invokeF1C5BW0() {
                                                F.c cVar = (F.c) c13.f9377n.getValue();
                                                return cVar != null ? cVar.f1553a : F.c.f1551d;
                                            }
                                        } : new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$2
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public /* synthetic */ Object invoke() {
                                                return new F.c(m137invokeF1C5BW0());
                                            }

                                            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                                            public final long m137invokeF1C5BW0() {
                                                F.c cVar = (F.c) c13.f9378o.getValue();
                                                return cVar != null ? cVar.f1553a : F.c.f1551d;
                                            }
                                        };
                                        c0691n4.d0(objJ3);
                                    }
                                    c0691n4.q(false);
                                    AbstractC0508a.c(new r((p051dc.a) objJ3), zBooleanValue, zBooleanValue ? c0521nF2.f9461a.f9459a : c0521nF2.f9462b.f9459a, c0521nF2.c, androidx.compose.ui.input.pointer.x.a(androidx.compose.ui.m.f11532a, zVar, new SelectionContainerKt$SelectionContainer$3$1$1$1$1$1(zVar, null)), c0691n4, 0);
                                }
                            }
                        }
                    }), interfaceC0683j2, 48, 0);
                }
            }), c0691n, 48);
            c0691n.q(false);
            C0663c.d(c10, new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$4
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g10) {
                    return new androidx.activity.compose.c(c10, 6);
                }
            }, c0691n);
        }
        final androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    AbstractC0508a.b(pVar2, c0521n, function1, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0095  */
    /* JADX WARN: Code duplicated, block: B:64:0x0099  */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1, kotlin.jvm.internal.Lambda] */
    public static final void c(final InterfaceC0517j interfaceC0517j, final boolean z10, final ResolvedTextDirection resolvedTextDirection, final boolean z11, final androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        HandleReferencePoint handleReferencePoint;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-626955031);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.f(interfaceC0517j) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 112) == 0) {
            i10 |= c0691n.g(z10) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i10 |= c0691n.f(resolvedTextDirection) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i10 |= c0691n.g(z11) ? 2048 : 1024;
        }
        if ((57344 & i3) == 0) {
            i10 |= c0691n.f(pVar) ? 16384 : 8192;
        }
        int i11 = i10;
        if ((46811 & i11) == 9362 && c0691n.z()) {
            c0691n.N();
        } else {
            boolean z12 = false;
            final boolean z13 = true;
            if (!z10) {
                if ((resolvedTextDirection == ResolvedTextDirection.Ltr && !z11) || (resolvedTextDirection == ResolvedTextDirection.Rtl && z11)) {
                }
                if (z13) {
                    handleReferencePoint = HandleReferencePoint.TopRight;
                } else {
                    handleReferencePoint = HandleReferencePoint.TopLeft;
                }
                HandleReferencePoint handleReferencePoint2 = handleReferencePoint;
                final R0 r3 = (R0) c0691n.k(AbstractC0801d0.f11941p);
                a(interfaceC0517j, handleReferencePoint2, androidx.compose.runtime.internal.b.b(c0691n, 1868300064, new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                        if ((i12 & 11) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        C0698q0 c0698q0B = AbstractC0801d0.f11941p.b(r3);
                        final androidx.compose.ui.p pVar2 = pVar;
                        final boolean z14 = z13;
                        final InterfaceC0517j interfaceC0517j2 = interfaceC0517j;
                        final boolean z15 = z10;
                        C0663c.a(c0698q0B, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1338858912, new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1.1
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
                                if ((i13 & 11) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVar3 = pVar2;
                                final InterfaceC0517j interfaceC0517j3 = interfaceC0517j2;
                                final boolean z16 = z15;
                                final boolean z17 = z14;
                                androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar3, false, new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.SelectionHandle.1.1.1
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
                                        long jA = interfaceC0517j3.a();
                                        ((androidx.compose.ui.semantics.k) vVar).d(AbstractC0526t.c, new C0525s(z16 ? Handle.SelectionStart : Handle.SelectionEnd, jA, z17 ? SelectionHandleAnchor.Left : SelectionHandleAnchor.Right, p000a.a.Y(jA)));
                                    }
                                });
                                final InterfaceC0517j interfaceC0517j4 = interfaceC0517j2;
                                AbstractC0508a.d(pVarB, new p051dc.a() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.SelectionHandle.1.1.2
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        return Boolean.valueOf(p000a.a.Y(interfaceC0517j4.a()));
                                    }
                                }, z14, interfaceC0683j3, 0);
                            }
                        }), interfaceC0683j2, 56);
                    }
                }), c0691n, (i11 & 14) | 384);
            } else if ((resolvedTextDirection == ResolvedTextDirection.Ltr && !z11) || (resolvedTextDirection == ResolvedTextDirection.Rtl && z11)) {
                z12 = true;
            }
            z13 = z12;
            if (z13) {
                handleReferencePoint = HandleReferencePoint.TopRight;
            } else {
                handleReferencePoint = HandleReferencePoint.TopLeft;
            }
            HandleReferencePoint handleReferencePoint3 = handleReferencePoint;
            final R0 r5 = (R0) c0691n.k(AbstractC0801d0.f11941p);
            a(interfaceC0517j, handleReferencePoint3, androidx.compose.runtime.internal.b.b(c0691n, 1868300064, new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    if ((i12 & 11) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    C0698q0 c0698q0B = AbstractC0801d0.f11941p.b(r5);
                    final androidx.compose.ui.p pVar2 = pVar;
                    final boolean z14 = z13;
                    final InterfaceC0517j interfaceC0517j2 = interfaceC0517j;
                    final boolean z15 = z10;
                    C0663c.a(c0698q0B, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1338858912, new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1.1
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
                            if ((i13 & 11) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVar3 = pVar2;
                            final InterfaceC0517j interfaceC0517j3 = interfaceC0517j2;
                            final boolean z16 = z15;
                            final boolean z17 = z14;
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar3, false, new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.SelectionHandle.1.1.1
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
                                    long jA = interfaceC0517j3.a();
                                    ((androidx.compose.ui.semantics.k) vVar).d(AbstractC0526t.c, new C0525s(z16 ? Handle.SelectionStart : Handle.SelectionEnd, jA, z17 ? SelectionHandleAnchor.Left : SelectionHandleAnchor.Right, p000a.a.Y(jA)));
                                }
                            });
                            final InterfaceC0517j interfaceC0517j4 = interfaceC0517j2;
                            AbstractC0508a.d(pVarB, new p051dc.a() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.SelectionHandle.1.1.2
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    return Boolean.valueOf(p000a.a.Y(interfaceC0517j4.a()));
                                }
                            }, z14, interfaceC0683j3, 0);
                        }
                    }), interfaceC0683j2, 56);
                }
            }), c0691n, (i11 & 14) | 384);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$2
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
                    AbstractC0508a.c(interfaceC0517j, z10, resolvedTextDirection, z11, pVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void d(final androidx.compose.ui.p pVar, final p051dc.a aVar, final boolean z10, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2111672474);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 112) == 0) {
            i10 |= c0691n.h(aVar) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i10 |= c0691n.g(z10) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            AbstractC0451b.d(c0691n, androidx.compose.ui.a.b(j0.m(pVar, AbstractC0526t.f9475a, AbstractC0526t.f9476b), AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j2, int i11) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(-196777734);
                    final long j = ((S) c0691n2.k(T.f9434a)).f9432a;
                    c0691n2.U(442417347);
                    boolean zE = c0691n2.e(j) | c0691n2.h(aVar) | c0691n2.g(z10);
                    final p051dc.a aVar2 = aVar;
                    final boolean z11 = z10;
                    Object objJ = c0691n2.J();
                    if (zE || objJ == C0681i.f10754a) {
                        objJ = new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final androidx.compose.ui.draw.g invoke(androidx.compose.ui.draw.c cVar) {
                                final androidx.compose.ui.graphics.F fP = AbstractC0508a.p(cVar, F.f.d(cVar.f11046a.c()) / 2.0f);
                                long j2 = j;
                                final C0729l c0729l = new C0729l(j2, 5, Build.VERSION.SDK_INT >= 29 ? C0731n.f11246a.a(j2, 5) : new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j2), AbstractC0720c.b(5)));
                                final p051dc.a aVar3 = aVar2;
                                final boolean z12 = z11;
                                return cVar.a(new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((G.c) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(G.c cVar2) {
                                        androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                                        d10.a();
                                        G.b bVar = d10.f11578a;
                                        if (((Boolean) aVar3.invoke()).booleanValue()) {
                                            if (!z12) {
                                                G.e.Y(d10, fP, c0729l);
                                                return;
                                            }
                                            androidx.compose.ui.graphics.F f10 = fP;
                                            AbstractC0738v abstractC0738v = c0729l;
                                            long jT0 = bVar.t0();
                                            A3.a aVar4 = bVar.f2093b;
                                            long jF0 = aVar4.F0();
                                            aVar4.B0().m();
                                            ((org.bouncycastle.jcajce.util.a) aVar4.f49b).O(-1.0f, 1.0f, jT0);
                                            G.e.Y(d10, f10, abstractC0738v);
                                            aVar4.B0().h();
                                            aVar4.Q0(jF0);
                                        }
                                    }
                                });
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarE = androidx.compose.ui.draw.f.e(pVar2, (Function1) objJ);
                    c0691n2.q(false);
                    return pVarE;
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                }
            }));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandleIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    AbstractC0508a.d(pVar, aVar, z10, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void e(final androidx.compose.ui.p pVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2105228848);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 112) == 0) {
            i11 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            int i13 = ((i11 >> 3) & 14) | 384 | ((i11 << 3) & 112);
            c0691n.U(-1323940314);
            int i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVar);
            int i15 = ((i13 << 9) & 7168) | 6;
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, I.f9395a, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function3 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                d1.v(i14, c0691n, i14, function3);
            }
            d1.w(0, aVarL, new x0(c0691n), c0691n, 2058660585);
            d1.x((i15 >> 9) & 14, function2, c0691n, false, true);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.selection.SimpleLayoutKt$SimpleLayout$2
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
                    AbstractC0508a.e(pVar, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void f(final boolean z10, final ResolvedTextDirection resolvedTextDirection, final N n6, InterfaceC0683j interfaceC0683j, final int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1344558920);
        Boolean boolValueOf = Boolean.valueOf(z10);
        c0691n.U(511388516);
        boolean zF = c0691n.f(boolValueOf) | c0691n.f(n6);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            n6.getClass();
            objJ = new B(n6, z10);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        androidx.compose.foundation.text.z zVar = (androidx.compose.foundation.text.z) objJ;
        c(new O(n6, z10), z10, resolvedTextDirection, androidx.compose.ui.text.A.g(n6.j().f12345b), androidx.compose.ui.input.pointer.x.a(androidx.compose.ui.m.f11532a, zVar, new TextFieldSelectionManagerKt$TextFieldSelectionHandle$2(zVar, null)), c0691n, (i3 << 3) & 1008);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                    AbstractC0508a.f(z10, resolvedTextDirection, n6, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final C0521n g(u uVar, InterfaceC0509b interfaceC0509b) {
        boolean z10 = uVar.f() == CrossStatus.CROSSED;
        return new C0521n(l(uVar.l(), z10, true, uVar.m(), interfaceC0509b), l(uVar.k(), z10, false, uVar.e(), interfaceC0509b), z10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[LOOP:0: B:19:0x004e->B:23:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(androidx.compose.ui.input.pointer.b r7, kotlin.coroutines.jvm.internal.BaseContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.b r7 = (androidx.compose.ui.input.pointer.b) r7
            kotlin.f.b(r8)
            goto L45
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.f.b(r8)
        L36:
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r0.L$0 = r7
            r0.label = r3
            androidx.compose.ui.input.pointer.y r7 = (androidx.compose.ui.input.pointer.y) r7
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            androidx.compose.ui.input.pointer.h r8 = (androidx.compose.ui.input.pointer.h) r8
            java.util.List r2 = r8.f11403a
            int r4 = r2.size()
            r5 = 0
        L4e:
            if (r5 >= r4) goto L60
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.o r6 = (androidx.compose.ui.input.pointer.o) r6
            boolean r6 = androidx.compose.ui.input.pointer.m.a(r6)
            if (r6 != 0) goto L5d
            goto L36
        L5d:
            int r5 = r5 + 1
            goto L4e
        L60:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AbstractC0508a.h(androidx.compose.ui.input.pointer.b, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(androidx.compose.ui.input.pointer.b bVar, final InterfaceC0513f interfaceC0513f, C0510c c0510c, androidx.compose.ui.input.pointer.h hVar, BaseContinuationImpl baseContinuationImpl) {
        SelectionGesturesKt$mouseSelection$1 selectionGesturesKt$mouseSelection$1;
        final C0522o c0522o;
        List list;
        int size;
        androidx.compose.ui.input.pointer.o oVar;
        if (baseContinuationImpl instanceof SelectionGesturesKt$mouseSelection$1) {
            selectionGesturesKt$mouseSelection$1 = (SelectionGesturesKt$mouseSelection$1) baseContinuationImpl;
            int i3 = selectionGesturesKt$mouseSelection$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$mouseSelection$1.label = i3 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(baseContinuationImpl);
            }
        } else {
            selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(baseContinuationImpl);
        }
        Object objH = selectionGesturesKt$mouseSelection$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = selectionGesturesKt$mouseSelection$1.label;
        int i11 = 0;
        if (i10 == 0) {
            kotlin.f.b(objH);
            androidx.compose.ui.input.pointer.o oVar2 = c0510c.c;
            androidx.compose.ui.input.pointer.o oVar3 = (androidx.compose.ui.input.pointer.o) hVar.f11403a.get(0);
            if (oVar2 == null || oVar3.f11412b - oVar2.f11412b >= c0510c.f9439a.a() || F.c.c(F.c.f(oVar3.c, oVar2.c)) >= 100.0d) {
                c0510c.f9440b = 1;
            } else {
                c0510c.f9440b++;
            }
            c0510c.c = oVar3;
            androidx.compose.ui.input.pointer.o oVar4 = (androidx.compose.ui.input.pointer.o) hVar.f11403a.get(0);
            int i12 = c0510c.f9440b;
            if (i12 != 1) {
                c0522o = i12 != 2 ? C0523p.f9468g : C0523p.f9467f;
            } else {
                c0522o = C0523p.f9465d;
            }
            if (interfaceC0513f.c(oVar4.c, c0522o)) {
                long j = oVar4.f11411a;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.input.pointer.o) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.input.pointer.o oVar5) {
                        if (interfaceC0513f.d(oVar5.c, c0522o)) {
                            oVar5.a();
                        }
                    }
                };
                selectionGesturesKt$mouseSelection$1.L$0 = bVar;
                selectionGesturesKt$mouseSelection$1.L$1 = interfaceC0513f;
                selectionGesturesKt$mouseSelection$1.label = 2;
                objH = androidx.compose.foundation.gestures.B.h(bVar, j, function1, selectionGesturesKt$mouseSelection$1);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                if (((Boolean) objH).booleanValue()) {
                    list = ((androidx.compose.ui.input.pointer.y) bVar).f11447f.f11377p.f11403a;
                    size = list.size();
                    while (i11 < size) {
                        oVar = (androidx.compose.ui.input.pointer.o) list.get(i11);
                        if (androidx.compose.ui.input.pointer.m.b(oVar)) {
                            oVar.a();
                        }
                        i11++;
                    }
                }
                interfaceC0513f.a();
            }
        } else if (i10 == 1) {
            InterfaceC0513f interfaceC0513f2 = (InterfaceC0513f) selectionGesturesKt$mouseSelection$1.L$1;
            androidx.compose.ui.input.pointer.b bVar2 = (androidx.compose.ui.input.pointer.b) selectionGesturesKt$mouseSelection$1.L$0;
            kotlin.f.b(objH);
            if (((Boolean) objH).booleanValue()) {
                List list2 = ((androidx.compose.ui.input.pointer.y) bVar2).f11447f.f11377p.f11403a;
                int size2 = list2.size();
                while (i11 < size2) {
                    androidx.compose.ui.input.pointer.o oVar5 = (androidx.compose.ui.input.pointer.o) list2.get(i11);
                    if (androidx.compose.ui.input.pointer.m.b(oVar5)) {
                        oVar5.a();
                    }
                    i11++;
                }
            }
            interfaceC0513f2.a();
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0513f = (InterfaceC0513f) selectionGesturesKt$mouseSelection$1.L$1;
            bVar = (androidx.compose.ui.input.pointer.b) selectionGesturesKt$mouseSelection$1.L$0;
            kotlin.f.b(objH);
            if (((Boolean) objH).booleanValue()) {
                list = ((androidx.compose.ui.input.pointer.y) bVar).f11447f.f11377p.f11403a;
                size = list.size();
                while (i11 < size) {
                    oVar = (androidx.compose.ui.input.pointer.o) list.get(i11);
                    if (androidx.compose.ui.input.pointer.m.b(oVar)) {
                        oVar.a();
                    }
                    i11++;
                }
            }
            interfaceC0513f.a();
        }
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        if (r12 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(androidx.compose.ui.input.pointer.b r9, final androidx.compose.foundation.text.z r10, androidx.compose.ui.input.pointer.h r11, kotlin.coroutines.jvm.internal.BaseContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AbstractC0508a.j(androidx.compose.ui.input.pointer.b, androidx.compose.foundation.text.z, androidx.compose.ui.input.pointer.h, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final C0520m k(final u uVar, final C0519l c0519l, C0520m c0520m) {
        final int i3 = uVar.b() ? c0519l.c : c0519l.f9456d;
        int iM = uVar.b() ? uVar.m() : uVar.e();
        int i10 = c0519l.f9455b;
        androidx.compose.ui.text.z zVar = c0519l.f9458f;
        int i11 = c0519l.f9457e;
        if (iM != i10) {
            return c0519l.a(i3);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazyC = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Integer invoke() {
                return Integer.valueOf(c0519l.f9458f.g(i3));
            }
        });
        final int i12 = uVar.b() ? c0519l.f9456d : c0519l.c;
        Lazy lazyC2 = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0520m invoke() {
                C0519l c0519l2 = c0519l;
                int iIntValue = ((Number) lazyC.getValue()).intValue();
                int i13 = i3;
                int i14 = i12;
                boolean zB = uVar.b();
                boolean z10 = uVar.f() == CrossStatus.CROSSED;
                long jO = c0519l2.f9458f.o(i13);
                androidx.compose.ui.text.z zVar2 = c0519l2.f9458f;
                int i15 = androidx.compose.ui.text.A.c;
                int iK = (int) (jO >> 32);
                int iG = zVar2.g(iK);
                int i16 = zVar2.f12469b.f12275f;
                if (iG != iIntValue) {
                    iK = iIntValue >= i16 ? zVar2.k(i16 - 1) : zVar2.k(iIntValue);
                }
                int iF = (int) (jO & 4294967295L);
                if (zVar2.g(iF) != iIntValue) {
                    iF = iIntValue >= i16 ? zVar2.f(i16 - 1, false) : zVar2.f(iIntValue, false);
                }
                if (iK == i14) {
                    return c0519l2.a(iF);
                }
                if (iF == i14) {
                    return c0519l2.a(iK);
                }
                if (!(zB ^ z10) ? i13 >= iK : i13 > iF) {
                    iK = iF;
                }
                return c0519l2.a(iK);
            }
        });
        if (c0519l.f9454a != c0520m.c) {
            return (C0520m) lazyC2.getValue();
        }
        if (i3 == i11) {
            return c0520m;
        }
        if (((Number) lazyC.getValue()).intValue() != zVar.g(i11)) {
            return (C0520m) lazyC2.getValue();
        }
        int i13 = c0520m.f9460b;
        long jO = zVar.o(i13);
        boolean zB = uVar.b();
        if (i11 != -1) {
            if (i3 != i11) {
                if (!(zB ^ (c0519l.b() == CrossStatus.CROSSED))) {
                }
            }
            return c0519l.a(i3);
        }
        int i14 = androidx.compose.ui.text.A.c;
        return (i13 == ((int) (jO >> 32)) || i13 == ((int) (jO & 4294967295L))) ? (C0520m) lazyC2.getValue() : c0519l.a(i3);
    }

    public static final C0520m l(C0519l c0519l, boolean z10, boolean z11, int i3, InterfaceC0509b interfaceC0509b) {
        long j;
        int i10 = z11 ? c0519l.c : c0519l.f9456d;
        if (i3 != c0519l.f9455b) {
            return c0519l.a(i10);
        }
        long jA = interfaceC0509b.a(c0519l, i10);
        if (z10 ^ z11) {
            int i11 = androidx.compose.ui.text.A.c;
            j = jA >> 32;
        } else {
            int i12 = androidx.compose.ui.text.A.c;
            j = 4294967295L & jA;
        }
        return c0519l.a((int) j);
    }

    public static final Direction m(Direction direction, Direction direction2, w wVar, long j, C0520m c0520m) {
        Direction direction3;
        if (c0520m != null) {
            int iCompare = wVar.f9482f.compare(Long.valueOf(c0520m.c), Long.valueOf(j));
            if (iCompare < 0) {
                direction3 = Direction.BEFORE;
            } else {
                direction3 = iCompare > 0 ? Direction.AFTER : Direction.ON;
            }
            if (direction3 != null) {
                return direction3;
            }
        }
        return y(direction, direction2);
    }

    public static final C0520m n(C0520m c0520m, C0519l c0519l, int i3) {
        return new C0520m(c0519l.f9458f.a(i3), i3, c0520m.c);
    }

    public static final boolean o(F.d dVar, long j) {
        float f10 = dVar.f1555a;
        float f11 = dVar.c;
        float fD = F.c.d(j);
        if (f10 > fD || fD > f11) {
            return false;
        }
        float f12 = dVar.f1556b;
        float f13 = dVar.f1557d;
        float fE = F.c.e(j);
        return f12 <= fE && fE <= f13;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final androidx.compose.ui.graphics.F p(androidx.compose.ui.draw.c cVar, float f10) {
        int iCeil = ((int) Math.ceil(f10)) * 2;
        C0723f c0723fE = f9437b;
        C0721d c0721dA = c;
        G.b bVar = f9438d;
        if (c0723fE == null || c0721dA == null) {
            c0723fE = androidx.compose.ui.graphics.C.e(iCeil, iCeil, 1);
            f9437b = c0723fE;
            c0721dA = androidx.compose.ui.graphics.C.a(c0723fE);
            c = c0721dA;
        } else {
            Bitmap bitmap = c0723fE.f11238a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c0723fE = androidx.compose.ui.graphics.C.e(iCeil, iCeil, 1);
                f9437b = c0723fE;
                c0721dA = androidx.compose.ui.graphics.C.a(c0723fE);
                c = c0721dA;
            }
        }
        C0723f c0723f = c0723fE;
        C0721d c0721d = c0721dA;
        if (bVar == null) {
            bVar = new G.b();
            f9438d = bVar;
        }
        G.b bVar2 = bVar;
        G.a aVar = bVar2.f2092a;
        LayoutDirection layoutDirection = cVar.f11046a.getLayoutDirection();
        Bitmap bitmap2 = c0723f.f11238a;
        long jA = com.bumptech.glide.d.a(bitmap2.getWidth(), bitmap2.getHeight());
        T.b bVar3 = aVar.f2089a;
        LayoutDirection layoutDirection2 = aVar.f2090b;
        InterfaceC0735s interfaceC0735s = aVar.c;
        long j = aVar.f2091d;
        aVar.f2089a = cVar;
        aVar.f2090b = layoutDirection;
        aVar.c = c0721d;
        aVar.f2091d = jA;
        c0721d.m();
        G.e.m0(bVar2, C0737u.f11260b, 0L, bVar2.c(), CropImageView.DEFAULT_ASPECT_RATIO, 58);
        G.e.m0(bVar2, androidx.compose.ui.graphics.C.c(4278190080L), F.c.f1550b, com.bumptech.glide.d.a(f10, f10), CropImageView.DEFAULT_ASPECT_RATIO, 120);
        G.e.Q(bVar2, androidx.compose.ui.graphics.C.c(4278190080L), f10, p000a.a.b(f10, f10), null, 0, 120);
        c0721d.h();
        aVar.f2089a = bVar3;
        aVar.f2090b = layoutDirection2;
        aVar.c = interfaceC0735s;
        aVar.f2091d = j;
        return c0723f;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public static final C0521n q(C0521n c0521n, u uVar) {
        boolean z10;
        boolean z11 = false;
        if (c0521n == null) {
            z10 = true;
        } else {
            C0520m c0520m = c0521n.f9461a;
            long j = c0520m.c;
            C0520m c0520m2 = c0521n.f9462b;
            if (j != c0520m2.c) {
                boolean z12 = c0521n.c;
                if ((z12 ? c0520m : c0520m2).f9460b == 0) {
                    if (z12) {
                        c0520m = c0520m2;
                    }
                    if (uVar.d().f9458f.f12468a.f12460a.f12237a.length() == c0520m.f9460b) {
                        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                        ref$BooleanRef.element = true;
                        uVar.g(new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionLayoutKt$isCollapsed$1
                            {
                                super(1);
                            }

                            public final void invoke(C0519l c0519l) {
                                if (c0519l.f9458f.f12468a.f12460a.f12237a.length() > 0) {
                                    ref$BooleanRef.element = false;
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((C0519l) obj);
                                return kotlin.m.f33901a;
                            }
                        });
                        z10 = ref$BooleanRef.element;
                    }
                }
            } else if (c0520m.f9460b == c0520m2.f9460b) {
                z10 = true;
            }
            z10 = false;
        }
        if (!z10) {
            return c0521n;
        }
        String str = uVar.c().f9458f.f12468a.f12460a.f12237a;
        if (uVar.a() > 1 || uVar.h() == null) {
            return c0521n;
        }
        if (str.length() == 0) {
            return c0521n;
        }
        C0519l c0519lC = uVar.c();
        String str2 = c0519lC.f9458f.f12468a.f12460a.f12237a;
        int i3 = c0519lC.c;
        int length = str2.length();
        if (i3 == 0) {
            int iO = AbstractC0498e.o(0, str2);
            return uVar.b() ? C0521n.a(c0521n, n(c0521n.f9461a, c0519lC, iO), null, true, 2) : C0521n.a(c0521n, null, n(c0521n.f9462b, c0519lC, iO), false, 1);
        }
        if (i3 == length) {
            int iR = AbstractC0498e.r(length, str2);
            return uVar.b() ? C0521n.a(c0521n, n(c0521n.f9461a, c0519lC, iR), null, false, 2) : C0521n.a(c0521n, null, n(c0521n.f9462b, c0519lC, iR), true, 1);
        }
        C0521n c0521nH = uVar.h();
        if (c0521nH != null && c0521nH.c) {
            z11 = true;
        }
        int iR2 = uVar.b() ^ z11 ? AbstractC0498e.r(i3, str2) : AbstractC0498e.o(i3, str2);
        return uVar.b() ? C0521n.a(c0521n, n(c0521n.f9461a, c0519lC, iR2), null, z11, 2) : C0521n.a(c0521n, null, n(c0521n.f9462b, c0519lC, iR2), z11, 1);
    }

    public static final long r(C c10, long j, C0520m c0520m) {
        int iB;
        long jB;
        int iG;
        int iG2;
        float fO;
        int iG3;
        float fE;
        int iG4;
        InterfaceC0518k interfaceC0518kC = c10.c(c0520m);
        if (interfaceC0518kC == null) {
            return F.c.f1551d;
        }
        InterfaceC0759p interfaceC0759p = c10.k;
        if (interfaceC0759p == null) {
            return F.c.f1551d;
        }
        C0516i c0516i = (C0516i) interfaceC0518kC;
        p051dc.a aVar = c0516i.c;
        InterfaceC0759p interfaceC0759pC = c0516i.c();
        if (interfaceC0759pC == null) {
            return F.c.f1551d;
        }
        int i3 = c0520m.f9460b;
        androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) aVar.invoke();
        if (i3 > (zVar == null ? 0 : c0516i.b(zVar))) {
            return F.c.f1551d;
        }
        F.c cVar = (F.c) c10.f9380q.getValue();
        kotlin.jvm.internal.h.d(cVar);
        float fD = F.c.d(interfaceC0759pC.e(interfaceC0759p, cVar.f1553a));
        androidx.compose.ui.text.z zVar2 = (androidx.compose.ui.text.z) aVar.invoke();
        if (zVar2 != null && (iB = c0516i.b(zVar2)) >= 1) {
            int iG5 = zVar2.g(p000a.a.p(i3, 0, iB - 1));
            jB = androidx.compose.ui.text.x.b(zVar2.k(iG5), zVar2.f(iG5, true));
        } else {
            jB = androidx.compose.ui.text.A.f12167b;
        }
        if (androidx.compose.ui.text.A.c(jB)) {
            androidx.compose.ui.text.z zVar3 = (androidx.compose.ui.text.z) aVar.invoke();
            fO = (zVar3 != null && (iG4 = zVar3.g(i3)) < zVar3.f12469b.f12275f) ? zVar3.i(iG4) : -1.0f;
        } else {
            int i10 = (int) (jB >> 32);
            androidx.compose.ui.text.z zVar4 = (androidx.compose.ui.text.z) aVar.invoke();
            float fI = (zVar4 != null && (iG = zVar4.g(i10)) < zVar4.f12469b.f12275f) ? zVar4.i(iG) : -1.0f;
            int i11 = ((int) (jB & 4294967295L)) - 1;
            androidx.compose.ui.text.z zVar5 = (androidx.compose.ui.text.z) aVar.invoke();
            float fJ = (zVar5 != null && (iG2 = zVar5.g(i11)) < zVar5.f12469b.f12275f) ? zVar5.j(iG2) : -1.0f;
            fO = p000a.a.o(fD, Math.min(fI, fJ), Math.max(fI, fJ));
        }
        if (fO == -1.0f) {
            return F.c.f1551d;
        }
        if (Math.abs(fD - fO) > ((int) (j >> 32)) / 2) {
            return F.c.f1551d;
        }
        androidx.compose.ui.text.z zVar6 = (androidx.compose.ui.text.z) aVar.invoke();
        if (zVar6 != null && (iG3 = zVar6.g(i3)) < zVar6.f12469b.f12275f) {
            float fL = zVar6.l(iG3);
            fE = ((zVar6.e(iG3) - fL) / 2) + fL;
        } else {
            fE = -1.0f;
        }
        return fE == -1.0f ? F.c.f1551d : interfaceC0759p.e(interfaceC0759pC, p000a.a.b(fO, fE));
    }

    public static final int s(long j, androidx.compose.ui.text.z zVar) {
        if (F.c.e(j) <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        float fE = F.c.e(j);
        androidx.compose.ui.text.i iVar = zVar.f12469b;
        return fE >= iVar.f12274e ? zVar.f12468a.f12460a.f12237a.length() : iVar.b(j);
    }

    public static final long t(androidx.compose.ui.text.z zVar, int i3, boolean z10, boolean z11) {
        int iG = zVar.g(i3);
        androidx.compose.ui.text.i iVar = zVar.f12469b;
        if (iG >= iVar.f12275f) {
            return F.c.f1551d;
        }
        boolean z12 = zVar.a(((!z10 || z11) && (z10 || !z11)) ? Math.max(i3 + (-1), 0) : i3) == zVar.m(i3);
        ArrayList arrayList = iVar.f12277h;
        iVar.f(i3);
        androidx.compose.ui.text.k kVar = (androidx.compose.ui.text.k) arrayList.get(i3 == iVar.f12271a.f12350a.f12237a.length() ? kotlin.collections.t.a0(arrayList) : androidx.compose.ui.text.x.f(i3, arrayList));
        C0846b c0846b = kVar.f12354a;
        int iA = kVar.a(i3);
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        return p000a.a.b(z12 ? tVar.g(iA, false) : tVar.h(iA, false), zVar.e(iG));
    }

    public static final ResolvedTextDirection u(androidx.compose.ui.text.z zVar, int i3) {
        if (zVar.f12468a.f12460a.length() != 0) {
            int iG = zVar.g(i3);
            if ((i3 != 0 && iG == zVar.g(i3 - 1)) || (i3 != zVar.f12468a.f12460a.f12237a.length() && iG == zVar.g(i3 + 1))) {
                return zVar.a(i3);
            }
        }
        return zVar.m(i3);
    }

    public static final J v(androidx.compose.ui.text.z zVar, int i3, int i10, int i11, long j, boolean z10, boolean z11) {
        C0521n c0521n;
        if (z10) {
            c0521n = null;
        } else {
            int i12 = androidx.compose.ui.text.A.c;
            int i13 = (int) (j >> 32);
            int i14 = (int) (4294967295L & j);
            c0521n = new C0521n(new C0520m(u(zVar, i13), i13, 1L), new C0520m(u(zVar, i14), i14, 1L), androidx.compose.ui.text.A.g(j));
        }
        return new J(z11, 1, 1, c0521n, new C0519l(1L, 1, i3, i10, i11, zVar));
    }

    public static final boolean w(androidx.compose.ui.input.pointer.h hVar) {
        List list = hVar.f11403a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((androidx.compose.ui.input.pointer.o) list.get(i3)).f11418i != 2) {
                return false;
            }
        }
        return true;
    }

    public static final boolean x(N n6, boolean z10) {
        InterfaceC0759p interfaceC0759pC;
        androidx.compose.foundation.text.I i3 = n6.f9413d;
        if (i3 == null || (interfaceC0759pC = i3.c()) == null) {
            return false;
        }
        return o(C(interfaceC0759pC), n6.i(z10));
    }

    public static final Direction y(Direction direction, Direction direction2) {
        int[] iArr = x.f9486a;
        int i3 = iArr[direction2.ordinal()];
        if (i3 == 1) {
            return Direction.BEFORE;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return Direction.AFTER;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i10 = iArr[direction.ordinal()];
        if (i10 == 1) {
            return Direction.BEFORE;
        }
        if (i10 == 2) {
            return Direction.ON;
        }
        if (i10 == 3) {
            return Direction.AFTER;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final androidx.compose.ui.p z(androidx.compose.ui.p pVar, InterfaceC0513f interfaceC0513f, androidx.compose.foundation.text.z zVar) {
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(interfaceC0513f, zVar, null);
        androidx.compose.ui.input.pointer.h hVar = androidx.compose.ui.input.pointer.x.f11442a;
        return pVar.f0(new SuspendPointerInputElement(interfaceC0513f, zVar, null, selectionGesturesKt$selectionGestureInput$1, 4));
    }
}
