package androidx.compose.material.ripple;

import androidx.compose.foundation.P;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.node.D;
import com.yalantis.ucrop.view.CropImageView;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f9769a;

    public l(boolean z10, InterfaceC0662b0 interfaceC0662b0) {
        this.f9769a = new p(z10, interfaceC0662b0);
    }

    public abstract void e(androidx.compose.foundation.interaction.p pVar, B b10);

    public final void f(D d10, float f10, long j) {
        G.b bVar = d10.f11578a;
        p pVar = this.f9769a;
        boolean z10 = pVar.f9773a;
        float fA = Float.isNaN(f10) ? h.a(d10, z10, bVar.c()) : d10.k0(f10);
        float fFloatValue = ((Number) pVar.c.d()).floatValue();
        if (fFloatValue > CropImageView.DEFAULT_ASPECT_RATIO) {
            long jB = C0737u.b(fFloatValue, j);
            if (!z10) {
                G.e.Q(d10, jB, fA, 0L, null, 0, 124);
                return;
            }
            float fD = F.f.d(bVar.c());
            float fB = F.f.b(bVar.c());
            A3.a aVar = bVar.f2093b;
            long jF0 = aVar.F0();
            aVar.B0().m();
            ((A3.a) ((org.bouncycastle.jcajce.util.a) aVar.f49b).f36565b).B0().f(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fD, fB, 1);
            G.e.Q(d10, jB, fA, 0L, null, 0, 124);
            aVar.B0().h();
            aVar.Q0(jF0);
        }
    }

    public abstract void g(androidx.compose.foundation.interaction.p pVar);
}
