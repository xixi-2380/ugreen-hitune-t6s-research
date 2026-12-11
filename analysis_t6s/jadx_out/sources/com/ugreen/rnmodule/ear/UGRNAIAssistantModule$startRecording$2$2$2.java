package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.ugreen.rnmodule.ear.model.AiStartRecordingParams;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startRecording$2$2$2", f = "UGRNAIAssistantModule.kt", l = {432}, m = "invokeSuspend")
public final class UGRNAIAssistantModule$startRecording$2$2$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ AiStartRecordingParams $p;
    final /* synthetic */ Promise $promise;
    int label;
    final /* synthetic */ UGRNAIAssistantModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIAssistantModule$startRecording$2$2$2(UGRNAIAssistantModule uGRNAIAssistantModule, AiStartRecordingParams aiStartRecordingParams, Promise promise, Continuation<? super UGRNAIAssistantModule$startRecording$2$2$2> continuation) {
        super(2, continuation);
        this.this$0 = uGRNAIAssistantModule;
        this.$p = aiStartRecordingParams;
        this.$promise = promise;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAIAssistantModule$startRecording$2$2$2(this.this$0, this.$p, this.$promise, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UGRNAIAssistantModule$startRecording$2$2$2 uGRNAIAssistantModule$startRecording$2$2$2;
        Integer num;
        StandardResponse standardResponse;
        He.d dVar;
        com.ugreen.rnmodule.ear.controller.n nVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.rnmodule.ear.controller.r rVar = this.this$0.controller;
            if (rVar != null) {
                kotlinx.coroutines.B moduleScope = this.this$0.getModuleScope();
                ReactApplicationContext reactApplicationContext = this.this$0.getReactApplicationContext();
                kotlin.jvm.internal.h.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                int recordingType = this.$p.getRecordingType();
                int type = this.$p.getType();
                String from = this.$p.getFrom();
                String to = this.$p.getTo();
                this.label = 1;
                uGRNAIAssistantModule$startRecording$2$2$2 = this;
                obj = rVar.f29565a.p(moduleScope, reactApplicationContext, recordingType, type, from, to, uGRNAIAssistantModule$startRecording$2$2$2);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                uGRNAIAssistantModule$startRecording$2$2$2 = this;
                num = null;
            }
            if (num == null && num.intValue() == 0) {
                if (uGRNAIAssistantModule$startRecording$2$2$2.this$0.controller != null) {
                    if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                        com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                    }
                    dVar = com.th3rdwave.safeareacontext.g.f26798e;
                    if (dVar != null && (nVar = (com.ugreen.rnmodule.ear.controller.n) dVar.f2555e) != null) {
                        nVar.invoke();
                    }
                }
                standardResponse = new StandardResponse(null, num.intValue(), "startRecording ok after mic permission granted");
            } else {
                standardResponse = new StandardResponse(null, num != null ? num.intValue() : 1, "startRecording failed after mic permission granted");
            }
            uGRNAIAssistantModule$startRecording$2$2$2.$promise.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(8)));
            return kotlin.m.f33901a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        uGRNAIAssistantModule$startRecording$2$2$2 = this;
        num = (Integer) obj;
        if (num == null) {
            standardResponse = new StandardResponse(null, num != null ? num.intValue() : 1, "startRecording failed after mic permission granted");
        } else {
            if (uGRNAIAssistantModule$startRecording$2$2$2.this$0.controller != null) {
                if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                    com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                }
                dVar = com.th3rdwave.safeareacontext.g.f26798e;
                if (dVar != null) {
                    nVar.invoke();
                }
            }
            standardResponse = new StandardResponse(null, num.intValue(), "startRecording ok after mic permission granted");
        }
        uGRNAIAssistantModule$startRecording$2$2$2.$promise.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(8)));
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNAIAssistantModule$startRecording$2$2$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
