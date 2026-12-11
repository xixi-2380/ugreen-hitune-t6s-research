package io.mimi.sdk.profile.cards;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.mimi.sdk.profile.usecase.h f31752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f31753b;

    public h(io.mimi.sdk.profile.usecase.h hVar, i iVar) {
        this.f31752a = hVar;
        this.f31753b = iVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objC = this.f31752a.c(new g(interfaceC2084j, this.f31753b), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
    }
}
