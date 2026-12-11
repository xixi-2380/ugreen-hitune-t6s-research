package io.mimi.sdk.testflow.fragment;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.fragment.TestFlowInitializationViewModel$fetch$1", f = "TestFlowInitializationViewModel.kt", l = {70, 73}, m = "invokeSuspend")
final class TestFlowInitializationViewModel$fetch$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestFlowInitializationViewModel$fetch$1(e eVar, Continuation<? super TestFlowInitializationViewModel$fetch$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestFlowInitializationViewModel$fetch$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r1.s(r6, r5) == r0) goto L27;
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
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.f.b(r6)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            goto Lc1
        L12:
            r6 = move-exception
            goto L8b
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            kotlin.f.b(r6)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            goto L47
        L21:
            kotlin.f.b(r6)
            io.mimi.sdk.testflow.fragment.e r6 = r5.this$0     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            Sa.f r6 = r6.f32089b     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.core.internal.user.a r6 = (io.mimi.sdk.core.internal.user.a) r6     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.common.observable.c r6 = r6.f31629h     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            kotlinx.coroutines.flow.U0 r6 = r6.f31322a     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            java.lang.Object r6 = r6.getValue()     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            Oa.a r6 = (Oa.a) r6     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            java.lang.Object r6 = r6.f3916a     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            if (r6 == 0) goto L83
            io.mimi.sdk.testflow.fragment.e r6 = r5.this$0     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.testflow.activity.usecase.c r6 = r6.c     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            r5.label = r3     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.testflow.activity.usecase.e r6 = (io.mimi.sdk.testflow.activity.usecase.e) r6     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            java.lang.Object r6 = r6.a(r5)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            if (r6 != r0) goto L47
            goto L68
        L47:
            io.mimi.sdk.core.model.tests.MimiTestTypeConfiguration r6 = (io.mimi.sdk.core.model.tests.MimiTestTypeConfiguration) r6     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.testflow.fragment.e r1 = r5.this$0     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.testflow.activity.usecase.h r1 = r1.f32090d     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.testflow.activity.usecase.j r1 = (io.mimi.sdk.testflow.activity.usecase.j) r1     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.testflow.activity.usecase.n r6 = r1.b(r6)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            boolean r1 = r6 instanceof io.mimi.sdk.testflow.activity.usecase.k     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            if (r1 == 0) goto L58
            goto L5a
        L58:
            boolean r3 = r6 instanceof io.mimi.sdk.testflow.activity.usecase.m     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
        L5a:
            if (r3 == 0) goto L69
            io.mimi.sdk.testflow.fragment.e r1 = r5.this$0     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            kotlinx.coroutines.channels.f r1 = r1.f32093g     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            r5.label = r2     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            java.lang.Object r6 = r1.s(r6, r5)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            if (r6 != r0) goto Lc1
        L68:
            return r0
        L69:
            io.mimi.sdk.testflow.activity.usecase.l r0 = io.mimi.sdk.testflow.activity.usecase.l.f32062a     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            boolean r6 = r6.equals(r0)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            if (r6 == 0) goto Lc1
            io.mimi.sdk.testflow.fragment.e r6 = r5.this$0     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            kotlinx.coroutines.flow.U0 r6 = r6.f32091e     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            io.mimi.sdk.testflow.fragment.a r0 = new io.mimi.sdk.testflow.fragment.a     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            Cb.c r1 = Cb.c.f711e     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            r0.<init>(r1)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            r6.getClass()     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            r6.l(r4, r0)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            goto Lc1
        L83:
            io.mimi.sdk.core.MimiCoreException$Generic r6 = new io.mimi.sdk.core.MimiCoreException$Generic     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            java.lang.String r0 = "The user seems not to be authenticated."
            r6.<init>(r0, r4, r2, r4)     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
            throw r6     // Catch: io.mimi.sdk.core.MimiCoreException -> L12
        L8b:
            io.mimi.sdk.testflow.fragment.e r0 = r5.this$0
            w2.c r1 = io.mimi.sdk.testflow.fragment.e.f32088i
            r0.getClass()
            c5.e r1 = Qa.b.f4319b
            kotlin.reflect.y[] r1 = io.mimi.sdk.testflow.fragment.e.j
            r2 = 0
            r1 = r1[r2]
            Qa.b r0 = p031c5.e.y(r0, r1)
            java.lang.String r0 = r0.f4320a
            r1 = 5
            java.lang.String r2 = "Failed getting the test type configurations"
            p031c5.e.t(r0, r1, r2, r6)
            io.mimi.sdk.testflow.fragment.e r0 = r5.this$0
            kotlinx.coroutines.flow.U0 r0 = r0.f32091e
            io.mimi.sdk.testflow.fragment.a r1 = new io.mimi.sdk.testflow.fragment.a
            Cb.b r2 = new Cb.b
            java.lang.String r6 = r6.getLocalizedMessage()
            if (r6 != 0) goto Lb5
            java.lang.String r6 = ""
        Lb5:
            r2.<init>(r6)
            r1.<init>(r2)
            r0.getClass()
            r0.l(r4, r1)
        Lc1:
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.fragment.TestFlowInitializationViewModel$fetch$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestFlowInitializationViewModel$fetch$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
