package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35308a = new com.ugreen.unisdk.h6magic.custom.ota.e("NO_THREAD_ELEMENTS", 17);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Function2 f35309b = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, kotlin.coroutines.f fVar) {
            if (!(fVar instanceof z0)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? fVar : Integer.valueOf(iIntValue + 1);
        }
    };
    public static final Function2 c = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // kotlin.jvm.functions.Function2
        public final z0 invoke(z0 z0Var, kotlin.coroutines.f fVar) {
            if (z0Var != null) {
                return z0Var;
            }
            if (fVar instanceof z0) {
                return (z0) fVar;
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Function2 f35310d = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // kotlin.jvm.functions.Function2
        public final y invoke(y yVar, kotlin.coroutines.f fVar) {
            if (fVar instanceof z0) {
                z0 z0Var = (z0) fVar;
                Object objB0 = z0Var.b0(yVar.f35316a);
                Object[] objArr = yVar.f35317b;
                int i3 = yVar.f35318d;
                objArr[i3] = objB0;
                z0[] z0VarArr = yVar.c;
                yVar.f35318d = i3 + 1;
                z0VarArr[i3] = z0Var;
            }
            return yVar;
        }
    };

    public static final void a(kotlin.coroutines.h hVar, Object obj) {
        if (obj == f35308a) {
            return;
        }
        if (!(obj instanceof y)) {
            Object objFold = hVar.fold(null, c);
            kotlin.jvm.internal.h.e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((v) ((z0) objFold)).b(obj);
            return;
        }
        y yVar = (y) obj;
        z0[] z0VarArr = yVar.c;
        int length = z0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i3 = length - 1;
            z0 z0Var = z0VarArr[length];
            kotlin.jvm.internal.h.d(z0Var);
            ((v) z0Var).b(yVar.f35317b[length]);
            if (i3 < 0) {
                return;
            } else {
                length = i3;
            }
        }
    }

    public static final Object b(kotlin.coroutines.h hVar) {
        Object objFold = hVar.fold(0, f35309b);
        kotlin.jvm.internal.h.d(objFold);
        return objFold;
    }

    public static final Object c(kotlin.coroutines.h hVar, Object obj) {
        if (obj == null) {
            obj = b(hVar);
        }
        if (obj == 0) {
            return f35308a;
        }
        return obj instanceof Integer ? hVar.fold(new y(((Number) obj).intValue(), hVar), f35310d) : ((v) ((z0) obj)).b0(hVar);
    }
}
