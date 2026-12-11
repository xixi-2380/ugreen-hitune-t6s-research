package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Continuation[] f35226a = new Continuation[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35227b;
    public static final com.ugreen.unisdk.h6magic.custom.ota.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35228d;

    static {
        int i3 = 17;
        f35227b = new com.ugreen.unisdk.h6magic.custom.ota.e("NULL", i3);
        c = new com.ugreen.unisdk.h6magic.custom.ota.e("UNINITIALIZED", i3);
        f35228d = new com.ugreen.unisdk.h6magic.custom.ota.e("DONE", i3);
    }

    public static final Object a(InterfaceC2082i[] interfaceC2082iArr, p051dc.a aVar, p051dc.o oVar, InterfaceC2084j interfaceC2084j, Continuation continuation) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(interfaceC2082iArr, aVar, oVar, interfaceC2084j, null);
        o oVar2 = new o(continuation, continuation.getContext());
        Object objC = p195p6.a.C(oVar2, oVar2, combineKt$combineInternal$2);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
    }

    public static final Object b(kotlin.coroutines.h hVar, Object obj, Object obj2, Function2 function2, Continuation frame) {
        Object objInvoke;
        Object objC = kotlinx.coroutines.internal.u.c(hVar, obj2);
        try {
            v vVar = new v(frame, hVar);
            if (function2 == null) {
                objInvoke = J.c.g0(function2, obj, vVar);
            } else {
                kotlin.jvm.internal.n.e(2, function2);
                objInvoke = function2.invoke(obj, vVar);
            }
            kotlinx.coroutines.internal.u.a(hVar, objC);
            if (objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED) {
                kotlin.jvm.internal.h.g(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th) {
            kotlinx.coroutines.internal.u.a(hVar, objC);
            throw th;
        }
    }
}
