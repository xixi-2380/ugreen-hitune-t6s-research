package com.ugreen.aiaudio.platform.android;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.platform.android.AndroidRemoteAudioPlayback", f = "AndroidRemoteAudioPlayback.kt", l = {86, 94, 101}, m = "playToCompletion")
final class AndroidRemoteAudioPlayback$playToCompletion$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ v this$0;

    public AndroidRemoteAudioPlayback$playToCompletion$1(v vVar, Continuation<? super AndroidRemoteAudioPlayback$playToCompletion$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
