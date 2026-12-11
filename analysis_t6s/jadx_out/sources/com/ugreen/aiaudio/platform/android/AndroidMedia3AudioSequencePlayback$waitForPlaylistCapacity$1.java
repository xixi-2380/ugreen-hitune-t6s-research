package com.ugreen.aiaudio.platform.android;

import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.platform.android.AndroidMedia3AudioSequencePlayback", f = "AndroidMedia3AudioSequencePlayback.kt", l = {DfuException.ERROR_READ_DEVICE_INFO_ERROR, DfuException.ERROR_REQUEST_MTU_NO_CALLBACK}, m = "waitForPlaylistCapacity")
final class AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ p this$0;

    public AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$1(p pVar, Continuation<? super AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
