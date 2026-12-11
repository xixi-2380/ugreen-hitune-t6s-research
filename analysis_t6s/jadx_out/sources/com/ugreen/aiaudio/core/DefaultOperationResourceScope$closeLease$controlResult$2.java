package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1459n0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DefaultOperationResourceScope$closeLease$controlResult$2 extends FunctionReferenceImpl implements Function1 {
    public DefaultOperationResourceScope$closeLease$controlResult$2(Object obj) {
        super(1, obj, InterfaceC1459n0.class, "forceStop", "forceStop(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super G> continuation) {
        v vVar = (v) ((InterfaceC1459n0) this.receiver);
        return v.a(vVar.f27191h, vVar.f27188e, continuation);
    }
}
