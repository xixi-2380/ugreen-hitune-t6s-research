package androidx.compose.material3;

import androidx.compose.animation.core.C0373a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.CardElevation$animateElevation$2$1", f = "Card.kt", l = {732, 741}, m = "invokeSuspend")
final class CardElevation$animateElevation$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C0373a $animatable;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.k $interaction;
    final /* synthetic */ float $target;
    int label;
    final /* synthetic */ Q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardElevation$animateElevation$2$1(C0373a c0373a, float f10, boolean z10, Q q3, androidx.compose.foundation.interaction.k kVar, Continuation<? super CardElevation$animateElevation$2$1> continuation) {
        super(2, continuation);
        this.$animatable = c0373a;
        this.$target = f10;
        this.$enabled = z10;
        this.this$0 = q3;
        this.$interaction = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new CardElevation$animateElevation$2$1(this.$animatable, this.$target, this.$enabled, this.this$0, this.$interaction, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        if (r6.e(r2, r5) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        if (androidx.compose.material3.X0.a(r1, r3, r6, r4, r5) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            kotlin.f.b(r6)
            goto La5
        L1a:
            kotlin.f.b(r6)
            androidx.compose.animation.core.a r6 = r5.$animatable
            androidx.compose.runtime.i0 r6 = r6.f8204e
            java.lang.Object r6 = r6.getValue()
            T.e r6 = (T.e) r6
            float r6 = r6.f4783a
            float r1 = r5.$target
            boolean r6 = T.e.a(r6, r1)
            if (r6 != 0) goto La5
            boolean r6 = r5.$enabled
            if (r6 != 0) goto L47
            androidx.compose.animation.core.a r6 = r5.$animatable
            float r1 = r5.$target
            T.e r2 = new T.e
            r2.<init>(r1)
            r5.label = r3
            java.lang.Object r6 = r6.e(r2, r5)
            if (r6 != r0) goto La5
            goto La4
        L47:
            androidx.compose.animation.core.a r6 = r5.$animatable
            androidx.compose.runtime.i0 r6 = r6.f8204e
            java.lang.Object r6 = r6.getValue()
            T.e r6 = (T.e) r6
            float r6 = r6.f4783a
            androidx.compose.material3.Q r1 = r5.this$0
            float r1 = r1.f9990b
            boolean r1 = T.e.a(r6, r1)
            if (r1 == 0) goto L65
            androidx.compose.foundation.interaction.p r6 = new androidx.compose.foundation.interaction.p
            long r3 = F.c.f1550b
            r6.<init>(r3)
            goto L96
        L65:
            androidx.compose.material3.Q r1 = r5.this$0
            float r1 = r1.f9991d
            boolean r1 = T.e.a(r6, r1)
            if (r1 == 0) goto L75
            androidx.compose.foundation.interaction.i r6 = new androidx.compose.foundation.interaction.i
            r6.<init>()
            goto L96
        L75:
            androidx.compose.material3.Q r1 = r5.this$0
            float r1 = r1.c
            boolean r1 = T.e.a(r6, r1)
            if (r1 == 0) goto L85
            androidx.compose.foundation.interaction.f r6 = new androidx.compose.foundation.interaction.f
            r6.<init>()
            goto L96
        L85:
            androidx.compose.material3.Q r1 = r5.this$0
            float r1 = r1.f9992e
            boolean r6 = T.e.a(r6, r1)
            if (r6 == 0) goto L95
            androidx.compose.foundation.interaction.b r6 = new androidx.compose.foundation.interaction.b
            r6.<init>()
            goto L96
        L95:
            r6 = 0
        L96:
            androidx.compose.animation.core.a r1 = r5.$animatable
            float r3 = r5.$target
            androidx.compose.foundation.interaction.k r4 = r5.$interaction
            r5.label = r2
            java.lang.Object r6 = androidx.compose.material3.X0.a(r1, r3, r6, r4, r5)
            if (r6 != r0) goto La5
        La4:
            return r0
        La5:
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CardElevation$animateElevation$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((CardElevation$animateElevation$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
