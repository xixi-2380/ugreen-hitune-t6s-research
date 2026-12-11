package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.foundation.lazy.layout.G;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f9084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9085b;

    public c(o oVar, boolean z10) {
        this.f9084a = oVar;
        this.f9085b = z10;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final boolean a() {
        return this.f9084a.a();
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final Object b(int i3, Continuation continuation) {
        o oVar = this.f9084a;
        oVar.getClass();
        Object objD = oVar.d(MutatePriority.Default, new PagerState$scrollToPage$2(oVar, CropImageView.DEFAULT_ASPECT_RATIO, i3, null), continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.m mVar = kotlin.m.f33901a;
        if (objD != coroutineSingletons) {
            objD = mVar;
        }
        return objD == coroutineSingletons ? objD : mVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final Object c(float f10, Continuation continuation) {
        Object objE = AbstractC0424e.e(this.f9084a, f10, AbstractC0374b.w(7, null), (SuspendLambda) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final int d() {
        return this.f9084a.f9131g;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final int e() {
        return this.f9084a.f9130f;
    }

    @Override // androidx.compose.foundation.lazy.layout.G
    public final androidx.compose.ui.semantics.b f() {
        boolean z10 = this.f9085b;
        o oVar = this.f9084a;
        return z10 ? new androidx.compose.ui.semantics.b(oVar.j(), 1) : new androidx.compose.ui.semantics.b(1, oVar.j());
    }
}
