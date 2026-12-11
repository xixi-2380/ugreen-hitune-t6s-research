package com.ugreen.device.manager;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2082i f28183b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ c(int i3, Object obj, Function1 function1) {
        this.f28182a = i3;
        this.f28183b = (InterfaceC2082i) obj;
        this.c = function1;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        switch (this.f28182a) {
            case 0:
                Object objC = this.f28183b.c(new b(interfaceC2084j, this.c), continuation);
                return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
            default:
                Object objC2 = this.f28183b.c(new k(interfaceC2084j, this.c), continuation);
                return objC2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC2 : kotlin.m.f33901a;
        }
    }
}
