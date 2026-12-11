package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2082i f35268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2082i f35269b;
    public final /* synthetic */ SuspendLambda c;

    /* JADX WARN: Multi-variable type inference failed */
    public z0(InterfaceC2082i interfaceC2082i, InterfaceC2082i interfaceC2082i2, p051dc.o oVar) {
        this.f35268a = interfaceC2082i;
        this.f35269b = interfaceC2082i2;
        this.c = (SuspendLambda) oVar;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [dc.o, kotlin.coroutines.jvm.internal.SuspendLambda] */
    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objA = kotlinx.coroutines.flow.internal.b.a(new InterfaceC2082i[]{this.f35268a, this.f35269b}, FlowKt__ZipKt$nullArrayFactory$1.INSTANCE, new FlowKt__ZipKt$combine$1$1(this.c, null), interfaceC2084j, continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.m.f33901a;
    }
}
