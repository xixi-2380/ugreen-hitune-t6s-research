package com.ugreen.aiaudio.core;

import C4.C0171f;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiCapability;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiRecordingFocusPolicy;
import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;
import com.ugreen.aiaudio.contract.AiVendorRuntimeExclusivity;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C;
import com.ugreen.aiaudio.contract.C1434b;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.C1460o;
import com.ugreen.aiaudio.contract.C1462p;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.J0;
import com.ugreen.aiaudio.contract.N;
import com.ugreen.aiaudio.contract.OperationCloseReason;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0171f f27122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A.n f27123b;
    public final D1.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f27124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f27125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.rnmodule.ear.ai.isolate.p f27126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f27127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f27128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f27129i;
    public C1434b j;
    public u k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z f27130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f27131m;

    public h(C0171f c0171f, A.n nVar, D1.e eVar) {
        com.ugreen.rnmodule.ear.ai.isolate.p pVar = com.ugreen.rnmodule.ear.ai.isolate.p.f29493b;
        kotlinx.coroutines.internal.e eVarC = D.c(G2.a.H(L.f35054a, D.e()));
        this.f27122a = c0171f;
        this.f27123b = nVar;
        this.c = eVar;
        this.f27124d = 5000L;
        this.f27125e = eVarC;
        this.f27126f = pVar;
        this.f27127g = new kotlinx.coroutines.sync.d();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e3 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:24:0x0052, B:56:0x00f7, B:59:0x00fd, B:36:0x008d, B:49:0x00db, B:52:0x00e3, B:43:0x00bf, B:45:0x00c3, B:67:0x0121), top: B:76:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:24:0x0052, B:56:0x00f7, B:59:0x00fd, B:36:0x008d, B:49:0x00db, B:52:0x00e3, B:43:0x00bf, B:45:0x00c3, B:67:0x0121), top: B:76:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011d, code lost:
    
        if (r1.c(r12, r6) == r0) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.ugreen.aiaudio.core.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.ugreen.aiaudio.core.h] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.ugreen.aiaudio.core.h] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(com.ugreen.aiaudio.core.h r10, com.ugreen.aiaudio.contract.D r11, com.ugreen.aiaudio.core.u r12, com.ugreen.aiaudio.contract.AiCapability r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.h.a(com.ugreen.aiaudio.core.h, com.ugreen.aiaudio.contract.D, com.ugreen.aiaudio.core.u, com.ugreen.aiaudio.contract.AiCapability, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0011  */
    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[RETURN] */
    public static G g(G... gArr) {
        for (G g3 : gArr) {
            if (g3 instanceof E) {
                if (g3 == null) {
                    return new F(kotlin.m.f33901a);
                }
                return g3;
            }
        }
        g3 = null;
        if (g3 == null) {
            return new F(kotlin.m.f33901a);
        }
        return g3;
    }

    public static /* synthetic */ void i(h hVar, String str, AiDiagnosticLevel aiDiagnosticLevel, String str2, String str3, u uVar, InterfaceC1473v interfaceC1473v, String str4, int i3) {
        if ((i3 & 4) != 0) {
            str2 = null;
        }
        if ((i3 & 8) != 0) {
            str3 = null;
        }
        if ((i3 & 16) != 0) {
            uVar = null;
        }
        if ((i3 & 32) != 0) {
            interfaceC1473v = null;
        }
        if ((i3 & 64) != 0) {
            str4 = null;
        }
        hVar.h(str, aiDiagnosticLevel, str2, str3, uVar, interfaceC1473v, str4);
    }

    public static /* synthetic */ void m(h hVar, String str, AiDiagnosticLevel aiDiagnosticLevel, u uVar, String str2, B0 b10, AiRecordingKeepAliveType aiRecordingKeepAliveType, InterfaceC1473v interfaceC1473v, int i3) {
        if ((i3 & 32) != 0) {
            aiRecordingKeepAliveType = null;
        }
        if ((i3 & 64) != 0) {
            interfaceC1473v = null;
        }
        hVar.l(str, aiDiagnosticLevel, uVar, str2, b10, aiRecordingKeepAliveType, interfaceC1473v);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object b(com.ugreen.aiaudio.contract.D d10, u uVar, a aVar, ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$acquireRecordingFocusLocked$1 defaultAiAdapterManager$acquireRecordingFocusLocked$1;
        h hVar;
        a aVar2;
        Object objM708constructorimpl;
        u uVar2;
        AiRecordingFocusPolicy aiRecordingFocusPolicy;
        B0 b10;
        if (continuationImpl instanceof DefaultAiAdapterManager$acquireRecordingFocusLocked$1) {
            defaultAiAdapterManager$acquireRecordingFocusLocked$1 = (DefaultAiAdapterManager$acquireRecordingFocusLocked$1) continuationImpl;
            int i3 = defaultAiAdapterManager$acquireRecordingFocusLocked$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$acquireRecordingFocusLocked$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$acquireRecordingFocusLocked$1 = new DefaultAiAdapterManager$acquireRecordingFocusLocked$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$acquireRecordingFocusLocked$1 = new DefaultAiAdapterManager$acquireRecordingFocusLocked$1(this, continuationImpl);
        }
        DefaultAiAdapterManager$acquireRecordingFocusLocked$1 defaultAiAdapterManager$acquireRecordingFocusLocked$2 = defaultAiAdapterManager$acquireRecordingFocusLocked$1;
        Object objC = defaultAiAdapterManager$acquireRecordingFocusLocked$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$acquireRecordingFocusLocked$2.label;
        boolean z10 = false;
        if (i10 == 0) {
            kotlin.f.b(objC);
            B0 b11 = d10 instanceof B0 ? (B0) d10 : null;
            if (b11 == null) {
                return Boolean.TRUE;
            }
            AiRecordingFocusPolicy aiRecordingFocusPolicy2 = b11.f26965a == 3 ? AiRecordingFocusPolicy.CALL_BEST_EFFORT_TRANSIENT_EXCLUSIVE : AiRecordingFocusPolicy.REQUIRED_TRANSIENT_EXCLUSIVE;
            AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.INFO;
            d dVar = aVar.f27114a;
            k("recording_focus_request", aiDiagnosticLevel, uVar, dVar.a(), b11.f26965a, aiRecordingFocusPolicy2, null);
            hVar = this;
            String str = uVar.f27164a;
            String strA = dVar.a();
            int i11 = b11.f26965a;
            f fVar = new f(uVar, aVar, b11, aiRecordingFocusPolicy2, 0);
            aVar2 = aVar;
            try {
                objM708constructorimpl = Result.m708constructorimpl(hVar.f27123b.y(new C(str, strA, i11, aiRecordingFocusPolicy2, fVar)));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                String message = thM711exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Unable to request recording audio focus";
                }
                objM708constructorimpl = new E(new C1456m(message));
            }
            G g3 = (G) objM708constructorimpl;
            if (g3 instanceof F) {
                com.ugreen.aiaudio.platform.android.t tVar = (com.ugreen.aiaudio.platform.android.t) ((F) g3).f26982a;
                String strA2 = dVar.a();
                int i12 = b11.f26965a;
                defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$0 = uVar;
                defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$1 = aVar2;
                defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$2 = b11;
                defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$3 = aiRecordingFocusPolicy2;
                defaultAiAdapterManager$acquireRecordingFocusLocked$2.label = 1;
                objC = uVar.c(tVar, strA2, i12, aiRecordingFocusPolicy2, defaultAiAdapterManager$acquireRecordingFocusLocked$2);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                uVar2 = uVar;
                aiRecordingFocusPolicy = aiRecordingFocusPolicy2;
                b10 = b11;
            } else {
                if (!(g3 instanceof E)) {
                    throw new NoWhenBranchMatchedException();
                }
                AiRecordingFocusPolicy aiRecordingFocusPolicy3 = AiRecordingFocusPolicy.REQUIRED_TRANSIENT_EXCLUSIVE;
                E e10 = (E) g3;
                k("recording_focus_denied", aiRecordingFocusPolicy2 == aiRecordingFocusPolicy3 ? AiDiagnosticLevel.ERROR : AiDiagnosticLevel.WARN, uVar, dVar.a(), b11.f26965a, aiRecordingFocusPolicy2, e10.f26980a);
                if (aiRecordingFocusPolicy2 == aiRecordingFocusPolicy3) {
                    uVar.l(e10.f26980a);
                } else {
                    z10 = true;
                }
            }
            return Boolean.valueOf(z10);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        aiRecordingFocusPolicy = (AiRecordingFocusPolicy) defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$3;
        b10 = (B0) defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$2;
        a aVar3 = (a) defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$1;
        u uVar3 = (u) defaultAiAdapterManager$acquireRecordingFocusLocked$2.L$0;
        kotlin.f.b(objC);
        hVar = this;
        aVar2 = aVar3;
        uVar2 = uVar3;
        G g10 = (G) objC;
        if (g10 instanceof F) {
            hVar.k("recording_focus_granted", AiDiagnosticLevel.INFO, uVar2, aVar2.f27114a.a(), b10.f26965a, aiRecordingFocusPolicy, null);
            z10 = true;
        } else {
            if (!(g10 instanceof E)) {
                throw new NoWhenBranchMatchedException();
            }
            uVar2.l(((E) g10).f26980a);
        }
        return Boolean.valueOf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(u uVar, ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$cleanupSynchronousTerminalLocked$1 defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1;
        if (continuationImpl instanceof DefaultAiAdapterManager$cleanupSynchronousTerminalLocked$1) {
            defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1 = (DefaultAiAdapterManager$cleanupSynchronousTerminalLocked$1) continuationImpl;
            int i3 = defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1 = new DefaultAiAdapterManager$cleanupSynchronousTerminalLocked$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1 = new DefaultAiAdapterManager$cleanupSynchronousTerminalLocked$1(this, continuationImpl);
        }
        Object obj = defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (uVar.k.get()) {
                defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.L$0 = uVar;
                defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.label = 1;
                if (uVar.b(defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1) != obj2) {
                }
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        uVar = (u) defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.L$0;
        kotlin.f.b(obj);
        TransientReleaseReason transientReleaseReason = TransientReleaseReason.SYNCHRONOUS_TERMINAL;
        defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.L$0 = null;
        defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1.label = 2;
        return p(uVar, transientReleaseReason, defaultAiAdapterManager$cleanupSynchronousTerminalLocked$1) == obj2 ? obj2 : mVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(x xVar, u uVar, ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$createTransientAdapterLocked$1 defaultAiAdapterManager$createTransientAdapterLocked$1;
        x xVar2;
        u uVar2;
        d dVar;
        x xVar3;
        G g3;
        u uVar3;
        TransientReleaseReason transientReleaseReason;
        u uVar4;
        if (continuationImpl instanceof DefaultAiAdapterManager$createTransientAdapterLocked$1) {
            defaultAiAdapterManager$createTransientAdapterLocked$1 = (DefaultAiAdapterManager$createTransientAdapterLocked$1) continuationImpl;
            int i3 = defaultAiAdapterManager$createTransientAdapterLocked$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$createTransientAdapterLocked$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$createTransientAdapterLocked$1 = new DefaultAiAdapterManager$createTransientAdapterLocked$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$createTransientAdapterLocked$1 = new DefaultAiAdapterManager$createTransientAdapterLocked$1(this, continuationImpl);
        }
        Object obj = defaultAiAdapterManager$createTransientAdapterLocked$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$createTransientAdapterLocked$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            j(xVar, AdapterSource.TRANSIENT, uVar);
            TransientReleaseReason transientReleaseReason2 = TransientReleaseReason.REPLACED;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$0 = xVar;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$1 = uVar;
            defaultAiAdapterManager$createTransientAdapterLocked$1.label = 1;
            if (p(null, transientReleaseReason2, defaultAiAdapterManager$createTransientAdapterLocked$1) != obj2) {
                xVar2 = xVar;
                uVar2 = uVar;
            }
            return obj2;
        }
        if (i10 == 1) {
            u uVar5 = (u) defaultAiAdapterManager$createTransientAdapterLocked$1.L$1;
            x xVar4 = (x) defaultAiAdapterManager$createTransientAdapterLocked$1.L$0;
            kotlin.f.b(obj);
            uVar2 = uVar5;
            xVar2 = xVar4;
        } else if (i10 == 2) {
            d dVar2 = (d) defaultAiAdapterManager$createTransientAdapterLocked$1.L$2;
            uVar2 = (u) defaultAiAdapterManager$createTransientAdapterLocked$1.L$1;
            xVar3 = (x) defaultAiAdapterManager$createTransientAdapterLocked$1.L$0;
            kotlin.f.b(obj);
            dVar = dVar2;
            g3 = (G) obj;
            if (g3 instanceof F) {
                u uVar6 = uVar2;
                AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.INFO;
                String str = xVar3.f27196b.f27044a;
                String diagnosticName = xVar3.f27195a.getDiagnosticName();
                AdapterSource adapterSource = AdapterSource.TRANSIENT;
                i(this, "transient_adapter_initialized", aiDiagnosticLevel, str, diagnosticName, uVar6, null, D0.c.k("adapterSource=", adapterSource.getLogValue()), 32);
                return new a(dVar, adapterSource);
            }
            uVar3 = uVar2;
            if (g3 instanceof E) {
                throw new NoWhenBranchMatchedException();
            }
            transientReleaseReason = TransientReleaseReason.INITIALIZE_FAILURE;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$0 = uVar3;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$1 = g3;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$2 = null;
            defaultAiAdapterManager$createTransientAdapterLocked$1.label = 3;
            if (p(uVar3, transientReleaseReason, defaultAiAdapterManager$createTransientAdapterLocked$1) == obj2) {
                return obj2;
            }
            uVar4 = uVar3;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g3 = (G) defaultAiAdapterManager$createTransientAdapterLocked$1.L$1;
            uVar4 = (u) defaultAiAdapterManager$createTransientAdapterLocked$1.L$0;
            kotlin.f.b(obj);
        }
        uVar4.l(((E) g3).f26980a);
        return null;
        d dVarCreate = xVar2.c.create();
        s sVar = new s();
        dVarCreate.b(sVar);
        this.f27130l = new z(uVar2, dVarCreate, sVar, xVar2.f27195a);
        C1434b c1434b = xVar2.f27196b;
        defaultAiAdapterManager$createTransientAdapterLocked$1.L$0 = xVar2;
        defaultAiAdapterManager$createTransientAdapterLocked$1.L$1 = uVar2;
        defaultAiAdapterManager$createTransientAdapterLocked$1.L$2 = dVarCreate;
        defaultAiAdapterManager$createTransientAdapterLocked$1.label = 2;
        Object objD = dVarCreate.d(c1434b, defaultAiAdapterManager$createTransientAdapterLocked$1);
        if (objD != obj2) {
            dVar = dVarCreate;
            obj = objD;
            xVar3 = xVar2;
            g3 = (G) obj;
            if (g3 instanceof F) {
                u uVar7 = uVar2;
                AiDiagnosticLevel aiDiagnosticLevel2 = AiDiagnosticLevel.INFO;
                String str2 = xVar3.f27196b.f27044a;
                String diagnosticName2 = xVar3.f27195a.getDiagnosticName();
                AdapterSource adapterSource2 = AdapterSource.TRANSIENT;
                i(this, "transient_adapter_initialized", aiDiagnosticLevel2, str2, diagnosticName2, uVar7, null, D0.c.k("adapterSource=", adapterSource2.getLogValue()), 32);
                return new a(dVar, adapterSource2);
            }
            uVar3 = uVar2;
            if (g3 instanceof E) {
                throw new NoWhenBranchMatchedException();
            }
            transientReleaseReason = TransientReleaseReason.INITIALIZE_FAILURE;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$0 = uVar3;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$1 = g3;
            defaultAiAdapterManager$createTransientAdapterLocked$1.L$2 = null;
            defaultAiAdapterManager$createTransientAdapterLocked$1.label = 3;
            if (p(uVar3, transientReleaseReason, defaultAiAdapterManager$createTransientAdapterLocked$1) == obj2) {
                return obj2;
            }
            uVar4 = uVar3;
            uVar4.l(((E) g3).f26980a);
            return null;
        }
        return obj2;
    }

    public final void e(u uVar, AiCapability aiCapability, com.ugreen.aiaudio.contract.r rVar) {
        i(this, "AI_CONFIG_REJECTED", AiDiagnosticLevel.ERROR, null, aiCapability.getDiagnosticName(), uVar, rVar, null, 68);
        uVar.l(rVar);
    }

    public final b f(String aiType) {
        b bVar;
        C0171f c0171f = this.f27122a;
        synchronized (c0171f) {
            kotlin.jvm.internal.h.g(aiType, "aiType");
            bVar = (b) ((LinkedHashMap) c0171f.c).get(new N(aiType));
        }
        return bVar;
    }

    public final void h(String str, AiDiagnosticLevel aiDiagnosticLevel, String str2, String str3, u uVar, InterfaceC1473v interfaceC1473v, String str4) {
        String str5 = uVar != null ? uVar.f27164a : null;
        String simpleName = interfaceC1473v != null ? interfaceC1473v.getClass().getSimpleName() : null;
        C1471u c1471u = interfaceC1473v instanceof C1471u ? (C1471u) interfaceC1473v : null;
        this.f27126f.a(new C1454l(str, aiDiagnosticLevel, str2, str3, str5, simpleName, c1471u != null ? c1471u.f27098a : null, str4));
    }

    public final void j(x xVar, AdapterSource adapterSource, u uVar) {
        AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.INFO;
        String str = xVar.f27196b.f27044a;
        String diagnosticName = xVar.f27195a.getDiagnosticName();
        String str2 = xVar.f27196b.f27044a;
        String str3 = xVar.f27197d;
        if (str3 == null) {
            str3 = "none";
        }
        boolean z10 = xVar.f27198e == AiVendorRuntimeExclusivity.EXCLUSIVE;
        String logValue = adapterSource.getLogValue();
        StringBuilder sbO = androidx.media3.common.d.o("target=", str2, ",current=", str3, ",exclusive=");
        sbO.append(z10);
        sbO.append(",adapterSource=");
        sbO.append(logValue);
        i(this, "runtime_exclusivity_decision", aiDiagnosticLevel, str, diagnosticName, uVar, null, sbO.toString(), 32);
    }

    public final void k(String str, AiDiagnosticLevel aiDiagnosticLevel, u uVar, String str2, int i3, AiRecordingFocusPolicy aiRecordingFocusPolicy, InterfaceC1473v interfaceC1473v) {
        h(str, aiDiagnosticLevel, str2, AiCapability.RECORDING.getDiagnosticName(), uVar, interfaceC1473v, androidx.media3.common.d.d(i3, "recordingType=", ",policy=", aiRecordingFocusPolicy.getDiagnosticName()));
    }

    public final void l(String str, AiDiagnosticLevel aiDiagnosticLevel, u uVar, String str2, B0 b10, AiRecordingKeepAliveType aiRecordingKeepAliveType, InterfaceC1473v interfaceC1473v) {
        String strName;
        String diagnosticName = AiCapability.RECORDING.getDiagnosticName();
        int i3 = b10.f26965a;
        AiAudioSource aiAudioSource = b10.f26966b;
        if (aiRecordingKeepAliveType == null || (strName = aiRecordingKeepAliveType.name()) == null) {
            strName = "unresolved";
        }
        h(str, aiDiagnosticLevel, str2, diagnosticName, uVar, interfaceC1473v, "recordingType=" + i3 + ",source=" + aiAudioSource + ",keepAliveType=" + strName);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[Catch: all -> 0x00e8, TryCatch #2 {all -> 0x00e8, blocks: (B:49:0x00d6, B:51:0x00e0, B:54:0x00ea), top: B:71:0x00d6, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #2 {all -> 0x00e8, blocks: (B:49:0x00d6, B:51:0x00e0, B:54:0x00ea), top: B:71:0x00d6, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0063: MOVE (r2 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:100), block:B:25:0x0063 */
    public final Object n(ContinuationImpl continuationImpl) throws Throwable {
        DefaultAiAdapterManager$release$1 defaultAiAdapterManager$release$1;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        kotlinx.coroutines.sync.a aVar3;
        kotlinx.coroutines.sync.a aVar4;
        Object f10;
        G g3;
        Object objP;
        G g10;
        G g11;
        D1.e eVar;
        F fC;
        Object objO;
        G g12;
        G g13;
        if (continuationImpl instanceof DefaultAiAdapterManager$release$1) {
            defaultAiAdapterManager$release$1 = (DefaultAiAdapterManager$release$1) continuationImpl;
            int i3 = defaultAiAdapterManager$release$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$release$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$release$1 = new DefaultAiAdapterManager$release$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$release$1 = new DefaultAiAdapterManager$release$1(this, continuationImpl);
        }
        Object objU = defaultAiAdapterManager$release$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$release$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objU);
                kotlinx.coroutines.sync.d dVar = this.f27127g;
                defaultAiAdapterManager$release$1.L$0 = dVar;
                defaultAiAdapterManager$release$1.label = 1;
                if (dVar.c(defaultAiAdapterManager$release$1) != obj) {
                    aVar3 = dVar;
                }
                return obj;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    aVar4 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$release$1.L$0;
                    try {
                        kotlin.f.b(objU);
                        g3 = (G) objU;
                        TransientReleaseReason transientReleaseReason = TransientReleaseReason.MANAGER_RELEASE;
                        defaultAiAdapterManager$release$1.L$0 = aVar4;
                        defaultAiAdapterManager$release$1.L$1 = g3;
                        defaultAiAdapterManager$release$1.label = 3;
                        objP = p(null, transientReleaseReason, defaultAiAdapterManager$release$1);
                        if (objP == obj) {
                            g10 = g3;
                            objU = objP;
                            g11 = (G) objU;
                            eVar = this.c;
                            synchronized (eVar.f802d) {
                                if (((AtomicBoolean) eVar.f803e).compareAndSet(false, true)) {
                                    ((ConcurrentHashMap) eVar.c).clear();
                                    fC = ((com.ugreen.aiaudio.platform.android.h) eVar.f801b).c();
                                } else {
                                    fC = new F(kotlin.m.f33901a);
                                }
                                defaultAiAdapterManager$release$1.L$0 = aVar4;
                                defaultAiAdapterManager$release$1.L$1 = g10;
                                defaultAiAdapterManager$release$1.L$2 = g11;
                                defaultAiAdapterManager$release$1.L$3 = fC;
                                defaultAiAdapterManager$release$1.label = 4;
                                objO = o(defaultAiAdapterManager$release$1);
                                if (objO != obj) {
                                    kotlinx.coroutines.sync.a aVar5 = aVar4;
                                    g12 = g11;
                                    objU = objO;
                                    aVar2 = aVar5;
                                    g13 = fC;
                                    this.j = null;
                                    D.i(this.f27125e, null);
                                    f10 = g(g10, g12, g13, (G) objU);
                                    aVar3 = aVar2;
                                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                                    return f10;
                                }
                            }
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        aVar2 = aVar4;
                        ((kotlinx.coroutines.sync.d) aVar2).e(null);
                        throw th;
                    }
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g13 = (G) defaultAiAdapterManager$release$1.L$3;
                    g12 = (G) defaultAiAdapterManager$release$1.L$2;
                    g10 = (G) defaultAiAdapterManager$release$1.L$1;
                    aVar2 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$release$1.L$0;
                    try {
                        kotlin.f.b(objU);
                        this.j = null;
                        D.i(this.f27125e, null);
                        f10 = g(g10, g12, g13, (G) objU);
                        aVar3 = aVar2;
                        ((kotlinx.coroutines.sync.d) aVar3).e(null);
                        return f10;
                    } catch (Throwable th2) {
                        th = th2;
                        ((kotlinx.coroutines.sync.d) aVar2).e(null);
                        throw th;
                    }
                }
                G g14 = (G) defaultAiAdapterManager$release$1.L$1;
                kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$release$1.L$0;
                kotlin.f.b(objU);
                g10 = g14;
                aVar4 = aVar6;
                g11 = (G) objU;
                eVar = this.c;
                synchronized (eVar.f802d) {
                    try {
                        if (((AtomicBoolean) eVar.f803e).compareAndSet(false, true)) {
                            fC = new F(kotlin.m.f33901a);
                        } else {
                            ((ConcurrentHashMap) eVar.c).clear();
                            fC = ((com.ugreen.aiaudio.platform.android.h) eVar.f801b).c();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                defaultAiAdapterManager$release$1.L$0 = aVar4;
                defaultAiAdapterManager$release$1.L$1 = g10;
                defaultAiAdapterManager$release$1.L$2 = g11;
                defaultAiAdapterManager$release$1.L$3 = fC;
                defaultAiAdapterManager$release$1.label = 4;
                objO = o(defaultAiAdapterManager$release$1);
                if (objO != obj) {
                    kotlinx.coroutines.sync.a aVar7 = aVar4;
                    g12 = g11;
                    objU = objO;
                    aVar2 = aVar7;
                    g13 = fC;
                    this.j = null;
                    D.i(this.f27125e, null);
                    f10 = g(g10, g12, g13, (G) objU);
                    aVar3 = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return f10;
                }
                return obj;
            }
            kotlinx.coroutines.sync.a aVar8 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$release$1.L$0;
            kotlin.f.b(objU);
            aVar3 = aVar8;
            if (!this.f27131m) {
                this.f27131m = true;
                OperationCloseReason operationCloseReason = OperationCloseReason.MANAGER_RELEASE;
                TransientReleaseReason transientReleaseReason2 = TransientReleaseReason.MANAGER_RELEASE;
                defaultAiAdapterManager$release$1.L$0 = aVar3;
                defaultAiAdapterManager$release$1.label = 2;
                objU = u(operationCloseReason, transientReleaseReason2, defaultAiAdapterManager$release$1);
                if (objU != obj) {
                    aVar4 = aVar3;
                    g3 = (G) objU;
                    TransientReleaseReason transientReleaseReason3 = TransientReleaseReason.MANAGER_RELEASE;
                    defaultAiAdapterManager$release$1.L$0 = aVar4;
                    defaultAiAdapterManager$release$1.L$1 = g3;
                    defaultAiAdapterManager$release$1.label = 3;
                    objP = p(null, transientReleaseReason3, defaultAiAdapterManager$release$1);
                    if (objP == obj) {
                        g10 = g3;
                        objU = objP;
                        g11 = (G) objU;
                        eVar = this.c;
                        synchronized (eVar.f802d) {
                            if (((AtomicBoolean) eVar.f803e).compareAndSet(false, true)) {
                                fC = new F(kotlin.m.f33901a);
                            } else {
                                ((ConcurrentHashMap) eVar.c).clear();
                                fC = ((com.ugreen.aiaudio.platform.android.h) eVar.f801b).c();
                            }
                            defaultAiAdapterManager$release$1.L$0 = aVar4;
                            defaultAiAdapterManager$release$1.L$1 = g10;
                            defaultAiAdapterManager$release$1.L$2 = g11;
                            defaultAiAdapterManager$release$1.L$3 = fC;
                            defaultAiAdapterManager$release$1.label = 4;
                            objO = o(defaultAiAdapterManager$release$1);
                            if (objO != obj) {
                                kotlinx.coroutines.sync.a aVar9 = aVar4;
                                g12 = g11;
                                objU = objO;
                                aVar2 = aVar9;
                                g13 = fC;
                                this.j = null;
                                D.i(this.f27125e, null);
                                f10 = g(g10, g12, g13, (G) objU);
                                aVar3 = aVar2;
                            }
                        }
                    }
                }
                return obj;
            }
            i(this, "AI_IDEMPOTENT_REPEAT", AiDiagnosticLevel.INFO, null, null, null, null, "manager.release", 60);
            f10 = new F(kotlin.m.f33901a);
            ((kotlinx.coroutines.sync.d) aVar3).e(null);
            return f10;
        } catch (Throwable th4) {
            th = th4;
            aVar2 = aVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064 A[PHI: r2
  0x0064: PHI (r2v4 java.lang.Object) = (r2v1 java.lang.Object), (r2v5 java.lang.Object) binds: [B:17:0x004c, B:22:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[PHI: r9
  0x0085: PHI (r9v12 com.ugreen.aiaudio.contract.G) = (r9v5 com.ugreen.aiaudio.contract.G), (r9v16 com.ugreen.aiaudio.contract.G) binds: [B:24:0x0069, B:31:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r9 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$1
            if (r0 == 0) goto L13
            r0 = r9
            com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$1 r0 = (com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$1 r0 = new com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.m r3 = kotlin.m.f33901a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r0 = r0.L$0
            com.ugreen.aiaudio.contract.G r0 = (com.ugreen.aiaudio.contract.G) r0
            kotlin.f.b(r9)
            goto L80
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            java.lang.Object r2 = r0.L$0
            com.ugreen.aiaudio.contract.p0 r2 = (com.ugreen.aiaudio.contract.InterfaceC1463p0) r2
            kotlin.f.b(r9)
            goto L60
        L40:
            kotlin.f.b(r9)
            com.ugreen.aiaudio.core.d r9 = r8.f27128h
            com.ugreen.aiaudio.core.s r2 = r8.f27129i
            r6 = 0
            r8.f27128h = r6
            r8.f27129i = r6
            if (r9 == 0) goto L64
            com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$adapterResult$1$1 r6 = new com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$adapterResult$1$1
            r6.<init>(r9)
            r0.L$0 = r2
            r0.label = r5
            java.lang.String r9 = "activeAdapterRelease"
            java.lang.Object r9 = r8.r(r9, r6, r0)
            if (r9 != r1) goto L60
            goto L7c
        L60:
            com.ugreen.aiaudio.contract.G r9 = (com.ugreen.aiaudio.contract.G) r9
            if (r9 != 0) goto L69
        L64:
            com.ugreen.aiaudio.contract.F r9 = new com.ugreen.aiaudio.contract.F
            r9.<init>(r3)
        L69:
            if (r2 == 0) goto L85
            com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$runtimeResult$1$1 r6 = new com.ugreen.aiaudio.core.DefaultAiAdapterManager$releaseActiveAdapterLocked$runtimeResult$1$1
            r6.<init>(r2)
            r0.L$0 = r9
            r0.label = r4
            java.lang.String r2 = "activeRuntimeRelease"
            java.lang.Object r0 = r8.r(r2, r6, r0)
            if (r0 != r1) goto L7d
        L7c:
            return r1
        L7d:
            r7 = r0
            r0 = r9
            r9 = r7
        L80:
            com.ugreen.aiaudio.contract.G r9 = (com.ugreen.aiaudio.contract.G) r9
            if (r9 != 0) goto L8d
            r9 = r0
        L85:
            com.ugreen.aiaudio.contract.F r0 = new com.ugreen.aiaudio.contract.F
            r0.<init>(r3)
            r7 = r0
            r0 = r9
            r9 = r7
        L8d:
            com.ugreen.aiaudio.contract.G[] r1 = new com.ugreen.aiaudio.contract.G[r4]
            r2 = 0
            r1[r2] = r0
            r1[r5] = r9
            com.ugreen.aiaudio.contract.G r9 = g(r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.h.o(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(u uVar, TransientReleaseReason transientReleaseReason, ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$releaseTransientAdapterLocked$1 defaultAiAdapterManager$releaseTransientAdapterLocked$1;
        z zVar;
        TransientReleaseReason transientReleaseReason2;
        z zVar2;
        G g3;
        TransientReleaseReason transientReleaseReason3;
        G g10;
        AiDiagnosticLevel aiDiagnosticLevel;
        E e10;
        if (continuationImpl instanceof DefaultAiAdapterManager$releaseTransientAdapterLocked$1) {
            defaultAiAdapterManager$releaseTransientAdapterLocked$1 = (DefaultAiAdapterManager$releaseTransientAdapterLocked$1) continuationImpl;
            int i3 = defaultAiAdapterManager$releaseTransientAdapterLocked$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$releaseTransientAdapterLocked$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$releaseTransientAdapterLocked$1 = new DefaultAiAdapterManager$releaseTransientAdapterLocked$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$releaseTransientAdapterLocked$1 = new DefaultAiAdapterManager$releaseTransientAdapterLocked$1(this, continuationImpl);
        }
        Object obj = defaultAiAdapterManager$releaseTransientAdapterLocked$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$releaseTransientAdapterLocked$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            z zVar3 = this.f27130l;
            kotlin.m mVar = kotlin.m.f33901a;
            if (zVar3 == null) {
                return new F(mVar);
            }
            if (uVar != null && zVar3.f27201a != uVar) {
                return new F(mVar);
            }
            this.f27130l = null;
            Function1 defaultAiAdapterManager$releaseTransientAdapterLocked$adapterResult$1 = new DefaultAiAdapterManager$releaseTransientAdapterLocked$adapterResult$1(zVar3.f27202b);
            defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$0 = transientReleaseReason;
            defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$1 = zVar3;
            defaultAiAdapterManager$releaseTransientAdapterLocked$1.label = 1;
            Object objR = r("transientAdapterRelease", defaultAiAdapterManager$releaseTransientAdapterLocked$adapterResult$1, defaultAiAdapterManager$releaseTransientAdapterLocked$1);
            if (objR != obj2) {
                obj = objR;
                zVar = zVar3;
                transientReleaseReason2 = transientReleaseReason;
            }
            return obj2;
        }
        if (i10 == 1) {
            zVar = (z) defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$1;
            transientReleaseReason2 = (TransientReleaseReason) defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$0;
            kotlin.f.b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g3 = (G) defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$2;
            zVar2 = (z) defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$1;
            transientReleaseReason3 = (TransientReleaseReason) defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$0;
            kotlin.f.b(obj);
        }
        g10 = g(g3, (G) obj);
        if (g10 instanceof F) {
            aiDiagnosticLevel = AiDiagnosticLevel.INFO;
        } else {
            aiDiagnosticLevel = AiDiagnosticLevel.ERROR;
        }
        AiDiagnosticLevel aiDiagnosticLevel2 = aiDiagnosticLevel;
        String strA = zVar2.f27202b.a();
        String diagnosticName = zVar2.f27203d.getDiagnosticName();
        u uVar2 = zVar2.f27201a;
        if (g10 instanceof E) {
            e10 = (E) g10;
        } else {
            e10 = null;
        }
        h("transient_adapter_released", aiDiagnosticLevel2, strA, diagnosticName, uVar2, e10 != null ? e10.f26980a : null, androidx.media3.common.d.h("adapterSource=", AdapterSource.TRANSIENT.getLogValue(), ",releaseReason=", transientReleaseReason3.getLogValue()));
        return g10;
        G g11 = (G) obj;
        Function1 defaultAiAdapterManager$releaseTransientAdapterLocked$runtimeResult$1 = new DefaultAiAdapterManager$releaseTransientAdapterLocked$runtimeResult$1(zVar.c);
        defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$0 = transientReleaseReason2;
        defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$1 = zVar;
        defaultAiAdapterManager$releaseTransientAdapterLocked$1.L$2 = g11;
        defaultAiAdapterManager$releaseTransientAdapterLocked$1.label = 2;
        Object objR2 = r("transientRuntimeRelease", defaultAiAdapterManager$releaseTransientAdapterLocked$runtimeResult$1, defaultAiAdapterManager$releaseTransientAdapterLocked$1);
        if (objR2 != obj2) {
            zVar2 = zVar;
            g3 = g11;
            obj = objR2;
            transientReleaseReason3 = transientReleaseReason2;
            g10 = g(g3, (G) obj);
            if (g10 instanceof F) {
                aiDiagnosticLevel = AiDiagnosticLevel.INFO;
            } else {
                aiDiagnosticLevel = AiDiagnosticLevel.ERROR;
            }
            AiDiagnosticLevel aiDiagnosticLevel3 = aiDiagnosticLevel;
            String strA2 = zVar2.f27202b.a();
            String diagnosticName2 = zVar2.f27203d.getDiagnosticName();
            u uVar3 = zVar2.f27201a;
            if (g10 instanceof E) {
                e10 = (E) g10;
            } else {
                e10 = null;
            }
            h("transient_adapter_released", aiDiagnosticLevel3, strA2, diagnosticName2, uVar3, e10 != null ? e10.f26980a : null, androidx.media3.common.d.h("adapterSource=", AdapterSource.TRANSIENT.getLogValue(), ",releaseReason=", transientReleaseReason3.getLogValue()));
            return g10;
        }
        return obj2;
    }

    public final x q(com.ugreen.aiaudio.contract.D d10, u uVar, AiCapability aiCapability) {
        C1434b c1434b;
        J0 j2 = d10 instanceof J0 ? (J0) d10 : null;
        String str = j2 != null ? j2.f26998f : null;
        if (str != null) {
            C1434b c1434b2 = this.j;
            if (c1434b2 == null) {
                c1434b2 = new C1434b(str, null, null);
            }
            c1434b = new C1434b(str, c1434b2.f27045b, c1434b2.c);
        } else {
            c1434b = this.j;
        }
        C1434b c1434b3 = c1434b;
        if (c1434b3 == null) {
            e(uVar, aiCapability, new com.ugreen.aiaudio.contract.r("AI audio is not configured"));
            return null;
        }
        String str2 = c1434b3.f27044a;
        b bVarF = f(str2);
        if (bVarF != null) {
            d dVar = this.f27128h;
            return new x(aiCapability, c1434b3, bVarF, dVar != null ? dVar.a() : null, bVarF.e(aiCapability));
        }
        C1460o c1460o = new C1460o(str2);
        i(this, "AI_ENGINE_NOT_PACKAGED", AiDiagnosticLevel.WARN, str2, aiCapability != null ? aiCapability.getDiagnosticName() : null, uVar, c1460o, null, 64);
        uVar.l(c1460o);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, Function1 function1, ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$safeCleanup$1 defaultAiAdapterManager$safeCleanup$1;
        if (continuationImpl instanceof DefaultAiAdapterManager$safeCleanup$1) {
            defaultAiAdapterManager$safeCleanup$1 = (DefaultAiAdapterManager$safeCleanup$1) continuationImpl;
            int i3 = defaultAiAdapterManager$safeCleanup$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$safeCleanup$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$safeCleanup$1 = new DefaultAiAdapterManager$safeCleanup$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$safeCleanup$1 = new DefaultAiAdapterManager$safeCleanup$1(this, continuationImpl);
        }
        Object objInvoke = defaultAiAdapterManager$safeCleanup$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$safeCleanup$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                defaultAiAdapterManager$safeCleanup$1.L$0 = str;
                defaultAiAdapterManager$safeCleanup$1.label = 1;
                objInvoke = function1.invoke(defaultAiAdapterManager$safeCleanup$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) defaultAiAdapterManager$safeCleanup$1.L$0;
                kotlin.f.b(objInvoke);
            }
            return (G) objInvoke;
        } catch (Throwable th) {
            return new E(new C1462p(androidx.media3.common.d.h("AI adapter ", str, " failed: ", th.getClass().getSimpleName())));
        }
    }

    public final Object s(x xVar, u uVar, Continuation continuation) {
        String str = xVar.f27197d;
        if (!(str == null ? false : str.equals(xVar.f27196b.f27044a))) {
            return xVar.f27198e == AiVendorRuntimeExclusivity.EXCLUSIVE ? v(xVar, uVar, (ContinuationImpl) continuation) : d(xVar, uVar, (ContinuationImpl) continuation);
        }
        AdapterSource adapterSource = AdapterSource.ACTIVE;
        j(xVar, adapterSource, uVar);
        d dVar = this.f27128h;
        if (dVar != null) {
            return new a(dVar, adapterSource);
        }
        e(uVar, xVar.f27195a, new com.ugreen.aiaudio.contract.r("AI audio adapter is unavailable"));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0274  */
    /* JADX WARN: Code duplicated, block: B:156:0x032b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0381  */
    /* JADX WARN: Code duplicated, block: B:179:0x0395 A[PHI: r0 r1
  0x0395: PHI (r0v117 com.ugreen.aiaudio.core.u) = (r0v112 com.ugreen.aiaudio.core.u), (r0v120 com.ugreen.aiaudio.core.u) binds: [B:177:0x0391, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0395: PHI (r1v34 com.ugreen.aiaudio.core.h) = (r1v28 com.ugreen.aiaudio.core.h), (r1v0 com.ugreen.aiaudio.core.h) binds: [B:177:0x0391, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:191:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03a1, code lost:
    
        if (r1.p(r0, r2, r10) == r11) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03d3, code lost:
    
        if (r1.p(r0, r2, r10) == r11) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0402, code lost:
    
        if (r1.p(r0, r2, r10) == r11) goto L205;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(com.ugreen.aiaudio.contract.D r19, com.ugreen.aiaudio.core.u r20, com.ugreen.aiaudio.core.x r21, com.ugreen.aiaudio.core.a r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.h.t(com.ugreen.aiaudio.contract.D, com.ugreen.aiaudio.core.u, com.ugreen.aiaudio.core.x, com.ugreen.aiaudio.core.a, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ee, code lost:
    
        if (r1 == r10) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(com.ugreen.aiaudio.contract.OperationCloseReason r20, com.ugreen.aiaudio.core.TransientReleaseReason r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.h.u(com.ugreen.aiaudio.contract.OperationCloseReason, com.ugreen.aiaudio.core.TransientReleaseReason, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(x xVar, u uVar, ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$switchExclusiveAdapterLocked$1 defaultAiAdapterManager$switchExclusiveAdapterLocked$1;
        s sVar;
        u uVar2;
        d dVar;
        G g3;
        Function1 defaultAiAdapterManager$switchExclusiveAdapterLocked$2;
        s sVar2;
        G g10;
        Function1 defaultAiAdapterManager$switchExclusiveAdapterLocked$3;
        u uVar3;
        if (continuationImpl instanceof DefaultAiAdapterManager$switchExclusiveAdapterLocked$1) {
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1 = (DefaultAiAdapterManager$switchExclusiveAdapterLocked$1) continuationImpl;
            int i3 = defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1 = new DefaultAiAdapterManager$switchExclusiveAdapterLocked$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1 = new DefaultAiAdapterManager$switchExclusiveAdapterLocked$1(this, continuationImpl);
        }
        Object obj = defaultAiAdapterManager$switchExclusiveAdapterLocked$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            j(xVar, AdapterSource.ACTIVE, uVar);
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0 = xVar;
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1 = uVar;
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = 1;
            if (o(defaultAiAdapterManager$switchExclusiveAdapterLocked$1) != obj2) {
            }
            return obj2;
        }
        if (i10 == 1) {
            uVar = (u) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1;
            xVar = (x) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0;
            kotlin.f.b(obj);
        } else {
            if (i10 == 2) {
                sVar = (s) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2;
                dVar = (d) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1;
                uVar2 = (u) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0;
                kotlin.f.b(obj);
                g3 = (G) obj;
                if (g3 instanceof F) {
                    this.f27128h = dVar;
                    this.f27129i = sVar;
                    return new a(dVar, AdapterSource.ACTIVE);
                }
                if (g3 instanceof E) {
                    throw new NoWhenBranchMatchedException();
                }
                defaultAiAdapterManager$switchExclusiveAdapterLocked$2 = new DefaultAiAdapterManager$switchExclusiveAdapterLocked$2(dVar);
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0 = uVar2;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1 = sVar;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2 = g3;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = 3;
                if (r("candidateAdapterRelease", defaultAiAdapterManager$switchExclusiveAdapterLocked$2, defaultAiAdapterManager$switchExclusiveAdapterLocked$1) != obj2) {
                    sVar2 = sVar;
                    g10 = g3;
                    defaultAiAdapterManager$switchExclusiveAdapterLocked$3 = new DefaultAiAdapterManager$switchExclusiveAdapterLocked$3(sVar2);
                    defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0 = uVar2;
                    defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1 = g10;
                    defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2 = null;
                    defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = 4;
                    if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchExclusiveAdapterLocked$3, defaultAiAdapterManager$switchExclusiveAdapterLocked$1) != obj2) {
                        uVar3 = uVar2;
                    }
                }
                return obj2;
            }
            if (i10 == 3) {
                g10 = (G) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2;
                sVar2 = (s) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1;
                uVar2 = (u) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0;
                kotlin.f.b(obj);
                defaultAiAdapterManager$switchExclusiveAdapterLocked$3 = new DefaultAiAdapterManager$switchExclusiveAdapterLocked$3(sVar2);
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0 = uVar2;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1 = g10;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2 = null;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = 4;
                if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchExclusiveAdapterLocked$3, defaultAiAdapterManager$switchExclusiveAdapterLocked$1) != obj2) {
                    uVar3 = uVar2;
                }
                return obj2;
            }
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1;
            uVar3 = (u) defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0;
            kotlin.f.b(obj);
        }
        uVar3.l(((E) g10).f26980a);
        return null;
        d dVarCreate = xVar.c.create();
        s sVar3 = new s();
        dVarCreate.b(sVar3);
        C1434b c1434b = xVar.f27196b;
        defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0 = uVar;
        defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1 = dVarCreate;
        defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2 = sVar3;
        defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = 2;
        Object objD = dVarCreate.d(c1434b, defaultAiAdapterManager$switchExclusiveAdapterLocked$1);
        if (objD != obj2) {
            obj = objD;
            sVar = sVar3;
            uVar2 = uVar;
            dVar = dVarCreate;
            g3 = (G) obj;
            if (g3 instanceof F) {
                this.f27128h = dVar;
                this.f27129i = sVar;
                return new a(dVar, AdapterSource.ACTIVE);
            }
            if (g3 instanceof E) {
                throw new NoWhenBranchMatchedException();
            }
            defaultAiAdapterManager$switchExclusiveAdapterLocked$2 = new DefaultAiAdapterManager$switchExclusiveAdapterLocked$2(dVar);
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0 = uVar2;
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1 = sVar;
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2 = g3;
            defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = 3;
            if (r("candidateAdapterRelease", defaultAiAdapterManager$switchExclusiveAdapterLocked$2, defaultAiAdapterManager$switchExclusiveAdapterLocked$1) != obj2) {
                sVar2 = sVar;
                g10 = g3;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$3 = new DefaultAiAdapterManager$switchExclusiveAdapterLocked$3(sVar2);
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$0 = uVar2;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$1 = g10;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.L$2 = null;
                defaultAiAdapterManager$switchExclusiveAdapterLocked$1.label = 4;
                if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchExclusiveAdapterLocked$3, defaultAiAdapterManager$switchExclusiveAdapterLocked$1) != obj2) {
                    uVar3 = uVar2;
                    uVar3.l(((E) g10).f26980a);
                    return null;
                }
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0075 A[PHI: r4 r5
  0x0075: PHI (r4v14 kotlinx.coroutines.sync.a) = (r4v27 kotlinx.coroutines.sync.a), (r4v28 kotlinx.coroutines.sync.a) binds: [B:50:0x00f4, B:26:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x0075: PHI (r5v10 com.ugreen.aiaudio.contract.b) = (r5v7 com.ugreen.aiaudio.contract.b), (r5v14 com.ugreen.aiaudio.contract.b) binds: [B:50:0x00f4, B:26:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[Catch: all -> 0x00cf, TryCatch #5 {all -> 0x00cf, blocks: (B:52:0x00f8, B:54:0x0102, B:39:0x00ad, B:41:0x00b1, B:45:0x00d4), top: B:90:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #5 {all -> 0x00cf, blocks: (B:52:0x00f8, B:54:0x0102, B:39:0x00ad, B:41:0x00b1, B:45:0x00d4), top: B:90:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #5 {all -> 0x00cf, blocks: (B:52:0x00f8, B:54:0x0102, B:39:0x00ad, B:41:0x00b1, B:45:0x00d4), top: B:90:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:59:0x011f A[Catch: all -> 0x011d, TryCatch #4 {all -> 0x011d, blocks: (B:72:0x0173, B:63:0x0141, B:65:0x0147, B:66:0x0155, B:68:0x0159, B:79:0x0194, B:80:0x0199, B:56:0x0115, B:59:0x011f), top: B:85:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0147 A[Catch: all -> 0x011d, TryCatch #4 {all -> 0x011d, blocks: (B:72:0x0173, B:63:0x0141, B:65:0x0147, B:66:0x0155, B:68:0x0159, B:79:0x0194, B:80:0x0199, B:56:0x0115, B:59:0x011f), top: B:85:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0155 A[Catch: all -> 0x011d, TryCatch #4 {all -> 0x011d, blocks: (B:72:0x0173, B:63:0x0141, B:65:0x0147, B:66:0x0155, B:68:0x0159, B:79:0x0194, B:80:0x0199, B:56:0x0115, B:59:0x011f), top: B:85:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0159 A[Catch: all -> 0x011d, TryCatch #4 {all -> 0x011d, blocks: (B:72:0x0173, B:63:0x0141, B:65:0x0147, B:66:0x0155, B:68:0x0159, B:79:0x0194, B:80:0x0199, B:56:0x0115, B:59:0x011f), top: B:85:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0171  */
    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0194 A[Catch: all -> 0x011d, TRY_ENTER, TryCatch #4 {all -> 0x011d, blocks: (B:72:0x0173, B:63:0x0141, B:65:0x0147, B:66:0x0155, B:68:0x0159, B:79:0x0194, B:80:0x0199, B:56:0x0115, B:59:0x011f), top: B:85:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0051: MOVE (r2 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:82), block:B:21:0x0051 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.ugreen.aiaudio.core.h] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    public final Object w(C1434b c1434b, ContinuationImpl continuationImpl) throws Throwable {
        DefaultAiAdapterManager$switchTo$1 defaultAiAdapterManager$switchTo$1;
        ?? r3;
        Object obj;
        ?? r5;
        C1434b c1434b2;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        C1434b c1434b3;
        kotlinx.coroutines.sync.a aVar3;
        G e10;
        kotlinx.coroutines.sync.a aVar4;
        kotlinx.coroutines.sync.a aVar5;
        C1434b c1434b4;
        b bVarF;
        d dVarCreate;
        s sVar;
        Object objD;
        s sVar2;
        kotlinx.coroutines.sync.a aVar6;
        G g3;
        DefaultAiAdapterManager$switchTo$2$1 defaultAiAdapterManager$switchTo$2$1;
        s sVar3;
        kotlinx.coroutines.sync.a aVar7;
        DefaultAiAdapterManager$switchTo$2$2 defaultAiAdapterManager$switchTo$2$2;
        G g10;
        ?? r8;
        ?? r11;
        if (continuationImpl instanceof DefaultAiAdapterManager$switchTo$1) {
            defaultAiAdapterManager$switchTo$1 = (DefaultAiAdapterManager$switchTo$1) continuationImpl;
            int i3 = defaultAiAdapterManager$switchTo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$switchTo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$switchTo$1 = new DefaultAiAdapterManager$switchTo$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$switchTo$1 = new DefaultAiAdapterManager$switchTo$1(this, continuationImpl);
        }
        Object obj2 = defaultAiAdapterManager$switchTo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r10 = defaultAiAdapterManager$switchTo$1.label;
        Object obj3 = null;
        try {
            try {
                try {
                    switch (r10) {
                        case 0:
                            kotlin.f.b(obj2);
                            defaultAiAdapterManager$switchTo$1.L$0 = c1434b;
                            kotlinx.coroutines.sync.d dVar = this.f27127g;
                            defaultAiAdapterManager$switchTo$1.L$1 = dVar;
                            defaultAiAdapterManager$switchTo$1.label = 1;
                            if (dVar.c(defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                c1434b2 = c1434b;
                                aVar = dVar;
                                aVar2 = aVar;
                                try {
                                    if (!this.f27131m) {
                                        com.ugreen.aiaudio.contract.r rVar = new com.ugreen.aiaudio.contract.r("AI adapter manager is released");
                                        i(this, "AI_CONFIG_REJECTED", AiDiagnosticLevel.ERROR, c1434b2.f27044a, null, null, rVar, null, 88);
                                        e10 = new E(rVar);
                                        obj3 = null;
                                        r11 = aVar2;
                                    } else {
                                        defaultAiAdapterManager$switchTo$1.L$0 = c1434b2;
                                        defaultAiAdapterManager$switchTo$1.L$1 = aVar2;
                                        defaultAiAdapterManager$switchTo$1.label = 2;
                                        if (u(OperationCloseReason.REPLACED, TransientReleaseReason.REPLACED, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                            c1434b3 = c1434b2;
                                            aVar3 = aVar2;
                                            try {
                                                defaultAiAdapterManager$switchTo$1.L$0 = c1434b3;
                                                defaultAiAdapterManager$switchTo$1.L$1 = aVar3;
                                                defaultAiAdapterManager$switchTo$1.label = 3;
                                                aVar4 = aVar3;
                                                if (o(defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                    aVar5 = aVar4;
                                                    c1434b4 = c1434b3;
                                                    this.j = null;
                                                    bVarF = f(c1434b4.f27044a);
                                                    if (bVarF != null) {
                                                        String str = c1434b4.f27044a;
                                                        C1460o c1460o = new C1460o(str);
                                                        obj3 = null;
                                                        i(this, "AI_ENGINE_NOT_PACKAGED", AiDiagnosticLevel.WARN, str, null, null, c1460o, null, 64);
                                                        e10 = new E(c1460o);
                                                        r11 = aVar5;
                                                    } else {
                                                        dVarCreate = bVarF.create();
                                                        sVar = new s();
                                                        dVarCreate.b(sVar);
                                                        defaultAiAdapterManager$switchTo$1.L$0 = c1434b4;
                                                        defaultAiAdapterManager$switchTo$1.L$1 = aVar5;
                                                        defaultAiAdapterManager$switchTo$1.L$2 = dVarCreate;
                                                        defaultAiAdapterManager$switchTo$1.L$3 = sVar;
                                                        defaultAiAdapterManager$switchTo$1.label = 4;
                                                        objD = dVarCreate.d(c1434b4, defaultAiAdapterManager$switchTo$1);
                                                        if (objD == coroutineSingletons) {
                                                            sVar2 = sVar;
                                                            obj2 = objD;
                                                            aVar6 = aVar5;
                                                            g3 = (G) obj2;
                                                            if (!(g3 instanceof F)) {
                                                                this.f27128h = dVarCreate;
                                                                this.f27129i = sVar2;
                                                                this.j = c1434b4;
                                                                e10 = new F(kotlin.m.f33901a);
                                                                r11 = aVar6;
                                                            } else {
                                                                if (!(g3 instanceof E)) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                defaultAiAdapterManager$switchTo$2$1 = new DefaultAiAdapterManager$switchTo$2$1(dVarCreate);
                                                                defaultAiAdapterManager$switchTo$1.L$0 = aVar6;
                                                                defaultAiAdapterManager$switchTo$1.L$1 = sVar2;
                                                                defaultAiAdapterManager$switchTo$1.L$2 = g3;
                                                                defaultAiAdapterManager$switchTo$1.L$3 = obj3;
                                                                defaultAiAdapterManager$switchTo$1.label = 5;
                                                                if (r("candidateAdapterRelease", defaultAiAdapterManager$switchTo$2$1, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                                    sVar3 = sVar2;
                                                                    aVar7 = aVar6;
                                                                    defaultAiAdapterManager$switchTo$2$2 = new DefaultAiAdapterManager$switchTo$2$2(sVar3);
                                                                    defaultAiAdapterManager$switchTo$1.L$0 = aVar7;
                                                                    defaultAiAdapterManager$switchTo$1.L$1 = g3;
                                                                    defaultAiAdapterManager$switchTo$1.L$2 = obj3;
                                                                    defaultAiAdapterManager$switchTo$1.label = 6;
                                                                    if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchTo$2$2, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                                        g10 = g3;
                                                                        r8 = aVar7;
                                                                        r11 = r8;
                                                                        e10 = g10;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                r5 = aVar3;
                                                ((kotlinx.coroutines.sync.d) r5).e(null);
                                                throw th;
                                            }
                                        }
                                    }
                                    ((kotlinx.coroutines.sync.d) r11).e(obj3);
                                    return e10;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r5 = aVar2;
                                    ((kotlinx.coroutines.sync.d) r5).e(null);
                                    throw th;
                                }
                            }
                            return coroutineSingletons;
                        case 1:
                            kotlinx.coroutines.sync.a aVar8 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$switchTo$1.L$1;
                            C1434b c1434b5 = (C1434b) defaultAiAdapterManager$switchTo$1.L$0;
                            kotlin.f.b(obj2);
                            c1434b2 = c1434b5;
                            aVar = aVar8;
                            aVar2 = aVar;
                            if (!this.f27131m) {
                                defaultAiAdapterManager$switchTo$1.L$0 = c1434b2;
                                defaultAiAdapterManager$switchTo$1.L$1 = aVar2;
                                defaultAiAdapterManager$switchTo$1.label = 2;
                                if (u(OperationCloseReason.REPLACED, TransientReleaseReason.REPLACED, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                    c1434b3 = c1434b2;
                                    aVar3 = aVar2;
                                    defaultAiAdapterManager$switchTo$1.L$0 = c1434b3;
                                    defaultAiAdapterManager$switchTo$1.L$1 = aVar3;
                                    defaultAiAdapterManager$switchTo$1.label = 3;
                                    aVar4 = aVar3;
                                    if (o(defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                        aVar5 = aVar4;
                                        c1434b4 = c1434b3;
                                        this.j = null;
                                        bVarF = f(c1434b4.f27044a);
                                        if (bVarF != null) {
                                            String str2 = c1434b4.f27044a;
                                            C1460o c1460o2 = new C1460o(str2);
                                            obj3 = null;
                                            i(this, "AI_ENGINE_NOT_PACKAGED", AiDiagnosticLevel.WARN, str2, null, null, c1460o2, null, 64);
                                            e10 = new E(c1460o2);
                                            r11 = aVar5;
                                        } else {
                                            dVarCreate = bVarF.create();
                                            sVar = new s();
                                            dVarCreate.b(sVar);
                                            defaultAiAdapterManager$switchTo$1.L$0 = c1434b4;
                                            defaultAiAdapterManager$switchTo$1.L$1 = aVar5;
                                            defaultAiAdapterManager$switchTo$1.L$2 = dVarCreate;
                                            defaultAiAdapterManager$switchTo$1.L$3 = sVar;
                                            defaultAiAdapterManager$switchTo$1.label = 4;
                                            objD = dVarCreate.d(c1434b4, defaultAiAdapterManager$switchTo$1);
                                            if (objD == coroutineSingletons) {
                                                sVar2 = sVar;
                                                obj2 = objD;
                                                aVar6 = aVar5;
                                                g3 = (G) obj2;
                                                if (!(g3 instanceof F)) {
                                                    this.f27128h = dVarCreate;
                                                    this.f27129i = sVar2;
                                                    this.j = c1434b4;
                                                    e10 = new F(kotlin.m.f33901a);
                                                    r11 = aVar6;
                                                } else {
                                                    if (!(g3 instanceof E)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    defaultAiAdapterManager$switchTo$2$1 = new DefaultAiAdapterManager$switchTo$2$1(dVarCreate);
                                                    defaultAiAdapterManager$switchTo$1.L$0 = aVar6;
                                                    defaultAiAdapterManager$switchTo$1.L$1 = sVar2;
                                                    defaultAiAdapterManager$switchTo$1.L$2 = g3;
                                                    defaultAiAdapterManager$switchTo$1.L$3 = obj3;
                                                    defaultAiAdapterManager$switchTo$1.label = 5;
                                                    if (r("candidateAdapterRelease", defaultAiAdapterManager$switchTo$2$1, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                        sVar3 = sVar2;
                                                        aVar7 = aVar6;
                                                        defaultAiAdapterManager$switchTo$2$2 = new DefaultAiAdapterManager$switchTo$2$2(sVar3);
                                                        defaultAiAdapterManager$switchTo$1.L$0 = aVar7;
                                                        defaultAiAdapterManager$switchTo$1.L$1 = g3;
                                                        defaultAiAdapterManager$switchTo$1.L$2 = obj3;
                                                        defaultAiAdapterManager$switchTo$1.label = 6;
                                                        if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchTo$2$2, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                            g10 = g3;
                                                            r8 = aVar7;
                                                            r11 = r8;
                                                            e10 = g10;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return coroutineSingletons;
                            }
                            com.ugreen.aiaudio.contract.r rVar2 = new com.ugreen.aiaudio.contract.r("AI adapter manager is released");
                            i(this, "AI_CONFIG_REJECTED", AiDiagnosticLevel.ERROR, c1434b2.f27044a, null, null, rVar2, null, 88);
                            e10 = new E(rVar2);
                            obj3 = null;
                            r11 = aVar2;
                            ((kotlinx.coroutines.sync.d) r11).e(obj3);
                            return e10;
                        case 2:
                            kotlinx.coroutines.sync.a aVar9 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$switchTo$1.L$1;
                            c1434b3 = (C1434b) defaultAiAdapterManager$switchTo$1.L$0;
                            kotlin.f.b(obj2);
                            aVar3 = aVar9;
                            defaultAiAdapterManager$switchTo$1.L$0 = c1434b3;
                            defaultAiAdapterManager$switchTo$1.L$1 = aVar3;
                            defaultAiAdapterManager$switchTo$1.label = 3;
                            aVar4 = aVar3;
                            if (o(defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                aVar5 = aVar4;
                                c1434b4 = c1434b3;
                                this.j = null;
                                bVarF = f(c1434b4.f27044a);
                                if (bVarF != null) {
                                    String str3 = c1434b4.f27044a;
                                    C1460o c1460o3 = new C1460o(str3);
                                    obj3 = null;
                                    i(this, "AI_ENGINE_NOT_PACKAGED", AiDiagnosticLevel.WARN, str3, null, null, c1460o3, null, 64);
                                    e10 = new E(c1460o3);
                                    r11 = aVar5;
                                } else {
                                    dVarCreate = bVarF.create();
                                    sVar = new s();
                                    dVarCreate.b(sVar);
                                    defaultAiAdapterManager$switchTo$1.L$0 = c1434b4;
                                    defaultAiAdapterManager$switchTo$1.L$1 = aVar5;
                                    defaultAiAdapterManager$switchTo$1.L$2 = dVarCreate;
                                    defaultAiAdapterManager$switchTo$1.L$3 = sVar;
                                    defaultAiAdapterManager$switchTo$1.label = 4;
                                    objD = dVarCreate.d(c1434b4, defaultAiAdapterManager$switchTo$1);
                                    if (objD == coroutineSingletons) {
                                        sVar2 = sVar;
                                        obj2 = objD;
                                        aVar6 = aVar5;
                                        g3 = (G) obj2;
                                        if (!(g3 instanceof F)) {
                                            this.f27128h = dVarCreate;
                                            this.f27129i = sVar2;
                                            this.j = c1434b4;
                                            e10 = new F(kotlin.m.f33901a);
                                            r11 = aVar6;
                                        } else {
                                            if (!(g3 instanceof E)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            defaultAiAdapterManager$switchTo$2$1 = new DefaultAiAdapterManager$switchTo$2$1(dVarCreate);
                                            defaultAiAdapterManager$switchTo$1.L$0 = aVar6;
                                            defaultAiAdapterManager$switchTo$1.L$1 = sVar2;
                                            defaultAiAdapterManager$switchTo$1.L$2 = g3;
                                            defaultAiAdapterManager$switchTo$1.L$3 = obj3;
                                            defaultAiAdapterManager$switchTo$1.label = 5;
                                            if (r("candidateAdapterRelease", defaultAiAdapterManager$switchTo$2$1, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                sVar3 = sVar2;
                                                aVar7 = aVar6;
                                                defaultAiAdapterManager$switchTo$2$2 = new DefaultAiAdapterManager$switchTo$2$2(sVar3);
                                                defaultAiAdapterManager$switchTo$1.L$0 = aVar7;
                                                defaultAiAdapterManager$switchTo$1.L$1 = g3;
                                                defaultAiAdapterManager$switchTo$1.L$2 = obj3;
                                                defaultAiAdapterManager$switchTo$1.label = 6;
                                                if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchTo$2$2, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                    g10 = g3;
                                                    r8 = aVar7;
                                                    r11 = r8;
                                                    e10 = g10;
                                                }
                                            }
                                        }
                                    }
                                }
                                ((kotlinx.coroutines.sync.d) r11).e(obj3);
                                return e10;
                            }
                            return coroutineSingletons;
                        case 3:
                            kotlinx.coroutines.sync.a aVar10 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$switchTo$1.L$1;
                            c1434b3 = (C1434b) defaultAiAdapterManager$switchTo$1.L$0;
                            kotlin.f.b(obj2);
                            aVar4 = aVar10;
                            aVar5 = aVar4;
                            c1434b4 = c1434b3;
                            this.j = null;
                            bVarF = f(c1434b4.f27044a);
                            if (bVarF != null) {
                                dVarCreate = bVarF.create();
                                sVar = new s();
                                dVarCreate.b(sVar);
                                defaultAiAdapterManager$switchTo$1.L$0 = c1434b4;
                                defaultAiAdapterManager$switchTo$1.L$1 = aVar5;
                                defaultAiAdapterManager$switchTo$1.L$2 = dVarCreate;
                                defaultAiAdapterManager$switchTo$1.L$3 = sVar;
                                defaultAiAdapterManager$switchTo$1.label = 4;
                                objD = dVarCreate.d(c1434b4, defaultAiAdapterManager$switchTo$1);
                                if (objD == coroutineSingletons) {
                                    sVar2 = sVar;
                                    obj2 = objD;
                                    aVar6 = aVar5;
                                    g3 = (G) obj2;
                                    if (!(g3 instanceof F)) {
                                        this.f27128h = dVarCreate;
                                        this.f27129i = sVar2;
                                        this.j = c1434b4;
                                        e10 = new F(kotlin.m.f33901a);
                                        r11 = aVar6;
                                    } else {
                                        if (!(g3 instanceof E)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        defaultAiAdapterManager$switchTo$2$1 = new DefaultAiAdapterManager$switchTo$2$1(dVarCreate);
                                        defaultAiAdapterManager$switchTo$1.L$0 = aVar6;
                                        defaultAiAdapterManager$switchTo$1.L$1 = sVar2;
                                        defaultAiAdapterManager$switchTo$1.L$2 = g3;
                                        defaultAiAdapterManager$switchTo$1.L$3 = obj3;
                                        defaultAiAdapterManager$switchTo$1.label = 5;
                                        if (r("candidateAdapterRelease", defaultAiAdapterManager$switchTo$2$1, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                            sVar3 = sVar2;
                                            aVar7 = aVar6;
                                            defaultAiAdapterManager$switchTo$2$2 = new DefaultAiAdapterManager$switchTo$2$2(sVar3);
                                            defaultAiAdapterManager$switchTo$1.L$0 = aVar7;
                                            defaultAiAdapterManager$switchTo$1.L$1 = g3;
                                            defaultAiAdapterManager$switchTo$1.L$2 = obj3;
                                            defaultAiAdapterManager$switchTo$1.label = 6;
                                            if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchTo$2$2, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                                g10 = g3;
                                                r8 = aVar7;
                                                r11 = r8;
                                                e10 = g10;
                                            }
                                        }
                                    }
                                }
                                return coroutineSingletons;
                            }
                            String str4 = c1434b4.f27044a;
                            C1460o c1460o4 = new C1460o(str4);
                            obj3 = null;
                            i(this, "AI_ENGINE_NOT_PACKAGED", AiDiagnosticLevel.WARN, str4, null, null, c1460o4, null, 64);
                            e10 = new E(c1460o4);
                            r11 = aVar5;
                            ((kotlinx.coroutines.sync.d) r11).e(obj3);
                            return e10;
                        case 4:
                            sVar2 = (s) defaultAiAdapterManager$switchTo$1.L$3;
                            dVarCreate = (d) defaultAiAdapterManager$switchTo$1.L$2;
                            kotlinx.coroutines.sync.a aVar11 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$switchTo$1.L$1;
                            c1434b4 = (C1434b) defaultAiAdapterManager$switchTo$1.L$0;
                            kotlin.f.b(obj2);
                            aVar6 = aVar11;
                            g3 = (G) obj2;
                            if (!(g3 instanceof F)) {
                                if (!(g3 instanceof E)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                defaultAiAdapterManager$switchTo$2$1 = new DefaultAiAdapterManager$switchTo$2$1(dVarCreate);
                                defaultAiAdapterManager$switchTo$1.L$0 = aVar6;
                                defaultAiAdapterManager$switchTo$1.L$1 = sVar2;
                                defaultAiAdapterManager$switchTo$1.L$2 = g3;
                                defaultAiAdapterManager$switchTo$1.L$3 = obj3;
                                defaultAiAdapterManager$switchTo$1.label = 5;
                                if (r("candidateAdapterRelease", defaultAiAdapterManager$switchTo$2$1, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                    sVar3 = sVar2;
                                    aVar7 = aVar6;
                                    defaultAiAdapterManager$switchTo$2$2 = new DefaultAiAdapterManager$switchTo$2$2(sVar3);
                                    defaultAiAdapterManager$switchTo$1.L$0 = aVar7;
                                    defaultAiAdapterManager$switchTo$1.L$1 = g3;
                                    defaultAiAdapterManager$switchTo$1.L$2 = obj3;
                                    defaultAiAdapterManager$switchTo$1.label = 6;
                                    if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchTo$2$2, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                        g10 = g3;
                                        r8 = aVar7;
                                        r11 = r8;
                                        e10 = g10;
                                    }
                                }
                                return coroutineSingletons;
                            }
                            this.f27128h = dVarCreate;
                            this.f27129i = sVar2;
                            this.j = c1434b4;
                            e10 = new F(kotlin.m.f33901a);
                            r11 = aVar6;
                            ((kotlinx.coroutines.sync.d) r11).e(obj3);
                            return e10;
                        case 5:
                            G g11 = (G) defaultAiAdapterManager$switchTo$1.L$2;
                            sVar3 = (s) defaultAiAdapterManager$switchTo$1.L$1;
                            kotlinx.coroutines.sync.a aVar12 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$switchTo$1.L$0;
                            kotlin.f.b(obj2);
                            g3 = g11;
                            aVar7 = aVar12;
                            obj3 = null;
                            defaultAiAdapterManager$switchTo$2$2 = new DefaultAiAdapterManager$switchTo$2$2(sVar3);
                            defaultAiAdapterManager$switchTo$1.L$0 = aVar7;
                            defaultAiAdapterManager$switchTo$1.L$1 = g3;
                            defaultAiAdapterManager$switchTo$1.L$2 = obj3;
                            defaultAiAdapterManager$switchTo$1.label = 6;
                            if (r("candidateRuntimeRelease", defaultAiAdapterManager$switchTo$2$2, defaultAiAdapterManager$switchTo$1) != coroutineSingletons) {
                                g10 = g3;
                                r8 = aVar7;
                                r11 = r8;
                                e10 = g10;
                                ((kotlinx.coroutines.sync.d) r11).e(obj3);
                                return e10;
                            }
                            return coroutineSingletons;
                        case 6:
                            g10 = (G) defaultAiAdapterManager$switchTo$1.L$1;
                            r3 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$switchTo$1.L$0;
                            try {
                                kotlin.f.b(obj2);
                                obj3 = null;
                                r8 = r3;
                                r11 = r8;
                                e10 = g10;
                                ((kotlinx.coroutines.sync.d) r11).e(obj3);
                                return e10;
                            } catch (Throwable th3) {
                                th = th3;
                                r5 = r3;
                                ((kotlinx.coroutines.sync.d) r5).e(null);
                                throw th;
                            }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r3 = obj;
                }
            } catch (Throwable th5) {
                th = th5;
                r3 = r10;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
