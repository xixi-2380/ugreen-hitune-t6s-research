package com.ugreen.care.repo.device.setup;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "La9/c;", "<anonymous>", "(Lkotlinx/coroutines/B;)La9/c;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.device.setup.BleDeviceScannerImpl$scanByFilter$2", f = "BleDeviceScannerImpl.kt", l = {160}, m = "invokeSuspend")
final class BleDeviceScannerImpl$scanByFilter$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $filter;
    final /* synthetic */ long $timeout;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleDeviceScannerImpl$scanByFilter$2(b bVar, long j, Function1 function1, Continuation<? super BleDeviceScannerImpl$scanByFilter$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$timeout = j;
        this.$filter = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new BleDeviceScannerImpl$scanByFilter$2(this.this$0, this.$timeout, this.$filter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return obj;
        }
        f.b(obj);
        b bVar = this.this$0;
        long j = this.$timeout;
        Function1 function1 = this.$filter;
        this.L$0 = bVar;
        this.L$1 = function1;
        this.J$0 = j;
        this.label = 1;
        C2122k c2122k = new C2122k(1, J.c.J(this));
        c2122k.r();
        bVar.b(new a(function1, bVar, c2122k), j);
        Object objQ = c2122k.q();
        return objQ == coroutineSingletons ? coroutineSingletons : objQ;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super p008a9.c> continuation) {
        return ((BleDeviceScannerImpl$scanByFilter$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
