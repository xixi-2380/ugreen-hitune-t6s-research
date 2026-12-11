package com.ugreen.fitcloudsdk;

import Nb.y;
import android.util.Log;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FitCloudModule$getWallpaperId$1", f = "FitCloudModule.kt", l = {330}, m = "invokeSuspend")
final class FitCloudModule$getWallpaperId$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $error;
    final /* synthetic */ Function1 $result;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitCloudModule$getWallpaperId$1(j jVar, Function1 function1, Function1 function2, Continuation<? super FitCloudModule$getWallpaperId$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
        this.$result = function1;
        this.$error = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FitCloudModule$getWallpaperId$1(this.this$0, this.$result, this.$error, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                y yVarB = this.this$0.f28218a.b().k.b();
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
            C8.b bVar = (C8.b) obj;
            Log.d("FitCloudModule", "壁纸信息： " + bVar);
            this.$result.invoke(new Integer(bVar.f696g));
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message != null && (function1 = this.$error) != null) {
                function1.invoke(message);
            }
            Log.d("FitCloudModule", "获取壁纸信息错误： " + e10.getMessage());
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FitCloudModule$getWallpaperId$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
