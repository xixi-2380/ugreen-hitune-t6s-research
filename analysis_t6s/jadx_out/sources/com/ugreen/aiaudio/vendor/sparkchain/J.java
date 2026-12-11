package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.Q0;
import com.ugreen.aiaudio.contract.V0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.L;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC1484b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E f27400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V0 f27401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.u f27402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x0 f27403g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(E runtime, V0 request, com.ugreen.aiaudio.core.u uVar) {
        super(uVar);
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27400d = runtime;
        this.f27401e = request;
        this.f27402f = uVar;
        this.f27403g = kotlinx.coroutines.D.A(kotlinx.coroutines.D.c(G2.a.H(L.f35054a, kotlinx.coroutines.D.e())), null, null, new SparkChainTranslationSession$job$1(this, null), 3);
        h("sparkchain_translation_job");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x014d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0151 A[LOOP:0: B:46:0x0139->B:52:0x0151, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.ugreen.aiaudio.vendor.sparkchain.J, com.ugreen.aiaudio.vendor.sparkchain.b, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01aa -> B:72:0x01ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:49:0x014d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(com.ugreen.aiaudio.vendor.sparkchain.J r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.J.j(com.ugreen.aiaudio.vendor.sparkchain.J, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.ugreen.aiaudio.vendor.sparkchain.AbstractC1484b
    public final Object g(SparkChainTerminalOwner sparkChainTerminalOwner, InterfaceC1473v interfaceC1473v, Continuation continuation) {
        SparkChainTerminalOwner sparkChainTerminalOwner2 = SparkChainTerminalOwner.SDK_END;
        if (sparkChainTerminalOwner != sparkChainTerminalOwner2) {
            this.f27403g.a(null);
        }
        com.ugreen.aiaudio.core.u uVar = this.f27402f;
        if (interfaceC1473v != null) {
            uVar.k(interfaceC1473v);
            return new com.ugreen.aiaudio.contract.E(interfaceC1473v);
        }
        kotlin.m mVar = kotlin.m.f33901a;
        if (sparkChainTerminalOwner != sparkChainTerminalOwner2 && sparkChainTerminalOwner != SparkChainTerminalOwner.STOP) {
            return new com.ugreen.aiaudio.contract.F(mVar);
        }
        uVar.i(Q0.f27021a);
        uVar.f();
        return new com.ugreen.aiaudio.contract.F(mVar);
    }
}
