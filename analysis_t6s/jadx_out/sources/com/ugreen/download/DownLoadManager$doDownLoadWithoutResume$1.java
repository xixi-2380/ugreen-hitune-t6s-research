package com.ugreen.download;

import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.download.DownLoadManager", f = "DownLoadManager.kt", l = {DfuException.ERROR_REQUEST_MTU_NO_CALLBACK, DfuException.ERROR_DFU_ROLE_SWAP_FAILED, 305, 309, 311, 323, 332, 342}, m = "doDownLoadWithoutResume")
final class DownLoadManager$doDownLoadWithoutResume$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownLoadManager$doDownLoadWithoutResume$1(a aVar, Continuation<? super DownLoadManager$doDownLoadWithoutResume$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return a.b(this.this$0, null, null, null, null, false, null, null, this);
    }
}
