package com.ugreen.mimi.api;

import K9.k;
import com.ugreen.data.UserInfo;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.ugreen.common.session.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f29332a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.e f29333b = D.c(G2.a.H(L.f35054a, D.e()));

    public static void d() {
        if (f.f29329b != null) {
            d dVar = f.f29329b;
            if (dVar == null) {
                throw new IllegalStateException("MimiFeature has not been installed");
            }
            if (dVar.f29315g.f35163a.getValue() instanceof k) {
                return;
            }
            D.A(f29333b, null, null, new MimiFeatureProvider$cleanupActiveUser$1(null), 3);
        }
    }

    @Override // com.ugreen.common.session.a
    public final void a() {
        d();
    }

    @Override // com.ugreen.common.session.a
    public final void c(String appUrl, com.ugreen.common.session.b bVar) {
        kotlin.jvm.internal.h.g(appUrl, "appUrl");
        d();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) {
        MimiFeatureProvider$prepareForUse$1 mimiFeatureProvider$prepareForUse$1;
        if (continuationImpl instanceof MimiFeatureProvider$prepareForUse$1) {
            mimiFeatureProvider$prepareForUse$1 = (MimiFeatureProvider$prepareForUse$1) continuationImpl;
            int i3 = mimiFeatureProvider$prepareForUse$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiFeatureProvider$prepareForUse$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiFeatureProvider$prepareForUse$1 = new MimiFeatureProvider$prepareForUse$1(this, continuationImpl);
            }
        } else {
            mimiFeatureProvider$prepareForUse$1 = new MimiFeatureProvider$prepareForUse$1(this, continuationImpl);
        }
        Object obj = mimiFeatureProvider$prepareForUse$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiFeatureProvider$prepareForUse$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        o mimiFeatureProvider$prepareForUse$2 = new MimiFeatureProvider$prepareForUse$2(null);
        mimiFeatureProvider$prepareForUse$1.label = 1;
        Object objG = g(mimiFeatureProvider$prepareForUse$2, mimiFeatureProvider$prepareForUse$1);
        return objG == obj2 ? obj2 : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(K9.b bVar, ContinuationImpl continuationImpl) {
        MimiFeatureProvider$prepareProcessing$1 mimiFeatureProvider$prepareProcessing$1;
        if (continuationImpl instanceof MimiFeatureProvider$prepareProcessing$1) {
            mimiFeatureProvider$prepareProcessing$1 = (MimiFeatureProvider$prepareProcessing$1) continuationImpl;
            int i3 = mimiFeatureProvider$prepareProcessing$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiFeatureProvider$prepareProcessing$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiFeatureProvider$prepareProcessing$1 = new MimiFeatureProvider$prepareProcessing$1(this, continuationImpl);
            }
        } else {
            mimiFeatureProvider$prepareProcessing$1 = new MimiFeatureProvider$prepareProcessing$1(this, continuationImpl);
        }
        Object obj = mimiFeatureProvider$prepareProcessing$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiFeatureProvider$prepareProcessing$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        o mimiFeatureProvider$prepareProcessing$2 = new MimiFeatureProvider$prepareProcessing$2(bVar, null);
        mimiFeatureProvider$prepareProcessing$1.label = 1;
        Object objG = g(mimiFeatureProvider$prepareProcessing$2, mimiFeatureProvider$prepareProcessing$1);
        return objG == obj2 ? obj2 : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(o oVar, ContinuationImpl continuationImpl) {
        MimiFeatureProvider$withCurrentAccount$1 mimiFeatureProvider$withCurrentAccount$1;
        String userId;
        if (continuationImpl instanceof MimiFeatureProvider$withCurrentAccount$1) {
            mimiFeatureProvider$withCurrentAccount$1 = (MimiFeatureProvider$withCurrentAccount$1) continuationImpl;
            int i3 = mimiFeatureProvider$withCurrentAccount$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiFeatureProvider$withCurrentAccount$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiFeatureProvider$withCurrentAccount$1 = new MimiFeatureProvider$withCurrentAccount$1(this, continuationImpl);
            }
        } else {
            mimiFeatureProvider$withCurrentAccount$1 = new MimiFeatureProvider$withCurrentAccount$1(this, continuationImpl);
        }
        Object objInvoke = mimiFeatureProvider$withCurrentAccount$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiFeatureProvider$withCurrentAccount$1.label;
        if (i10 == 0) {
            kotlin.f.b(objInvoke);
            if (f.f29329b == null) {
                return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("MimiFeature has not been installed")));
            }
            Lazy lazy = com.ugreen.common.session.c.f27675e;
            com.ugreen.common.session.b bVar = (com.ugreen.common.session.b) p000a.a.M().c.f35163a.getValue();
            if (bVar == null) {
                return Result.m708constructorimpl(kotlin.f.a(new MimiAccountRequiredException("UGREEN user is not logged in")));
            }
            UserInfo userInfo = bVar.c;
            String string = (userInfo == null || (userId = userInfo.getUserId()) == null) ? null : userId.toString();
            if (string == null) {
                string = "";
            }
            if (q.N0(string)) {
                return Result.m708constructorimpl(kotlin.f.a(new MimiAccountRequiredException("A tourist account cannot use Mimi")));
            }
            String strB = p174n9.a.b();
            String str = strB != null ? strB : "";
            if (q.N0(str)) {
                return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("UGREEN environment is not configured")));
            }
            mimiFeatureProvider$withCurrentAccount$1.label = 1;
            objInvoke = oVar.invoke(str, string, mimiFeatureProvider$withCurrentAccount$1);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objInvoke);
        }
        return ((Result) objInvoke).getValue();
    }

    @Override // com.ugreen.common.session.a
    public final void b() {
    }
}
