package com.ugreen.rnmodule.ear.controller;

import com.ugreen.rnmodule.ear.model.BridgeLanguagePackData;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lcom/ugreen/rnmodule/ear/model/BridgeLanguagePackData;", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAiController$getLanguagePackList$2", f = "UGRNAiController.kt", l = {72, 74}, m = "invokeSuspend")
final class UGRNAiController$getLanguagePackList$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $deviceUniqueCode;
    final /* synthetic */ String $softwarePackageSerialNo;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ x this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAiController$getLanguagePackList$2(x xVar, String str, String str2, String str3, Continuation<? super UGRNAiController$getLanguagePackList$2> continuation) {
        super(2, continuation);
        this.this$0 = xVar;
        this.$userId = str;
        this.$deviceUniqueCode = str2;
        this.$softwarePackageSerialNo = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAiController$getLanguagePackList$2(this.this$0, this.$userId, this.$deviceUniqueCode, this.$softwarePackageSerialNo, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r2 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.controller.UGRNAiController$getLanguagePackList$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super List<BridgeLanguagePackData>> continuation) {
        return ((UGRNAiController$getLanguagePackList$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
