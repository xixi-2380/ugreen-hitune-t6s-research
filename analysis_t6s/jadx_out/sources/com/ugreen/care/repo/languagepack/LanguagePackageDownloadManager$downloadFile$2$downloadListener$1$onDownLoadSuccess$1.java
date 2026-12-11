package com.ugreen.care.repo.languagepack;

import com.ugreen.rnmodule.ear.controller.w;
import com.ugreen.rnmodule.ear.controller.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadSuccess$1", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
final class LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadSuccess$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ w9.b $entity;
    final /* synthetic */ String $path;
    final /* synthetic */ String $softwarePackageSerialNo;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadSuccess$1(e eVar, String str, w9.b bVar, String str2, Continuation<? super LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$softwarePackageSerialNo = str;
        this.$entity = bVar;
        this.$path = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadSuccess$1(this.this$0, this.$softwarePackageSerialNo, this.$entity, this.$path, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        w wVar = this.this$0.f27532e;
        if (wVar != null) {
            String softwarePackageSerialNo = this.$softwarePackageSerialNo;
            w9.b bVar = this.$entity;
            long j = bVar.f38208a;
            String softwareSerialNo = bVar.f38209b;
            String filePath = this.$path;
            h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
            h.g(softwareSerialNo, "softwareSerialNo");
            h.g(filePath, "filePath");
            x xVar = wVar.f29575a;
            String strConcat = "onSoftwareDownloaded: ".concat(softwareSerialNo);
            xVar.getClass();
            x.h(strConcat);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadSuccess$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
