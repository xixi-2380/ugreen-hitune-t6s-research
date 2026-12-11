package io.mimi.sdk.profile.onboarding;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.C2074e;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2074e f31811b;

    public /* synthetic */ g(C2074e c2074e, int i3) {
        this.f31810a = i3;
        this.f31811b = c2074e;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        switch (this.f31810a) {
            case 0:
                Object objC = this.f31811b.c(new f(interfaceC2084j), continuation);
                return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
            case 1:
                Object objC2 = this.f31811b.c(new io.mimi.sdk.profile.personalized.b(interfaceC2084j), continuation);
                return objC2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC2 : kotlin.m.f33901a;
            case 2:
                Object objC3 = this.f31811b.c(new io.mimi.sdk.profile.personalized.c(interfaceC2084j), continuation);
                return objC3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC3 : kotlin.m.f33901a;
            case 3:
                Object objC4 = this.f31811b.c(new io.mimi.sdk.profile.personalized.d(interfaceC2084j), continuation);
                return objC4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC4 : kotlin.m.f33901a;
            case 4:
                Object objC5 = this.f31811b.c(new io.mimi.sdk.profile.personalized.e(interfaceC2084j), continuation);
                return objC5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC5 : kotlin.m.f33901a;
            case 5:
                Object objC6 = this.f31811b.c(new io.mimi.sdk.profile.processing.m(interfaceC2084j), continuation);
                return objC6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC6 : kotlin.m.f33901a;
            case 6:
                Object objC7 = this.f31811b.c(new io.mimi.sdk.profile.processing.n(interfaceC2084j), continuation);
                return objC7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC7 : kotlin.m.f33901a;
            case 7:
                Object objC8 = this.f31811b.c(new io.mimi.sdk.profile.processing.usecase.b(interfaceC2084j), continuation);
                return objC8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC8 : kotlin.m.f33901a;
            case 8:
                Object objC9 = this.f31811b.c(new io.mimi.sdk.profile.processing.usecase.e(interfaceC2084j), continuation);
                return objC9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC9 : kotlin.m.f33901a;
            case 9:
                Object objC10 = this.f31811b.c(new io.mimi.sdk.profile.processing.usecase.g(interfaceC2084j), continuation);
                return objC10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC10 : kotlin.m.f33901a;
            case 10:
                Object objC11 = this.f31811b.c(new io.mimi.sdk.profile.processing.usecase.i(interfaceC2084j), continuation);
                return objC11 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC11 : kotlin.m.f33901a;
            case 11:
                Object objC12 = this.f31811b.c(new io.mimi.sdk.profile.usecase.a(interfaceC2084j), continuation);
                return objC12 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC12 : kotlin.m.f33901a;
            case 12:
                Object objC13 = this.f31811b.c(new io.mimi.sdk.profile.usecase.d(interfaceC2084j), continuation);
                return objC13 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC13 : kotlin.m.f33901a;
            default:
                Object objC14 = this.f31811b.c(new io.mimi.sdk.profile.usecase.j(interfaceC2084j), continuation);
                return objC14 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC14 : kotlin.m.f33901a;
        }
    }
}
