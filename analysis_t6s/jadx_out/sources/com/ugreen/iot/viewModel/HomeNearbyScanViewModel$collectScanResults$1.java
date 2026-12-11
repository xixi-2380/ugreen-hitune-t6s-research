package com.ugreen.iot.viewModel;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeNearbyScanViewModel$collectScanResults$1", f = "HomeNearbyScanViewModel.kt", l = {186}, m = "invokeSuspend")
final class HomeNearbyScanViewModel$collectScanResults$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ com.ugreen.care.domain.device.setup.repo.a $activeScanner;
    final /* synthetic */ long $bindingGeneration;
    int label;
    final /* synthetic */ F this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeNearbyScanViewModel$collectScanResults$1(com.ugreen.care.domain.device.setup.repo.a aVar, long j, F f10, Continuation<? super HomeNearbyScanViewModel$collectScanResults$1> continuation) {
        super(2, continuation);
        this.$activeScanner = aVar;
        this.$bindingGeneration = j;
        this.this$0 = f10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeNearbyScanViewModel$collectScanResults$1(this.$activeScanner, this.$bindingGeneration, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.care.domain.device.setup.repo.a aVar = this.$activeScanner;
            kotlinx.coroutines.flow.G0 g3 = ((com.ugreen.care.repo.device.setup.b) aVar).f27513h;
            E e10 = new E(this.$bindingGeneration, this.this$0, aVar);
            this.label = 1;
            if (g3.f35163a.c(e10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeNearbyScanViewModel$collectScanResults$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
