package com.ugreen.fitcloudsdk;

import android.graphics.Color;
import android.util.Log;
import io.reactivex.rxjava3.internal.operators.observable.J;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import p235s8.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FitCloudModule$setLyricColor$1", f = "FitCloudModule.kt", l = {314}, m = "invokeSuspend")
final class FitCloudModule$setLyricColor$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $colorString;
    final /* synthetic */ Function1 $error;
    final /* synthetic */ Function1 $result;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitCloudModule$setLyricColor$1(String str, j jVar, Function1 function1, Function1 function2, Continuation<? super FitCloudModule$setLyricColor$1> continuation) {
        super(2, continuation);
        this.$colorString = str;
        this.this$0 = jVar;
        this.$result = function1;
        this.$error = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(Function1 function1) {
        function1.invoke(1);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FitCloudModule$setLyricColor$1(this.$colorString, this.this$0, this.$result, this.$error, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                int color = Color.parseColor(this.$colorString);
                q qVar = this.this$0.f28218a.b().k;
                int i10 = 255;
                int i11 = (color >> 16) & 255;
                int i12 = (color >> 8) & 255;
                int i13 = color & 255;
                qVar.getClass();
                int i14 = 0;
                if (i11 < 0) {
                    i11 = 0;
                } else if (i11 > 255) {
                    i11 = 255;
                }
                byte b10 = (byte) i11;
                if (i12 < 0) {
                    i12 = 0;
                } else if (i12 > 255) {
                    i12 = 255;
                }
                byte b11 = (byte) i12;
                if (i13 < 0) {
                    i10 = 0;
                } else if (i13 <= 255) {
                    i10 = i13;
                }
                J jB = p058e3.a.b((byte) 2, (byte) -18, new byte[]{b10, b11, (byte) i10}, qVar.f37680a);
                final Function1 function2 = this.$result;
                io.reactivex.rxjava3.internal.operators.completable.h hVarC = new io.reactivex.rxjava3.internal.operators.completable.a(jB.d(new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$setLyricColor$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(Throwable th) {
                        function2.invoke(0);
                    }
                }, i14)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).c(new i(this.$result, i14));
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
            Log.d("FitCloudModule", "设置歌词颜色错误： " + e10.getMessage());
            String message = e10.getMessage();
            if (message != null && (function1 = this.$error) != null) {
                function1.invoke(message);
            }
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FitCloudModule$setLyricColor$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
