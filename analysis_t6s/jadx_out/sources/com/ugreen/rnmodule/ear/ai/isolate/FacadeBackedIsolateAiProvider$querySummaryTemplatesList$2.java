package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.I;
import com.ugreen.aiaudio.contract.N;
import com.ugreen.aiaudio.contract.S;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/ugreen/aiaudio/contract/N;", "type", "Lcom/ugreen/aiaudio/contract/S;", "gateway", "Lcom/ugreen/aiaudio/contract/G;", "", "Lcom/ugreen/aiaudio/contract/J;", "<anonymous>", "(Lcom/ugreen/aiaudio/contract/N;Lcom/ugreen/aiaudio/contract/S;)Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider$querySummaryTemplatesList$2", f = "FacadeBackedIsolateAiProvider.kt", l = {167}, m = "invokeSuspend")
final class FacadeBackedIsolateAiProvider$querySummaryTemplatesList$2 extends SuspendLambda implements p051dc.o {
    final /* synthetic */ String $productSerialNo;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacadeBackedIsolateAiProvider$querySummaryTemplatesList$2(String str, Continuation<? super FacadeBackedIsolateAiProvider$querySummaryTemplatesList$2> continuation) {
        super(3, continuation);
        this.$productSerialNo = str;
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m506invokeFb04EuQ(((N) obj).f27012a, (S) obj2, (Continuation) obj3);
    }

    /* JADX INFO: renamed from: invoke-Fb04EuQ, reason: not valid java name */
    public final Object m506invokeFb04EuQ(String str, S s10, Continuation<? super G> continuation) {
        FacadeBackedIsolateAiProvider$querySummaryTemplatesList$2 facadeBackedIsolateAiProvider$querySummaryTemplatesList$2 = new FacadeBackedIsolateAiProvider$querySummaryTemplatesList$2(this.$productSerialNo, continuation);
        facadeBackedIsolateAiProvider$querySummaryTemplatesList$2.L$0 = new N(str);
        facadeBackedIsolateAiProvider$querySummaryTemplatesList$2.L$1 = s10;
        return facadeBackedIsolateAiProvider$querySummaryTemplatesList$2.invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        String str = ((N) this.L$0).f27012a;
        S s10 = (S) this.L$1;
        I i10 = new I(str, this.$productSerialNo);
        this.L$0 = null;
        this.label = 1;
        E eB = s10.b(i10, this);
        return eB == coroutineSingletons ? coroutineSingletons : eB;
    }
}
