package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.foundation.lazy.layout.G;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f8823a;

    public C(A a2) {
        this.f8823a = a2;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final boolean a() {
        return this.f8823a.a();
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final Object b(int i3, Continuation continuation) {
        Object objI = A.i(this.f8823a, i3, (SuspendLambda) continuation);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final Object c(float f10, Continuation continuation) {
        Object objE = AbstractC0424e.e(this.f8823a, f10, AbstractC0374b.w(7, null), (SuspendLambda) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final int d() {
        return this.f8823a.f8803a.c.k();
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final int e() {
        return this.f8823a.g();
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final androidx.compose.ui.semantics.b f() {
        return new androidx.compose.ui.semantics.b(-1, -1);
    }
}
