package com.ugreen.aiaudio.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.core.ManagedAiOperation", f = "ManagedAiOperation.kt", l = {433}, m = "releaseRecordingFocusOnce")
final class ManagedAiOperation$releaseRecordingFocusOnce$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedAiOperation$releaseRecordingFocusOnce$1(u uVar, Continuation<? super ManagedAiOperation$releaseRecordingFocusOnce$1> continuation) {
        super(continuation);
        this.this$0 = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return u.a(this.this$0, this);
    }
}
