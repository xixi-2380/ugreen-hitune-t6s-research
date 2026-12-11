package com.ugreen.care.repo.languagepack;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageRepositoryImpl", f = "LanguagePackageRepositoryImpl.kt", l = {125, OptionNumberRegistry.RESERVED_2, OptionNumberRegistry.RESERVED_3, 139}, m = "correctDownloadingState")
final class LanguagePackageRepositoryImpl$correctDownloadingState$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageRepositoryImpl$correctDownloadingState$1(f fVar, Continuation<? super LanguagePackageRepositoryImpl$correctDownloadingState$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(this);
    }
}
