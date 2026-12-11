package com.ugreen.mimi.api;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "environment", "appUserId", "Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.api.MimiFeatureProvider$prepareForUse$2", f = "MimiFeatureProvider.kt", l = {34}, m = "invokeSuspend")
final class MimiFeatureProvider$prepareForUse$2 extends SuspendLambda implements o {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public MimiFeatureProvider$prepareForUse$2(Continuation<? super MimiFeatureProvider$prepareForUse$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            d dVar = f.f29329b;
            if (dVar == null) {
                throw new IllegalStateException("MimiFeature has not been installed");
            }
            this.L$0 = null;
            this.label = 1;
            objK = dVar.k(str, str2, this);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objK = ((Result) obj).getValue();
        }
        return Result.m707boximpl(objK);
    }

    @Override // p051dc.o
    public final Object invoke(String str, String str2, Continuation<? super Result<m>> continuation) {
        MimiFeatureProvider$prepareForUse$2 mimiFeatureProvider$prepareForUse$2 = new MimiFeatureProvider$prepareForUse$2(continuation);
        mimiFeatureProvider$prepareForUse$2.L$0 = str;
        mimiFeatureProvider$prepareForUse$2.L$1 = str2;
        return mimiFeatureProvider$prepareForUse$2.invokeSuspend(m.f33901a);
    }
}
