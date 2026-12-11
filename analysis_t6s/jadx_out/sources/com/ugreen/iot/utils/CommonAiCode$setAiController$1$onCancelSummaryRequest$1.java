package com.ugreen.iot.utils;

import com.tencent.mars.xlog.Log;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.InterfaceC2117g0;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.utils.CommonAiCode$setAiController$1$onCancelSummaryRequest$1", f = "CommonAiCode.kt", l = {773}, m = "invokeSuspend")
final class CommonAiCode$setAiController$1$onCancelSummaryRequest$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $recordId;
    final /* synthetic */ String $summaryTemplateId;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAiCode$setAiController$1$onCancelSummaryRequest$1(String str, String str2, Continuation<? super CommonAiCode$setAiController$1$onCancelSummaryRequest$1> continuation) {
        super(2, continuation);
        this.$recordId = str;
        this.$summaryTemplateId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new CommonAiCode$setAiController$1$onCancelSummaryRequest$1(this.$recordId, this.$summaryTemplateId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            o oVar = o.f29090a;
            String strO = androidx.compose.foundation.text.o.o(this.$recordId, MqttTopic.MULTI_LEVEL_WILDCARD, this.$summaryTemplateId);
            com.ugreen.iot.repository.m mVarG = o.g();
            String str2 = this.$recordId;
            String str3 = this.$summaryTemplateId;
            this.L$0 = strO;
            this.label = 1;
            Object objH = mVarG.h(str2, str3, this);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            str = strO;
            obj = objH;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            kotlin.f.b(obj);
        }
        SummaryDetailEntity summaryDetailEntity = (SummaryDetailEntity) obj;
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("CommonAiCode", "onCancelSummaryRequest summaryDetail exists: " + (summaryDetailEntity != null));
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) o.c.remove(str);
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((CommonAiCode$setAiController$1$onCancelSummaryRequest$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
