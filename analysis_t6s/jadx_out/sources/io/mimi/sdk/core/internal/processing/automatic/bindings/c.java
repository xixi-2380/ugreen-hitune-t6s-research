package io.mimi.sdk.core.internal.processing.automatic.bindings;

import io.mimi.proto.v1.MimiProto;
import io.mimi.proto.v1.SoundPersonalizationFeatureKt;
import io.mimi.proto.v1.StateKt;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Function1 function1, ContinuationImpl continuationImpl) {
        SoundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1 soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1;
        if (continuationImpl instanceof SoundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1) {
            soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1 = (SoundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1) continuationImpl;
            int i3 = soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1 = new SoundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1(continuationImpl);
            }
        } else {
            soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1 = new SoundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1(continuationImpl);
        }
        Object obj = soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(((Result) obj).getValue());
            return thM711exceptionOrNullimpl == null ? io.mimi.sdk.processing.b.f31664a : new io.mimi.sdk.processing.a(thM711exceptionOrNullimpl.getLocalizedMessage());
        }
        f.b(obj);
        StateKt.Dsl.Companion companion = StateKt.Dsl.INSTANCE;
        MimiProto.State.Builder builderNewBuilder = MimiProto.State.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        StateKt.Dsl dsl_create = companion._create(builderNewBuilder);
        SoundPersonalizationFeatureKt.Dsl.Companion companion2 = SoundPersonalizationFeatureKt.Dsl.INSTANCE;
        MimiProto.SoundPersonalizationFeature.Builder builderNewBuilder2 = MimiProto.SoundPersonalizationFeature.newBuilder();
        h.f(builderNewBuilder2, "newBuilder()");
        SoundPersonalizationFeatureKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        function1.invoke(dsl_create2);
        dsl_create.setSoundPersonalization(dsl_create2._build());
        MimiProto.State protobufGeneratedState = dsl_create._build();
        h.g(protobufGeneratedState, "protobufGeneratedState");
        soundPersonalizationBindingsKt$sendSoundPersonalizationUpdate$1.label = 1;
        throw null;
    }
}
