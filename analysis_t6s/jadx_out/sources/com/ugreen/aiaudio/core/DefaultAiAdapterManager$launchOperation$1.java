package com.ugreen.aiaudio.core;

import com.alibaba.fastjson.asm.Opcodes;
import com.ugreen.aiaudio.contract.AiCapability;
import com.ugreen.aiaudio.contract.D;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.core.DefaultAiAdapterManager$launchOperation$1", f = "DefaultAiAdapterManager.kt", l = {Opcodes.IFNULL}, m = "invokeSuspend")
final class DefaultAiAdapterManager$launchOperation$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AiCapability $capability;
    final /* synthetic */ u $operation;
    final /* synthetic */ D $request;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAiAdapterManager$launchOperation$1(h hVar, D d10, u uVar, AiCapability aiCapability, Continuation<? super DefaultAiAdapterManager$launchOperation$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$request = d10;
        this.$operation = uVar;
        this.$capability = aiCapability;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DefaultAiAdapterManager$launchOperation$1(this.this$0, this.$request, this.$operation, this.$capability, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            h hVar = this.this$0;
            D d10 = this.$request;
            u uVar = this.$operation;
            AiCapability aiCapability = this.$capability;
            this.label = 1;
            if (h.a(hVar, d10, uVar, aiCapability, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DefaultAiAdapterManager$launchOperation$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
