package io.mimi.sdk.core.internal.processing.automatic.processor.protobuf;

import Wb.c;
import com.google.protobuf.InvalidProtocolBufferException;
import io.mimi.proto.v1.MimiProto;
import io.mimi.proto.v1.RequestDataKt;
import io.mimi.proto.v1.RequestKt;
import io.mimi.sdk.core.internal.processing.automatic.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import p024bb.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "()Lkotlin/Result;"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.core.internal.processing.automatic.processor.protobuf.ProtobufProcessor$updateState$2", f = "ProtobufProcessor.kt", l = {72}, m = "invokeSuspend")
final class ProtobufProcessor$updateState$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ d $state;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtobufProcessor$updateState$2(d dVar, a aVar, Continuation<? super ProtobufProcessor$updateState$2> continuation) {
        super(1, continuation);
        this.$state = dVar;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new ProtobufProcessor$updateState$2(this.$state, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InvalidProtocolBufferException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return Result.m707boximpl(((Result) obj).getValue());
        }
        f.b(obj);
        d dVar = this.$state;
        h.e(dVar, "null cannot be cast to non-null type io.mimi.sdk.core.internal.processing.automatic.processor.protobuf.model.ProcessorStateProtobuf");
        byte[] byteArray = ((b) dVar).f13928a.toByteArray();
        h.f(byteArray, "protobufGeneratedState.toByteArray()");
        RequestKt.Dsl.Companion companion = RequestKt.Dsl.INSTANCE;
        MimiProto.Request.Builder builderNewBuilder = MimiProto.Request.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        RequestKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MimiProto.RequestType.REQUEST_TYPE_UPDATE_STATE);
        RequestDataKt.Dsl.Companion companion2 = RequestDataKt.Dsl.INSTANCE;
        MimiProto.RequestData.Builder builderNewBuilder2 = MimiProto.RequestData.newBuilder();
        h.f(builderNewBuilder2, "newBuilder()");
        RequestDataKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        MimiProto.State from = MimiProto.State.parseFrom(byteArray);
        h.f(from, "parseFrom(inputStateBytes)");
        dsl_create2.setState(from);
        dsl_create.setData(dsl_create2._build());
        dsl_create._build();
        AnonymousClass1 anonymousClass1 = new Function1() { // from class: io.mimi.sdk.core.internal.processing.automatic.processor.protobuf.ProtobufProcessor$updateState$2.1
            public final void invoke(MimiProto.Response it) {
                h.g(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((MimiProto.Response) obj2);
                return m.f33901a;
            }
        };
        this.label = 1;
        int i10 = a.f31445a;
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Result<m>> continuation) {
        return ((ProtobufProcessor$updateState$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
