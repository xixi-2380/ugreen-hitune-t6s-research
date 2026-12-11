package androidx.compose.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0492s extends AbstractC0415c {
    @Override // androidx.compose.foundation.AbstractC0415c
    public final Object P0(androidx.compose.ui.input.pointer.s sVar, Continuation continuation) {
        long jD = F0.a.D(((androidx.compose.ui.input.pointer.A) sVar).f11381t);
        int i3 = T.i.c;
        this.f8402s.c = p000a.a.b((int) (jD >> 32), (int) (jD & 4294967295L));
        Object objD = androidx.compose.foundation.gestures.c0.d(sVar, new ClickablePointerInputNode$pointerInput$2(this, null), new Function1() { // from class: androidx.compose.foundation.ClickablePointerInputNode$pointerInput$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m57invokek4lQ0M(((F.c) obj).f1553a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m57invokek4lQ0M(long j) {
                C0492s c0492s = this.this$0;
                if (c0492s.f8399p) {
                    c0492s.f8401r.invoke();
                }
            }
        }, (SuspendLambda) continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }
}
