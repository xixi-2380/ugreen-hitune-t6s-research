package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.C0491q;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0550c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.H f10122a = new androidx.compose.runtime.H(new p051dc.a() { // from class: androidx.compose.material3.SurfaceKt$LocalAbsoluteTonalElevation$1
        @Override // p051dc.a
        public /* synthetic */ Object invoke() {
            return new T.e(m256invokeD9Ej5fM());
        }

        /* JADX INFO: renamed from: invoke-D9Ej5fM, reason: not valid java name */
        public final float m256invokeD9Ej5fM() {
            return 0;
        }
    });

    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.material3.SurfaceKt$Surface$1, kotlin.jvm.internal.Lambda] */
    public static final void a(final androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, final long j, long j2, float f10, float f11, C0491q c0491q, final androidx.compose.runtime.internal.a aVar, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-513881741);
        if ((i10 & 2) != 0) {
            w = androidx.compose.ui.graphics.C.f11108a;
        }
        final androidx.compose.ui.graphics.W w3 = w;
        long jB = (i10 & 8) != 0 ? AbstractC0572h0.b(j, c0691n) : j2;
        float f12 = (i10 & 16) != 0 ? 0 : f10;
        final float f13 = (i10 & 32) != 0 ? 0 : f11;
        final C0491q c0491q2 = (i10 & 64) != 0 ? null : c0491q;
        androidx.compose.runtime.H h10 = f10122a;
        final float f14 = ((T.e) c0691n.k(h10)).f4783a + f12;
        C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(jB, AbstractC0640v0.f10525a), h10.b(new T.e(f14))}, androidx.compose.runtime.internal.b.b(c0691n, -70914509, new Function2() { // from class: androidx.compose.material3.SurfaceKt$Surface$1

            /* JADX INFO: renamed from: androidx.compose.material3.SurfaceKt$Surface$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/s;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "androidx.compose.material3.SurfaceKt$Surface$1$3", f = "Surface.kt", l = {}, m = "invokeSuspend")
            public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
                int label;

                public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass3(continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(androidx.compose.ui.input.pointer.s sVar, Continuation<? super kotlin.m> continuation) {
                    return ((AnonymousClass3) create(sVar, continuation)).invokeSuspend(kotlin.m.f33901a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.f.b(obj);
                    return kotlin.m.f33901a;
                }
            }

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
                if ((i11 & 3) == 2) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    if (c0691n2.z()) {
                        c0691n2.N();
                        return;
                    }
                }
                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                androidx.compose.ui.p pVarA = androidx.compose.ui.input.pointer.x.a(androidx.compose.ui.semantics.n.b(AbstractC0550c3.e(pVar, w3, AbstractC0550c3.f(j, f14, interfaceC0683j2), c0491q2, ((T.b) c0691n3.k(AbstractC0801d0.f11932e)).k0(f13)), false, new Function1() { // from class: androidx.compose.material3.SurfaceKt$Surface$1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.j(vVar);
                    }
                }), kotlin.m.f33901a, new AnonymousClass3(null));
                Function2 function2 = aVar;
                c0691n3.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n3);
                c0691n3.U(-1323940314);
                int i12 = c0691n3.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                InterfaceC0776h.f11724n1.getClass();
                p051dc.a aVar2 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                c0691n3.X();
                if (c0691n3.f10797O) {
                    c0691n3.l(aVar2);
                } else {
                    c0691n3.g0();
                }
                C0663c.R(c0691n3, hC, C0775g.f11722f);
                C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                Function2 function3 = C0775g.f11723g;
                if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i12))) {
                    androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                androidx.appcompat.widget.d1.D(function2, c0691n3, 0, false, true);
                c0691n3.q(false);
                c0691n3.q(false);
            }
        }), c0691n, 48);
        c0691n.q(false);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.material3.SurfaceKt$Surface$5, kotlin.jvm.internal.Lambda] */
    public static final void b(final boolean z10, final p051dc.a aVar, final androidx.compose.ui.p pVar, boolean z11, final androidx.compose.ui.graphics.W w, final long j, long j2, float f10, float f11, C0491q c0491q, androidx.compose.foundation.interaction.m mVar, final androidx.compose.runtime.internal.a aVar2, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        final androidx.compose.foundation.interaction.m mVar2;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(540296512);
        final boolean z12 = (i10 & 8) != 0 ? true : z11;
        long jB = (i10 & 64) != 0 ? AbstractC0572h0.b(j, c0691n) : j2;
        float f12 = (i10 & 128) != 0 ? 0 : f10;
        final float f13 = (i10 & 256) != 0 ? 0 : f11;
        final C0491q c0491q2 = (i10 & 512) != 0 ? null : c0491q;
        if ((i10 & 1024) != 0) {
            c0691n.U(-746935250);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = androidx.appcompat.widget.d1.g(c0691n);
            }
            c0691n.q(false);
            mVar2 = (androidx.compose.foundation.interaction.m) objJ;
        } else {
            mVar2 = mVar;
        }
        androidx.compose.runtime.H h10 = f10122a;
        final float f14 = ((T.e) c0691n.k(h10)).f4783a + f12;
        C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(jB, AbstractC0640v0.f10525a), h10.b(new T.e(f14))}, androidx.compose.runtime.internal.b.b(c0691n, -1164547968, new Function2() { // from class: androidx.compose.material3.SurfaceKt$Surface$5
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
                if ((i11 & 3) == 2) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    if (c0691n2.z()) {
                        c0691n2.N();
                        return;
                    }
                }
                androidx.compose.ui.p pVar2 = pVar;
                androidx.compose.runtime.R0 r3 = AbstractC0627s1.f10485a;
                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                androidx.compose.ui.p pVarA = androidx.compose.foundation.selection.a.a(AbstractC0550c3.e(pVar2.f0(MinimumInteractiveModifier.f9944a), w, AbstractC0550c3.f(j, f14, interfaceC0683j2), c0491q2, ((T.b) c0691n3.k(AbstractC0801d0.f11932e)).k0(f13)), z10, mVar2, androidx.compose.material.ripple.m.a(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, c0691n3, 0, 7), z12, null, aVar);
                Function2 function2 = aVar2;
                c0691n3.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n3);
                c0691n3.U(-1323940314);
                int i12 = c0691n3.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                InterfaceC0776h.f11724n1.getClass();
                p051dc.a aVar3 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                c0691n3.X();
                if (c0691n3.f10797O) {
                    c0691n3.l(aVar3);
                } else {
                    c0691n3.g0();
                }
                C0663c.R(c0691n3, hC, C0775g.f11722f);
                C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                Function2 function3 = C0775g.f11723g;
                if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i12))) {
                    androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                androidx.appcompat.widget.d1.D(function2, c0691n3, 0, false, true);
                c0691n3.q(false);
                c0691n3.q(false);
            }
        }), c0691n, 48);
        c0691n.q(false);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.material3.SurfaceKt$Surface$7, kotlin.jvm.internal.Lambda] */
    public static final void c(final boolean z10, final Function1 function1, final androidx.compose.ui.p pVar, final boolean z11, final androidx.compose.ui.graphics.W w, final long j, long j2, C0491q c0491q, final androidx.compose.foundation.interaction.m mVar, final androidx.compose.runtime.internal.a aVar, C0691n c0691n, int i3, int i10) {
        c0691n.U(-1877401889);
        float f10 = 0;
        final float f11 = 0;
        final C0491q c0491q2 = (i10 & 512) != 0 ? null : c0491q;
        androidx.compose.runtime.H h10 = f10122a;
        final float f12 = ((T.e) c0691n.k(h10)).f4783a + f10;
        C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(j2, AbstractC0640v0.f10525a), h10.b(new T.e(f12))}, androidx.compose.runtime.internal.b.b(c0691n, 712720927, new Function2() { // from class: androidx.compose.material3.SurfaceKt$Surface$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0683j interfaceC0683j, int i11) {
                if ((i11 & 3) == 2) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j;
                    if (c0691n2.z()) {
                        c0691n2.N();
                        return;
                    }
                }
                androidx.compose.ui.p pVar2 = pVar;
                androidx.compose.runtime.R0 r3 = AbstractC0627s1.f10485a;
                C0691n c0691n3 = (C0691n) interfaceC0683j;
                androidx.compose.ui.p pVarC = androidx.compose.foundation.selection.a.c(AbstractC0550c3.e(pVar2.f0(MinimumInteractiveModifier.f9944a), w, AbstractC0550c3.f(j, f12, interfaceC0683j), c0491q2, ((T.b) c0691n3.k(AbstractC0801d0.f11932e)).k0(f11)), z10, mVar, androidx.compose.material.ripple.m.a(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, c0691n3, 0, 7), z11, null, function1);
                Function2 function2 = aVar;
                c0691n3.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n3);
                c0691n3.U(-1323940314);
                int i12 = c0691n3.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                InterfaceC0776h.f11724n1.getClass();
                p051dc.a aVar2 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarC);
                c0691n3.X();
                if (c0691n3.f10797O) {
                    c0691n3.l(aVar2);
                } else {
                    c0691n3.g0();
                }
                C0663c.R(c0691n3, hC, C0775g.f11722f);
                C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                Function2 function3 = C0775g.f11723g;
                if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i12))) {
                    androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                androidx.appcompat.widget.d1.D(function2, c0691n3, 0, false, true);
                c0691n3.q(false);
                c0691n3.q(false);
            }
        }), c0691n, 48);
        c0691n.q(false);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.material3.SurfaceKt$Surface$3, kotlin.jvm.internal.Lambda] */
    public static final void d(final p051dc.a aVar, final androidx.compose.ui.p pVar, boolean z10, final androidx.compose.ui.graphics.W w, final long j, long j2, float f10, float f11, C0491q c0491q, final androidx.compose.foundation.interaction.m mVar, final androidx.compose.runtime.internal.a aVar2, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-789752804);
        final boolean z11 = (i10 & 4) != 0 ? true : z10;
        long jB = (i10 & 32) != 0 ? AbstractC0572h0.b(j, c0691n) : j2;
        float f12 = (i10 & 64) != 0 ? 0 : f10;
        final float f13 = (i10 & 128) != 0 ? 0 : f11;
        final C0491q c0491q2 = (i10 & 256) != 0 ? null : c0491q;
        androidx.compose.runtime.H h10 = f10122a;
        final float f14 = ((T.e) c0691n.k(h10)).f4783a + f12;
        C0663c.b(new C0698q0[]{androidx.compose.foundation.text.o.f(jB, AbstractC0640v0.f10525a), h10.b(new T.e(f14))}, androidx.compose.runtime.internal.b.b(c0691n, 1279702876, new Function2() { // from class: androidx.compose.material3.SurfaceKt$Surface$3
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
                if ((i11 & 3) == 2) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    if (c0691n2.z()) {
                        c0691n2.N();
                        return;
                    }
                }
                androidx.compose.ui.p pVar2 = pVar;
                androidx.compose.runtime.R0 r3 = AbstractC0627s1.f10485a;
                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                androidx.compose.ui.p pVarE = AbstractC0446i.e(AbstractC0550c3.e(pVar2.f0(MinimumInteractiveModifier.f9944a), w, AbstractC0550c3.f(j, f14, interfaceC0683j2), c0491q2, ((T.b) c0691n3.k(AbstractC0801d0.f11932e)).k0(f13)), mVar, androidx.compose.material.ripple.m.a(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, c0691n3, 0, 7), z11, null, aVar, 24);
                Function2 function2 = aVar2;
                c0691n3.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, true, c0691n3);
                c0691n3.U(-1323940314);
                int i12 = c0691n3.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                InterfaceC0776h.f11724n1.getClass();
                p051dc.a aVar3 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarE);
                c0691n3.X();
                if (c0691n3.f10797O) {
                    c0691n3.l(aVar3);
                } else {
                    c0691n3.g0();
                }
                C0663c.R(c0691n3, hC, C0775g.f11722f);
                C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                Function2 function3 = C0775g.f11723g;
                if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i12))) {
                    androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                androidx.appcompat.widget.d1.D(function2, c0691n3, 0, false, true);
                c0691n3.q(false);
                c0691n3.q(false);
            }
        }), c0691n, 48);
        c0691n.q(false);
    }

    public static final androidx.compose.ui.p e(androidx.compose.ui.p pVar, androidx.compose.ui.graphics.W w, long j, C0491q c0491q, float f10) {
        return androidx.compose.ui.draw.f.b(AbstractC0446i.c(androidx.compose.ui.graphics.C.m(pVar, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, w, false, 124895).f0(c0491q != null ? new BorderModifierNodeElement(c0491q.f9153a, c0491q.f9154b, w) : androidx.compose.ui.m.f11532a), j, w), w);
    }

    public static final long f(long j, float f10, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-2079918090);
        C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
        boolean zBooleanValue = ((Boolean) c0691n.k(AbstractC0572h0.f10252b)).booleanValue();
        if (C0737u.c(j, c0562f0.f10206p) && zBooleanValue) {
            j = AbstractC0572h0.e(c0562f0, f10);
        }
        c0691n.q(false);
        return j;
    }
}
