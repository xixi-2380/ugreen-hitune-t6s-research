package androidx.compose.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0534y extends AbstractC0415c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p051dc.a f9724v;
    public p051dc.a w;

    @Override // androidx.compose.foundation.AbstractC0415c
    public final Object P0(androidx.compose.ui.input.pointer.s sVar, Continuation continuation) {
        long jD = F0.a.D(((androidx.compose.ui.input.pointer.A) sVar).f11381t);
        int i3 = T.i.c;
        this.f8402s.c = p000a.a.b((int) (jD >> 32), (int) (jD & 4294967295L));
        Object objE = androidx.compose.foundation.gestures.c0.e(sVar, (!this.f8399p || this.w == null) ? null : new Function1() { // from class: androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m58invokek4lQ0M(((F.c) obj).f1553a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m58invokek4lQ0M(long j) {
                p051dc.a aVar = this.this$0.w;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }, (!this.f8399p || this.f9724v == null) ? null : new Function1() { // from class: androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m59invokek4lQ0M(((F.c) obj).f1553a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m59invokek4lQ0M(long j) {
                p051dc.a aVar = this.this$0.f9724v;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }, new CombinedClickablePointerInputNode$pointerInput$4(this, null), new Function1() { // from class: androidx.compose.foundation.CombinedClickablePointerInputNode$pointerInput$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m61invokek4lQ0M(((F.c) obj).f1553a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m61invokek4lQ0M(long j) {
                C0534y c0534y = this.this$0;
                if (c0534y.f8399p) {
                    c0534y.f8401r.invoke();
                }
            }
        }, (SuspendLambda) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : kotlin.m.f33901a;
    }
}
