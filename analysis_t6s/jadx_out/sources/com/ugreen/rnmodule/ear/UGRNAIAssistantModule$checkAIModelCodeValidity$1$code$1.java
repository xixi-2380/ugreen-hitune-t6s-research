package com.ugreen.rnmodule.ear;

import com.ugreen.aiaudio.contract.AiLanguageFunction;
import com.ugreen.rnmodule.ear.model.AiModelCodeValidityParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/aiaudio/contract/G;", "", "Lcom/ugreen/aiaudio/contract/x;", "<anonymous>", "()Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1", f = "UGRNAIAssistantModule.kt", l = {156}, m = "invokeSuspend")
public final class UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ AiModelCodeValidityParams $request;
    int label;
    final /* synthetic */ UGRNAIAssistantModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1(UGRNAIAssistantModule uGRNAIAssistantModule, AiModelCodeValidityParams aiModelCodeValidityParams, Continuation<? super UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1> continuation) {
        super(1, continuation);
        this.this$0 = uGRNAIAssistantModule;
        this.$request = aiModelCodeValidityParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.rnmodule.ear.controller.r rVar = this.this$0.controller;
            if (rVar != null) {
                int type = this.$request.getType();
                AiLanguageFunction aiLanguageFunction = AiLanguageFunction.TRANSCRIPTION;
                this.label = 1;
                obj = rVar.f29565a.i(type, aiLanguageFunction, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("UGRNAIAssistantController not initialized"));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        com.ugreen.aiaudio.contract.G g3 = (com.ugreen.aiaudio.contract.G) obj;
        if (g3 != null) {
            return g3;
        }
        return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("UGRNAIAssistantController not initialized"));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super com.ugreen.aiaudio.contract.G> continuation) {
        return ((UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
