package com.ugreen.aiaudio.vendor.joygem;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession", f = "JoyGemSessions.kt", l = {298, 304, HttpStatusCodesKt.HTTP_PERM_REDIRECT, 318, 322}, m = "finalizeFile")
final class JoyGemRecordingSession$finalizeFile$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ p this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoyGemRecordingSession$finalizeFile$1(p pVar, Continuation<? super JoyGemRecordingSession$finalizeFile$1> continuation) {
        super(continuation);
        this.this$0 = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return p.l(this.this$0, null, this);
    }
}
