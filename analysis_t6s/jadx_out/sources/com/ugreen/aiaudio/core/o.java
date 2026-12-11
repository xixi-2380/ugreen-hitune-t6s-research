package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.OperationCloseReason;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27142b;
    public final B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.rnmodule.ear.ai.isolate.p f27143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f27144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f27145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f27146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2128q f27147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public OperationCloseReason f27148i;
    public final com.ugreen.unisdk.h6magic.jl.operate.c j;

    public o(String str, String capability, B cleanupScope, com.ugreen.rnmodule.ear.ai.isolate.p diagnosticLogger) {
        kotlin.jvm.internal.h.g(capability, "capability");
        kotlin.jvm.internal.h.g(cleanupScope, "cleanupScope");
        kotlin.jvm.internal.h.g(diagnosticLogger, "diagnosticLogger");
        this.f27141a = str;
        this.f27142b = capability;
        this.c = cleanupScope;
        this.f27143d = diagnosticLogger;
        this.f27144e = new Object();
        this.f27145f = new AtomicBoolean(true);
        this.f27146g = new LinkedHashMap();
        this.j = new com.ugreen.unisdk.h6magic.jl.operate.c(23, str, new DefaultOperationResourceScope$callbackGate$1(this), new DefaultOperationResourceScope$callbackGate$2(this));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v18, types: [T, com.ugreen.aiaudio.contract.v] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00f0 -> B:40:0x00f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(com.ugreen.aiaudio.contract.OperationCloseReason r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.o.a(com.ugreen.aiaudio.contract.OperationCloseReason, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (r11 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r11 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a4, code lost:
    
        if (r11 == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(com.ugreen.aiaudio.contract.InterfaceC1459n0 r9, com.ugreen.aiaudio.contract.OperationCloseReason r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$1
            if (r0 == 0) goto L13
            r0 = r11
            com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$1 r0 = (com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$1 r0 = new com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.m r3 = kotlin.m.f33901a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4c
            if (r2 == r6) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r9 = r0.L$0
            com.ugreen.aiaudio.contract.G r9 = (com.ugreen.aiaudio.contract.G) r9
            kotlin.f.b(r11)
            goto La7
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            java.lang.Object r9 = r0.L$0
            com.ugreen.aiaudio.contract.n0 r9 = (com.ugreen.aiaudio.contract.InterfaceC1459n0) r9
            kotlin.f.b(r11)
            goto L7b
        L44:
            java.lang.Object r9 = r0.L$0
            com.ugreen.aiaudio.contract.n0 r9 = (com.ugreen.aiaudio.contract.InterfaceC1459n0) r9
            kotlin.f.b(r11)
            goto L92
        L4c:
            kotlin.f.b(r11)
            int[] r11 = com.ugreen.aiaudio.core.n.f27140a
            int r10 = r10.ordinal()
            r10 = r11[r10]
            if (r10 == r6) goto L80
            if (r10 == r5) goto L80
            if (r10 == r4) goto L80
            r11 = 4
            if (r10 == r11) goto L69
            com.ugreen.aiaudio.contract.F r10 = new com.ugreen.aiaudio.contract.F
            r10.<init>(r3)
            r7 = r10
            r10 = r9
            r9 = r7
            goto L95
        L69:
            com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$controlResult$2 r10 = new com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$controlResult$2
            r10.<init>(r9)
            r0.L$0 = r9
            r0.label = r5
            java.lang.String r11 = "forceStop"
            java.lang.Object r11 = com.ugreen.aiaudio.core.w.a(r11, r10, r0)
            if (r11 != r1) goto L7b
            goto La6
        L7b:
            com.ugreen.aiaudio.contract.G r11 = (com.ugreen.aiaudio.contract.G) r11
        L7d:
            r10 = r9
            r9 = r11
            goto L95
        L80:
            com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$controlResult$1 r10 = new com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$controlResult$1
            r10.<init>(r9)
            r0.L$0 = r9
            r0.label = r6
            java.lang.String r11 = "cancel"
            java.lang.Object r11 = com.ugreen.aiaudio.core.w.a(r11, r10, r0)
            if (r11 != r1) goto L92
            goto La6
        L92:
            com.ugreen.aiaudio.contract.G r11 = (com.ugreen.aiaudio.contract.G) r11
            goto L7d
        L95:
            com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$releaseResult$1 r11 = new com.ugreen.aiaudio.core.DefaultOperationResourceScope$closeLease$releaseResult$1
            r11.<init>(r10)
            r0.L$0 = r9
            r0.label = r4
            java.lang.String r10 = "release"
            java.lang.Object r11 = com.ugreen.aiaudio.core.w.a(r10, r11, r0)
            if (r11 != r1) goto La7
        La6:
            return r1
        La7:
            com.ugreen.aiaudio.contract.G r11 = (com.ugreen.aiaudio.contract.G) r11
            com.ugreen.aiaudio.contract.G[] r10 = new com.ugreen.aiaudio.contract.G[r5]
            r0 = 0
            r10[r0] = r9
            r10[r6] = r11
            java.util.Set r9 = com.ugreen.aiaudio.core.w.f27193a
        Lb2:
            if (r0 >= r5) goto Lbe
            r9 = r10[r0]
            boolean r11 = r9 instanceof com.ugreen.aiaudio.contract.E
            if (r11 == 0) goto Lbb
            goto Lbf
        Lbb:
            int r0 = r0 + 1
            goto Lb2
        Lbe:
            r9 = 0
        Lbf:
            if (r9 != 0) goto Lc6
            com.ugreen.aiaudio.contract.F r9 = new com.ugreen.aiaudio.contract.F
            r9.<init>(r3)
        Lc6:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.o.b(com.ugreen.aiaudio.contract.n0, com.ugreen.aiaudio.contract.OperationCloseReason, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void c(String str, AiDiagnosticLevel aiDiagnosticLevel, InterfaceC1473v interfaceC1473v, String str2) {
        String simpleName = interfaceC1473v != null ? interfaceC1473v.getClass().getSimpleName() : null;
        C1471u c1471u = interfaceC1473v instanceof C1471u ? (C1471u) interfaceC1473v : null;
        this.f27143d.a(new C1454l(str, aiDiagnosticLevel, null, this.f27142b, this.f27141a, simpleName, c1471u != null ? c1471u.f27098a : null, str2, 4));
    }

    public final G d(v vVar) {
        OperationCloseReason operationCloseReason;
        if (!w.f27193a.contains(vVar.f27186b)) {
            return new E(new C1464q("Runtime resource cannot be registered in operation scope"));
        }
        if (!kotlin.jvm.internal.h.b(vVar.c, this.f27141a)) {
            return new E(new com.ugreen.aiaudio.contract.r("Operation resource owner does not match scope"));
        }
        synchronized (this.f27144e) {
            try {
                if (this.f27145f.get()) {
                    this.f27146g.put(UUID.randomUUID().toString(), vVar);
                    operationCloseReason = null;
                } else {
                    operationCloseReason = this.f27148i;
                    if (operationCloseReason == null) {
                        operationCloseReason = OperationCloseReason.FAILED;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (operationCloseReason != null) {
            D.A(this.c, null, null, new DefaultOperationResourceScope$register$1(this, vVar, operationCloseReason, null), 3);
            return new E(new com.ugreen.aiaudio.contract.r("Operation resource scope is closed"));
        }
        c("operation_resource_registered", AiDiagnosticLevel.INFO, null, androidx.media3.common.d.h("resourceType=", vVar.f27185a, ",owner=", vVar.f27186b.getLogValue()));
        return new F(kotlin.m.f33901a);
    }
}
