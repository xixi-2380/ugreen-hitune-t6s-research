package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.h f35254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35255b;
    public final Function2 c;

    public x(InterfaceC2084j interfaceC2084j, kotlin.coroutines.h hVar) {
        this.f35254a = hVar;
        this.f35255b = kotlinx.coroutines.internal.u.b(hVar);
        this.c = new UndispatchedContextCollector$emitRef$1(interfaceC2084j, null);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        Object objB = b.b(this.f35254a, obj, this.f35255b, this.c, continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : kotlin.m.f33901a;
    }
}
