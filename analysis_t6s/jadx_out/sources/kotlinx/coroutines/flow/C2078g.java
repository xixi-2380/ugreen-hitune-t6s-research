package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2078g implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2082i f35218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f35219b;
    public final Function2 c;

    public C2078g(InterfaceC2082i interfaceC2082i, Function1 function1, Function2 function2) {
        this.f35218a = interfaceC2082i;
        this.f35219b = function1;
        this.c = function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ugreen.unisdk.h6magic.custom.ota.e] */
    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = kotlinx.coroutines.flow.internal.b.f35227b;
        Object objC = this.f35218a.c(new C2076f(this, ref$ObjectRef, interfaceC2084j), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
    }
}
