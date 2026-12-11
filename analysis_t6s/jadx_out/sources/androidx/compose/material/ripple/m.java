package androidx.compose.material.ripple;

import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.Y;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y f9770a = new Y(15, AbstractC0393v.f8275d, 2);

    public static final d a(boolean z10, float f10, long j, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1635163520);
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 4) != 0) {
            j = C0737u.f11263f;
        }
        InterfaceC0662b0 interfaceC0662b0N = C0663c.N(new C0737u(j), c0691n);
        Boolean boolValueOf = Boolean.valueOf(z10);
        T.e eVar = new T.e(f10);
        c0691n.U(511388516);
        boolean zF = c0691n.f(boolValueOf) | c0691n.f(eVar);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new d(z10, f10, interfaceC0662b0N);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        d dVar = (d) objJ;
        c0691n.q(false);
        return dVar;
    }
}
