package com.ugreen.device.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/B;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.util.DataCollector$collectUntil$2", f = "DataCollector.kt", l = {59}, m = "invokeSuspend")
final class DataCollector$collectUntil$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<Object> $dataList;
    final /* synthetic */ Function1 $predicate;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataCollector$collectUntil$2(c cVar, List<Object> list, Function1 function1, Continuation<? super DataCollector$collectUntil$2> continuation) {
        super(2, continuation);
        this.$dataList = list;
        this.$predicate = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DataCollector$collectUntil$2(null, this.$dataList, this.$predicate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlinx.coroutines.channels.b bVar = (kotlinx.coroutines.channels.b) this.L$0;
        f.b(obj);
        while (((Boolean) obj).booleanValue()) {
            Object objC = bVar.c();
            this.$dataList.add(objC);
            if (((Boolean) this.$predicate.invoke(objC)).booleanValue()) {
                break;
            }
            this.L$0 = bVar;
            this.label = 1;
            obj = bVar.a(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Result.m707boximpl(Result.m708constructorimpl(this.$dataList));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<? extends List<Object>>> continuation) {
        return ((DataCollector$collectUntil$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
