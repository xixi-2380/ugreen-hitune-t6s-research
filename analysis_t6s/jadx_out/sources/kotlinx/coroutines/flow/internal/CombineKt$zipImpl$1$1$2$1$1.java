package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlin/m;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", l = {126, 129, 129}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ kotlinx.coroutines.r $collectJob;
    final /* synthetic */ kotlinx.coroutines.channels.r $second;
    final /* synthetic */ InterfaceC2084j $this_unsafeFlow;
    final /* synthetic */ p051dc.o $transform;
    final /* synthetic */ Object $value;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1$2$1$1(kotlinx.coroutines.channels.r rVar, InterfaceC2084j interfaceC2084j, p051dc.o oVar, Object obj, kotlinx.coroutines.r rVar2, Continuation<? super CombineKt$zipImpl$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$second = rVar;
        this.$this_unsafeFlow = interfaceC2084j;
        this.$transform = oVar;
        this.$value = obj;
        this.$collectJob = rVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new CombineKt$zipImpl$1$1$2$1$1(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, this.$collectJob, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r1.emit(r9, r8) == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2c
            if (r1 == r5) goto L24
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            kotlin.f.b(r9)
            goto L6d
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            kotlin.f.b(r9)
            goto L62
        L24:
            kotlin.f.b(r9)
            kotlinx.coroutines.channels.j r9 = (kotlinx.coroutines.channels.j) r9
            java.lang.Object r9 = r9.f35116a
            goto L3a
        L2c:
            kotlin.f.b(r9)
            kotlinx.coroutines.channels.r r9 = r8.$second
            r8.label = r5
            java.lang.Object r9 = r9.b(r8)
            if (r9 != r0) goto L3a
            goto L6c
        L3a:
            kotlinx.coroutines.r r1 = r8.$collectJob
            boolean r5 = r9 instanceof kotlinx.coroutines.channels.i
            if (r5 == 0) goto L4c
            java.lang.Throwable r9 = kotlinx.coroutines.channels.j.a(r9)
            if (r9 != 0) goto L4b
            kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r9.<init>(r1)
        L4b:
            throw r9
        L4c:
            kotlinx.coroutines.flow.j r1 = r8.$this_unsafeFlow
            dc.o r5 = r8.$transform
            java.lang.Object r6 = r8.$value
            com.ugreen.unisdk.h6magic.custom.ota.e r7 = kotlinx.coroutines.flow.internal.b.f35227b
            if (r9 != r7) goto L57
            r9 = r2
        L57:
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = r5.invoke(r6, r9, r8)
            if (r9 != r0) goto L62
            goto L6c
        L62:
            r8.L$0 = r2
            r8.label = r3
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L6d
        L6c:
            return r0
        L6d:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlin.m mVar, Continuation<? super kotlin.m> continuation) {
        return ((CombineKt$zipImpl$1$1$2$1$1) create(mVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
