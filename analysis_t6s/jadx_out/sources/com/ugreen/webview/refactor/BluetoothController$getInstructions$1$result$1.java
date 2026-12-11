package com.ugreen.webview.refactor;

import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.Resources;
import com.ugreen.webview.WebRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/data/HttpResult;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/Resources;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/data/HttpResult;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.webview.refactor.BluetoothController$getInstructions$1$result$1", f = "BluetoothController.kt", l = {544}, m = "invokeSuspend")
public final class BluetoothController$getInstructions$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $instructionSid;
    int label;
    final /* synthetic */ BluetoothController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothController$getInstructions$1$result$1(BluetoothController bluetoothController, String str, Continuation<? super BluetoothController$getInstructions$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = bluetoothController;
        this.$instructionSid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BluetoothController$getInstructions$1$result$1(this.this$0, this.$instructionSid, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        WebRepository webRepository = this.this$0.repository;
        String str = this.$instructionSid;
        this.label = 1;
        Object intor = webRepository.getIntor(str, this);
        return intor == coroutineSingletons ? coroutineSingletons : intor;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super HttpResult<BaseResponse<Resources>>> continuation) {
        return ((BluetoothController$getInstructions$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
