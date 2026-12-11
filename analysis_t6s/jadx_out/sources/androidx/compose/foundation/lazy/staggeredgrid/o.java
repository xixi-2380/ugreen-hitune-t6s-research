package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.foundation.lazy.layout.G;
import androidx.compose.runtime.C0676f0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f9051a;

    public o(r rVar) {
        this.f9051a = rVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final boolean a() {
        return this.f9051a.a();
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final Object b(int i3, Continuation continuation) {
        X1.b bVar = r.f9053t;
        r rVar = this.f9051a;
        rVar.getClass();
        Object objD = rVar.d(MutatePriority.Default, new LazyStaggeredGridState$scrollToItem$2(rVar, i3, 0, null), continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.m mVar = kotlin.m.f33901a;
        if (objD != coroutineSingletons) {
            objD = mVar;
        }
        return objD == coroutineSingletons ? objD : mVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final Object c(float f10, Continuation continuation) {
        Object objE = AbstractC0424e.e(this.f9051a, f10, AbstractC0374b.w(7, null), (SuspendLambda) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final int d() {
        return ((C0676f0) this.f9051a.f9054a.f9048f).k();
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final int e() {
        return ((C0676f0) this.f9051a.f9054a.f9047e).k();
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final androidx.compose.ui.semantics.b f() {
        return new androidx.compose.ui.semantics.b(-1, -1);
    }
}
