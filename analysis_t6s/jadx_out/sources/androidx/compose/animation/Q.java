package androidx.compose.animation;

import android.view.ViewConfiguration;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0801d0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f8118a = ViewConfiguration.getScrollFriction();

    public static final androidx.compose.animation.core.r a(InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(904445851);
        T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
        Float fValueOf = Float.valueOf(bVar.b());
        c0691n.U(1157296644);
        boolean zF = c0691n.f(fValueOf);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new androidx.compose.animation.core.r(new P(bVar));
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        androidx.compose.animation.core.r rVar = (androidx.compose.animation.core.r) objJ;
        c0691n.q(false);
        return rVar;
    }
}
