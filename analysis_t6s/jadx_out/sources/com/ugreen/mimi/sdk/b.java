package com.ugreen.mimi.sdk;

import K9.f;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.common.l;
import com.ugreen.mimi.domain.model.MimiStage;
import io.mimi.sdk.processing.g;
import io.mimi.sdk.processing.i;
import io.mimi.sdk.processing.o;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;
import kotlinx.coroutines.internal.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J9.a f29358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K5.d f29359b;
    public volatile o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f29360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f29361e = D.c(G2.a.H(L.f35054a, D.e()));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f29362f = new kotlinx.coroutines.sync.d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U0 f29363g = AbstractC2086k.c(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U0 f29364h = AbstractC2086k.c(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicLong f29365i = new AtomicLong(0);

    public b(J9.a aVar, K5.d dVar) {
        this.f29358a = aVar;
        this.f29359b = dVar;
    }

    public static final void a(b bVar, Object obj, long j) {
        bVar.getClass();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj);
        if (thM711exceptionOrNullimpl == null || !bVar.g(j)) {
            return;
        }
        bVar.f29359b.invoke(new f(MimiStage.PROCESSOR, j(thM711exceptionOrNullimpl), true));
    }

    public static final void b(b bVar, String str) {
        bVar.getClass();
        boolean z10 = l.f27667a;
        AbstractC1141j.z("[MimiBridgeTrace] ", str, "MimiProcessingSessionManager");
    }

    public static final void c(b bVar, String str) {
        bVar.getClass();
        boolean z10 = l.f27667a;
        D0.c.B("[MimiBridgeTrace] ", str, "MimiProcessingSessionManager");
    }

    public static final io.mimi.sdk.processing.c d(b bVar, Object obj) {
        bVar.getClass();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj);
        return thM711exceptionOrNullimpl == null ? io.mimi.sdk.processing.b.f31664a : new io.mimi.sdk.processing.a(j(thM711exceptionOrNullimpl));
    }

    public static String j(Throwable th) {
        String message = th.getMessage();
        if (message != null) {
            if (q.N0(message)) {
                message = null;
            }
            if (message != null) {
                return message;
            }
        }
        return th.getClass().getSimpleName();
    }

    public static void l(i iVar) throws Exception {
        if (iVar instanceof g) {
            throw ((g) iVar).f31667a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fa, code lost:
    
        if (k(r0, r5, r1, r6) == r7) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(K9.m r17, java.lang.Boolean r18, java.lang.Double r19, com.ugreen.mimi.sdk.MimiProcessingSessionMode r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.mimi.sdk.b.e(K9.m, java.lang.Boolean, java.lang.Double, com.ugreen.mimi.sdk.MimiProcessingSessionMode, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object f(ContinuationImpl continuationImpl) {
        MimiProcessingSessionManager$deactivate$1 mimiProcessingSessionManager$deactivate$1;
        m mVar = m.f33901a;
        if (continuationImpl instanceof MimiProcessingSessionManager$deactivate$1) {
            mimiProcessingSessionManager$deactivate$1 = (MimiProcessingSessionManager$deactivate$1) continuationImpl;
            int i3 = mimiProcessingSessionManager$deactivate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiProcessingSessionManager$deactivate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiProcessingSessionManager$deactivate$1 = new MimiProcessingSessionManager$deactivate$1(this, continuationImpl);
            }
        } else {
            mimiProcessingSessionManager$deactivate$1 = new MimiProcessingSessionManager$deactivate$1(this, continuationImpl);
        }
        Object obj = mimiProcessingSessionManager$deactivate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiProcessingSessionManager$deactivate$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                this.f29360d++;
                this.c = null;
                this.f29363g.k(null);
                this.f29364h.k(null);
                Sa.c cVarC = io.mimi.sdk.core.d.f31337b.c();
                mimiProcessingSessionManager$deactivate$1.label = 1;
                Object objC = ((io.mimi.sdk.core.internal.processing.a) cVarC).f31439a.c(mimiProcessingSessionManager$deactivate$1);
                if (objC != coroutineSingletons) {
                    objC = mVar;
                }
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            Result.m708constructorimpl(mVar);
            return mVar;
        } catch (Throwable th) {
            Result.m708constructorimpl(kotlin.f.a(th));
            return mVar;
        }
    }

    public final boolean g(long j) {
        return this.f29360d == j;
    }

    public final boolean h(long j) {
        return this.f29360d == j && this.c != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(ContinuationImpl continuationImpl) throws Exception {
        MimiProcessingSessionManager$refreshPreset$1 mimiProcessingSessionManager$refreshPreset$1;
        p118ib.a aVar;
        b bVar;
        if (continuationImpl instanceof MimiProcessingSessionManager$refreshPreset$1) {
            mimiProcessingSessionManager$refreshPreset$1 = (MimiProcessingSessionManager$refreshPreset$1) continuationImpl;
            int i3 = mimiProcessingSessionManager$refreshPreset$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiProcessingSessionManager$refreshPreset$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiProcessingSessionManager$refreshPreset$1 = new MimiProcessingSessionManager$refreshPreset$1(this, continuationImpl);
            }
        } else {
            mimiProcessingSessionManager$refreshPreset$1 = new MimiProcessingSessionManager$refreshPreset$1(this, continuationImpl);
        }
        Object objC = mimiProcessingSessionManager$refreshPreset$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiProcessingSessionManager$refreshPreset$1.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            o oVar = this.c;
            if (oVar == null || (aVar = (p118ib.a) oVar.f31688a.f30783b) == null) {
                throw new IllegalStateException("Mimi media personalization is not available");
            }
            io.mimi.sdk.processing.internal.b bVar2 = aVar.f31141d;
            mimiProcessingSessionManager$refreshPreset$1.L$0 = this;
            mimiProcessingSessionManager$refreshPreset$1.label = 1;
            objC = bVar2.c(mimiProcessingSessionManager$refreshPreset$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) mimiProcessingSessionManager$refreshPreset$1.L$0;
            kotlin.f.b(objC);
        }
        bVar.getClass();
        l((i) objC);
        return m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(o oVar, Boolean bool, Double d10, ContinuationImpl continuationImpl) throws Exception {
        MimiProcessingSessionManager$synchronizeApplicators$1 mimiProcessingSessionManager$synchronizeApplicators$1;
        p118ib.a aVar;
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        b bVar5;
        if (continuationImpl instanceof MimiProcessingSessionManager$synchronizeApplicators$1) {
            mimiProcessingSessionManager$synchronizeApplicators$1 = (MimiProcessingSessionManager$synchronizeApplicators$1) continuationImpl;
            int i3 = mimiProcessingSessionManager$synchronizeApplicators$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiProcessingSessionManager$synchronizeApplicators$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiProcessingSessionManager$synchronizeApplicators$1 = new MimiProcessingSessionManager$synchronizeApplicators$1(this, continuationImpl);
            }
        } else {
            mimiProcessingSessionManager$synchronizeApplicators$1 = new MimiProcessingSessionManager$synchronizeApplicators$1(this, continuationImpl);
        }
        Object objE = mimiProcessingSessionManager$synchronizeApplicators$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiProcessingSessionManager$synchronizeApplicators$1.label;
        if (i10 == 0) {
            kotlin.f.b(objE);
            p118ib.a aVar2 = (p118ib.a) oVar.f31688a.f30783b;
            if (aVar2 == null) {
                throw new IllegalStateException("Mimi media personalization is not available");
            }
            io.mimi.sdk.processing.internal.suspension.c cVar = aVar2.f31140b;
            if (bool == null) {
                mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = d10;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = aVar2;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$2 = this;
                mimiProcessingSessionManager$synchronizeApplicators$1.label = 1;
                objE = cVar.f31677a.a(mimiProcessingSessionManager$synchronizeApplicators$1);
                if (objE != coroutineSingletons) {
                    aVar = aVar2;
                    bVar2 = this;
                    bVar2.getClass();
                    l((i) objE);
                }
            } else {
                mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = d10;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = aVar2;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$2 = this;
                mimiProcessingSessionManager$synchronizeApplicators$1.label = 2;
                objE = cVar.e(bool, mimiProcessingSessionManager$synchronizeApplicators$1);
                if (objE != coroutineSingletons) {
                    aVar = aVar2;
                    bVar = this;
                    bVar.getClass();
                    l((i) objE);
                }
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            bVar2 = (b) mimiProcessingSessionManager$synchronizeApplicators$1.L$2;
            aVar = (p118ib.a) mimiProcessingSessionManager$synchronizeApplicators$1.L$1;
            d10 = (Double) mimiProcessingSessionManager$synchronizeApplicators$1.L$0;
            kotlin.f.b(objE);
            bVar2.getClass();
            l((i) objE);
        } else if (i10 == 2) {
            bVar = (b) mimiProcessingSessionManager$synchronizeApplicators$1.L$2;
            aVar = (p118ib.a) mimiProcessingSessionManager$synchronizeApplicators$1.L$1;
            d10 = (Double) mimiProcessingSessionManager$synchronizeApplicators$1.L$0;
            kotlin.f.b(objE);
            bVar.getClass();
            l((i) objE);
        } else {
            if (i10 == 3) {
                bVar4 = (b) mimiProcessingSessionManager$synchronizeApplicators$1.L$1;
                aVar = (p118ib.a) mimiProcessingSessionManager$synchronizeApplicators$1.L$0;
                kotlin.f.b(objE);
                bVar4.getClass();
                l((i) objE);
                io.mimi.sdk.processing.internal.b bVar6 = aVar.f31141d;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = this;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = null;
                mimiProcessingSessionManager$synchronizeApplicators$1.label = 5;
                objE = bVar6.a(mimiProcessingSessionManager$synchronizeApplicators$1);
                if (objE != coroutineSingletons) {
                    bVar5 = this;
                }
                return coroutineSingletons;
            }
            if (i10 == 4) {
                bVar3 = (b) mimiProcessingSessionManager$synchronizeApplicators$1.L$1;
                aVar = (p118ib.a) mimiProcessingSessionManager$synchronizeApplicators$1.L$0;
                kotlin.f.b(objE);
                bVar3.getClass();
                l((i) objE);
                io.mimi.sdk.processing.internal.b bVar7 = aVar.f31141d;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = this;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = null;
                mimiProcessingSessionManager$synchronizeApplicators$1.label = 5;
                objE = bVar7.a(mimiProcessingSessionManager$synchronizeApplicators$1);
                if (objE != coroutineSingletons) {
                    bVar5 = this;
                }
                return coroutineSingletons;
            }
            if (i10 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar5 = (b) mimiProcessingSessionManager$synchronizeApplicators$1.L$0;
            kotlin.f.b(objE);
        }
        bVar5.getClass();
        l((i) objE);
        return m.f33901a;
        if (d10 == null) {
            io.mimi.sdk.processing.internal.b bVar8 = aVar.c;
            mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = aVar;
            mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = this;
            mimiProcessingSessionManager$synchronizeApplicators$1.L$2 = null;
            mimiProcessingSessionManager$synchronizeApplicators$1.label = 3;
            objE = bVar8.a(mimiProcessingSessionManager$synchronizeApplicators$1);
            if (objE != coroutineSingletons) {
                bVar4 = this;
                bVar4.getClass();
                l((i) objE);
                io.mimi.sdk.processing.internal.b bVar9 = aVar.f31141d;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = this;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = null;
                mimiProcessingSessionManager$synchronizeApplicators$1.label = 5;
                objE = bVar9.a(mimiProcessingSessionManager$synchronizeApplicators$1);
                if (objE != coroutineSingletons) {
                    bVar5 = this;
                    bVar5.getClass();
                    l((i) objE);
                    return m.f33901a;
                }
            }
        } else {
            io.mimi.sdk.processing.internal.b bVar10 = aVar.c;
            mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = aVar;
            mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = this;
            mimiProcessingSessionManager$synchronizeApplicators$1.L$2 = null;
            mimiProcessingSessionManager$synchronizeApplicators$1.label = 4;
            objE = bVar10.e(d10, mimiProcessingSessionManager$synchronizeApplicators$1);
            if (objE != coroutineSingletons) {
                bVar3 = this;
                bVar3.getClass();
                l((i) objE);
                io.mimi.sdk.processing.internal.b bVar11 = aVar.f31141d;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$0 = this;
                mimiProcessingSessionManager$synchronizeApplicators$1.L$1 = null;
                mimiProcessingSessionManager$synchronizeApplicators$1.label = 5;
                objE = bVar11.a(mimiProcessingSessionManager$synchronizeApplicators$1);
                if (objE != coroutineSingletons) {
                    bVar5 = this;
                    bVar5.getClass();
                    l((i) objE);
                    return m.f33901a;
                }
            }
        }
        return coroutineSingletons;
    }
}
