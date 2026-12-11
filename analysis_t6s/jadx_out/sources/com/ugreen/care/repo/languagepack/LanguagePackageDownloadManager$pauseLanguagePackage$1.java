package com.ugreen.care.repo.languagepack;

import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$pauseLanguagePackage$1", f = "LanguagePackageDownloadManager.kt", l = {292, DfuException.ERROR_DFU_B2B_DISCONNECTED, 294, 296, 299}, m = "invokeSuspend")
final class LanguagePackageDownloadManager$pauseLanguagePackage$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $softwarePackageSerialNo;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$pauseLanguagePackage$1(e eVar, String str, Continuation<? super LanguagePackageDownloadManager$pauseLanguagePackage$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$softwarePackageSerialNo = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackageDownloadManager$pauseLanguagePackage$1(this.this$0, this.$softwarePackageSerialNo, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[PHI: r11
  0x0089: PHI (r11v10 java.lang.Object) = (r11v9 java.lang.Object), (r11v0 java.lang.Object) binds: [B:24:0x0086, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
    
        if (r11 == r1) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$pauseLanguagePackage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((LanguagePackageDownloadManager$pauseLanguagePackage$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
