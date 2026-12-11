package com.ugreen.mimi.sdk;

import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.jl_rcsp.constant.Command;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.mimi.sdk.MimiProcessingSessionManager", f = "MimiProcessingSessionManager.kt", l = {Opcodes.IASTORE, 208, Command.CMD_GET_LOW_LATENCY_SETTINGS, 219}, m = "activate")
final class MimiProcessingSessionManager$activate$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiProcessingSessionManager$activate$1(b bVar, Continuation<? super MimiProcessingSessionManager$activate$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, null, null, null, this);
    }
}
