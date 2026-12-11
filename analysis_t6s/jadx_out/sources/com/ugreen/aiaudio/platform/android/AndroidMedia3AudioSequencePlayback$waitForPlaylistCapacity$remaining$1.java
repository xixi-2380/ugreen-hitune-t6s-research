package com.ugreen.aiaudio.platform.android;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.platform.android.AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$remaining$1", f = "AndroidMedia3AudioSequencePlayback.kt", l = {}, m = "invokeSuspend")
final class AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$remaining$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ androidx.media3.exoplayer.a $currentPlayer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$remaining$1(androidx.media3.exoplayer.a aVar, Continuation<? super AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$remaining$1> continuation) {
        super(2, continuation);
        this.$currentPlayer = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$remaining$1(this.$currentPlayer, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        ((p058e3.a) this.$currentPlayer).getClass();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Integer> continuation) {
        return ((AndroidMedia3AudioSequencePlayback$waitForPlaylistCapacity$remaining$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
