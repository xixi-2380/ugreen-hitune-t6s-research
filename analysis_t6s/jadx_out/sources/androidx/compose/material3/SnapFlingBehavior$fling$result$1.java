package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "Landroidx/compose/material3/q;", "", "Landroidx/compose/animation/core/i;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroidx/compose/material3/q;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {97, 99}, m = "invokeSuspend")
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $initialVelocity;
    final /* synthetic */ androidx.compose.foundation.gestures.Q $this_fling;
    int label;
    final /* synthetic */ C0540a3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapFlingBehavior$fling$result$1(float f10, C0540a3 c0540a3, androidx.compose.foundation.gestures.Q q3, Continuation<? super SnapFlingBehavior$fling$result$1> continuation) {
        super(2, continuation);
        this.$initialVelocity = f10;
        this.this$0 = c0540a3;
        this.$this_fling = q3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new SnapFlingBehavior$fling$result$1(this.$initialVelocity, this.this$0, this.$this_fling, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (r12 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r12 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            kotlin.f.b(r12)
            r10 = r11
            goto L66
        L11:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L19:
            kotlin.f.b(r12)
            r10 = r11
            goto L53
        L1e:
            kotlin.f.b(r12)
            float r12 = r11.$initialVelocity
            float r12 = java.lang.Math.abs(r12)
            androidx.compose.material3.a3 r1 = r11.this$0
            float r1 = r1.f10101e
            float r1 = java.lang.Math.abs(r1)
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 > 0) goto L56
            androidx.compose.material3.a3 r4 = r11.this$0
            androidx.compose.foundation.gestures.Q r5 = r11.$this_fling
            float r12 = r11.$initialVelocity
            r11.label = r3
            androidx.compose.foundation.lazy.r r1 = r4.f10098a
            r2 = 0
            float r6 = androidx.compose.material3.C0540a3.f(r2, r1)
            r1 = 28
            androidx.compose.animation.core.h r8 = androidx.compose.animation.core.AbstractC0374b.b(r1, r2, r12)
            androidx.compose.animation.core.O r9 = r4.c
            r7 = r6
            r10 = r11
            java.lang.Object r12 = r4.d(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L53
            goto L65
        L53:
            androidx.compose.material3.q r12 = (androidx.compose.material3.C0616q) r12
            return r12
        L56:
            r10 = r11
            androidx.compose.material3.a3 r12 = r10.this$0
            androidx.compose.foundation.gestures.Q r1 = r10.$this_fling
            float r3 = r10.$initialVelocity
            r10.label = r2
            java.lang.Object r12 = androidx.compose.material3.C0540a3.b(r12, r1, r3, r11)
            if (r12 != r0) goto L66
        L65:
            return r0
        L66:
            androidx.compose.material3.q r12 = (androidx.compose.material3.C0616q) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior$fling$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super C0616q> continuation) {
        return ((SnapFlingBehavior$fling$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
