package com.ugreen.aiaudio.core;

import C4.C0171f;
import com.jieli.jl_rcsp.constant.Command;
import com.ugreen.aiaudio.contract.AiCapability;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1432a;
import com.ugreen.aiaudio.contract.C1434b;
import com.ugreen.aiaudio.contract.C1445g0;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.C1457m0;
import com.ugreen.aiaudio.contract.D;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.J0;
import com.ugreen.aiaudio.contract.P0;
import com.ugreen.aiaudio.contract.V0;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f27132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f27133b;
    public final kotlinx.coroutines.sync.d c = new kotlinx.coroutines.sync.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f27134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f27135e;

    public i(j jVar, h hVar) {
        this.f27132a = jVar;
        this.f27133b = hVar;
    }

    public final Set a() {
        Set setJ1;
        C0171f c0171f = this.f27133b.f27122a;
        synchronized (c0171f) {
            Set setKeySet = ((LinkedHashMap) c0171f.c).keySet();
            kotlin.jvm.internal.h.f(setKeySet, "<get-keys>(...)");
            setJ1 = kotlin.collections.s.j1(setKeySet);
        }
        return setJ1;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f9 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0033, B:42:0x00f3, B:44:0x00f9, B:46:0x0103, B:51:0x010e, B:52:0x0113), top: B:60:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0103 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0033, B:42:0x00f3, B:44:0x00f9, B:46:0x0103, B:51:0x010e, B:52:0x0113), top: B:60:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x010e A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0033, B:42:0x00f3, B:44:0x00f9, B:46:0x0103, B:51:0x010e, B:52:0x0113), top: B:60:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(C1432a c1432a, ContinuationImpl continuationImpl) throws Throwable {
        DefaultAiAudioFacade$configure$1 defaultAiAudioFacade$configure$1;
        C1432a config;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        C1434b c1434b;
        C1434b c1434b2;
        Object f10;
        Object f11;
        if (continuationImpl instanceof DefaultAiAudioFacade$configure$1) {
            defaultAiAudioFacade$configure$1 = (DefaultAiAudioFacade$configure$1) continuationImpl;
            int i3 = defaultAiAudioFacade$configure$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAudioFacade$configure$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAudioFacade$configure$1 = new DefaultAiAudioFacade$configure$1(this, continuationImpl);
            }
        } else {
            defaultAiAudioFacade$configure$1 = new DefaultAiAudioFacade$configure$1(this, continuationImpl);
        }
        Object objW = defaultAiAudioFacade$configure$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAudioFacade$configure$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objW);
                kotlinx.coroutines.sync.d dVar = this.c;
                config = c1432a;
                defaultAiAudioFacade$configure$1.L$0 = config;
                defaultAiAudioFacade$configure$1.L$1 = dVar;
                defaultAiAudioFacade$configure$1.label = 1;
                if (dVar.c(defaultAiAudioFacade$configure$1) != coroutineSingletons) {
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1434b2 = (C1434b) defaultAiAudioFacade$configure$1.L$1;
                aVar2 = (kotlinx.coroutines.sync.a) defaultAiAudioFacade$configure$1.L$0;
                try {
                    kotlin.f.b(objW);
                    f11 = (G) objW;
                    if (f11 instanceof F) {
                        this.f27135e = true;
                        f11 = new F(c1434b2);
                    } else if (!(f11 instanceof E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar = aVar2;
                    f10 = f11;
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                    return f10;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) defaultAiAudioFacade$configure$1.L$1;
            C1432a c1432a2 = (C1432a) defaultAiAudioFacade$configure$1.L$0;
            kotlin.f.b(objW);
            aVar = aVar3;
            config = c1432a2;
            if (this.f27134d) {
                com.ugreen.aiaudio.contract.r rVar = new com.ugreen.aiaudio.contract.r("AI audio facade is released");
                com.ugreen.rnmodule.ear.ai.isolate.p.f29493b.a(new C1454l("AI_CONFIG_REJECTED", AiDiagnosticLevel.ERROR, config.f27042a, null, null, com.ugreen.aiaudio.contract.r.class.getSimpleName(), null, null, Command.CMD_SET_DEVICE_STORAGE));
                f10 = new E(rVar);
            } else {
                C1434b c1434b3 = this.f27132a.f27136a;
                j jVar = this.f27132a;
                synchronized (jVar) {
                    kotlin.jvm.internal.h.g(config, "config");
                    c1434b = new C1434b(config.f27042a, null, null);
                    jVar.f27136a = c1434b;
                }
                if (!this.f27135e || !kotlin.jvm.internal.h.b(c1434b3, c1434b)) {
                    this.f27135e = false;
                    h hVar = this.f27133b;
                    defaultAiAudioFacade$configure$1.L$0 = aVar;
                    defaultAiAudioFacade$configure$1.L$1 = c1434b;
                    defaultAiAudioFacade$configure$1.label = 2;
                    objW = hVar.w(c1434b, defaultAiAudioFacade$configure$1);
                    if (objW != coroutineSingletons) {
                        aVar2 = aVar;
                        c1434b2 = c1434b;
                        f11 = (G) objW;
                        if (f11 instanceof F) {
                            this.f27135e = true;
                            f11 = new F(c1434b2);
                        } else if (!(f11 instanceof E)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        aVar = aVar2;
                        f10 = f11;
                    }
                    return coroutineSingletons;
                }
                com.ugreen.rnmodule.ear.ai.isolate.p.f29493b.a(new C1454l("AI_IDEMPOTENT_REPEAT", AiDiagnosticLevel.INFO, c1434b.f27044a, null, null, null, null, "facade.configure.sameConfig", 120));
                f10 = new F(c1434b);
            }
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            return f10;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    public final u c(D request) {
        AiCapability aiCapability;
        kotlin.jvm.internal.h.g(request, "request");
        h hVar = this.f27133b;
        B b10 = hVar.f27125e;
        if (request instanceof B0) {
            aiCapability = AiCapability.RECORDING;
        } else if (request instanceof V0) {
            aiCapability = AiCapability.TEXT_TRANSLATION;
        } else if (request instanceof J0) {
            aiCapability = AiCapability.SUMMARY;
        } else if (request instanceof P0) {
            aiCapability = AiCapability.TEXT_TO_SPEECH;
        } else if (request instanceof C1445g0) {
            aiCapability = AiCapability.CHAT;
        } else {
            if (!(request instanceof C1457m0)) {
                throw new NoWhenBranchMatchedException();
            }
            aiCapability = AiCapability.FILE_TRANSCRIPTION;
        }
        AiCapability aiCapability2 = aiCapability;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        u uVar = new u(string, new o(string, aiCapability2.getDiagnosticName(), b10, hVar.f27126f), hVar.f27125e, aiCapability2.getDiagnosticName(), hVar.f27126f, new K5.d(hVar, request));
        uVar.f27161E = new g(hVar, uVar);
        uVar.f27162F = new DefaultAiAdapterManager$createTerminalCleanup$1(hVar, uVar, null);
        kotlinx.coroutines.D.A(b10, null, null, new DefaultAiAdapterManager$launchOperation$1(hVar, request, uVar, aiCapability2, null), 3);
        return uVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(ContinuationImpl continuationImpl) throws Throwable {
        DefaultAiAudioFacade$release$1 defaultAiAudioFacade$release$1;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Object f10;
        j jVar;
        if (continuationImpl instanceof DefaultAiAudioFacade$release$1) {
            defaultAiAudioFacade$release$1 = (DefaultAiAudioFacade$release$1) continuationImpl;
            int i3 = defaultAiAudioFacade$release$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAudioFacade$release$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAudioFacade$release$1 = new DefaultAiAudioFacade$release$1(this, continuationImpl);
            }
        } else {
            defaultAiAudioFacade$release$1 = new DefaultAiAudioFacade$release$1(this, continuationImpl);
        }
        Object objN = defaultAiAudioFacade$release$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAudioFacade$release$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objN);
                kotlinx.coroutines.sync.d dVar = this.c;
                defaultAiAudioFacade$release$1.L$0 = dVar;
                defaultAiAudioFacade$release$1.label = 1;
                if (dVar.c(defaultAiAudioFacade$release$1) != coroutineSingletons) {
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) defaultAiAudioFacade$release$1.L$0;
                try {
                    kotlin.f.b(objN);
                    f10 = (G) objN;
                    jVar = this.f27132a;
                    synchronized (jVar) {
                        jVar.f27136a = null;
                    }
                    aVar = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                    return f10;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            aVar = (kotlinx.coroutines.sync.a) defaultAiAudioFacade$release$1.L$0;
            kotlin.f.b(objN);
            if (!this.f27134d) {
                this.f27134d = true;
                this.f27135e = false;
                h hVar = this.f27133b;
                defaultAiAudioFacade$release$1.L$0 = aVar;
                defaultAiAudioFacade$release$1.label = 2;
                objN = hVar.n(defaultAiAudioFacade$release$1);
                if (objN != coroutineSingletons) {
                    aVar2 = aVar;
                    f10 = (G) objN;
                    jVar = this.f27132a;
                    synchronized (jVar) {
                        jVar.f27136a = null;
                        aVar = aVar2;
                    }
                }
                return coroutineSingletons;
            }
            com.ugreen.rnmodule.ear.ai.isolate.p.f29493b.a(new C1454l("AI_IDEMPOTENT_REPEAT", AiDiagnosticLevel.INFO, null, null, null, null, null, "facade.release", 124));
            f10 = new F(kotlin.m.f33901a);
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            return f10;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }
}
