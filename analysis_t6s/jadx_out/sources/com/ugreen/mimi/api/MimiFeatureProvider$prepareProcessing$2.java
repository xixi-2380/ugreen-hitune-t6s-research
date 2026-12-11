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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "environment", "appUserId", "Lkotlin/Result;", "LK9/o;", "<anonymous>", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.api.MimiFeatureProvider$prepareProcessing$2", f = "MimiFeatureProvider.kt", l = {43}, m = "invokeSuspend")
final class MimiFeatureProvider$prepareProcessing$2 extends SuspendLambda implements o {
    final /* synthetic */ K9.b $deviceConfig;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiFeatureProvider$prepareProcessing$2(K9.b bVar, Continuation<? super MimiFeatureProvider$prepareProcessing$2> continuation) {
        super(3, continuation);
        this.$deviceConfig = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM;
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
            K9.b bVar = this.$deviceConfig;
            this.L$0 = null;
            this.label = 1;
            objM = dVar.m(str, str2, bVar, this);
            if (objM == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objM = ((Result) obj).getValue();
        }
        return Result.m707boximpl(objM);
    }

    @Override // p051dc.o
    public final Object invoke(String str, String str2, Continuation<? super Result<K9.o>> continuation) {
        MimiFeatureProvider$prepareProcessing$2 mimiFeatureProvider$prepareProcessing$2 = new MimiFeatureProvider$prepareProcessing$2(this.$deviceConfig, continuation);
        mimiFeatureProvider$prepareProcessing$2.L$0 = str;
        mimiFeatureProvider$prepareProcessing$2.L$1 = str2;
        return mimiFeatureProvider$prepareProcessing$2.invokeSuspend(m.f33901a);
    }
}
