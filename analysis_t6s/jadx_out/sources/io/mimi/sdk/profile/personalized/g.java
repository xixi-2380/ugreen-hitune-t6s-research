package io.mimi.sdk.profile.personalized;

import Db.j0;
import Db.k0;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.N;
import androidx.p011lifecycle.i0;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import com.ugreen.iot.ui.dev.C1571j;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.profile.LoadState;
import io.mimi.sdk.profile.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.C2074e;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends i0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ y[] f31857s = {k.f33897a.h(new PropertyReference1Impl(g.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.c f31858b;
    public final Sa.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Sa.f f31859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f31860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Na.a f31861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k0 f31862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f31863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Db.i0 f31864i;
    public final j0 j;
    public final Y k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C2074e f31865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final N f31866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.mimi.sdk.profile.onboarding.g f31867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final G0 f31868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final G0 f31869p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final io.mimi.sdk.profile.onboarding.g f31870q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C1834b f31871r;

    public g() {
        io.mimi.sdk.core.d dVar = io.mimi.sdk.core.d.f31337b;
        io.mimi.sdk.core.c mimiConfiguration = dVar.b();
        Sa.e testsController = dVar.d();
        Sa.f userController = dVar.e();
        MimiUser mimiUser = (MimiUser) ((Oa.a) ((io.mimi.sdk.core.internal.user.a) userController).f31629h.f31322a.getValue()).f3916a;
        P p3 = new P(17);
        p3.f20693b = mimiUser;
        Na.a aVar = new Na.a(9);
        k0 k0Var = new k0(11);
        j0 j0Var = new j0(9);
        Db.i0 i0Var = new Db.i0(8);
        j0 j0Var2 = new j0(8);
        Y y6 = new Y(16);
        kotlin.jvm.internal.h.g(mimiConfiguration, "mimiConfiguration");
        kotlin.jvm.internal.h.g(testsController, "testsController");
        kotlin.jvm.internal.h.g(userController, "userController");
        this.f31858b = mimiConfiguration;
        this.c = testsController;
        this.f31859d = userController;
        this.f31860e = p3;
        this.f31861f = aVar;
        this.f31862g = k0Var;
        this.f31863h = j0Var;
        this.f31864i = i0Var;
        this.j = j0Var2;
        this.k = y6;
        p031c5.e eVar = Qa.b.f4319b;
        C2074e c2074eA = io.mimi.sdk.common.observable.e.a(((io.mimi.sdk.core.internal.user.a) userController).f31629h);
        this.f31865l = c2074eA;
        this.f31866m = new N(LoadState.NONE);
        io.mimi.sdk.common.observable.c cVar = ((fb.a) testsController).f30396g;
        D0.a aVarJ = A.j(this);
        kotlin.jvm.internal.h.g(cVar, "<this>");
        N n6 = new N();
        D.A(aVarJ, null, null, new UtilsKt$asLiveData$1(cVar, n6, null), 3);
        C2074e c2074eA2 = io.mimi.sdk.common.observable.e.a(cVar);
        n6.f(new C1571j(new Function1() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileViewModel$mapMimiObservableLoadingStateToViewLoadState$1
            {
                super(1);
            }

            public final void invoke(Oa.a aVar2) {
                LoadState loadState;
                Oa.e eVar2 = aVar2.f3917b;
                if (eVar2 instanceof Oa.d) {
                    loadState = LoadState.LOADING;
                } else if (eVar2 instanceof Oa.c) {
                    loadState = LoadState.FAILED;
                } else {
                    loadState = eVar2 instanceof Oa.b ? LoadState.LOADED : LoadState.NONE;
                }
                this.this$0.f31866m.i(loadState);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Oa.a) obj);
                return m.f33901a;
            }
        }, 10));
        this.f31867n = new io.mimi.sdk.profile.onboarding.g(c2074eA2, 3);
        this.f31868o = i(false);
        this.f31869p = i(true);
        this.f31870q = new io.mimi.sdk.profile.onboarding.g(c2074eA2, 4);
        this.f31871r = new C1834b(c2074eA, this, 11);
    }

    public final G0 i(boolean z10) {
        z0 z0Var = new z0(new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(((fb.a) this.c).f30396g), 1), new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(((io.mimi.sdk.core.internal.user.a) this.f31859d).f31629h), 2), new PersonalizedProfileViewModel$accountCardsVisibility$3(this, z10, null));
        D0.a aVarJ = A.j(this);
        Boolean bool = Boolean.FALSE;
        p031c5.e eVar = Qa.b.f4319b;
        return o.a(z0Var, aVarJ, bool, p031c5.e.y(this, f31857s[0]));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object j(ContinuationImpl continuationImpl) {
        PersonalizedProfileViewModel$refreshUser$1 personalizedProfileViewModel$refreshUser$1;
        g gVar;
        Sa.f fVar = this.f31859d;
        if (continuationImpl instanceof PersonalizedProfileViewModel$refreshUser$1) {
            personalizedProfileViewModel$refreshUser$1 = (PersonalizedProfileViewModel$refreshUser$1) continuationImpl;
            int i3 = personalizedProfileViewModel$refreshUser$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                personalizedProfileViewModel$refreshUser$1.label = i3 - Integer.MIN_VALUE;
            } else {
                personalizedProfileViewModel$refreshUser$1 = new PersonalizedProfileViewModel$refreshUser$1(this, continuationImpl);
            }
        } else {
            personalizedProfileViewModel$refreshUser$1 = new PersonalizedProfileViewModel$refreshUser$1(this, continuationImpl);
        }
        Object objA = personalizedProfileViewModel$refreshUser$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = personalizedProfileViewModel$refreshUser$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            try {
                if (((MimiUser) ((Oa.a) ((io.mimi.sdk.core.internal.user.a) fVar).f31629h.f31322a.getValue()).f3916a) != null) {
                    personalizedProfileViewModel$refreshUser$1.L$0 = this;
                    personalizedProfileViewModel$refreshUser$1.label = 1;
                    objA = ((io.mimi.sdk.core.internal.user.a) fVar).f31624b.a(personalizedProfileViewModel$refreshUser$1);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    gVar = this;
                }
            } catch (MimiCoreException e10) {
                e = e10;
                gVar = this;
                gVar.getClass();
                p031c5.e eVar = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(gVar, f31857s[0]).f4320a, 4, "could not refresh user", e);
            }
            return m.f33901a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        gVar = (g) personalizedProfileViewModel$refreshUser$1.L$0;
        try {
            kotlin.f.b(objA);
        } catch (MimiCoreException e11) {
            e = e11;
            gVar.getClass();
            p031c5.e eVar2 = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(gVar, f31857s[0]).f4320a, 4, "could not refresh user", e);
        }
        return m.f33901a;
    }

    public final void k() {
        D.A(A.j(this), null, null, new PersonalizedProfileViewModel$resetHearingId$1(this, null), 3);
    }
}
