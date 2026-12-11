package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.AiAudioOutput;
import com.ugreen.aiaudio.contract.AiAudioRoute;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.K0;
import com.ugreen.aiaudio.contract.M0;
import com.ugreen.aiaudio.contract.P0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.L;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends AbstractC1484b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E f27393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P0 f27394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.u f27395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final He.d f27396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x0 f27397h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(E runtime, P0 request, com.ugreen.aiaudio.core.u uVar) {
        super(uVar);
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27393d = runtime;
        this.f27394e = request;
        this.f27395f = uVar;
        AiAudioOutput output = request.c;
        kotlin.jvm.internal.h.g(output, "output");
        D1.e audioRuntime = runtime.c;
        B b10 = new B(runtime, 0);
        kotlin.jvm.internal.h.g(audioRuntime, "audioRuntime");
        kotlin.jvm.internal.h.g(output, "output");
        He.d dVar = new He.d();
        dVar.f2552a = audioRuntime;
        dVar.f2553b = b10;
        dVar.c = output == AiAudioOutput.DEVICE ? AiAudioRoute.BLUETOOTH : AiAudioRoute.PHONE;
        dVar.f2554d = new Object();
        dVar.f2556f = new AtomicBoolean(false);
        this.f27396g = dVar;
        this.f27397h = kotlinx.coroutines.D.A(kotlinx.coroutines.D.c(G2.a.H(L.f35054a, kotlinx.coroutines.D.e())), null, null, new SparkChainTextToSpeechSession$job$1(this, null), 3);
        h("sparkchain_tts_resource_graph");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
    
        if (r12 == r2) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(com.ugreen.aiaudio.vendor.sparkchain.H r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.H.j(com.ugreen.aiaudio.vendor.sparkchain.H, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.ugreen.aiaudio.vendor.sparkchain.AbstractC1484b
    public final Object g(SparkChainTerminalOwner sparkChainTerminalOwner, InterfaceC1473v interfaceC1473v, Continuation continuation) {
        SparkChainTerminalOwner sparkChainTerminalOwner2 = SparkChainTerminalOwner.SDK_END;
        if (sparkChainTerminalOwner != sparkChainTerminalOwner2) {
            this.f27397h.a(null);
        }
        com.ugreen.aiaudio.contract.G gO = this.f27396g.o();
        com.ugreen.aiaudio.core.u uVar = this.f27395f;
        if (interfaceC1473v != null) {
            uVar.k(interfaceC1473v);
            return new com.ugreen.aiaudio.contract.E(interfaceC1473v);
        }
        if (sparkChainTerminalOwner == sparkChainTerminalOwner2 && (gO instanceof com.ugreen.aiaudio.contract.E)) {
            uVar.k(((com.ugreen.aiaudio.contract.E) gO).f26980a);
            return gO;
        }
        kotlin.m mVar = kotlin.m.f33901a;
        K0 k0 = K0.f27006a;
        if (sparkChainTerminalOwner == sparkChainTerminalOwner2) {
            uVar.i(M0.f27011a);
            uVar.i(k0);
            uVar.f();
            return new com.ugreen.aiaudio.contract.F(mVar);
        }
        if (sparkChainTerminalOwner != SparkChainTerminalOwner.STOP) {
            return gO instanceof com.ugreen.aiaudio.contract.E ? gO : new com.ugreen.aiaudio.contract.F(mVar);
        }
        uVar.i(k0);
        uVar.f();
        return gO;
    }
}
