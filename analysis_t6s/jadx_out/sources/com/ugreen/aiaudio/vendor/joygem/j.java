package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiAudioRoute;
import com.ugreen.aiaudio.contract.C1440e;
import com.ugreen.aiaudio.contract.C1442f;
import com.ugreen.aiaudio.contract.C1445g0;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.P;
import com.ugreen.aiaudio.contract.Z;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1445g0 f27306i;
    public final com.ugreen.aiaudio.core.u j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f27307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f27308m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(w runtime, long j, C1445g0 request, com.ugreen.aiaudio.core.u uVar) {
        super(runtime, j, "chat", uVar);
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27306i = request;
        this.j = uVar;
        this.k = request.f27059b;
        this.f27307l = new AtomicBoolean(false);
        this.f27308m = new n(runtime.f27350g, AiAudioRoute.PHONE, new K5.d(this, 8), true, false);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db A[PHI: r14
  0x00db: PHI (r14v18 java.lang.Object) = (r14v15 java.lang.Object), (r14v1 java.lang.Object) binds: [B:46:0x00d8, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0104 A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:59:0x00fe, B:61:0x0104, B:64:0x010c, B:66:0x011a), top: B:73:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:64:0x010c A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:59:0x00fe, B:61:0x0104, B:64:0x010c, B:66:0x011a), top: B:73:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:66:0x011a A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #0 {all -> 0x010a, blocks: (B:59:0x00fe, B:61:0x0104, B:64:0x010c, B:66:0x011a), top: B:73:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object l(j jVar, ContinuationImpl continuationImpl) {
        JoyGemChatSession$prepareAndStart$1 joyGemChatSession$prepareAndStart$1;
        String str;
        G g3;
        G g10;
        G g11;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        G gH;
        w wVar = jVar.f27293a;
        if (continuationImpl instanceof JoyGemChatSession$prepareAndStart$1) {
            joyGemChatSession$prepareAndStart$1 = (JoyGemChatSession$prepareAndStart$1) continuationImpl;
            int i3 = joyGemChatSession$prepareAndStart$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemChatSession$prepareAndStart$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemChatSession$prepareAndStart$1 = new JoyGemChatSession$prepareAndStart$1(jVar, continuationImpl);
            }
        } else {
            joyGemChatSession$prepareAndStart$1 = new JoyGemChatSession$prepareAndStart$1(jVar, continuationImpl);
        }
        Object objA = joyGemChatSession$prepareAndStart$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemChatSession$prepareAndStart$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(objA);
            str = jVar.k;
            if (str == null) {
                jVar.o(new C1464q("JoyGem Chat requires deviceId"));
                return mVar;
            }
            com.ugreen.iot.utils.o oVar = wVar.f27346b;
            joyGemChatSession$prepareAndStart$1.L$0 = str;
            joyGemChatSession$prepareAndStart$1.label = 1;
            objA = oVar.a();
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        try {
            if (i10 == 1) {
                str = (String) joyGemChatSession$prepareAndStart$1.L$0;
                kotlin.f.b(objA);
            } else {
                if (i10 == 2) {
                    g3 = (G) joyGemChatSession$prepareAndStart$1.L$0;
                    kotlin.f.b(objA);
                    g10 = (G) objA;
                    if (g10 instanceof E) {
                        jVar.o(((E) g10).f26980a);
                        return mVar;
                    }
                    if (jVar.m()) {
                        String str2 = O.f27014a;
                        kotlin.jvm.internal.h.e(g3, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiUserContext>");
                        P p3 = (P) ((F) g3).f26982a;
                        kotlin.jvm.internal.h.e(g10, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiDeviceContext>");
                        C1440e c1440e = new C1440e(str2, p3, (C1442f) ((F) g10).f26982a);
                        joyGemChatSession$prepareAndStart$1.L$0 = null;
                        joyGemChatSession$prepareAndStart$1.label = 3;
                        objA = wVar.a(c1440e, joyGemChatSession$prepareAndStart$1);
                        if (objA != coroutineSingletons) {
                            g11 = (G) objA;
                            if (g11 instanceof E) {
                                jVar.o(((E) g11).f26980a);
                                return mVar;
                            }
                            if (jVar.m()) {
                                dVar = jVar.f27298g;
                                joyGemChatSession$prepareAndStart$1.L$0 = dVar;
                                joyGemChatSession$prepareAndStart$1.label = 4;
                                if (dVar.c(joyGemChatSession$prepareAndStart$1) != coroutineSingletons) {
                                    aVar = dVar;
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    return mVar;
                }
                if (i10 == 3) {
                    kotlin.f.b(objA);
                    g11 = (G) objA;
                    if (g11 instanceof E) {
                        jVar.o(((E) g11).f26980a);
                        return mVar;
                    }
                    if (jVar.m()) {
                        dVar = jVar.f27298g;
                        joyGemChatSession$prepareAndStart$1.L$0 = dVar;
                        joyGemChatSession$prepareAndStart$1.label = 4;
                        if (dVar.c(joyGemChatSession$prepareAndStart$1) != coroutineSingletons) {
                            aVar = dVar;
                        }
                        return coroutineSingletons;
                    }
                    return mVar;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (kotlinx.coroutines.sync.a) joyGemChatSession$prepareAndStart$1.L$0;
                kotlin.f.b(objA);
            }
            if (jVar.m()) {
                gH = wVar.f27345a.h(jVar.f27306i.f27058a, jVar);
                if (gH instanceof F) {
                    jVar.f27307l.set(true);
                }
            } else {
                gH = new F(mVar);
            }
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            if (gH instanceof E) {
                jVar.o(((E) gH).f26980a);
            }
            return mVar;
        } catch (Throwable th) {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            throw th;
        }
        G g12 = (G) objA;
        if (g12 instanceof E) {
            jVar.o(((E) g12).f26980a);
            return mVar;
        }
        if (jVar.m()) {
            com.ugreen.iot.utils.o oVar2 = wVar.c;
            joyGemChatSession$prepareAndStart$1.L$0 = g12;
            joyGemChatSession$prepareAndStart$1.label = 2;
            G gB = oVar2.b(str);
            if (gB != coroutineSingletons) {
                g3 = g12;
                objA = gB;
                g10 = (G) objA;
                if (g10 instanceof E) {
                    jVar.o(((E) g10).f26980a);
                    return mVar;
                }
                if (jVar.m()) {
                    String str3 = O.f27014a;
                    kotlin.jvm.internal.h.e(g3, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiUserContext>");
                    P p10 = (P) ((F) g3).f26982a;
                    kotlin.jvm.internal.h.e(g10, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiDeviceContext>");
                    C1440e c1440e2 = new C1440e(str3, p10, (C1442f) ((F) g10).f26982a);
                    joyGemChatSession$prepareAndStart$1.L$0 = null;
                    joyGemChatSession$prepareAndStart$1.label = 3;
                    objA = wVar.a(c1440e2, joyGemChatSession$prepareAndStart$1);
                    if (objA != coroutineSingletons) {
                        g11 = (G) objA;
                        if (g11 instanceof E) {
                            jVar.o(((E) g11).f26980a);
                            return mVar;
                        }
                        if (jVar.m()) {
                            dVar = jVar.f27298g;
                            joyGemChatSession$prepareAndStart$1.L$0 = dVar;
                            joyGemChatSession$prepareAndStart$1.label = 4;
                            if (dVar.c(joyGemChatSession$prepareAndStart$1) != coroutineSingletons) {
                                aVar = dVar;
                                if (jVar.m()) {
                                    gH = new F(mVar);
                                } else {
                                    gH = wVar.f27345a.h(jVar.f27306i.f27058a, jVar);
                                    if (gH instanceof F) {
                                        jVar.f27307l.set(true);
                                    }
                                }
                                ((kotlinx.coroutines.sync.d) aVar).e(null);
                                if (gH instanceof E) {
                                    jVar.o(((E) gH).f26980a);
                                }
                            }
                        }
                    }
                }
            }
            return coroutineSingletons;
        }
        return mVar;
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object a(ContinuationImpl continuationImpl) {
        return n(JoyGemTerminalOwner.RELEASE, continuationImpl);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object b(Continuation continuation) {
        return n(JoyGemTerminalOwner.FORCE_STOP, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object c(Continuation continuation) {
        return n(JoyGemTerminalOwner.CANCEL, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final G h() {
        D.A(this.f27293a.f27352i, null, null, new JoyGemChatSession$begin$1(this, null), 3);
        return new F(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final Object k(ContinuationImpl continuationImpl) {
        JoyGemChatSession$stopNormally$1 joyGemChatSession$stopNormally$1;
        kotlinx.coroutines.sync.a aVar;
        G gJ;
        com.ugreen.aiaudio.core.u uVar = this.j;
        if (continuationImpl instanceof JoyGemChatSession$stopNormally$1) {
            joyGemChatSession$stopNormally$1 = (JoyGemChatSession$stopNormally$1) continuationImpl;
            int i3 = joyGemChatSession$stopNormally$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemChatSession$stopNormally$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemChatSession$stopNormally$1 = new JoyGemChatSession$stopNormally$1(this, continuationImpl);
            }
        } else {
            joyGemChatSession$stopNormally$1 = new JoyGemChatSession$stopNormally$1(this, continuationImpl);
        }
        Object obj = joyGemChatSession$stopNormally$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemChatSession$stopNormally$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            kotlinx.coroutines.sync.d dVar = this.f27298g;
            joyGemChatSession$stopNormally$1.L$0 = dVar;
            joyGemChatSession$stopNormally$1.label = 1;
            if (dVar.c(joyGemChatSession$stopNormally$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = dVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kotlinx.coroutines.sync.a) joyGemChatSession$stopNormally$1.L$0;
            kotlin.f.b(obj);
        }
        try {
            boolean zU = this.f27297f.u(JoyGemTerminalOwner.STOP);
            kotlin.m mVar = kotlin.m.f33901a;
            if (!zU) {
                gJ = new F(mVar);
            } else if (this.f27307l.get()) {
                gJ = this.f27293a.f27345a.j(this.f27306i.f27058a);
            } else {
                uVar.i(Z.f27041a);
                uVar.f();
                this.f27308m.a();
                j();
                gJ = new F(mVar);
            }
            return gJ;
        } finally {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
        }
    }

    public final boolean m() {
        return g() && ((JoyGemTerminalOwner) ((AtomicReference) this.f27297f.f30184b).get()) == null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(JoyGemTerminalOwner joyGemTerminalOwner, ContinuationImpl continuationImpl) {
        JoyGemChatSession$cancelAs$1 joyGemChatSession$cancelAs$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        G gJ;
        if (continuationImpl instanceof JoyGemChatSession$cancelAs$1) {
            joyGemChatSession$cancelAs$1 = (JoyGemChatSession$cancelAs$1) continuationImpl;
            int i3 = joyGemChatSession$cancelAs$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemChatSession$cancelAs$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemChatSession$cancelAs$1 = new JoyGemChatSession$cancelAs$1(this, continuationImpl);
            }
        } else {
            joyGemChatSession$cancelAs$1 = new JoyGemChatSession$cancelAs$1(this, continuationImpl);
        }
        Object obj = joyGemChatSession$cancelAs$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemChatSession$cancelAs$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            joyGemChatSession$cancelAs$1.L$0 = joyGemTerminalOwner;
            dVar = this.f27298g;
            joyGemChatSession$cancelAs$1.L$1 = dVar;
            joyGemChatSession$cancelAs$1.label = 1;
            if (dVar.c(joyGemChatSession$cancelAs$1) == coroutineSingletons) {
                aVar = dVar;
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) joyGemChatSession$cancelAs$1.L$1;
            JoyGemTerminalOwner joyGemTerminalOwner2 = (JoyGemTerminalOwner) joyGemChatSession$cancelAs$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar2;
            joyGemTerminalOwner = joyGemTerminalOwner2;
        }
        aVar = dVar;
        try {
            boolean zU = this.f27297f.u(joyGemTerminalOwner);
            kotlin.m mVar = kotlin.m.f33901a;
            if (zU) {
                this.f27299h.set(true);
                gJ = this.f27307l.get() ? this.f27293a.f27345a.j(this.f27306i.f27058a) : new F(mVar);
                this.f27308m.a();
                j();
            } else {
                gJ = new F(mVar);
            }
            return gJ;
        } finally {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
        }
    }

    public final void o(InterfaceC1473v interfaceC1473v) {
        if (g() && this.f27297f.u(JoyGemTerminalOwner.SDK_ERROR)) {
            this.j.k(interfaceC1473v);
            this.f27308m.a();
            j();
        }
    }
}
