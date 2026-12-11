package com.ugreen.mimi.sdk;

import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "intensity", "Lio/mimi/sdk/processing/c;", "<anonymous>", "(D)Lio/mimi/sdk/processing/c;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.sdk.MimiProcessingSessionManager$activate$configuration$1$1$2$2", f = "MimiProcessingSessionManager.kt", l = {LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING}, m = "invokeSuspend")
final class MimiProcessingSessionManager$activate$configuration$1$1$2$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiProcessingSessionMode $mode;
    final /* synthetic */ long $token;
    /* synthetic */ double D$0;
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiProcessingSessionManager$activate$configuration$1$1$2$2(b bVar, long j, MimiProcessingSessionMode mimiProcessingSessionMode, Continuation<? super MimiProcessingSessionManager$activate$configuration$1$1$2$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$token = j;
        this.$mode = mimiProcessingSessionMode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        MimiProcessingSessionManager$activate$configuration$1$1$2$2 mimiProcessingSessionManager$activate$configuration$1$1$2$2 = new MimiProcessingSessionManager$activate$configuration$1$1$2$2(this.this$0, this.$token, this.$mode, continuation);
        mimiProcessingSessionManager$activate$configuration$1$1$2$2.D$0 = ((Number) obj).doubleValue();
        return mimiProcessingSessionManager$activate$configuration$1$1$2$2;
    }

    public final Object invoke(double d10, Continuation<? super io.mimi.sdk.processing.c> continuation) {
        return ((MimiProcessingSessionManager$activate$configuration$1$1$2$2) create(Double.valueOf(d10), continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b bVar;
        Object value;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            double d10 = this.D$0;
            if (!this.this$0.g(this.$token)) {
                return new io.mimi.sdk.processing.a("The Mimi processing session is no longer active");
            }
            b.c(this.this$0, "applicators intensity: " + d10 + ", mode=" + this.$mode);
            if (this.$mode == MimiProcessingSessionMode.PREPARING) {
                b.c(this.this$0, "applicators intensity ignored by identity preparation session");
                return io.mimi.sdk.processing.b.f31664a;
            }
            b bVar2 = this.this$0;
            J9.a aVar = bVar2.f29358a;
            this.L$0 = bVar2;
            this.label = 1;
            Object objD = aVar.d(d10, this);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar = bVar2;
            value = objD;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) this.L$0;
            f.b(obj);
            value = ((Result) obj).getValue();
        }
        return b.d(bVar, value);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).doubleValue(), (Continuation<? super io.mimi.sdk.processing.c>) obj2);
    }
}
