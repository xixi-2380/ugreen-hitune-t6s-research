package com.ugreen.iot.ui.dev;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2082i f28481b;

    public /* synthetic */ J(InterfaceC2082i interfaceC2082i, int i3) {
        this.f28480a = i3;
        this.f28481b = interfaceC2082i;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        switch (this.f28480a) {
            case 0:
                Object objC = this.f28481b.c(new I(interfaceC2084j), continuation);
                return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
            case 1:
                Object objC2 = this.f28481b.c(new com.ugreen.iot.viewModel.D(interfaceC2084j), continuation);
                return objC2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC2 : kotlin.m.f33901a;
            default:
                Object objC3 = this.f28481b.c(new io.mimi.sdk.profile.processing.usecase.d(interfaceC2084j), continuation);
                return objC3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC3 : kotlin.m.f33901a;
        }
    }
}
