package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.ScanDeviceViewModel$getProducts$2", f = "ScanDeviceViewModel.kt", l = {135, 137}, m = "invokeSuspend")
final class ScanDeviceViewModel$getProducts$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ E0 this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.viewModel.ScanDeviceViewModel$getProducts$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "isRefreshing"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.iot.viewModel.ScanDeviceViewModel$getProducts$2$1", f = "ScanDeviceViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Boolean>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return Boolean.valueOf(!this.Z$0);
        }

        public final Object invoke(boolean z10, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(Boolean.valueOf(z10), continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceViewModel$getProducts$2(E0 e10, Continuation<? super ScanDeviceViewModel$getProducts$2> continuation) {
        super(2, continuation);
        this.this$0 = e10;
    }

    private static final C0 invokeSuspend$lambda$0(C0 c10) {
        return C0.a(c10, false, false, false, false, false, false, false, null, null, null, 1007);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ScanDeviceViewModel$getProducts$2(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if (kotlinx.coroutines.flow.AbstractC2086k.n(r5, r1, r4) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r5)
            goto L64
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            kotlin.f.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r5 = r5.getValue()
            goto L33
        L22:
            kotlin.f.b(r5)
            com.ugreen.iot.viewModel.E0 r5 = r4.this$0
            com.ugreen.care.domain.repo.k r5 = r5.j
            r4.label = r3
            r1 = 0
            java.lang.Object r5 = r5.c(r1, r4)
            if (r5 != r0) goto L33
            goto L63
        L33:
            boolean r5 = kotlin.Result.m714isFailureimpl(r5)
            if (r5 == 0) goto L64
            com.ugreen.iot.viewModel.E0 r5 = r4.this$0
            com.ugreen.care.domain.repo.k r5 = r5.j
            kotlinx.coroutines.flow.U0 r5 = r5.b()
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L64
            com.ugreen.iot.viewModel.E0 r5 = r4.this$0
            com.ugreen.care.domain.repo.k r5 = r5.j
            kotlinx.coroutines.flow.U0 r5 = r5.b()
            com.ugreen.iot.viewModel.ScanDeviceViewModel$getProducts$2$1 r1 = new com.ugreen.iot.viewModel.ScanDeviceViewModel$getProducts$2$1
            r3 = 0
            r1.<init>(r3)
            r4.label = r2
            java.lang.Object r5 = kotlinx.coroutines.flow.AbstractC2086k.n(r5, r1, r4)
            if (r5 != r0) goto L64
        L63:
            return r0
        L64:
            com.ugreen.iot.viewModel.E0 r5 = r4.this$0
            boolean r0 = r5.f29205i
            if (r0 == 0) goto L6b
            goto L80
        L6b:
            kotlinx.coroutines.flow.U0 r5 = r5.f29201e
        L6d:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.ugreen.iot.viewModel.g r1 = (com.ugreen.iot.viewModel.InterfaceC1618g) r1
            com.ugreen.iot.viewModel.C0 r1 = (com.ugreen.iot.viewModel.C0) r1
            com.ugreen.iot.viewModel.C0 r1 = invokeSuspend$lambda$0(r1)
            boolean r0 = r5.j(r0, r1)
            if (r0 == 0) goto L6d
        L80:
            kotlin.m r5 = kotlin.m.f33901a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.ScanDeviceViewModel$getProducts$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceViewModel$getProducts$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
