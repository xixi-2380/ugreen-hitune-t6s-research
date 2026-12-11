package com.ugreen.care.repo;

import com.ugreen.care.repo.local.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.DeviceSortRepositoryImpl$post$2", f = "DeviceSortRepositoryImpl.kt", l = {23}, m = "invokeSuspend")
final class DeviceSortRepositoryImpl$post$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<p022b9.c> $deviceList;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSortRepositoryImpl$post$2(a aVar, List<p022b9.c> list, Continuation<? super DeviceSortRepositoryImpl$post$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$deviceList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DeviceSortRepositoryImpl$post$2(this.this$0, this.$deviceList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            g gVar = this.this$0.f27493a;
            List<p022b9.c> list = this.$deviceList;
            this.label = 1;
            objB = gVar.b(list, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objB = ((Result) obj).getValue();
        }
        return Result.m707boximpl(objB);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<m>> continuation) {
        return ((DeviceSortRepositoryImpl$post$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
