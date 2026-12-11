package androidx.compose.foundation;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M extends androidx.compose.ui.o implements androidx.compose.ui.node.j0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.foundation.interaction.m f8361n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.foundation.interaction.i f8362o;

    @Override // androidx.compose.ui.o
    public final void G0() {
        P0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M0(ContinuationImpl continuationImpl) {
        HoverableNode$emitEnter$1 hoverableNode$emitEnter$1;
        M m2;
        androidx.compose.foundation.interaction.i iVar;
        if (continuationImpl instanceof HoverableNode$emitEnter$1) {
            hoverableNode$emitEnter$1 = (HoverableNode$emitEnter$1) continuationImpl;
            int i3 = hoverableNode$emitEnter$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitEnter$1.label = i3 - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(this, continuationImpl);
            }
        } else {
            hoverableNode$emitEnter$1 = new HoverableNode$emitEnter$1(this, continuationImpl);
        }
        Object obj = hoverableNode$emitEnter$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = hoverableNode$emitEnter$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (this.f8362o == null) {
                androidx.compose.foundation.interaction.i iVar2 = new androidx.compose.foundation.interaction.i();
                androidx.compose.foundation.interaction.m mVar = this.f8361n;
                hoverableNode$emitEnter$1.L$0 = this;
                hoverableNode$emitEnter$1.L$1 = iVar2;
                hoverableNode$emitEnter$1.label = 1;
                if (((androidx.compose.foundation.interaction.n) mVar).b(iVar2, hoverableNode$emitEnter$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                m2 = this;
                iVar = iVar2;
            }
            return kotlin.m.f33901a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        iVar = (androidx.compose.foundation.interaction.i) hoverableNode$emitEnter$1.L$1;
        m2 = (M) hoverableNode$emitEnter$1.L$0;
        kotlin.f.b(obj);
        m2.f8362o = iVar;
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O0(ContinuationImpl continuationImpl) {
        HoverableNode$emitExit$1 hoverableNode$emitExit$1;
        M m2;
        if (continuationImpl instanceof HoverableNode$emitExit$1) {
            hoverableNode$emitExit$1 = (HoverableNode$emitExit$1) continuationImpl;
            int i3 = hoverableNode$emitExit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hoverableNode$emitExit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(this, continuationImpl);
            }
        } else {
            hoverableNode$emitExit$1 = new HoverableNode$emitExit$1(this, continuationImpl);
        }
        Object obj = hoverableNode$emitExit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = hoverableNode$emitExit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            androidx.compose.foundation.interaction.i iVar = this.f8362o;
            if (iVar != null) {
                androidx.compose.foundation.interaction.j jVar = new androidx.compose.foundation.interaction.j(iVar);
                androidx.compose.foundation.interaction.m mVar = this.f8361n;
                hoverableNode$emitExit$1.L$0 = this;
                hoverableNode$emitExit$1.label = 1;
                if (((androidx.compose.foundation.interaction.n) mVar).b(jVar, hoverableNode$emitExit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                m2 = this;
            }
            return kotlin.m.f33901a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        m2 = (M) hoverableNode$emitExit$1.L$0;
        kotlin.f.b(obj);
        m2.f8362o = null;
        return kotlin.m.f33901a;
    }

    public final void P0() {
        androidx.compose.foundation.interaction.i iVar = this.f8362o;
        if (iVar != null) {
            ((androidx.compose.foundation.interaction.n) this.f8361n).c(new androidx.compose.foundation.interaction.j(iVar));
            this.f8362o = null;
        }
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        P0();
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(androidx.compose.ui.input.pointer.h hVar, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.Main) {
            int i3 = hVar.f11405d;
            if (i3 == 4) {
                kotlinx.coroutines.D.A(B0(), null, null, new HoverableNode$onPointerEvent$1(this, null), 3);
            } else if (i3 == 5) {
                kotlinx.coroutines.D.A(B0(), null, null, new HoverableNode$onPointerEvent$2(this, null), 3);
            }
        }
    }
}
