package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import com.ugreen.rnmodule.ear.model.LanguagePackDetailParams;
import com.ugreen.rnmodule.ear.model.StartDownloadParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAiBridge$startDownload$2$1", f = "UGRNAiBridge.kt", l = {230}, m = "invokeSuspend")
public final class UGRNAiBridge$startDownload$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ StartDownloadParams $p;
    final /* synthetic */ LanguagePackDetailParams $packageData;
    final /* synthetic */ Promise $promise;
    int label;
    final /* synthetic */ UGRNAiBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAiBridge$startDownload$2$1(UGRNAiBridge uGRNAiBridge, StartDownloadParams startDownloadParams, LanguagePackDetailParams languagePackDetailParams, Promise promise, Continuation<? super UGRNAiBridge$startDownload$2$1> continuation) {
        super(2, continuation);
        this.this$0 = uGRNAiBridge;
        this.$p = startDownloadParams;
        this.$packageData = languagePackDetailParams;
        this.$promise = promise;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAiBridge$startDownload$2$1(this.this$0, this.$p, this.$packageData, this.$promise, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            UGRNAiBridge uGRNAiBridge = this.this$0;
            String userId = this.$p.getUserId();
            String deviceUniqueCode = this.$p.getDeviceUniqueCode();
            LanguagePackDetailParams languagePackDetailParams = this.$packageData;
            Promise promise = this.$promise;
            this.label = 1;
            if (uGRNAiBridge.goDownload(userId, deviceUniqueCode, languagePackDetailParams, promise, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNAiBridge$startDownload$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
