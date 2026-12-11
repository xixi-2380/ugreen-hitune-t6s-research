package com.ugreen.iot.mimi.data;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.rnmodule.ear.mimi.MimiRnException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.mimi.data.AppMimiRnProvider$clearPreset$2", f = "AppMimiRnProvider.kt", l = {DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE}, m = "invokeSuspend")
final class AppMimiRnProvider$clearPreset$2 extends SuspendLambda implements Function1 {
    int label;

    public AppMimiRnProvider$clearPreset$2(Continuation<? super AppMimiRnProvider$clearPreset$2> continuation) {
        super(1, continuation);
    }

    private static final a invokeSuspend$lambda$0(a aVar) {
        return a.a(aVar, null, null, false, false, false, false, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AppMimiRnProvider$clearPreset$2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        a aVarInvokeSuspend$lambda$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            d dVar = d.f28412a;
            synchronized (d.f28413b) {
                a aVar = d.f28419i;
                if (aVar == null) {
                    throw new MimiRnException(1706, "No active Mimi device session", null, 4, null);
                }
                aVarInvokeSuspend$lambda$0 = invokeSuspend$lambda$0(aVar);
                d.f28419i = aVarInvokeSuspend$lambda$0;
            }
            this.label = 1;
            if (d.r(aVarInvokeSuspend$lambda$0, "presetClearedInSdk", this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((AppMimiRnProvider$clearPreset$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
