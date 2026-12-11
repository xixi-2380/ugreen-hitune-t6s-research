package androidx.compose.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8392a = new a0();

    @Override // androidx.compose.foundation.d0
    public final boolean a() {
        return false;
    }

    @Override // androidx.compose.foundation.d0
    public final androidx.compose.ui.p b() {
        return androidx.compose.ui.m.f11532a;
    }

    @Override // androidx.compose.foundation.d0
    public final long c(long j, int i3, Function1 function1) {
        return ((F.c) function1.invoke(new F.c(j))).f1553a;
    }

    @Override // androidx.compose.foundation.d0
    public final Object d(long j, Function2 function2, Continuation continuation) {
        Object objInvoke = function2.invoke(new T.o(j), continuation);
        return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : kotlin.m.f33901a;
    }
}
