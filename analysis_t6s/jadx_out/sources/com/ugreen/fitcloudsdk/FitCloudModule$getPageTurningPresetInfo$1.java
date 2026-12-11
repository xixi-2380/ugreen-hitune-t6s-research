package com.ugreen.fitcloudsdk;

import Nb.y;
import android.util.Log;
import com.topstep.fitcloud.sdk.exception.FcUnSupportFeatureException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import kotlin.Metadata;
import kotlin.Pair;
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
@Wb.c(c = "com.ugreen.fitcloudsdk.FitCloudModule$getPageTurningPresetInfo$1", f = "FitCloudModule.kt", l = {HttpStatusCodesKt.HTTP_INSUFFICIENT_SPACE_ON_RESOURCE}, m = "invokeSuspend")
final class FitCloudModule$getPageTurningPresetInfo$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $callback;
    final /* synthetic */ Function1 $error;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitCloudModule$getPageTurningPresetInfo$1(j jVar, Function2 function2, Function1 function1, Continuation<? super FitCloudModule$getPageTurningPresetInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
        this.$callback = function2;
        this.$error = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FitCloudModule$getPageTurningPresetInfo$1(this.this$0, this.$callback, this.$error, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                q qVar = this.this$0.f28218a.b().k;
                y yVarB = !qVar.f37681b.f37667d.c(559) ? y.b(new FcUnSupportFeatureException()) : R5.a.a(qVar.f37680a, new p149l8.a((byte) 8, BinaryMemcacheOpcodes.GAT, null), new p149l8.a((byte) 8, BinaryMemcacheOpcodes.GATQ, null)).d(p235s8.e.f37647d);
                this.label = 1;
                obj = kotlinx.coroutines.rx3.f.d(yVarB, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            Pair pair = (Pair) obj;
            Log.d("FitCloudModule", "getPageTurningPresetInfo： " + pair);
            this.$callback.invoke(pair.getSecond(), pair.getFirst());
        } catch (Exception e10) {
            Log.d("FitCloudModule", "getPageTurningPresetInfo： " + e10.getMessage());
            String message = e10.getMessage();
            if (message != null && (function1 = this.$error) != null) {
                function1.invoke(message);
            }
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FitCloudModule$getPageTurningPresetInfo$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
