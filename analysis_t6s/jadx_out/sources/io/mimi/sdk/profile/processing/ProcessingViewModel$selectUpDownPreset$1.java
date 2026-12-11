package io.mimi.sdk.profile.processing;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.processing.ProcessingViewModel$selectUpDownPreset$1", f = "ProcessingViewModel.kt", l = {Opcodes.IF_ICMPEQ}, m = "invokeSuspend")
final class ProcessingViewModel$selectUpDownPreset$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ PresetType $presetType;
    int label;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingViewModel$selectUpDownPreset$1(u uVar, PresetType presetType, Continuation<? super ProcessingViewModel$selectUpDownPreset$1> continuation) {
        super(1, continuation);
        this.this$0 = uVar;
        this.$presetType = presetType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new ProcessingViewModel$selectUpDownPreset$1(this.this$0, this.$presetType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            io.mimi.sdk.profile.processing.usecase.k kVar = this.this$0.f31904d;
            PresetType presetType = this.$presetType;
            this.label = 1;
            if (kVar.a(presetType, this) == coroutineSingletons) {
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

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((ProcessingViewModel$selectUpDownPreset$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
