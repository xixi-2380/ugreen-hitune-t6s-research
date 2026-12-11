package io.mimi.sdk.core.internal.processing.recommendation.detection;

import C4.C0171f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.C2074e;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.H0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.processing.recommendation.detection.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1834b implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31479b;
    public final /* synthetic */ InterfaceC2082i c;

    public /* synthetic */ C1834b(InterfaceC2082i interfaceC2082i, Object obj, int i3) {
        this.f31478a = i3;
        this.c = interfaceC2082i;
        this.f31479b = obj;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        switch (this.f31478a) {
            case 0:
                Object objC = ((C2074e) this.c).c(new C1833a(interfaceC2084j, (C0171f) this.f31479b), continuation);
                return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
            case 1:
                Object objC2 = ((C1834b) this.c).c(new C1835c(interfaceC2084j, (C0171f) this.f31479b), continuation);
                return objC2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC2 : kotlin.m.f33901a;
            case 2:
                Object objC3 = ((H0) this.c).c(new j(interfaceC2084j, (com.ugreen.unisdk.h6magic.custom.ota.e) this.f31479b), continuation);
                return objC3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC3 : kotlin.m.f33901a;
            case 3:
                Object objC4 = ((C1834b) this.c).c(new p(interfaceC2084j, (s) this.f31479b), continuation);
                return objC4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC4 : kotlin.m.f33901a;
            case 4:
                Object objC5 = ((H0) this.c).c(new q(interfaceC2084j, (s) this.f31479b), continuation);
                return objC5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC5 : kotlin.m.f33901a;
            case 5:
                Object objC6 = ((C1834b) this.c).c(new r(interfaceC2084j, (s) this.f31479b), continuation);
                return objC6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC6 : kotlin.m.f33901a;
            case 6:
                Object objC7 = ((C1834b) this.c).c(new A(interfaceC2084j, (com.ugreen.unisdk.h6magic.utlis.f) this.f31479b), continuation);
                return objC7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC7 : kotlin.m.f33901a;
            case 7:
                Object objC8 = ((H0) this.c).c(new B(interfaceC2084j, (com.ugreen.unisdk.h6magic.utlis.f) this.f31479b), continuation);
                return objC8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC8 : kotlin.m.f33901a;
            case 8:
                Object objC9 = ((C1834b) this.c).c(new C(interfaceC2084j, (com.ugreen.unisdk.h6magic.utlis.f) this.f31479b), continuation);
                return objC9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC9 : kotlin.m.f33901a;
            case 9:
                Object objC10 = ((C2074e) this.c).c(new io.mimi.sdk.profile.onboarding.l(interfaceC2084j, (io.mimi.sdk.profile.onboarding.m) this.f31479b), continuation);
                return objC10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC10 : kotlin.m.f33901a;
            case 10:
                Object objC11 = ((C2074e) this.c).c(new io.mimi.sdk.profile.onboarding.o(interfaceC2084j, (io.mimi.sdk.profile.onboarding.p) this.f31479b), continuation);
                return objC11 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC11 : kotlin.m.f33901a;
            case 11:
                Object objC12 = ((C2074e) this.c).c(new io.mimi.sdk.profile.personalized.f(interfaceC2084j, (io.mimi.sdk.profile.personalized.g) this.f31479b), continuation);
                return objC12 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC12 : kotlin.m.f33901a;
            case 12:
                Object objC13 = ((C2114y0) this.c).c(new io.mimi.sdk.profile.repository.a(interfaceC2084j, (io.mimi.sdk.profile.repository.b) this.f31479b), continuation);
                return objC13 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC13 : kotlin.m.f33901a;
            case 13:
                Object objC14 = this.c.c(new io.mimi.sdk.testflow.steps.explanation.g(interfaceC2084j, (io.mimi.sdk.testflow.steps.explanation.h) this.f31479b), continuation);
                return objC14 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC14 : kotlin.m.f33901a;
            default:
                Object objC15 = this.c.c(new io.mimi.sdk.testflow.steps.volumeadjustmentinfo.e(interfaceC2084j, (io.mimi.sdk.testflow.steps.volumeadjustmentinfo.f) this.f31479b), continuation);
                return objC15 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC15 : kotlin.m.f33901a;
        }
    }
}
