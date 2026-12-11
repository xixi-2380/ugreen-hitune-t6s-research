package io.mimi.sdk.core.internal.processing.automatic.processor.protobuf;

import Wb.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@c(c = "io.mimi.sdk.core.internal.processing.automatic.processor.protobuf.ProtobufProcessor", f = "ProtobufProcessor.kt", l = {37}, m = "getMetadata-IoAF18A")
final class ProtobufProcessor$getMetadata$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtobufProcessor$getMetadata$1(a aVar, Continuation<? super ProtobufProcessor$getMetadata$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objA = this.this$0.a(this);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Result.m707boximpl(objA);
    }
}
