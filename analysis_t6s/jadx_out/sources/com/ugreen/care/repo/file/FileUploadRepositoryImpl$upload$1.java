package com.ugreen.care.repo.file;

import Wb.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@c(c = "com.ugreen.care.repo.file.FileUploadRepositoryImpl", f = "FileUploadRepositoryImpl.kt", l = {29, 39, 40}, m = "upload-0E7RQCE")
final class FileUploadRepositoryImpl$upload$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadRepositoryImpl$upload$1(a aVar, Continuation<? super FileUploadRepositoryImpl$upload$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objE = this.this$0.e(null, null, this);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Result.m707boximpl(objE);
    }
}
