package androidx.compose.foundation;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.InterfaceC0777i;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: renamed from: androidx.compose.foundation.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0415c extends AbstractC0779k implements androidx.compose.ui.modifier.e, InterfaceC0777i, androidx.compose.ui.node.j0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8399p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.compose.foundation.interaction.m f8400q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p051dc.a f8401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0413a f8402s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p051dc.a f8403t = new p051dc.a() { // from class: androidx.compose.foundation.AbstractClickablePointerInputNode$delayPressInteraction$1
        {
            super(0);
        }

        @Override // p051dc.a
        public final Boolean invoke() {
            boolean z10;
            if (((Boolean) this.this$0.a(androidx.compose.foundation.gestures.W.f8471d)).booleanValue()) {
                z10 = true;
            } else {
                AbstractC0415c abstractC0415c = this.this$0;
                int i3 = AbstractC0530u.f9717b;
                ViewParent parent = ((View) androidx.compose.ui.node.E.o(abstractC0415c, androidx.compose.ui.platform.N.f11855f)).getParent();
                while (true) {
                    if (parent == null || !(parent instanceof ViewGroup)) {
                        z10 = false;
                    } else {
                        ViewGroup viewGroup = (ViewGroup) parent;
                        if (viewGroup.shouldDelayChildPressedState()) {
                            break;
                        }
                        parent = viewGroup.getParent();
                    }
                }
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.A f8404u;

    public AbstractC0415c(boolean z10, androidx.compose.foundation.interaction.m mVar, p051dc.a aVar, C0413a c0413a) {
        this.f8399p = z10;
        this.f8400q = mVar;
        this.f8401r = aVar;
        this.f8402s = c0413a;
        AbstractClickablePointerInputNode$pointerInputNode$1 abstractClickablePointerInputNode$pointerInputNode$1 = new AbstractClickablePointerInputNode$pointerInputNode$1(this, null);
        androidx.compose.ui.input.pointer.h hVar = androidx.compose.ui.input.pointer.x.f11442a;
        androidx.compose.ui.input.pointer.A a2 = new androidx.compose.ui.input.pointer.A(abstractClickablePointerInputNode$pointerInputNode$1);
        M0(a2);
        this.f8404u = a2;
    }

    public final Object O0(androidx.compose.foundation.gestures.N n6, long j, SuspendLambda suspendLambda) {
        androidx.compose.foundation.interaction.m mVar = this.f8400q;
        kotlin.m mVar2 = kotlin.m.f33901a;
        if (mVar != null) {
            Object objL = kotlinx.coroutines.D.l(new ClickableKt$handlePressInteraction$2(n6, j, mVar, this.f8402s, this.f8403t, null), suspendLambda);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objL != coroutineSingletons) {
                objL = mVar2;
            }
            if (objL == coroutineSingletons) {
                return objL;
            }
        }
        return mVar2;
    }

    public abstract Object P0(androidx.compose.ui.input.pointer.s sVar, Continuation continuation);

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        this.f8404u.Z();
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(androidx.compose.ui.input.pointer.h hVar, PointerEventPass pointerEventPass, long j) {
        this.f8404u.x(hVar, pointerEventPass, j);
    }
}
