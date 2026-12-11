package io.mimi.sdk.core.internal.processing.automatic;

import androidx.compose.foundation.text.o;
import io.mimi.proto.v1.MimiProto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.processing.automatic.AutomaticProcessingSessionFactoryImpl", f = "AutomaticProcessingSessionFactory.kt", l = {41, 44}, m = "tryCreate")
final class AutomaticProcessingSessionFactoryImpl$tryCreate$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutomaticProcessingSessionFactoryImpl$tryCreate$1(a aVar, Continuation<? super AutomaticProcessingSessionFactoryImpl$tryCreate$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AutomaticProcessingSessionFactoryImpl$tryCreate$1 automaticProcessingSessionFactoryImpl$tryCreate$1;
        MimiProto.SoundPersonalizationFeatureMetadata soundPersonalization;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        a aVar = this.this$0;
        aVar.getClass();
        y[] yVarArr = a.f31441b;
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            automaticProcessingSessionFactoryImpl$tryCreate$1 = this;
        } else {
            automaticProcessingSessionFactoryImpl$tryCreate$1 = new AutomaticProcessingSessionFactoryImpl$tryCreate$1(aVar, this);
        }
        Object obj2 = automaticProcessingSessionFactoryImpl$tryCreate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = automaticProcessingSessionFactoryImpl$tryCreate$1.label;
        if (i10 == 0) {
            f.b(obj2);
            throw null;
        }
        if (i10 == 1) {
            o.A(automaticProcessingSessionFactoryImpl$tryCreate$1.L$2);
            if (automaticProcessingSessionFactoryImpl$tryCreate$1.L$1 != null) {
                throw new ClassCastException();
            }
            a aVar2 = (a) automaticProcessingSessionFactoryImpl$tryCreate$1.L$0;
            f.b(obj2);
            Object value = ((Result) obj2).getValue();
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
            if (thM711exceptionOrNullimpl != null) {
                aVar2.getClass();
                p031c5.e eVar = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(aVar2, yVarArr[0]).f4320a, 3, "Failed - could not initialize ProcessingSession: unable to retrieve Processor Metadata", thM711exceptionOrNullimpl);
            }
            f.b(value);
            automaticProcessingSessionFactoryImpl$tryCreate$1.L$0 = aVar2;
            automaticProcessingSessionFactoryImpl$tryCreate$1.L$1 = null;
            automaticProcessingSessionFactoryImpl$tryCreate$1.L$2 = null;
            automaticProcessingSessionFactoryImpl$tryCreate$1.L$3 = (c) value;
            automaticProcessingSessionFactoryImpl$tryCreate$1.label = 2;
            throw null;
        }
        if (i10 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c cVar = (c) automaticProcessingSessionFactoryImpl$tryCreate$1.L$3;
        o.A(automaticProcessingSessionFactoryImpl$tryCreate$1.L$2);
        if (automaticProcessingSessionFactoryImpl$tryCreate$1.L$1 != null) {
            throw new ClassCastException();
        }
        a aVar3 = (a) automaticProcessingSessionFactoryImpl$tryCreate$1.L$0;
        f.b(obj2);
        Object value2 = ((Result) obj2).getValue();
        Throwable thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(value2);
        if (thM711exceptionOrNullimpl2 != null) {
            aVar3.getClass();
            p031c5.e eVar2 = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(aVar3, yVarArr[0]).f4320a, 3, "Failed - could not initialize ProcessingSession: unable to retrieve Processor State.", thM711exceptionOrNullimpl2);
        }
        f.b(value2);
        io.mimi.sdk.core.internal.processing.automatic.features.a aVar4 = aVar3.f31442a;
        MimiProto.State state = ((p024bb.b) ((d) value2)).f13928a;
        if (!state.hasSoundPersonalization()) {
            state = null;
        }
        if (state != null) {
            state.getSoundPersonalization();
        }
        MimiProto.Metadata metadata = ((p024bb.a) cVar).f13927a;
        if (!metadata.hasSoundPersonalization()) {
            metadata = null;
        }
        if (metadata == null || (soundPersonalization = metadata.getSoundPersonalization()) == null) {
            throw null;
        }
        MimiProto.SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata = soundPersonalization.hasMedia() ? soundPersonalization : null;
        if (soundPersonalizationFeatureMetadata != null) {
            soundPersonalizationFeatureMetadata.getMedia();
        }
        if (!soundPersonalization.hasVoiceCall()) {
            soundPersonalization = null;
        }
        if (soundPersonalization == null) {
            throw null;
        }
        soundPersonalization.getVoiceCall();
        throw null;
    }
}
