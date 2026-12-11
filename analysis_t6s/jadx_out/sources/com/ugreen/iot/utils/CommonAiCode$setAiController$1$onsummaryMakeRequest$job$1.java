package com.ugreen.iot.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.utils.CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1", f = "CommonAiCode.kt", l = {721, 744}, m = "invokeSuspend")
final class CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.o $callback;
    final /* synthetic */ String $deviceName;
    final /* synthetic */ String $mac;
    final /* synthetic */ String $recordId;
    final /* synthetic */ String $summaryTemplateId;
    final /* synthetic */ String $targetLanguage;
    final /* synthetic */ String $text;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1(String str, String str2, String str3, String str4, String str5, String str6, p051dc.o oVar, Continuation<? super CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1> continuation) {
        super(2, continuation);
        this.$recordId = str;
        this.$deviceName = str2;
        this.$mac = str3;
        this.$text = str4;
        this.$summaryTemplateId = str5;
        this.$targetLanguage = str6;
        this.$callback = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$0(kotlin.text.m mVar) {
        return ((kotlin.text.n) mVar).c();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1(this.$recordId, this.$deviceName, this.$mac, this.$text, this.$summaryTemplateId, this.$targetLanguage, this.$callback, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:34:0x00d9->B:51:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        if (r0 == r9) goto L42;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.utils.CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
