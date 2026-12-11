package androidx.compose.foundation.pager;

import androidx.compose.animation.Q;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.O;
import androidx.compose.animation.core.Y;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.ui.platform.AbstractC0801d0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y f9103a = AbstractC0374b.x(500, 0, AbstractC0393v.f8275d, 2);

    public static androidx.compose.foundation.gestures.snapping.c a(o oVar, C0691n c0691n) {
        c0691n.U(-194065136);
        n nVar = new n();
        androidx.compose.animation.core.r rVarA = Q.a(c0691n);
        O oW = AbstractC0374b.w(5, null);
        T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
        Y y6 = f9103a;
        Object[] objArr = {oVar, y6, rVarA, oW, nVar, bVar};
        c0691n.U(-568225417);
        boolean zF = false;
        for (int i3 = 0; i3 < 6; i3++) {
            zF |= c0691n.f(objArr[i3]);
        }
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            androidx.compose.foundation.gestures.snapping.c cVar = new androidx.compose.foundation.gestures.snapping.c(new X1.b(oVar, rVarA, nVar), y6, rVarA, oW);
            c0691n.d0(cVar);
            objJ = cVar;
        }
        c0691n.q(false);
        androidx.compose.foundation.gestures.snapping.c cVar2 = (androidx.compose.foundation.gestures.snapping.c) objJ;
        c0691n.q(false);
        return cVar2;
    }
}
