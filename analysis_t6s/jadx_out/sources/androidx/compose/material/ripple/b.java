package androidx.compose.material.ripple;

import androidx.compose.animation.core.C0373a;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0710u0;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.snapshots.x;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.node.D;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.Map;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends l implements InterfaceC0710u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9735b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0662b0 f9736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC0662b0 f9737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f9738f;

    public b(boolean z10, float f10, InterfaceC0662b0 interfaceC0662b0, InterfaceC0662b0 interfaceC0662b1) {
        super(z10, interfaceC0662b1);
        this.f9735b = z10;
        this.c = f10;
        this.f9736d = interfaceC0662b0;
        this.f9737e = interfaceC0662b1;
        this.f9738f = new s();
    }

    @Override // androidx.compose.foundation.P
    public final void a(D d10) {
        b bVar = this;
        D d11 = d10;
        G.b bVar2 = d11.f11578a;
        long j = ((C0737u) bVar.f9736d.getValue()).f11265a;
        d11.a();
        bVar.f(d11, bVar.c, j);
        Iterator it = bVar.f9738f.f10954b.iterator();
        while (((x) it).hasNext()) {
            g gVar = (g) ((Map.Entry) ((x) it).next()).getValue();
            float f10 = ((f) bVar.f9737e.getValue()).f9746d;
            if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
                long jB = C0737u.b(f10, j);
                C0373a c0373a = gVar.f9754i;
                boolean z10 = gVar.c;
                float f11 = gVar.f9748b;
                if (gVar.f9749d == null) {
                    long jC = bVar2.c();
                    float f12 = h.f9756a;
                    gVar.f9749d = Float.valueOf(Math.max(F.f.d(jC), F.f.b(jC)) * 0.3f);
                }
                if (gVar.f9750e == null) {
                    gVar.f9750e = Float.isNaN(f11) ? Float.valueOf(h.a(d11, z10, bVar2.c())) : Float.valueOf(d11.k0(f11));
                }
                if (gVar.f9747a == null) {
                    gVar.f9747a = new F.c(bVar2.t0());
                }
                if (gVar.f9751f == null) {
                    gVar.f9751f = new F.c(p000a.a.b(F.f.d(bVar2.c()) / 2.0f, F.f.b(bVar2.c()) / 2.0f));
                }
                float fFloatValue = (!((Boolean) gVar.f9755l.getValue()).booleanValue() || ((Boolean) gVar.k.getValue()).booleanValue()) ? ((Number) gVar.f9752g.d()).floatValue() : 1.0f;
                Float f13 = gVar.f9749d;
                kotlin.jvm.internal.h.d(f13);
                float fFloatValue2 = f13.floatValue();
                Float f14 = gVar.f9750e;
                kotlin.jvm.internal.h.d(f14);
                float fK = ve.a.K(fFloatValue2, f14.floatValue(), ((Number) gVar.f9753h.d()).floatValue());
                F.c cVar = gVar.f9747a;
                kotlin.jvm.internal.h.d(cVar);
                float fD = F.c.d(cVar.f1553a);
                F.c cVar2 = gVar.f9751f;
                kotlin.jvm.internal.h.d(cVar2);
                float fK2 = ve.a.K(fD, F.c.d(cVar2.f1553a), ((Number) c0373a.d()).floatValue());
                F.c cVar3 = gVar.f9747a;
                kotlin.jvm.internal.h.d(cVar3);
                float fE = F.c.e(cVar3.f1553a);
                F.c cVar4 = gVar.f9751f;
                kotlin.jvm.internal.h.d(cVar4);
                long jB2 = p000a.a.b(fK2, ve.a.K(fE, F.c.e(cVar4.f1553a), ((Number) c0373a.d()).floatValue()));
                long jB3 = C0737u.b(C0737u.d(jB) * fFloatValue, jB);
                if (z10) {
                    float fD2 = F.f.d(bVar2.c());
                    float fB = F.f.b(bVar2.c());
                    A3.a aVar = bVar2.f2093b;
                    long jF0 = aVar.F0();
                    aVar.B0().m();
                    ((A3.a) ((org.bouncycastle.jcajce.util.a) aVar.f49b).f36565b).B0().f(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fD2, fB, 1);
                    G.e.Q(d10, jB3, fK, jB2, null, 0, 120);
                    aVar.B0().h();
                    aVar.Q0(jF0);
                } else {
                    G.e.Q(d10, jB3, fK, jB2, null, 0, 120);
                }
            }
            d11 = d10;
            bVar2 = bVar2;
            j = j;
            bVar = this;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
        this.f9738f.clear();
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        this.f9738f.clear();
    }

    @Override // androidx.compose.material.ripple.l
    public final void e(androidx.compose.foundation.interaction.p pVar, B b10) {
        s sVar = this.f9738f;
        Iterator it = sVar.f10954b.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((Map.Entry) it.next()).getValue();
            gVar.f9755l.setValue(Boolean.TRUE);
            gVar.j.Y(kotlin.m.f33901a);
        }
        boolean z10 = this.f9735b;
        g gVar2 = new g(z10 ? new F.c(pVar.f8575a) : null, this.c, z10);
        sVar.put(pVar, gVar2);
        kotlinx.coroutines.D.A(b10, null, null, new CommonRippleIndicationInstance$addRipple$2(gVar2, this, pVar, null), 3);
    }

    @Override // androidx.compose.material.ripple.l
    public final void g(androidx.compose.foundation.interaction.p pVar) {
        g gVar = (g) this.f9738f.get(pVar);
        if (gVar != null) {
            gVar.f9755l.setValue(Boolean.TRUE);
            gVar.j.Y(kotlin.m.f33901a);
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
    }
}
