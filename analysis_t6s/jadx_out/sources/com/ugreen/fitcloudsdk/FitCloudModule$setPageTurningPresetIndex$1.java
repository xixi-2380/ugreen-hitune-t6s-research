package com.ugreen.fitcloudsdk;

import Nb.AbstractC0241a;
import android.util.Log;
import com.topstep.fitcloud.sdk.exception.FcUnSupportFeatureException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import okhttp3.internal.http.HttpStatusCodesKt;
import p235s8.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FitCloudModule$setPageTurningPresetIndex$1", f = "FitCloudModule.kt", l = {HttpStatusCodesKt.HTTP_NOT_ACCEPTABLE}, m = "invokeSuspend")
final class FitCloudModule$setPageTurningPresetIndex$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Function1 $error;
    final /* synthetic */ int $index;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitCloudModule$setPageTurningPresetIndex$1(j jVar, int i3, Function1 function1, Function1 function2, Continuation<? super FitCloudModule$setPageTurningPresetIndex$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
        this.$index = i3;
        this.$error = function1;
        this.$callback = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(Function1 function1) {
        function1.invoke(1);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FitCloudModule$setPageTurningPresetIndex$1(this.this$0, this.$index, this.$error, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        int i10 = 1;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                q qVar = this.this$0.f28218a.b().k;
                AbstractC0241a cVar = !qVar.f37681b.f37667d.c(559) ? new io.reactivex.rxjava3.internal.operators.completable.c(new FcUnSupportFeatureException(), 2) : R5.a.b(qVar.f37680a, new p149l8.a((byte) 8, BinaryMemcacheOpcodes.TOUCH, new byte[]{(byte) this.$index}));
                final Function1 function2 = this.$error;
                final Function1 function3 = this.$callback;
                io.reactivex.rxjava3.internal.operators.completable.h hVarC = new io.reactivex.rxjava3.internal.operators.completable.a(cVar.d(new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$setPageTurningPresetIndex$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(Throwable th) {
                        Function1 function4 = function2;
                        if (function4 != null) {
                            String message = th.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            function4.invoke(message);
                        }
                        function3.invoke(0);
                    }
                }, i10)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).c(new i(this.$callback, i10));
                this.label = 1;
                if (kotlinx.coroutines.rx3.f.c(hVarC, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
        } catch (Exception e10) {
            Log.d("FitCloudModule", "setPageTurningPresetIndex： " + e10.getMessage());
            String message = e10.getMessage();
            if (message != null && (function1 = this.$error) != null) {
                function1.invoke(message);
            }
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FitCloudModule$setPageTurningPresetIndex$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
