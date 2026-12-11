package com.ugreen.care.repo.languagepack;

import com.baidu.platform.comapi.UIMsg;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager", f = "LanguagePackageDownloadManager.kt", l = {478, 488, 504, 511, 522, 533, 544, UIMsg.MsgDefine.MSG_LOG_GESTURE, 556, 564, 576, 587, 589, 599}, m = "saveToDatabase")
final class LanguagePackageDownloadManager$saveToDatabase$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$saveToDatabase$1(e eVar, Continuation<? super LanguagePackageDownloadManager$saveToDatabase$1> continuation) {
        super(continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return e.f(this.this$0, null, null, false, this);
    }
}
