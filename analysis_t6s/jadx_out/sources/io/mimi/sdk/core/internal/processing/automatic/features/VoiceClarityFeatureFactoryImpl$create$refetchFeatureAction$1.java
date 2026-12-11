package io.mimi.sdk.core.internal.processing.automatic.features;

import Wb.c;
import b3.s;
import io.mimi.proto.v1.MimiProto;
import io.mimi.sdk.core.internal.processing.automatic.e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import p140kb.d;
import p140kb.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/Result;", "Lb3/s;", "<anonymous>", "()Lkotlin/Result;"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.core.internal.processing.automatic.features.VoiceClarityFeatureFactoryImpl$create$refetchFeatureAction$1", f = "VoiceClarityFeatureFactory.kt", l = {67}, m = "invokeSuspend")
final class VoiceClarityFeatureFactoryImpl$create$refetchFeatureAction$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ p140kb.a $ambientApplicators;
    final /* synthetic */ p140kb.b $denoiserApplicators;
    final /* synthetic */ Function1 $getProcessorState;
    final /* synthetic */ e $metadata;
    final /* synthetic */ d $outputGainApplicators;
    final /* synthetic */ f $ovadApplicators;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceClarityFeatureFactoryImpl$create$refetchFeatureAction$1(Function1 function1, b bVar, e eVar, p140kb.a aVar, p140kb.b bVar2, f fVar, d dVar, Continuation<? super VoiceClarityFeatureFactoryImpl$create$refetchFeatureAction$1> continuation) {
        super(1, continuation);
        this.$getProcessorState = function1;
        this.this$0 = bVar;
        this.$metadata = eVar;
        this.$ambientApplicators = aVar;
        this.$denoiserApplicators = bVar2;
        this.$ovadApplicators = fVar;
        this.$outputGainApplicators = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new VoiceClarityFeatureFactoryImpl$create$refetchFeatureAction$1(this.$getProcessorState, this.this$0, this.$metadata, this.$ambientApplicators, this.$denoiserApplicators, this.$ovadApplicators, this.$outputGainApplicators, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        MimiProto.VoiceClarityFeature voiceClarity;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Function1 function1 = this.$getProcessorState;
            this.label = 1;
            obj = function1.invoke(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        Object value = ((Result) obj).getValue();
        b bVar = this.this$0;
        e eVar = this.$metadata;
        p140kb.a aVar = this.$ambientApplicators;
        p140kb.b bVar2 = this.$denoiserApplicators;
        f fVar = this.$ovadApplicators;
        d dVar = this.$outputGainApplicators;
        if (Result.m715isSuccessimpl(value)) {
            try {
                MimiProto.State state = ((p024bb.b) ((io.mimi.sdk.core.internal.processing.automatic.d) value)).f13928a;
                p050db.d dVar2 = null;
                if (!state.hasVoiceClarity()) {
                    state = null;
                }
                if (state != null && (voiceClarity = state.getVoiceClarity()) != null) {
                    dVar2 = new p050db.d(voiceClarity);
                }
                s sVarA = bVar.a(dVar2, eVar, aVar, bVar2, fVar, dVar);
                if (sVarA == null) {
                    throw new IllegalStateException("VoiceClarity state missing from Processor on refetch");
                }
                objM708constructorimpl = Result.m708constructorimpl(sVarA);
            } catch (Throwable th) {
                value = kotlin.f.a(th);
                objM708constructorimpl = Result.m708constructorimpl(value);
            }
        } else {
            objM708constructorimpl = Result.m708constructorimpl(value);
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Result<s>> continuation) {
        return ((VoiceClarityFeatureFactoryImpl$create$refetchFeatureAction$1) create(continuation)).invokeSuspend(m.f33901a);
    }
}
