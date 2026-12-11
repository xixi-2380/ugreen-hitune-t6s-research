package io.mimi.sdk.testflow.shared.environmentmeter;

import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.shared.environmentmeter.EnvironmentMeterController$averageReading$1", f = "EnvironmentMeterController.kt", l = {LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING}, m = "invokeSuspend")
final class EnvironmentMeterController$averageReading$1 extends SuspendLambda implements Function1 {
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvironmentMeterController$averageReading$1(b bVar, Continuation<? super EnvironmentMeterController$averageReading$1> continuation) {
        super(1, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new EnvironmentMeterController$averageReading$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (kotlinx.coroutines.D.m(100, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            kotlin.f.b(r7)
            goto L4a
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L19:
            java.lang.Object r1 = r6.L$0
            androidx.lifecycle.N r1 = (androidx.p011lifecycle.N) r1
            kotlin.f.b(r7)
            goto L3a
        L21:
            kotlin.f.b(r7)
            io.mimi.sdk.testflow.shared.environmentmeter.b r7 = r6.this$0
            androidx.lifecycle.N r1 = r7.f32139f
            r6.L$0 = r1
            r6.label = r4
            kotlin.coroutines.h r4 = r7.c
            io.mimi.sdk.testflow.shared.environmentmeter.EnvironmentMeterController$getAverageLoudnessRating$2 r5 = new io.mimi.sdk.testflow.shared.environmentmeter.EnvironmentMeterController$getAverageLoudnessRating$2
            r5.<init>(r7, r2)
            java.lang.Object r7 = kotlinx.coroutines.D.N(r4, r5, r6)
            if (r7 != r0) goto L3a
            goto L49
        L3a:
            r1.h(r7)
            r6.L$0 = r2
            r6.label = r3
            r1 = 100
            java.lang.Object r7 = kotlinx.coroutines.D.m(r1, r6)
            if (r7 != r0) goto L4a
        L49:
            return r0
        L4a:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.shared.environmentmeter.EnvironmentMeterController$averageReading$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((EnvironmentMeterController$averageReading$1) create(continuation)).invokeSuspend(m.f33901a);
    }
}
