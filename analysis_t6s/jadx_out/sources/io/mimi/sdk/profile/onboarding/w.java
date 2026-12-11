package io.mimi.sdk.profile.onboarding;

import Db.k0;
import android.net.Uri;
import androidx.p011lifecycle.i0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sa.f f31836b;
    public final k0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U0 f31837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U0 f31838e;

    public w() {
        Sa.f userController = io.mimi.sdk.core.d.f31337b.e();
        k0 k0Var = new k0(9);
        kotlin.jvm.internal.h.g(userController, "userController");
        this.f31836b = userController;
        this.c = k0Var;
        U0 u0C = AbstractC2086k.c(t.f31833a);
        this.f31837d = u0C;
        this.f31838e = u0C;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(ContinuationImpl continuationImpl) {
        YourAccountCardViewModel$loadUserAccountPortalUrl$1 yourAccountCardViewModel$loadUserAccountPortalUrl$1;
        w wVar;
        if (continuationImpl instanceof YourAccountCardViewModel$loadUserAccountPortalUrl$1) {
            yourAccountCardViewModel$loadUserAccountPortalUrl$1 = (YourAccountCardViewModel$loadUserAccountPortalUrl$1) continuationImpl;
            int i3 = yourAccountCardViewModel$loadUserAccountPortalUrl$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yourAccountCardViewModel$loadUserAccountPortalUrl$1.label = i3 - Integer.MIN_VALUE;
            } else {
                yourAccountCardViewModel$loadUserAccountPortalUrl$1 = new YourAccountCardViewModel$loadUserAccountPortalUrl$1(this, continuationImpl);
            }
        } else {
            yourAccountCardViewModel$loadUserAccountPortalUrl$1 = new YourAccountCardViewModel$loadUserAccountPortalUrl$1(this, continuationImpl);
        }
        Object objA = yourAccountCardViewModel$loadUserAccountPortalUrl$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = yourAccountCardViewModel$loadUserAccountPortalUrl$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            t tVar = t.f31834b;
            U0 u3 = this.f31837d;
            u3.getClass();
            u3.l(null, tVar);
            try {
                Sa.f fVar = this.f31836b;
                yourAccountCardViewModel$loadUserAccountPortalUrl$1.L$0 = this;
                yourAccountCardViewModel$loadUserAccountPortalUrl$1.label = 1;
                objA = ((io.mimi.sdk.core.internal.user.a) fVar).c.a(yourAccountCardViewModel$loadUserAccountPortalUrl$1);
                if (objA == obj) {
                    return obj;
                }
                wVar = this;
            } catch (Exception e10) {
                e = e10;
                wVar = this;
                U0 u5 = wVar.f31837d;
                s sVar = new s(e);
                u5.getClass();
                u5.l(null, sVar);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = (w) yourAccountCardViewModel$loadUserAccountPortalUrl$1.L$0;
            try {
                kotlin.f.b(objA);
            } catch (Exception e11) {
                e = e11;
                U0 u9 = wVar.f31837d;
                s sVar2 = new s(e);
                u9.getClass();
                u9.l(null, sVar2);
            }
        }
        U0 u10 = wVar.f31837d;
        u uVar = new u((Uri) objA);
        u10.getClass();
        u10.l(null, uVar);
        return kotlin.m.f33901a;
    }
}
