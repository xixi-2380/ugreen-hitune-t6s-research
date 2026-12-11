package com.ugreen.fitcloudsdk;

import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FcPlateManager$getFileAsByteArray$1$1$2", f = "FcPlateManager.kt", l = {}, m = "invokeSuspend")
public final class FcPlateManager$getFileAsByteArray$1$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ByteArrayOutputStream $byteArrayOutputStream;
    final /* synthetic */ Function1 $success;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FcPlateManager$getFileAsByteArray$1$1$2(Function1 function1, ByteArrayOutputStream byteArrayOutputStream, Continuation<? super FcPlateManager$getFileAsByteArray$1$1$2> continuation) {
        super(2, continuation);
        this.$success = function1;
        this.$byteArrayOutputStream = byteArrayOutputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FcPlateManager$getFileAsByteArray$1$1$2(this.$success, this.$byteArrayOutputStream, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Function1 function1 = this.$success;
        byte[] byteArray = this.$byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.h.f(byteArray, "byteArrayOutputStream.toByteArray()");
        function1.invoke(byteArray);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FcPlateManager$getFileAsByteArray$1$1$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
