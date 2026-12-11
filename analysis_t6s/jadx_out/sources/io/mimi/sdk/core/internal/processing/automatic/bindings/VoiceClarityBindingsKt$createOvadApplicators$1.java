package io.mimi.sdk.core.internal.processing.automatic.bindings;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.mimi.proto.v1.MimiProto;
import io.mimi.proto.v1.OwnVoiceActivityDetectorKt;
import io.mimi.proto.v1.VoiceClarityFeatureKt;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", TmpConstant.PROPERTY_VALUE, "Lio/mimi/sdk/processing/c;", "<anonymous>", "(Z)Lio/mimi/sdk/processing/c;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.processing.automatic.bindings.VoiceClarityBindingsKt$createOvadApplicators$1", f = "VoiceClarityBindings.kt", l = {74}, m = "invokeSuspend")
final class VoiceClarityBindingsKt$createOvadApplicators$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ io.mimi.sdk.core.internal.processing.automatic.b $processor;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceClarityBindingsKt$createOvadApplicators$1(io.mimi.sdk.core.internal.processing.automatic.b bVar, Continuation<? super VoiceClarityBindingsKt$createOvadApplicators$1> continuation) {
        super(2, continuation);
        this.$processor = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        VoiceClarityBindingsKt$createOvadApplicators$1 voiceClarityBindingsKt$createOvadApplicators$1 = new VoiceClarityBindingsKt$createOvadApplicators$1(this.$processor, continuation);
        voiceClarityBindingsKt$createOvadApplicators$1.Z$0 = ((Boolean) obj).booleanValue();
        return voiceClarityBindingsKt$createOvadApplicators$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super io.mimi.sdk.processing.c>) obj2);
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
        final boolean z10 = this.Z$0;
        Function1 function1 = new Function1() { // from class: io.mimi.sdk.core.internal.processing.automatic.bindings.VoiceClarityBindingsKt$createOvadApplicators$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((VoiceClarityFeatureKt.Dsl) obj2);
                return m.f33901a;
            }

            public final void invoke(VoiceClarityFeatureKt.Dsl sendVoiceClarityUpdate) {
                h.g(sendVoiceClarityUpdate, "$this$sendVoiceClarityUpdate");
                boolean z11 = z10;
                OwnVoiceActivityDetectorKt.Dsl.Companion companion = OwnVoiceActivityDetectorKt.Dsl.INSTANCE;
                MimiProto.OwnVoiceActivityDetector.Builder builderNewBuilder = MimiProto.OwnVoiceActivityDetector.newBuilder();
                h.f(builderNewBuilder, "newBuilder()");
                OwnVoiceActivityDetectorKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setIsEnabled(z11);
                sendVoiceClarityUpdate.setOvad(dsl_create._build());
            }
        };
        this.label = 1;
        Object objA = d.a(function1, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    public final Object invoke(boolean z10, Continuation<? super io.mimi.sdk.processing.c> continuation) {
        return ((VoiceClarityBindingsKt$createOvadApplicators$1) create(Boolean.valueOf(z10), continuation)).invokeSuspend(m.f33901a);
    }
}
