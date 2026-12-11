package com.ugreen.care.repo.languagepack;

import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$1", f = "LanguagePackageDownloadManager.kt", l = {947}, m = "invokeSuspend")
final class LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ w9.b $entity;
    final /* synthetic */ long $read;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$1(e eVar, w9.b bVar, long j, Continuation<? super LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$entity = bVar;
        this.$read = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$1(this.this$0, this.$entity, this.$read, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            LanguageSoftwareDao languageSoftwareDao = this.this$0.f27530b;
            long j = this.$entity.f38208a;
            long j2 = this.$read;
            this.label = 1;
            if (languageSoftwareDao.updateDownloadedSize(j, j2, System.currentTimeMillis(), this) == coroutineSingletons) {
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
        return ((LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
