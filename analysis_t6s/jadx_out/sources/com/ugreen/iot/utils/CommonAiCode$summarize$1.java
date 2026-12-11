package com.ugreen.iot.utils;

import com.ugreen.aiaudio.contract.J0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2084j;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lcom/ugreen/aiaudio/contract/I0;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.utils.CommonAiCode$summarize$1", f = "CommonAiCode.kt", l = {384, 395, 408, HttpStatusCodesKt.HTTP_REQ_TOO_LONG, 418, HttpStatusCodesKt.HTTP_INSUFFICIENT_SPACE_ON_RESOURCE, HttpStatusCodesKt.HTTP_MISDIRECTED_REQUEST, HttpStatusCodesKt.HTTP_UNPROCESSABLE_ENTITY}, m = "invokeSuspend")
final class CommonAiCode$summarize$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ J0 $request;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAiCode$summarize$1(J0 j2, Continuation<? super CommonAiCode$summarize$1> continuation) {
        super(2, continuation);
        this.$request = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        CommonAiCode$summarize$1 commonAiCode$summarize$1 = new CommonAiCode$summarize$1(this.$request, continuation);
        commonAiCode$summarize$1.L$0 = obj;
        return commonAiCode$summarize$1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:104:0x01df  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:113:0x0223 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x0224 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0225  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:63:0x010d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0111  */
    /* JADX WARN: Code duplicated, block: B:68:0x011c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b5  */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01dc, code lost:
    
        if (kotlinx.coroutines.D.m(10, r16) == r10) goto L113;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01dc -> B:10:0x0033). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.utils.CommonAiCode$summarize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2084j interfaceC2084j, Continuation<? super kotlin.m> continuation) {
        return ((CommonAiCode$summarize$1) create(interfaceC2084j, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
