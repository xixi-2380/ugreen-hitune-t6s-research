package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements I, C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b0 f8454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Q f8455b;

    @Override // androidx.compose.foundation.gestures.C
    public final void a(float f10) {
        b0 b0Var = this.f8454a;
        b0Var.a(this.f8455b, b0Var.d(f10), 1);
    }

    @Override // androidx.compose.foundation.gestures.I
    public final Object b(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objD = this.f8454a.f8502a.d(mutatePriority, new ScrollDraggableState$drag$2(this, function2, null), continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }
}
