package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAiController$createDownloadListener$1$onDownloadFailed$1", f = "UGRNAiController.kt", l = {396, 401}, m = "invokeSuspend")
final class UGRNAiController$createDownloadListener$1$onDownloadFailed$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $softwarePackageSerialNo;
    Object L$0;
    int label;
    final /* synthetic */ x this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAiController$createDownloadListener$1$onDownloadFailed$1(x xVar, Context context, String str, Continuation<? super UGRNAiController$createDownloadListener$1$onDownloadFailed$1> continuation) {
        super(2, continuation);
        this.this$0 = xVar;
        this.$context = context;
        this.$softwarePackageSerialNo = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAiController$createDownloadListener$1$onDownloadFailed$1(this.this$0, this.$context, this.$softwarePackageSerialNo, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x xVar;
        String remainingSizeStr;
        String softwarePackageSerialNo;
        S9.b bVar;
        com.ugreen.iot.utils.i iVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            this.this$0.c = com.ugreen.common.utils.g.g(this.$context);
            x xVar2 = this.this$0;
            boolean z10 = xVar2.c;
            if (!z10) {
                x.h("onDownloadFailed error: " + xVar2.f29580b + ", " + z10);
                this.label = 1;
                if (D.m(1000L, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return kotlin.m.f33901a;
        }
        if (i3 == 1) {
            kotlin.f.b(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar = (x) this.L$0;
            kotlin.f.b(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        xVar.getClass();
        remainingSizeStr = x.e(jLongValue);
        x xVar3 = this.this$0;
        softwarePackageSerialNo = this.$softwarePackageSerialNo;
        xVar3.getClass();
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        kotlin.jvm.internal.h.g(remainingSizeStr, "remainingSizeStr");
        if (com.th3rdwave.safeareacontext.g.f26797d == null) {
            com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
        }
        bVar = com.th3rdwave.safeareacontext.g.f26797d;
        if (bVar != null && (iVar = bVar.f4709i) != null) {
            iVar.invoke(softwarePackageSerialNo, "", remainingSizeStr);
        }
        return kotlin.m.f33901a;
        this.this$0.c = com.ugreen.common.utils.g.g(this.$context);
        x xVar4 = this.this$0;
        if (xVar4.f29580b && xVar4.c) {
            com.ugreen.care.repo.languagepack.f fVar = xVar4.f29579a;
            String str = this.$softwarePackageSerialNo;
            this.L$0 = xVar4;
            this.label = 2;
            Object objH = fVar.h(str, this);
            if (objH != coroutineSingletons) {
                xVar = xVar4;
                obj = objH;
                long jLongValue2 = ((Number) obj).longValue();
                xVar.getClass();
                remainingSizeStr = x.e(jLongValue2);
                x xVar5 = this.this$0;
                softwarePackageSerialNo = this.$softwarePackageSerialNo;
                xVar5.getClass();
                kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
                kotlin.jvm.internal.h.g(remainingSizeStr, "remainingSizeStr");
                if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                    com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
                }
                bVar = com.th3rdwave.safeareacontext.g.f26797d;
                if (bVar != null) {
                    iVar.invoke(softwarePackageSerialNo, "", remainingSizeStr);
                }
            }
            return coroutineSingletons;
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNAiController$createDownloadListener$1$onDownloadFailed$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
