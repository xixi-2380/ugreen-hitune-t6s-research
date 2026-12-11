package io.mimi.sdk.testflow.steps.testcompleted;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.testflow.steps.testcompleted.CompletedStep", f = "CompletedStep.kt", l = {Opcodes.RETURN, Opcodes.INVOKESTATIC, Opcodes.NEW, 192, 197, HttpStatusCodesKt.HTTP_RESET_CONTENT, 215}, m = "onTransition")
final class CompletedStep$onTransition$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletedStep$onTransition$1(c cVar, Continuation<? super CompletedStep$onTransition$1> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return c.p(this.this$0, null, this);
    }
}
