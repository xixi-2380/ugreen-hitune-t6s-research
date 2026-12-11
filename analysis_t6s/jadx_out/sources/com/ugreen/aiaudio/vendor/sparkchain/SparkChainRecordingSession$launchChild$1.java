package com.ugreen.aiaudio.vendor.sparkchain;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$launchChild$1", f = "SparkChainSessions.kt", l = {454}, m = "invokeSuspend")
final class SparkChainRecordingSession$launchChild$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $block;
    final /* synthetic */ Ref$ObjectRef<InterfaceC2117g0> $job;
    int label;
    final /* synthetic */ y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SparkChainRecordingSession$launchChild$1(Function1 function1, y yVar, Ref$ObjectRef<InterfaceC2117g0> ref$ObjectRef, Continuation<? super SparkChainRecordingSession$launchChild$1> continuation) {
        super(2, continuation);
        this.$block = function1;
        this.this$0 = yVar;
        this.$job = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new SparkChainRecordingSession$launchChild$1(this.$block, this.this$0, this.$job, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                Function1 function1 = this.$block;
                this.label = 1;
                if (function1.invoke(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            ConcurrentHashMap.KeySetView keySetView = this.this$0.f27467v;
            InterfaceC2117g0 interfaceC2117g0 = this.$job.element;
            if (interfaceC2117g0 != null) {
                keySetView.remove(interfaceC2117g0);
                return kotlin.m.f33901a;
            }
            kotlin.jvm.internal.h.n("job");
            throw null;
        } catch (Throwable th) {
            ConcurrentHashMap.KeySetView keySetView2 = this.this$0.f27467v;
            InterfaceC2117g0 interfaceC2117g1 = this.$job.element;
            if (interfaceC2117g1 == null) {
                kotlin.jvm.internal.h.n("job");
                throw null;
            }
            keySetView2.remove(interfaceC2117g1);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((SparkChainRecordingSession$launchChild$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
