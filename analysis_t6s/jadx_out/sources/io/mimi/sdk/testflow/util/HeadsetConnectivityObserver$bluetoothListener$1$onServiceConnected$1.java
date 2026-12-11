package io.mimi.sdk.testflow.util;

import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.util.HeadsetConnectivityObserver$bluetoothListener$1$onServiceConnected$1", f = "HeadsetConnectivityObserver.kt", l = {218}, m = "invokeSuspend")
final class HeadsetConnectivityObserver$bluetoothListener$1$onServiceConnected$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    int I$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadsetConnectivityObserver$bluetoothListener$1$onServiceConnected$1(Context context, f fVar, Continuation<? super HeadsetConnectivityObserver$bluetoothListener$1$onServiceConnected$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new HeadsetConnectivityObserver$bluetoothListener$1$onServiceConnected$1(this.$context, this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:12:0x0029). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i3;
        boolean zB;
        f fVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            i3 = 0;
            this.I$0 = i3;
            this.label = 1;
            if (D.m(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.I$0;
            kotlin.f.b(obj);
        }
        if (Build.VERSION.SDK_INT < 31) {
            f fVar2 = this.this$0;
            com.facebook.imagepipeline.cache.g gVar = f.f32539l;
            zB = fVar2.b();
        } else if (p000a.a.X(this.$context)) {
            fVar = this.this$0;
            com.facebook.imagepipeline.cache.g gVar2 = f.f32539l;
            if (fVar.b()) {
                zB = true;
            } else {
                zB = false;
            }
        } else {
            zB = false;
        }
        i3++;
        if (!zB || i3 >= 20) {
            f fVar3 = this.this$0;
            Boolean boolValueOf = Boolean.valueOf(zB);
            com.facebook.imagepipeline.cache.g gVar3 = f.f32539l;
            fVar3.d(null, null, boolValueOf, false);
            return m.f33901a;
        }
        this.I$0 = i3;
        this.label = 1;
        if (D.m(500L, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        if (Build.VERSION.SDK_INT < 31) {
            f fVar4 = this.this$0;
            com.facebook.imagepipeline.cache.g gVar4 = f.f32539l;
            zB = fVar4.b();
        } else if (p000a.a.X(this.$context)) {
            fVar = this.this$0;
            com.facebook.imagepipeline.cache.g gVar5 = f.f32539l;
            if (fVar.b()) {
                zB = true;
            } else {
                zB = false;
            }
        } else {
            zB = false;
        }
        i3++;
        if (!zB) {
        }
        f fVar5 = this.this$0;
        Boolean boolValueOf2 = Boolean.valueOf(zB);
        com.facebook.imagepipeline.cache.g gVar6 = f.f32539l;
        fVar5.d(null, null, boolValueOf2, false);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((HeadsetConnectivityObserver$bluetoothListener$1$onServiceConnected$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
