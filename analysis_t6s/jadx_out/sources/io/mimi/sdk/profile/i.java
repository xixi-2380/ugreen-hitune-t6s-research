package io.mimi.sdk.profile;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2082i f31768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f31769b;

    public i(InterfaceC2082i interfaceC2082i, j jVar) {
        this.f31768a = interfaceC2082i;
        this.f31769b = jVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objC = this.f31768a.c(new h(interfaceC2084j, this.f31769b), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
    }
}
