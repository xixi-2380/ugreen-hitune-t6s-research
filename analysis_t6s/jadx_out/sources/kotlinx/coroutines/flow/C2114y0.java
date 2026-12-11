package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2114y0 implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35266b;
    public final /* synthetic */ kotlin.a c;

    public /* synthetic */ C2114y0(Object obj, kotlin.a aVar, int i3) {
        this.f35265a = i3;
        this.f35266b = obj;
        this.c = aVar;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        switch (this.f35265a) {
            case 0:
                Object objA = kotlinx.coroutines.flow.internal.b.a((InterfaceC2082i[]) this.f35266b, FlowKt__ZipKt$nullArrayFactory$1.INSTANCE, new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2(null, (p051dc.p) this.c), interfaceC2084j, continuation);
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.m.f33901a;
            case 1:
                Object objC = ((kotlinx.coroutines.flow.internal.i) this.f35266b).c(new N(new Ref$BooleanRef(), interfaceC2084j, (Function2) this.c), continuation);
                return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
            default:
                Object objC2 = ((InterfaceC2082i) this.f35266b).c(new C2104t0(interfaceC2084j, (SuspendLambda) this.c), continuation);
                return objC2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC2 : kotlin.m.f33901a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2114y0(InterfaceC2082i interfaceC2082i, Function2 function2) {
        this.f35265a = 2;
        this.f35266b = interfaceC2082i;
        this.c = (SuspendLambda) function2;
    }
}
