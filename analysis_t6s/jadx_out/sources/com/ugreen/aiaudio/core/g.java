package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiOperationCommand;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.OperationCloseReason;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f27120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f27121b;

    public g(h hVar, u uVar) {
        this.f27120a = hVar;
        this.f27121b = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$createOperationController$1$cancel$1 defaultAiAdapterManager$createOperationController$1$cancel$1;
        h hVar;
        kotlinx.coroutines.sync.d dVar;
        u uVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar3;
        h hVar2;
        G g3;
        Object objP;
        G g10;
        if (continuationImpl instanceof DefaultAiAdapterManager$createOperationController$1$cancel$1) {
            defaultAiAdapterManager$createOperationController$1$cancel$1 = (DefaultAiAdapterManager$createOperationController$1$cancel$1) continuationImpl;
            int i3 = defaultAiAdapterManager$createOperationController$1$cancel$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$createOperationController$1$cancel$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$createOperationController$1$cancel$1 = new DefaultAiAdapterManager$createOperationController$1$cancel$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$createOperationController$1$cancel$1 = new DefaultAiAdapterManager$createOperationController$1$cancel$1(this, continuationImpl);
        }
        Object obj = defaultAiAdapterManager$createOperationController$1$cancel$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$createOperationController$1$cancel$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                hVar = this.f27120a;
                dVar = hVar.f27127g;
                defaultAiAdapterManager$createOperationController$1$cancel$1.L$0 = dVar;
                defaultAiAdapterManager$createOperationController$1$cancel$1.L$1 = hVar;
                uVar = this.f27121b;
                defaultAiAdapterManager$createOperationController$1$cancel$1.L$2 = uVar;
                defaultAiAdapterManager$createOperationController$1$cancel$1.label = 1;
                if (dVar.c(defaultAiAdapterManager$createOperationController$1$cancel$1) != coroutineSingletons) {
                }
                aVar = dVar;
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g10 = (G) defaultAiAdapterManager$createOperationController$1$cancel$1.L$2;
                    hVar2 = (h) defaultAiAdapterManager$createOperationController$1$cancel$1.L$1;
                    aVar2 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$createOperationController$1$cancel$1.L$0;
                    try {
                        kotlin.f.b(obj);
                        aVar2 = aVar2;
                        hVar2.getClass();
                        G g11 = h.g(g10, (G) obj);
                        ((kotlinx.coroutines.sync.d) aVar2).e(null);
                        return g11;
                    } catch (Throwable th2) {
                        th = th2;
                        ((kotlinx.coroutines.sync.d) aVar2).e(null);
                        throw th;
                    }
                }
                uVar = (u) defaultAiAdapterManager$createOperationController$1$cancel$1.L$2;
                hVar = (h) defaultAiAdapterManager$createOperationController$1$cancel$1.L$1;
                aVar3 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$createOperationController$1$cancel$1.L$0;
                try {
                    kotlin.f.b(obj);
                    aVar3 = aVar3;
                    h hVar3 = hVar;
                    u uVar2 = uVar;
                    hVar2 = hVar3;
                    g3 = (G) obj;
                    TransientReleaseReason transientReleaseReason = TransientReleaseReason.CANCEL;
                    defaultAiAdapterManager$createOperationController$1$cancel$1.L$0 = aVar3;
                    defaultAiAdapterManager$createOperationController$1$cancel$1.L$1 = hVar2;
                    defaultAiAdapterManager$createOperationController$1$cancel$1.L$2 = g3;
                    defaultAiAdapterManager$createOperationController$1$cancel$1.label = 3;
                    objP = hVar2.p(uVar2, transientReleaseReason, defaultAiAdapterManager$createOperationController$1$cancel$1);
                    if (objP != coroutineSingletons) {
                        g10 = g3;
                        obj = objP;
                        aVar2 = aVar3;
                        hVar2.getClass();
                        G g12 = h.g(g10, (G) obj);
                        ((kotlinx.coroutines.sync.d) aVar2).e(null);
                        return g12;
                    }
                    aVar = dVar;
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    aVar2 = aVar3;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            uVar = (u) defaultAiAdapterManager$createOperationController$1$cancel$1.L$2;
            hVar = (h) defaultAiAdapterManager$createOperationController$1$cancel$1.L$1;
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$createOperationController$1$cancel$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            aVar = dVar;
            if (hVar.k == uVar) {
                hVar.k = null;
            }
            defaultAiAdapterManager$createOperationController$1$cancel$1.L$0 = aVar;
            defaultAiAdapterManager$createOperationController$1$cancel$1.L$1 = hVar;
            defaultAiAdapterManager$createOperationController$1$cancel$1.L$2 = uVar;
            defaultAiAdapterManager$createOperationController$1$cancel$1.label = 2;
            Object objE = uVar.e(OperationCloseReason.CANCELLED, defaultAiAdapterManager$createOperationController$1$cancel$1);
            if (objE != coroutineSingletons) {
                aVar3 = aVar;
                obj = objE;
                h hVar4 = hVar;
                u uVar3 = uVar;
                hVar2 = hVar4;
                g3 = (G) obj;
                TransientReleaseReason transientReleaseReason2 = TransientReleaseReason.CANCEL;
                defaultAiAdapterManager$createOperationController$1$cancel$1.L$0 = aVar3;
                defaultAiAdapterManager$createOperationController$1$cancel$1.L$1 = hVar2;
                defaultAiAdapterManager$createOperationController$1$cancel$1.L$2 = g3;
                defaultAiAdapterManager$createOperationController$1$cancel$1.label = 3;
                objP = hVar2.p(uVar3, transientReleaseReason2, defaultAiAdapterManager$createOperationController$1$cancel$1);
                if (objP != coroutineSingletons) {
                    g10 = g3;
                    obj = objP;
                    aVar2 = aVar3;
                    hVar2.getClass();
                    G g13 = h.g(g10, (G) obj);
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    return g13;
                }
            }
            aVar = dVar;
            return coroutineSingletons;
        } catch (Throwable th4) {
            aVar2 = aVar;
            th = th4;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(AiOperationCommand aiOperationCommand, ContinuationImpl continuationImpl) {
        DefaultAiAdapterManager$createOperationController$1$control$1 defaultAiAdapterManager$createOperationController$1$control$1;
        h hVar;
        AiOperationCommand aiOperationCommand2;
        u uVar;
        kotlinx.coroutines.sync.a aVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        G e10;
        kotlinx.coroutines.sync.a aVar3;
        if (continuationImpl instanceof DefaultAiAdapterManager$createOperationController$1$control$1) {
            defaultAiAdapterManager$createOperationController$1$control$1 = (DefaultAiAdapterManager$createOperationController$1$control$1) continuationImpl;
            int i3 = defaultAiAdapterManager$createOperationController$1$control$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultAiAdapterManager$createOperationController$1$control$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultAiAdapterManager$createOperationController$1$control$1 = new DefaultAiAdapterManager$createOperationController$1$control$1(this, continuationImpl);
            }
        } else {
            defaultAiAdapterManager$createOperationController$1$control$1 = new DefaultAiAdapterManager$createOperationController$1$control$1(this, continuationImpl);
        }
        Object obj = defaultAiAdapterManager$createOperationController$1$control$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultAiAdapterManager$createOperationController$1$control$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                hVar = this.f27120a;
                kotlinx.coroutines.sync.d dVar = hVar.f27127g;
                defaultAiAdapterManager$createOperationController$1$control$1.L$0 = aiOperationCommand;
                defaultAiAdapterManager$createOperationController$1$control$1.L$1 = dVar;
                defaultAiAdapterManager$createOperationController$1$control$1.L$2 = hVar;
                u uVar2 = this.f27121b;
                defaultAiAdapterManager$createOperationController$1$control$1.L$3 = uVar2;
                defaultAiAdapterManager$createOperationController$1$control$1.label = 1;
                if (dVar.c(defaultAiAdapterManager$createOperationController$1$control$1) != coroutineSingletons) {
                    aiOperationCommand2 = aiOperationCommand;
                    uVar = uVar2;
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$createOperationController$1$control$1.L$0;
                try {
                    kotlin.f.b(obj);
                    aVar2 = aVar2;
                    G g3 = (G) obj;
                    aVar3 = aVar2;
                    e10 = g3;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return e10;
                } catch (Throwable th2) {
                    th = th2;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            uVar = (u) defaultAiAdapterManager$createOperationController$1$control$1.L$3;
            hVar = (h) defaultAiAdapterManager$createOperationController$1$control$1.L$2;
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) defaultAiAdapterManager$createOperationController$1$control$1.L$1;
            aiOperationCommand2 = (AiOperationCommand) defaultAiAdapterManager$createOperationController$1$control$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            if (hVar.k == uVar) {
                defaultAiAdapterManager$createOperationController$1$control$1.L$0 = aVar;
                defaultAiAdapterManager$createOperationController$1$control$1.L$1 = null;
                defaultAiAdapterManager$createOperationController$1$control$1.L$2 = null;
                defaultAiAdapterManager$createOperationController$1$control$1.L$3 = null;
                defaultAiAdapterManager$createOperationController$1$control$1.label = 2;
                Object objH = uVar.h(aiOperationCommand2, defaultAiAdapterManager$createOperationController$1$control$1);
                if (objH != coroutineSingletons) {
                    kotlinx.coroutines.sync.a aVar5 = aVar;
                    obj = objH;
                    aVar2 = aVar5;
                    G g10 = (G) obj;
                    aVar3 = aVar2;
                    e10 = g10;
                }
                return coroutineSingletons;
            }
            e10 = new E(new com.ugreen.aiaudio.contract.r("Operation is not active"));
            aVar3 = aVar;
            ((kotlinx.coroutines.sync.d) aVar3).e(null);
            return e10;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.a aVar6 = aVar;
            th = th3;
            aVar2 = aVar6;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }
}
