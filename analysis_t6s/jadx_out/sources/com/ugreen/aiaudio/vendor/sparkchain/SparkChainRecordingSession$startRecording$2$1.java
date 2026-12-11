package com.ugreen.aiaudio.vendor.sparkchain;

import com.jieli.jl_rcsp.constant.Command;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$startRecording$2$1", f = "SparkChainSessions.kt", l = {Command.CMD_RECEIVE_SPEECH_CANCEL}, m = "invokeSuspend")
final class SparkChainRecordingSession$startRecording$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC2082i $pcmFlow;
    int label;
    final /* synthetic */ y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SparkChainRecordingSession$startRecording$2$1(y yVar, InterfaceC2082i interfaceC2082i, Continuation<? super SparkChainRecordingSession$startRecording$2$1> continuation) {
        super(2, continuation);
        this.this$0 = yVar;
        this.$pcmFlow = interfaceC2082i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new SparkChainRecordingSession$startRecording$2$1(this.this$0, this.$pcmFlow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        y yVar = this.this$0;
        InterfaceC2082i interfaceC2082i = this.$pcmFlow;
        this.label = 1;
        yVar.getClass();
        Object objC = interfaceC2082i.c(new x(yVar, 0), this);
        if (objC != coroutineSingletons) {
            objC = mVar;
        }
        return objC == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((SparkChainRecordingSession$startRecording$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
