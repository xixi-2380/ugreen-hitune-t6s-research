package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1463p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DefaultAiAdapterManager$releaseTransientAdapterLocked$runtimeResult$1 extends FunctionReferenceImpl implements Function1 {
    public DefaultAiAdapterManager$releaseTransientAdapterLocked$runtimeResult$1(Object obj) {
        super(1, obj, InterfaceC1463p0.class, "close", "close(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super G> continuation) {
        return ((s) ((InterfaceC1463p0) this.receiver)).a(continuation);
    }
}
