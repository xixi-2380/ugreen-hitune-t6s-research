package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.C2122k;

/* JADX INFO: renamed from: androidx.compose.material3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0647x implements InterfaceC0643w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.Y f10541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f10542b = C0663c.J(Boolean.FALSE, androidx.compose.runtime.T.f10671f);
    public C2122k c;

    public C0647x(androidx.compose.foundation.Y y6) {
        this.f10541a = y6;
    }

    @Override // androidx.compose.material3.InterfaceC0643w
    public final void a() {
        C2122k c2122k = this.c;
        if (c2122k != null) {
            c2122k.h(null);
        }
    }

    @Override // androidx.compose.material3.InterfaceC0643w
    public final Object b(MutatePriority mutatePriority, SuspendLambda suspendLambda) {
        Object objB = this.f10541a.b(mutatePriority, new BasicTooltipStateImpl$show$2(this, new BasicTooltipStateImpl$show$cancellableShow$1(this, null), null), suspendLambda);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : kotlin.m.f33901a;
    }

    @Override // androidx.compose.material3.InterfaceC0643w
    public final void dismiss() {
        this.f10542b.setValue(Boolean.FALSE);
    }

    @Override // androidx.compose.material3.InterfaceC0643w
    public final boolean isVisible() {
        return ((Boolean) this.f10542b.getValue()).booleanValue();
    }
}
