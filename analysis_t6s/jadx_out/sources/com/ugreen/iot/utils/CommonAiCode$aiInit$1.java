package com.ugreen.iot.utils;

import android.content.Context;
import com.ugreen.common.aiutils.AiLicenseInfo;
import com.ugreen.iot.base.MyApplication;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.utils.CommonAiCode$aiInit$1", f = "CommonAiCode.kt", l = {626}, m = "invokeSuspend")
final class CommonAiCode$aiInit$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $deviceName;
    final /* synthetic */ String $mac;
    final /* synthetic */ Function2 $onInitStateChange;
    final /* synthetic */ String $userId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAiCode$aiInit$1(String str, String str2, String str3, Function2 function2, Context context, Continuation<? super CommonAiCode$aiInit$1> continuation) {
        super(2, continuation);
        this.$deviceName = str;
        this.$mac = str2;
        this.$userId = str3;
        this.$onInitStateChange = function2;
        this.$context = context;
    }

    private static final kotlin.m invokeSuspend$lambda$0(Function2 function2, boolean z10, String str) {
        if (!z10) {
            o oVar = o.f29090a;
        }
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z10), str);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new CommonAiCode$aiInit$1(this.$deviceName, this.$mac, this.$userId, this.$onInitStateChange, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommonAiCode$aiInit$1 commonAiCode$aiInit$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            o oVar = o.f29090a;
            com.ugreen.iot.repository.m mVarG = o.g();
            MyApplication myApplication = F0.a.f1568a;
            if (myApplication == null) {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
            Context applicationContext = myApplication.getApplicationContext();
            kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
            String str = this.$deviceName;
            String str2 = this.$mac;
            String str3 = this.$userId;
            this.label = 1;
            commonAiCode$aiInit$1 = this;
            obj = mVarG.a(applicationContext, str, str2, str3, commonAiCode$aiInit$1);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            commonAiCode$aiInit$1 = this;
        }
        p116i9.b bVar = (p116i9.b) obj;
        AiLicenseInfo aiLicenseInfo = bVar.f31136a;
        p116i9.a aVar = bVar.f31137b;
        kotlin.m mVar = kotlin.m.f33901a;
        if (aiLicenseInfo != null) {
            o oVar2 = o.f29090a;
            return mVar;
        }
        o.c(aVar);
        Function2 function2 = commonAiCode$aiInit$1.$onInitStateChange;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, aVar.c);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((CommonAiCode$aiInit$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
