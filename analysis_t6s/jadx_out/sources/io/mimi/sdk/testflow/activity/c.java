package io.mimi.sdk.testflow.activity;

import Ac.e;
import Cb.h;
import Cb.i;
import Db.h0;
import Db.j0;
import Db.k0;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.d0;
import androidx.p011lifecycle.i0;
import com.google.android.exoplayer2.P;
import io.mimi.sdk.core.d;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.headphones.MimiHeadphoneMetadata;
import io.mimi.sdk.core.model.host.MimiAbsoluteVolumeSupportStatus;
import io.mimi.sdk.core.model.tests.MimiTestConfiguration;
import io.mimi.sdk.processing.o;
import io.mimi.sdk.testflow.activity.usecase.f;
import io.mimi.sdk.testflow.activity.usecase.g;
import io.mimi.sdk.testflow.activity.usecase.n;
import io.mimi.sdk.testflow.shared.m;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.Z;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.E0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E0 f32040b;
    public final B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f32041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f32042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f32043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k0 f32044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f32045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.mimi.sdk.testflow.activity.usecase.a f32046i;
    public final kotlinx.coroutines.channels.f j;
    public final C2114y0 k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ y[] f32038m = {k.f33897a.h(new PropertyReference1Impl(c.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p206q2.a f32037l = new p206q2.a(22);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d0 f32039n = new d0(1);

    public c(P p3, io.mimi.sdk.testflow.activity.usecase.b bVar, e eVar) {
        U0 u0C = AbstractC2086k.c(new i(null, new io.mimi.sdk.testflow.flowfactory.f(null, 31)));
        d dVar = d.f31337b;
        o oVar = (o) ((Oa.a) ((io.mimi.sdk.core.internal.processing.a) dVar.c()).f31440b.f31322a.getValue()).f3916a;
        P p10 = new P(oVar, 18);
        g gVar = new g(oVar);
        com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = new com.ugreen.unisdk.h6magic.custom.ota.e(dVar.d());
        m mVar = new m();
        k0 k0Var = new k0(0);
        j0 j0Var = new j0(0);
        io.mimi.sdk.testflow.activity.usecase.a aVar = new io.mimi.sdk.testflow.activity.usecase.a(eVar2, mVar, bVar, p3, new Db.i0(0), new h0(0));
        this.f32040b = u0C;
        this.c = Z.f35069a;
        this.f32041d = p10;
        this.f32042e = gVar;
        this.f32043f = eVar;
        this.f32044g = k0Var;
        this.f32045h = j0Var;
        this.f32046i = aVar;
        p031c5.e eVar3 = Qa.b.f4319b;
        kotlinx.coroutines.channels.c cVarA = l.a(-2, 6, null);
        this.j = cVarA;
        this.k = new C2114y0(AbstractC2086k.q(cVarA), new TestFlowViewModel$navigationFlow$1(this, null));
    }

    public static final Qa.b i(c cVar) {
        cVar.getClass();
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(cVar, f32038m[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object j(c cVar, MimiTestConfiguration mimiTestConfiguration, boolean z10, ContinuationImpl continuationImpl) {
        TestFlowViewModel$initializeForStartEvent$1 testFlowViewModel$initializeForStartEvent$1;
        cVar.getClass();
        if (continuationImpl instanceof TestFlowViewModel$initializeForStartEvent$1) {
            testFlowViewModel$initializeForStartEvent$1 = (TestFlowViewModel$initializeForStartEvent$1) continuationImpl;
            int i3 = testFlowViewModel$initializeForStartEvent$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                testFlowViewModel$initializeForStartEvent$1.label = i3 - Integer.MIN_VALUE;
            } else {
                testFlowViewModel$initializeForStartEvent$1 = new TestFlowViewModel$initializeForStartEvent$1(cVar, continuationImpl);
            }
        } else {
            testFlowViewModel$initializeForStartEvent$1 = new TestFlowViewModel$initializeForStartEvent$1(cVar, continuationImpl);
        }
        Object obj = testFlowViewModel$initializeForStartEvent$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = testFlowViewModel$initializeForStartEvent$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            testFlowViewModel$initializeForStartEvent$1.L$0 = cVar;
            testFlowViewModel$initializeForStartEvent$1.Z$0 = z10;
            testFlowViewModel$initializeForStartEvent$1.label = 1;
            boolean z11 = mimiTestConfiguration instanceof MimiTestConfiguration.Ptt;
            Object obj2 = kotlin.m.f33901a;
            if (z11) {
                Object objK = cVar.k((MimiTestConfiguration.Ptt) mimiTestConfiguration, testFlowViewModel$initializeForStartEvent$1);
                if (objK == coroutineSingletons) {
                    obj2 = objK;
                }
            } else if (mimiTestConfiguration instanceof MimiTestConfiguration.Mt) {
                E0 e10 = cVar.f32040b;
                i iVar = new i(new h(TestType.MT, io.mimi.sdk.testflow.flowfactory.b.j, MimiAbsoluteVolumeSupportStatus.UNKNOWN), new io.mimi.sdk.testflow.flowfactory.f(null, 31));
                U0 u3 = (U0) e10;
                u3.getClass();
                u3.l(null, iVar);
            }
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = testFlowViewModel$initializeForStartEvent$1.Z$0;
            cVar = (c) testFlowViewModel$initializeForStartEvent$1.L$0;
            kotlin.f.b(obj);
        }
        h hVar = ((i) ((U0) cVar.f32040b).getValue()).f718a;
        if (hVar != null) {
            return new Cb.e(hVar, ((i) ((U0) cVar.f32040b).getValue()).f719b, z10);
        }
        throw new IllegalArgumentException("No TestConfiguration was defined when attempting to start the PTT TestFlow");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(MimiTestConfiguration.Ptt ptt, ContinuationImpl continuationImpl) {
        TestFlowViewModel$initializePttData$1 testFlowViewModel$initializePttData$1;
        c cVar;
        if (continuationImpl instanceof TestFlowViewModel$initializePttData$1) {
            testFlowViewModel$initializePttData$1 = (TestFlowViewModel$initializePttData$1) continuationImpl;
            int i3 = testFlowViewModel$initializePttData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                testFlowViewModel$initializePttData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                testFlowViewModel$initializePttData$1 = new TestFlowViewModel$initializePttData$1(this, continuationImpl);
            }
        } else {
            testFlowViewModel$initializePttData$1 = new TestFlowViewModel$initializePttData$1(this, continuationImpl);
        }
        Object objC = testFlowViewModel$initializePttData$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = testFlowViewModel$initializePttData$1.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            testFlowViewModel$initializePttData$1.L$0 = this;
            testFlowViewModel$initializePttData$1.L$1 = ptt;
            testFlowViewModel$initializePttData$1.label = 1;
            objC = this.f32046i.c(ptt, testFlowViewModel$initializePttData$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ptt = (MimiTestConfiguration.Ptt) testFlowViewModel$initializePttData$1.L$1;
            cVar = (c) testFlowViewModel$initializePttData$1.L$0;
            kotlin.f.b(objC);
        }
        E0 e10 = cVar.f32040b;
        MimiHeadphoneMetadata headphone = ptt.getMetadata().getHeadphone();
        kotlin.jvm.internal.h.g(headphone, "<this>");
        i iVar = new i((h) objC, new io.mimi.sdk.testflow.flowfactory.f(new Headphone(null, headphone.getConnectionType(), null, null, headphone.getId(), null, null), 29));
        U0 u3 = (U0) e10;
        u3.getClass();
        u3.l(null, iVar);
        return kotlin.m.f33901a;
    }

    public final void l(n action) {
        kotlin.jvm.internal.h.g(action, "action");
        D.A(A.j(this), null, null, new TestFlowViewModel$onInitializationComplete$1(action, this, null), 3);
    }
}
