package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiOperationCommand;
import com.ugreen.aiaudio.contract.AiOperationState;
import com.ugreen.aiaudio.contract.AiRecordingFocusPolicy;
import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.C1462p;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.InterfaceC1475w;
import com.ugreen.aiaudio.contract.OperationCloseReason;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2072d;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public volatile String f27157A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile Integer f27158B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public volatile AiAudioSource f27159C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public volatile AiRecordingKeepAliveType f27160D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public g f27161E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Function2 f27162F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final p056e1.h f27163G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f27165b;
    public final B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.rnmodule.ear.ai.isolate.p f27167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K5.d f27168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U0 f27169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U0 f27170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f27171i;
    public final C2072d j;
    public final AtomicBoolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f27172l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f27173m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f27174n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f27175o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f27176p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f27177q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C2128q f27178r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicReference f27179s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicReference f27180t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile e f27181u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile com.ugreen.aiaudio.platform.android.t f27182v;
    public volatile String w;
    public volatile Integer x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile AiRecordingFocusPolicy f27183y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile D1.e f27184z;

    public u(String str, o oVar, B scope, String capability, com.ugreen.rnmodule.ear.ai.isolate.p diagnosticLogger, K5.d dVar) {
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(capability, "capability");
        kotlin.jvm.internal.h.g(diagnosticLogger, "diagnosticLogger");
        this.f27164a = str;
        this.f27165b = oVar;
        this.c = scope;
        this.f27166d = capability;
        this.f27167e = diagnosticLogger;
        this.f27168f = dVar;
        this.f27169g = AbstractC2086k.c(null);
        this.f27170h = AbstractC2086k.c(AiOperationState.CREATED);
        kotlinx.coroutines.channels.c cVarA = kotlinx.coroutines.channels.l.a(-2, 6, null);
        this.f27171i = cVarA;
        this.j = AbstractC2086k.q(cVarA);
        this.k = new AtomicBoolean(false);
        this.f27172l = new AtomicBoolean(false);
        this.f27173m = new AtomicBoolean(false);
        this.f27174n = new AtomicBoolean(false);
        this.f27175o = new Object();
        this.f27178r = D.b();
        this.f27179s = new AtomicReference();
        this.f27180t = new AtomicReference();
        this.f27163G = new p056e1.h(this, 22);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object a(u uVar, ContinuationImpl continuationImpl) {
        ManagedAiOperation$releaseRecordingFocusOnce$1 managedAiOperation$releaseRecordingFocusOnce$1;
        G e10;
        String diagnosticName;
        InterfaceC1473v interfaceC1473v;
        uVar.getClass();
        kotlin.m mVar = kotlin.m.f33901a;
        if (continuationImpl instanceof ManagedAiOperation$releaseRecordingFocusOnce$1) {
            managedAiOperation$releaseRecordingFocusOnce$1 = (ManagedAiOperation$releaseRecordingFocusOnce$1) continuationImpl;
            int i3 = managedAiOperation$releaseRecordingFocusOnce$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                managedAiOperation$releaseRecordingFocusOnce$1.label = i3 - Integer.MIN_VALUE;
            } else {
                managedAiOperation$releaseRecordingFocusOnce$1 = new ManagedAiOperation$releaseRecordingFocusOnce$1(uVar, continuationImpl);
            }
        } else {
            managedAiOperation$releaseRecordingFocusOnce$1 = new ManagedAiOperation$releaseRecordingFocusOnce$1(uVar, continuationImpl);
        }
        Object objA = managedAiOperation$releaseRecordingFocusOnce$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = managedAiOperation$releaseRecordingFocusOnce$1.label;
        String simpleName = null;
        try {
            if (i10 == 0) {
                kotlin.f.b(objA);
                com.ugreen.aiaudio.platform.android.t tVar = uVar.f27182v;
                if (tVar == null) {
                    return new F(mVar);
                }
                if (!uVar.f27173m.compareAndSet(false, true)) {
                    return new F(mVar);
                }
                uVar.f27182v = null;
                managedAiOperation$releaseRecordingFocusOnce$1.label = 1;
                objA = tVar.a();
                if (objA == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objA);
            }
            e10 = (G) objA;
        } catch (CancellationException e11) {
            throw e11;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Recording audio focus release failed";
            }
            e10 = new E(new C1456m(message));
        }
        AiRecordingFocusPolicy aiRecordingFocusPolicy = uVar.f27183y;
        com.ugreen.rnmodule.ear.ai.isolate.p pVar = uVar.f27167e;
        AiDiagnosticLevel aiDiagnosticLevel = e10 instanceof F ? AiDiagnosticLevel.INFO : AiDiagnosticLevel.ERROR;
        String str = uVar.w;
        String str2 = uVar.f27166d;
        String str3 = uVar.f27164a;
        E e12 = e10 instanceof E ? (E) e10 : null;
        if (e12 != null && (interfaceC1473v = e12.f26980a) != null) {
            simpleName = interfaceC1473v.getClass().getSimpleName();
        }
        String str4 = simpleName;
        Integer num = uVar.x;
        int iIntValue = num != null ? num.intValue() : -1;
        if (aiRecordingFocusPolicy == null || (diagnosticName = aiRecordingFocusPolicy.getDiagnosticName()) == null) {
            diagnosticName = "unknown";
        }
        pVar.a(new C1454l("recording_focus_released", aiDiagnosticLevel, str, str2, str3, str4, null, androidx.media3.common.d.d(iIntValue, "recordingType=", ",policy=", diagnosticName), 64));
        return e10;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0011  */
    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[RETURN] */
    public static G n(G... gArr) {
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

    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        Object objA = this.f27178r.A(continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r6.a() == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(com.ugreen.aiaudio.platform.android.t r6, java.lang.String r7, int r8, com.ugreen.aiaudio.contract.AiRecordingFocusPolicy r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.ugreen.aiaudio.core.ManagedAiOperation$bindRecordingFocusLease$1
            if (r0 == 0) goto L13
            r0 = r10
            com.ugreen.aiaudio.core.ManagedAiOperation$bindRecordingFocusLease$1 r0 = (com.ugreen.aiaudio.core.ManagedAiOperation$bindRecordingFocusLease$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.aiaudio.core.ManagedAiOperation$bindRecordingFocusLease$1 r0 = new com.ugreen.aiaudio.core.ManagedAiOperation$bindRecordingFocusLease$1
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r10)
            return r10
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.f.b(r10)
            goto L4c
        L36:
            kotlin.f.b(r10)
            java.lang.String r10 = r6.f27273a
            java.lang.String r2 = r5.f27164a
            boolean r10 = r10.equals(r2)
            if (r10 != 0) goto L59
            r0.label = r4
            com.ugreen.aiaudio.contract.G r6 = r6.a()
            if (r6 != r1) goto L4c
            goto L84
        L4c:
            com.ugreen.aiaudio.contract.E r6 = new com.ugreen.aiaudio.contract.E
            com.ugreen.aiaudio.contract.r r7 = new com.ugreen.aiaudio.contract.r
            java.lang.String r8 = "Recording audio focus owner does not match operation"
            r7.<init>(r8)
            r6.<init>(r7)
            return r6
        L59:
            java.lang.Object r10 = r5.f27175o
            monitor-enter(r10)
            java.util.concurrent.atomic.AtomicBoolean r2 = r5.k     // Catch: java.lang.Throwable -> L69
            boolean r2 = r2.get()     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L6b
            boolean r2 = r5.f27176p     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L79
            goto L6b
        L69:
            r6 = move-exception
            goto L8e
        L6b:
            r5.f27182v = r6     // Catch: java.lang.Throwable -> L69
            r5.w = r7     // Catch: java.lang.Throwable -> L69
            java.lang.Integer r7 = new java.lang.Integer     // Catch: java.lang.Throwable -> L69
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L69
            r5.x = r7     // Catch: java.lang.Throwable -> L69
            r5.f27183y = r9     // Catch: java.lang.Throwable -> L69
            r4 = 0
        L79:
            monitor-exit(r10)
            if (r4 == 0) goto L86
            r0.label = r3
            com.ugreen.aiaudio.contract.G r6 = r6.a()
            if (r6 != r1) goto L85
        L84:
            return r1
        L85:
            return r6
        L86:
            com.ugreen.aiaudio.contract.F r6 = new com.ugreen.aiaudio.contract.F
            kotlin.m r7 = kotlin.m.f33901a
            r6.<init>(r7)
            return r6
        L8e:
            monitor-exit(r10)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.u.c(com.ugreen.aiaudio.platform.android.t, java.lang.String, int, com.ugreen.aiaudio.contract.AiRecordingFocusPolicy, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r6 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ugreen.aiaudio.core.ManagedAiOperation$cancel$1
            if (r0 == 0) goto L13
            r0 = r6
            com.ugreen.aiaudio.core.ManagedAiOperation$cancel$1 r0 = (com.ugreen.aiaudio.core.ManagedAiOperation$cancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.aiaudio.core.ManagedAiOperation$cancel$1 r0 = new com.ugreen.aiaudio.core.ManagedAiOperation$cancel$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r6)
            return r6
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            kotlin.f.b(r6)
            goto L5b
        L36:
            kotlin.f.b(r6)
            java.util.concurrent.atomic.AtomicBoolean r6 = r5.k
            boolean r6 = r6.get()
            if (r6 == 0) goto L4e
            java.lang.String r6 = "operation.cancel"
            r5.p(r6)
            com.ugreen.aiaudio.contract.F r6 = new com.ugreen.aiaudio.contract.F
            kotlin.m r0 = kotlin.m.f33901a
            r6.<init>(r0)
            return r6
        L4e:
            com.ugreen.aiaudio.core.g r6 = r5.f27161E
            if (r6 == 0) goto L61
            r0.label = r4
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L5b
            goto L6b
        L5b:
            com.ugreen.aiaudio.contract.G r6 = (com.ugreen.aiaudio.contract.G) r6
            if (r6 != 0) goto L60
            goto L61
        L60:
            return r6
        L61:
            r0.label = r3
            com.ugreen.aiaudio.contract.OperationCloseReason r6 = com.ugreen.aiaudio.contract.OperationCloseReason.CANCELLED
            java.lang.Object r6 = r5.e(r6, r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.u.d(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(OperationCloseReason operationCloseReason, ContinuationImpl continuationImpl) throws Throwable {
        ManagedAiOperation$cancelFromManager$1 managedAiOperation$cancelFromManager$1;
        G g3;
        if (continuationImpl instanceof ManagedAiOperation$cancelFromManager$1) {
            managedAiOperation$cancelFromManager$1 = (ManagedAiOperation$cancelFromManager$1) continuationImpl;
            int i3 = managedAiOperation$cancelFromManager$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                managedAiOperation$cancelFromManager$1.label = i3 - Integer.MIN_VALUE;
            } else {
                managedAiOperation$cancelFromManager$1 = new ManagedAiOperation$cancelFromManager$1(this, continuationImpl);
            }
        } else {
            managedAiOperation$cancelFromManager$1 = new ManagedAiOperation$cancelFromManager$1(this, continuationImpl);
        }
        Object objR = managedAiOperation$cancelFromManager$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = managedAiOperation$cancelFromManager$1.label;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.f.b(objR);
                return objR;
            }
            if (i10 == 2) {
                operationCloseReason = (OperationCloseReason) managedAiOperation$cancelFromManager$1.L$0;
                kotlin.f.b(objR);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g3 = (G) managedAiOperation$cancelFromManager$1.L$0;
                kotlin.f.b(objR);
            }
            return n(g3, (G) objR);
        }
        kotlin.f.b(objR);
        if (this.k.get()) {
            p("manager.cancel");
            managedAiOperation$cancelFromManager$1.label = 1;
            Object objB = b(managedAiOperation$cancelFromManager$1);
            if (objB != obj) {
                return objB;
            }
        } else {
            this.f27170h.k(AiOperationState.CANCELLING);
            Function1 managedAiOperation$cancelFromManager$cancelResult$1 = new ManagedAiOperation$cancelFromManager$cancelResult$1(this, null);
            managedAiOperation$cancelFromManager$1.L$0 = operationCloseReason;
            managedAiOperation$cancelFromManager$1.label = 2;
            objR = r("cancel", managedAiOperation$cancelFromManager$cancelResult$1, managedAiOperation$cancelFromManager$1);
            if (objR != obj) {
            }
        }
        return obj;
        G g10 = (G) objR;
        m(AiOperationState.CANCELLED, operationCloseReason);
        managedAiOperation$cancelFromManager$1.L$0 = g10;
        managedAiOperation$cancelFromManager$1.label = 3;
        Object objB2 = b(managedAiOperation$cancelFromManager$1);
        if (objB2 != obj) {
            objR = objB2;
            g3 = g10;
            return n(g3, (G) objR);
        }
        return obj;
    }

    public final void f() {
        AiOperationState aiOperationState = AiOperationState.COMPLETED;
        OperationCloseReason operationCloseReason = (OperationCloseReason) this.f27179s.get();
        if (operationCloseReason == null) {
            operationCloseReason = OperationCloseReason.COMPLETED;
        }
        m(aiOperationState, operationCloseReason);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(AiOperationCommand aiOperationCommand, ContinuationImpl continuationImpl) {
        ManagedAiOperation$control$1 managedAiOperation$control$1;
        if (continuationImpl instanceof ManagedAiOperation$control$1) {
            managedAiOperation$control$1 = (ManagedAiOperation$control$1) continuationImpl;
            int i3 = managedAiOperation$control$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                managedAiOperation$control$1.label = i3 - Integer.MIN_VALUE;
            } else {
                managedAiOperation$control$1 = new ManagedAiOperation$control$1(this, continuationImpl);
            }
        } else {
            managedAiOperation$control$1 = new ManagedAiOperation$control$1(this, continuationImpl);
        }
        Object objB = managedAiOperation$control$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = managedAiOperation$control$1.label;
        String str = this.f27164a;
        if (i10 == 0) {
            kotlin.f.b(objB);
            if (this.k.get()) {
                return new E(new com.ugreen.aiaudio.contract.r(androidx.compose.foundation.text.o.C("Operation ", str, " is already terminal")));
            }
            g gVar = this.f27161E;
            if (gVar != null) {
                managedAiOperation$control$1.label = 1;
                objB = gVar.b(aiOperationCommand, managedAiOperation$control$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new E(new com.ugreen.aiaudio.contract.r(androidx.compose.foundation.text.o.C("Operation ", str, " has not started")));
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objB);
        G g3 = (G) objB;
        if (g3 != null) {
            return g3;
        }
        return new E(new com.ugreen.aiaudio.contract.r(androidx.compose.foundation.text.o.C("Operation ", str, " has not started")));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(AiOperationCommand aiOperationCommand, ContinuationImpl continuationImpl) {
        ManagedAiOperation$controlSession$1 managedAiOperation$controlSession$1;
        AiOperationState aiOperationState;
        int i3;
        if (continuationImpl instanceof ManagedAiOperation$controlSession$1) {
            managedAiOperation$controlSession$1 = (ManagedAiOperation$controlSession$1) continuationImpl;
            int i10 = managedAiOperation$controlSession$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                managedAiOperation$controlSession$1.label = i10 - Integer.MIN_VALUE;
            } else {
                managedAiOperation$controlSession$1 = new ManagedAiOperation$controlSession$1(this, continuationImpl);
            }
        } else {
            managedAiOperation$controlSession$1 = new ManagedAiOperation$controlSession$1(this, continuationImpl);
        }
        Object objE = managedAiOperation$controlSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = managedAiOperation$controlSession$1.label;
        if (i11 == 0) {
            kotlin.f.b(objE);
            e eVar = this.f27181u;
            if (eVar == null) {
                return new E(new com.ugreen.aiaudio.contract.r("AI vendor session is not ready"));
            }
            int i12 = t.f27156a[aiOperationCommand.ordinal()];
            if (i12 == 1) {
                aiOperationState = AiOperationState.RUNNING;
            } else if (i12 == 2) {
                aiOperationState = AiOperationState.PAUSED;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                aiOperationState = null;
            }
            if (aiOperationState != null && this.f27170h.getValue() != aiOperationState) {
                return new E(new com.ugreen.aiaudio.contract.r("Cannot " + aiOperationCommand + " operation in state " + this.f27170h.getValue()));
            }
            if (aiOperationCommand != AiOperationCommand.STOP) {
                i3 = 0;
                break;
            }
            AtomicReference atomicReference = this.f27179s;
            OperationCloseReason operationCloseReason = OperationCloseReason.STOPPED;
            while (true) {
                if (atomicReference.compareAndSet(null, operationCloseReason)) {
                    i3 = 1;
                    break;
                }
                if (atomicReference.get() != null) {
                    i3 = 0;
                    break;
                }
            }
            managedAiOperation$controlSession$1.L$0 = aiOperationCommand;
            managedAiOperation$controlSession$1.I$0 = i3;
            managedAiOperation$controlSession$1.label = 1;
            objE = eVar.e(aiOperationCommand, managedAiOperation$controlSession$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = managedAiOperation$controlSession$1.I$0;
            AiOperationCommand aiOperationCommand2 = (AiOperationCommand) managedAiOperation$controlSession$1.L$0;
            kotlin.f.b(objE);
            i3 = i13;
            aiOperationCommand = aiOperationCommand2;
        }
        G g3 = (G) objE;
        if (g3 instanceof F) {
            int i14 = t.f27156a[aiOperationCommand.ordinal()];
            if (i14 == 1) {
                this.f27170h.k(AiOperationState.PAUSED);
                return g3;
            }
            if (i14 == 2) {
                this.f27170h.k(AiOperationState.RUNNING);
                return g3;
            }
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (!(g3 instanceof E)) {
                throw new NoWhenBranchMatchedException();
            }
            if (i3 != 0) {
                AtomicReference atomicReference2 = this.f27179s;
                OperationCloseReason operationCloseReason2 = OperationCloseReason.STOPPED;
                while (!atomicReference2.compareAndSet(operationCloseReason2, null) && atomicReference2.get() == operationCloseReason2) {
                }
            }
        }
        return g3;
    }

    public final void i(InterfaceC1475w interfaceC1475w) {
        if (this.k.get()) {
            q("emit");
        } else {
            this.f27171i.g(interfaceC1475w);
        }
    }

    public final void j(boolean z10) {
        boolean z11;
        boolean z12;
        synchronized (this.f27175o) {
            if (z10) {
                try {
                    if (this.f27176p && this.k.get()) {
                        this.f27180t.set(OperationCloseReason.SYNCHRONOUS_TERMINAL);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z11 = false;
            this.f27176p = false;
            if (this.k.get()) {
                if (this.f27177q) {
                    z12 = false;
                } else {
                    this.f27177q = true;
                    z12 = true;
                }
                if (z12) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            D.A(this.c, null, null, new ManagedAiOperation$launchOwnedResourceCleanup$1(this, null), 3);
        }
    }

    public final void k(InterfaceC1473v error) {
        kotlin.jvm.internal.h.g(error, "error");
        if (!this.k.get()) {
            this.f27171i.g(this.f27168f.invoke(error));
        }
        m(AiOperationState.FAILED, OperationCloseReason.FAILED);
    }

    public final void l(InterfaceC1473v error) {
        kotlin.jvm.internal.h.g(error, "error");
        if (!this.k.get()) {
            this.f27171i.g(this.f27168f.invoke(error));
        }
        m(AiOperationState.FAILED, OperationCloseReason.START_FAILURE);
    }

    public final void m(AiOperationState aiOperationState, OperationCloseReason operationCloseReason) {
        boolean z10;
        boolean z11 = false;
        if (!this.k.compareAndSet(false, true)) {
            q("finish:" + aiOperationState);
            return;
        }
        AtomicReference atomicReference = this.f27180t;
        while (!atomicReference.compareAndSet(null, operationCloseReason) && atomicReference.get() == null) {
        }
        this.f27170h.k(aiOperationState);
        this.f27171i.q(null);
        synchronized (this.f27175o) {
            if (!this.f27176p) {
                if (this.f27177q) {
                    z10 = false;
                } else {
                    this.f27177q = true;
                    z10 = true;
                }
                if (z10) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            D.A(this.c, null, null, new ManagedAiOperation$launchOwnedResourceCleanup$1(this, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(ContinuationImpl continuationImpl) throws Throwable {
        ManagedAiOperation$forceStopFromManager$1 managedAiOperation$forceStopFromManager$1;
        G g3;
        if (continuationImpl instanceof ManagedAiOperation$forceStopFromManager$1) {
            managedAiOperation$forceStopFromManager$1 = (ManagedAiOperation$forceStopFromManager$1) continuationImpl;
            int i3 = managedAiOperation$forceStopFromManager$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                managedAiOperation$forceStopFromManager$1.label = i3 - Integer.MIN_VALUE;
            } else {
                managedAiOperation$forceStopFromManager$1 = new ManagedAiOperation$forceStopFromManager$1(this, continuationImpl);
            }
        } else {
            managedAiOperation$forceStopFromManager$1 = new ManagedAiOperation$forceStopFromManager$1(this, continuationImpl);
        }
        Object objR = managedAiOperation$forceStopFromManager$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = managedAiOperation$forceStopFromManager$1.label;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.f.b(objR);
                return objR;
            }
            if (i10 == 2) {
                kotlin.f.b(objR);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g3 = (G) managedAiOperation$forceStopFromManager$1.L$0;
                kotlin.f.b(objR);
            }
            return n(g3, (G) objR);
        }
        kotlin.f.b(objR);
        if (this.k.get()) {
            p("manager.forceStop");
            managedAiOperation$forceStopFromManager$1.label = 1;
            Object objB = b(managedAiOperation$forceStopFromManager$1);
            if (objB != obj) {
                return objB;
            }
        } else {
            Function1 managedAiOperation$forceStopFromManager$forceStopResult$1 = new ManagedAiOperation$forceStopFromManager$forceStopResult$1(this, null);
            managedAiOperation$forceStopFromManager$1.label = 2;
            objR = r("force stop", managedAiOperation$forceStopFromManager$forceStopResult$1, managedAiOperation$forceStopFromManager$1);
            if (objR != obj) {
            }
        }
        return obj;
        G g10 = (G) objR;
        m(AiOperationState.CANCELLED, OperationCloseReason.FORCE_STOPPED);
        managedAiOperation$forceStopFromManager$1.L$0 = g10;
        managedAiOperation$forceStopFromManager$1.label = 3;
        Object objB2 = b(managedAiOperation$forceStopFromManager$1);
        if (objB2 != obj) {
            g3 = g10;
            objR = objB2;
            return n(g3, (G) objR);
        }
        return obj;
    }

    public final void p(String str) {
        this.f27167e.a(new C1454l("AI_IDEMPOTENT_REPEAT", AiDiagnosticLevel.INFO, null, this.f27166d, this.f27164a, null, null, str, 100));
    }

    public final void q(String str) {
        this.f27167e.a(new C1454l("AI_LATE_CALLBACK_DROPPED", AiDiagnosticLevel.WARN, null, this.f27166d, this.f27164a, null, null, str, 100));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, Function1 function1, ContinuationImpl continuationImpl) {
        ManagedAiOperation$safeSessionLifecycleCall$1 managedAiOperation$safeSessionLifecycleCall$1;
        if (continuationImpl instanceof ManagedAiOperation$safeSessionLifecycleCall$1) {
            managedAiOperation$safeSessionLifecycleCall$1 = (ManagedAiOperation$safeSessionLifecycleCall$1) continuationImpl;
            int i3 = managedAiOperation$safeSessionLifecycleCall$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                managedAiOperation$safeSessionLifecycleCall$1.label = i3 - Integer.MIN_VALUE;
            } else {
                managedAiOperation$safeSessionLifecycleCall$1 = new ManagedAiOperation$safeSessionLifecycleCall$1(this, continuationImpl);
            }
        } else {
            managedAiOperation$safeSessionLifecycleCall$1 = new ManagedAiOperation$safeSessionLifecycleCall$1(this, continuationImpl);
        }
        Object objInvoke = managedAiOperation$safeSessionLifecycleCall$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = managedAiOperation$safeSessionLifecycleCall$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                managedAiOperation$safeSessionLifecycleCall$1.L$0 = str;
                managedAiOperation$safeSessionLifecycleCall$1.label = 1;
                objInvoke = function1.invoke(managedAiOperation$safeSessionLifecycleCall$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) managedAiOperation$safeSessionLifecycleCall$1.L$0;
                kotlin.f.b(objInvoke);
            }
            return (G) objInvoke;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = androidx.compose.foundation.text.o.C("AI vendor session ", str, " failed");
            }
            return new E(new C1462p(message));
        }
    }
}
