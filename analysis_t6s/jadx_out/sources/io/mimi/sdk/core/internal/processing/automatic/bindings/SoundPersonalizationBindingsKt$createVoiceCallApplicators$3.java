package io.mimi.sdk.core.internal.processing.automatic.bindings;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.mimi.proto.v1.SoundPersonalizationFeatureKt;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;", TmpConstant.PROPERTY_VALUE, "Lio/mimi/sdk/processing/c;", "<anonymous>", "(Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;)Lio/mimi/sdk/processing/c;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.processing.automatic.bindings.SoundPersonalizationBindingsKt$createVoiceCallApplicators$3", f = "SoundPersonalizationBindings.kt", l = {60}, m = "invokeSuspend")
final class SoundPersonalizationBindingsKt$createVoiceCallApplicators$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ io.mimi.sdk.core.internal.processing.automatic.b $processor;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoundPersonalizationBindingsKt$createVoiceCallApplicators$3(io.mimi.sdk.core.internal.processing.automatic.b bVar, Continuation<? super SoundPersonalizationBindingsKt$createVoiceCallApplicators$3> continuation) {
        super(2, continuation);
        this.$processor = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        SoundPersonalizationBindingsKt$createVoiceCallApplicators$3 soundPersonalizationBindingsKt$createVoiceCallApplicators$3 = new SoundPersonalizationBindingsKt$createVoiceCallApplicators$3(this.$processor, continuation);
        soundPersonalizationBindingsKt$createVoiceCallApplicators$3.L$0 = obj;
        return soundPersonalizationBindingsKt$createVoiceCallApplicators$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Personalization.PersonalizationPreset personalizationPreset, Continuation<? super io.mimi.sdk.processing.c> continuation) {
        return ((SoundPersonalizationBindingsKt$createVoiceCallApplicators$3) create(personalizationPreset, continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return obj;
        }
        f.b(obj);
        final Personalization.PersonalizationPreset personalizationPreset = (Personalization.PersonalizationPreset) this.L$0;
        Function1 function1 = new Function1() { // from class: io.mimi.sdk.core.internal.processing.automatic.bindings.SoundPersonalizationBindingsKt$createVoiceCallApplicators$3.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((SoundPersonalizationFeatureKt.Dsl) obj2);
                return m.f33901a;
            }

            public final void invoke(SoundPersonalizationFeatureKt.Dsl sendSoundPersonalizationUpdate) {
                h.g(sendSoundPersonalizationUpdate, "$this$sendSoundPersonalizationUpdate");
                sendSoundPersonalizationUpdate.setVoiceCall(b.c(personalizationPreset));
            }
        };
        this.label = 1;
        Object objA = c.a(function1, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
