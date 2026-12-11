package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.B;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DefaultOperationResourceScope$callbackGate$2 extends FunctionReferenceImpl implements Function1 {
    public DefaultOperationResourceScope$callbackGate$2(Object obj) {
        super(1, obj, o.class, "logRejectedCallback", "logRejectedCallback-77e4auQ(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        m486invoke77e4auQ(((B) obj).f26964a);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke-77e4auQ, reason: not valid java name */
    public final void m486invoke77e4auQ(String p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        o oVar = (o) this.receiver;
        oVar.getClass();
        oVar.c("callback_rejected", AiDiagnosticLevel.WARN, null, "ownerMatches=" + kotlin.jvm.internal.h.b(p3, oVar.f27141a));
    }
}
