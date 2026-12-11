package com.ugreen.care.repo.languagepack;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager", f = "LanguagePackageDownloadManager.kt", l = {391, 392, 398, 401, 410, HttpStatusCodesKt.HTTP_REQUEST_TOO_LONG, HttpStatusCodesKt.HTTP_EXPECTATION_FAILED, HttpStatusCodesKt.HTTP_LOCKED}, m = "deletePackageWithReferenceCount")
final class LanguagePackageDownloadManager$deletePackageWithReferenceCount$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$deletePackageWithReferenceCount$1(e eVar, Continuation<? super LanguagePackageDownloadManager$deletePackageWithReferenceCount$1> continuation) {
        super(continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        e eVar = this.this$0;
        ConcurrentHashMap.KeySetView keySetView = e.f27528h;
        return eVar.h(null, null, this);
    }
}
