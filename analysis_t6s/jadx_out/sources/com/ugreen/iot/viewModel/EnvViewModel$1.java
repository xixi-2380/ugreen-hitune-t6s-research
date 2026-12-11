package com.ugreen.iot.viewModel;

import com.ugreen.data.EnvData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "keyword", "", "Lcom/ugreen/data/EnvData;", "envList", "selectEnv", "Lcom/ugreen/iot/viewModel/w;", "<anonymous>", "(Ljava/lang/String;Ljava/util/List;Lcom/ugreen/data/EnvData;)Lcom/ugreen/iot/viewModel/w;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.EnvViewModel$1", f = "EnvViewModel.kt", l = {}, m = "invokeSuspend")
final class EnvViewModel$1 extends SuspendLambda implements p051dc.p {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    public EnvViewModel$1(Continuation<? super EnvViewModel$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        String str = (String) this.L$0;
        List list = (List) this.L$1;
        EnvData envData = (EnvData) this.L$2;
        if (!kotlin.text.q.N0(str)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                EnvData envData2 = (EnvData) obj2;
                if (kotlin.text.q.z0(envData2.getCountry(), str, true) || kotlin.text.q.z0(envData2.getCountryId(), str, true) || kotlin.text.q.z0(envData2.getCountryEn(), str, true)) {
                    arrayList.add(obj2);
                }
            }
            list = arrayList;
        }
        return new C1638w(envData, str, list);
    }

    @Override // p051dc.p
    public final Object invoke(String str, List<EnvData> list, EnvData envData, Continuation<? super C1638w> continuation) {
        EnvViewModel$1 envViewModel$1 = new EnvViewModel$1(continuation);
        envViewModel$1.L$0 = str;
        envViewModel$1.L$1 = list;
        envViewModel$1.L$2 = envData;
        return envViewModel$1.invokeSuspend(kotlin.m.f33901a);
    }
}
