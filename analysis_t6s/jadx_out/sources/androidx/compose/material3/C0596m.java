package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0596m implements androidx.compose.foundation.gestures.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0591l f10327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0601n f10328b;

    public C0596m(C0601n c0601n) {
        this.f10328b = c0601n;
        this.f10327a = new C0591l(c0601n, 0);
    }

    @Override // androidx.compose.foundation.gestures.I
    public final Object b(MutatePriority mutatePriority, Function2 function2, Continuation continuation) throws Throwable {
        Object objA = this.f10328b.a(mutatePriority, new AnchoredDraggableState$draggableState$1$drag$2(this, function2, null), (ContinuationImpl) continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.m.f33901a;
    }
}
