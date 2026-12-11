package com.ugreen.care.repo.local;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ugreen.common.utils.i;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lb9/c;", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.local.LocalDeviceSortDataSource$getSortDeviceList$2", f = "LocalDeviceSortDataSource.kt", l = {}, m = "invokeSuspend")
final class LocalDeviceSortDataSource$getSortDeviceList$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"com/ugreen/common/utils/j", "Lcom/google/gson/reflect/TypeToken;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends p022b9.c>> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDeviceSortDataSource$getSortDeviceList$2(g gVar, Continuation<? super LocalDeviceSortDataSource$getSortDeviceList$2> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LocalDeviceSortDataSource$getSortDeviceList$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        g gVar = this.this$0;
        String strJ = gVar.f27538a.j(gVar.f27539b, "");
        if (strJ == null || q.N0(strJ)) {
            return EmptyList.INSTANCE;
        }
        Type type = new a().getType();
        Gson gson = i.f27690a;
        List list = (List) i.f27690a.fromJson(strJ, type);
        return list == null ? EmptyList.INSTANCE : list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super List<p022b9.c>> continuation) {
        return ((LocalDeviceSortDataSource$getSortDeviceList$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
