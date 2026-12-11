package com.ugreen.care.repo.languagepack;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.G;
import kotlinx.coroutines.p0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$3$job$1", f = "LanguagePackageDownloadManager.kt", l = {127}, m = "invokeSuspend")
public final class LanguagePackageDownloadManager$startLanguagePackage$2$3$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<G> $downloadJobs;
    final /* synthetic */ w9.b $entity;
    final /* synthetic */ p048d9.a $languagePackage;
    final /* synthetic */ boolean $reDownload;
    final /* synthetic */ List<w9.b> $softwareEntities;
    final /* synthetic */ String $zipTempDir;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$startLanguagePackage$2$3$job$1(e eVar, p048d9.a aVar, w9.b bVar, String str, List<w9.b> list, boolean z10, List<G> list2, Continuation<? super LanguagePackageDownloadManager$startLanguagePackage$2$3$job$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$languagePackage = aVar;
        this.$entity = bVar;
        this.$zipTempDir = str;
        this.$softwareEntities = list;
        this.$reDownload = z10;
        this.$downloadJobs = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackageDownloadManager$startLanguagePackage$2$3$job$1(this.this$0, this.$languagePackage, this.$entity, this.$zipTempDir, this.$softwareEntities, this.$reDownload, this.$downloadJobs, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LanguagePackageDownloadManager$startLanguagePackage$2$3$job$1 languagePackageDownloadManager$startLanguagePackage$2$3$job$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            e eVar = this.this$0;
            String softwarePackageSerialNo = this.$languagePackage.getSoftwarePackageSerialNo();
            w9.b bVar = this.$entity;
            String str = this.$zipTempDir;
            int size = this.$softwareEntities.size();
            boolean z10 = this.$reDownload;
            this.label = 1;
            languagePackageDownloadManager$startLanguagePackage$2$3$job$1 = this;
            obj = e.b(eVar, softwarePackageSerialNo, bVar, str, size, z10, languagePackageDownloadManager$startLanguagePackage$2$3$job$1);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            languagePackageDownloadManager$startLanguagePackage$2$3$job$1 = this;
        }
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && !languagePackageDownloadManager$startLanguagePackage$2$3$job$1.this$0.f27534g.get() && !languagePackageDownloadManager$startLanguagePackage$2$3$job$1.this$0.f27533f.get()) {
            boolean z11 = l.f27667a;
            Log.w("LanguagePackDownload", "Sub-package " + languagePackageDownloadManager$startLanguagePackage$2$3$job$1.$entity.f38209b + " failed, cancelling remaining downloads");
            Iterator<T> it = languagePackageDownloadManager$startLanguagePackage$2$3$job$1.$downloadJobs.iterator();
            while (it.hasNext()) {
                ((p0) ((G) it.next())).a(null);
            }
        }
        return bool;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
        return ((LanguagePackageDownloadManager$startLanguagePackage$2$3$job$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
