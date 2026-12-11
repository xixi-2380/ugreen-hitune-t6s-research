package com.ugreen.iot.ui.fragment.datamanager;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$initObserver$3$2$1", f = "DataManagerFragment.kt", l = {Opcodes.DUP, 90}, m = "invokeSuspend")
final class DataManagerFragment$initObserver$3$2$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$initObserver$3$2$1(DataManagerFragment dataManagerFragment, Continuation<? super DataManagerFragment$initObserver$3$2$1> continuation) {
        super(2, continuation);
        this.this$0 = dataManagerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DataManagerFragment$initObserver$3$2$1 dataManagerFragment$initObserver$3$2$1 = new DataManagerFragment$initObserver$3$2$1(this.this$0, continuation);
        dataManagerFragment$initObserver$3$2$1.L$0 = obj;
        return dataManagerFragment$initObserver$3$2$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment.s(r1, (java.util.List) r6, r5) == r0) goto L21;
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
            kotlin.m r2 = kotlin.m.f33901a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L24
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            kotlin.f.b(r6)     // Catch: java.lang.Throwable -> L12
            goto L4a
        L12:
            r6 = move-exception
            goto L4f
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1c:
            java.lang.Object r1 = r5.L$0
            com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment r1 = (com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment) r1
            kotlin.f.b(r6)     // Catch: java.lang.Throwable -> L12
            goto L3c
        L24:
            kotlin.f.b(r6)
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.B r6 = (kotlinx.coroutines.B) r6
            com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment r1 = r5.this$0
            com.ugreen.iot.viewModel.n r6 = r1.u()     // Catch: java.lang.Throwable -> L12
            r5.L$0 = r1     // Catch: java.lang.Throwable -> L12
            r5.label = r4     // Catch: java.lang.Throwable -> L12
            java.lang.Object r6 = com.ugreen.iot.viewModel.C1630n.v(r6, r5)     // Catch: java.lang.Throwable -> L12
            if (r6 != r0) goto L3c
            goto L49
        L3c:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L12
            r4 = 0
            r5.L$0 = r4     // Catch: java.lang.Throwable -> L12
            r5.label = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r6 = com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment.s(r1, r6, r5)     // Catch: java.lang.Throwable -> L12
            if (r6 != r0) goto L4a
        L49:
            return r0
        L4a:
            java.lang.Object r6 = kotlin.Result.m708constructorimpl(r2)     // Catch: java.lang.Throwable -> L12
            goto L57
        L4f:
            kotlin.Result$Failure r6 = kotlin.f.a(r6)
            java.lang.Object r6 = kotlin.Result.m708constructorimpl(r6)
        L57:
            boolean r0 = kotlin.Result.m715isSuccessimpl(r6)
            if (r0 == 0) goto L60
            r0 = r6
            kotlin.m r0 = (kotlin.m) r0
        L60:
            java.lang.Throwable r6 = kotlin.Result.m711exceptionOrNullimpl(r6)
            if (r6 == 0) goto L73
            boolean r0 = com.ugreen.common.l.f27667a
            java.lang.String r6 = r6.getMessage()
            java.lang.String r0 = "refresh fail :"
            java.lang.String r1 = "DataManagerFragment"
            D0.c.B(r0, r6, r1)
        L73:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$initObserver$3$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$initObserver$3$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
