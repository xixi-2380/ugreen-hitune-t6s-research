package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.G;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DefaultAiAdapterManager$releaseTransientAdapterLocked$adapterResult$1 extends FunctionReferenceImpl implements Function1 {
    public DefaultAiAdapterManager$releaseTransientAdapterLocked$adapterResult$1(Object obj) {
        super(1, obj, d.class, "release", "release(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super G> continuation) {
        return ((d) this.receiver).c(continuation);
    }
}
