package com.ugreen.care.repo.languagepack;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$downloadFile$2$1", f = "LanguagePackageDownloadManager.kt", l = {WebSocketProtocol.CLOSE_NO_STATUS_CODE}, m = "invokeSuspend")
final class LanguagePackageDownloadManager$downloadFile$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ c $downloadListener;
    final /* synthetic */ w9.b $entity;
    final /* synthetic */ boolean $reDownload;
    final /* synthetic */ String $saveName;
    final /* synthetic */ String $savePath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$downloadFile$2$1(w9.b bVar, String str, String str2, boolean z10, c cVar, Continuation<? super LanguagePackageDownloadManager$downloadFile$2$1> continuation) {
        super(2, continuation);
        this.$entity = bVar;
        this.$savePath = str;
        this.$saveName = str2;
        this.$reDownload = z10;
        this.$downloadListener = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackageDownloadManager$downloadFile$2$1(this.$entity, this.$savePath, this.$saveName, this.$reDownload, this.$downloadListener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.download.a aVar = com.ugreen.download.a.f28198a;
            String strValueOf = String.valueOf(this.$entity.f38208a);
            w9.b bVar = this.$entity;
            String str = bVar.c;
            String str2 = this.$savePath;
            String str3 = this.$saveName;
            boolean z10 = this.$reDownload;
            String str4 = bVar.f38214h;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = bVar.f38215i;
            String str6 = str5 != null ? str5 : "";
            long j = bVar.f38213g;
            c cVar = this.$downloadListener;
            this.label = 1;
            if (com.ugreen.download.a.d(strValueOf, str, str2, str3, z10, str4, str6, j, cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((LanguagePackageDownloadManager$downloadFile$2$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
