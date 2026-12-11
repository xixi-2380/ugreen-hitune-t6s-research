package com.ugreen.aiaudio.vendor.joygem;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession", f = "JoyGemSessions.kt", l = {165, 166, 171, 172, 173, 175, Opcodes.GETSTATIC, Opcodes.INVOKESPECIAL, 188, HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, 710, 228}, m = "prepareAndStart")
final class JoyGemRecordingSession$prepareAndStart$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ p this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoyGemRecordingSession$prepareAndStart$1(p pVar, Continuation<? super JoyGemRecordingSession$prepareAndStart$1> continuation) {
        super(continuation);
        this.this$0 = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return p.m(this.this$0, this);
    }
}
