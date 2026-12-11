package com.ugreen.aiaudio.platform.android;

import com.ugreen.aiaudio.contract.C0;
import com.ugreen.aiaudio.contract.G;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/aiaudio/contract/G;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.platform.android.AndroidMedia3AudioSequencePlayback$playToCompletion$prepared$1", f = "AndroidMedia3AudioSequencePlayback.kt", l = {}, m = "invokeSuspend")
final class AndroidMedia3AudioSequencePlayback$playToCompletion$prepared$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C0 $first;
    int label;
    final /* synthetic */ p this$0;

    public AndroidMedia3AudioSequencePlayback$playToCompletion$prepared$1(p pVar, C0 c10, Continuation<? super AndroidMedia3AudioSequencePlayback$playToCompletion$prepared$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new AndroidMedia3AudioSequencePlayback$playToCompletion$prepared$1(null, null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super G> continuation) {
        return ((AndroidMedia3AudioSequencePlayback$playToCompletion$prepared$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
