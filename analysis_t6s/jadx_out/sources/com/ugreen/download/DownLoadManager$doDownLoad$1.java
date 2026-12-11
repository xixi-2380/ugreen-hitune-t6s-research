package com.ugreen.download;

import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.jl_rcsp.constant.Command;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.download.DownLoadManager", f = "DownLoadManager.kt", l = {171, Opcodes.GETSTATIC, HttpStatusCodesKt.HTTP_ACCEPTED, 208, Command.CMD_RECEIVE_SPEECH_CANCEL, 227, 236, 246}, m = "doDownLoad")
final class DownLoadManager$doDownLoad$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownLoadManager$doDownLoad$1(a aVar, Continuation<? super DownLoadManager$doDownLoad$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return a.a(this.this$0, null, null, null, null, false, null, null, 0L, null, null, this);
    }
}
