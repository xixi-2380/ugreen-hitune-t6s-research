package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.rnmodule.ear.ai.r;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f29488b;

    public /* synthetic */ m(n nVar, int i3) {
        this.f29487a = i3;
        this.f29488b = nVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        switch (this.f29487a) {
            case 0:
                Object objEmit = this.f29488b.f29489a.emit((r) obj, continuation);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : kotlin.m.f33901a;
            case 1:
                Object objEmit2 = this.f29488b.f29489a.emit((r) obj, continuation);
                return objEmit2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit2 : kotlin.m.f33901a;
            case 2:
                Object objEmit3 = this.f29488b.f29489a.emit((r) obj, continuation);
                return objEmit3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit3 : kotlin.m.f33901a;
            case 3:
                Object objEmit4 = this.f29488b.f29489a.emit((r) obj, continuation);
                return objEmit4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit4 : kotlin.m.f33901a;
            default:
                Object objEmit5 = this.f29488b.f29489a.emit((r) obj, continuation);
                return objEmit5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit5 : kotlin.m.f33901a;
        }
    }
}
