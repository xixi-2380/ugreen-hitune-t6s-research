package com.ugreen.uikit.dialog;

import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.H0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1708g implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29742b;

    public /* synthetic */ C1708g(Object obj, int i3) {
        this.f29741a = i3;
        this.f29742b = obj;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        switch (this.f29741a) {
            case 0:
                Object objC = ((H0) this.f29742b).c(new C1707f(interfaceC2084j), continuation);
                return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
            case 1:
                Object objC2 = ((C1834b) this.f29742b).c(new io.mimi.sdk.core.internal.processing.recommendation.detection.k(interfaceC2084j), continuation);
                return objC2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC2 : kotlin.m.f33901a;
            case 2:
                Object objC3 = ((io.mimi.sdk.profile.onboarding.g) this.f29742b).c(new io.mimi.sdk.profile.processing.usecase.c(interfaceC2084j), continuation);
                return objC3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC3 : kotlin.m.f33901a;
            case 3:
                Object objC4 = ((io.mimi.sdk.profile.onboarding.g) this.f29742b).c(new io.mimi.sdk.profile.processing.usecase.f(interfaceC2084j), continuation);
                return objC4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC4 : kotlin.m.f33901a;
            case 4:
                Object objC5 = ((io.mimi.sdk.profile.onboarding.g) this.f29742b).c(new io.mimi.sdk.profile.processing.usecase.h(interfaceC2084j), continuation);
                return objC5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC5 : kotlin.m.f33901a;
            case 5:
                Object objC6 = ((io.mimi.sdk.profile.onboarding.g) this.f29742b).c(new io.mimi.sdk.profile.processing.usecase.j(interfaceC2084j), continuation);
                return objC6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC6 : kotlin.m.f33901a;
            case 6:
                Object objC7 = ((io.mimi.sdk.profile.onboarding.g) this.f29742b).c(new io.mimi.sdk.profile.usecase.b(interfaceC2084j), continuation);
                return objC7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC7 : kotlin.m.f33901a;
            case 7:
                Object objC8 = ((C1708g) this.f29742b).c(new io.mimi.sdk.profile.usecase.c(interfaceC2084j), continuation);
                return objC8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC8 : kotlin.m.f33901a;
            case 8:
                Object objC9 = ((io.mimi.sdk.profile.onboarding.g) this.f29742b).c(new io.mimi.sdk.profile.usecase.e(interfaceC2084j), continuation);
                return objC9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC9 : kotlin.m.f33901a;
            case 9:
                Object objC10 = ((io.mimi.sdk.profile.onboarding.g) this.f29742b).c(new io.mimi.sdk.profile.usecase.k(interfaceC2084j), continuation);
                return objC10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC10 : kotlin.m.f33901a;
            default:
                Object objEmit = interfaceC2084j.emit(this.f29742b, continuation);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : kotlin.m.f33901a;
        }
    }
}
