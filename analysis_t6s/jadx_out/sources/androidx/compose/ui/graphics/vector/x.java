package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends androidx.compose.ui.graphics.painter.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f11350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f11351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f11352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0676f0 f11353i;
    public float j;
    public AbstractC0738v k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11354l;

    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1, kotlin.jvm.internal.Lambda] */
    public x(b bVar) {
        F.f fVar = new F.f(F.f.f1565b);
        T t3 = T.f10671f;
        this.f11350f = C0663c.J(fVar, t3);
        this.f11351g = C0663c.J(Boolean.FALSE, t3);
        q qVar = new q(bVar);
        qVar.f11339f = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m305invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m305invoke() {
                x xVar = this.this$0;
                if (xVar.f11354l == xVar.f11353i.k()) {
                    x xVar2 = this.this$0;
                    xVar2.f11353i.l(xVar2.f11353i.k() + 1);
                }
            }
        };
        this.f11352h = qVar;
        this.f11353i = C0663c.I(0);
        this.j = 1.0f;
        this.f11354l = -1;
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final void a(float f10) {
        this.j = f10;
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final void b(AbstractC0738v abstractC0738v) {
        this.k = abstractC0738v;
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final long c() {
        return ((F.f) this.f11350f.getValue()).f1567a;
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final void d(G.e eVar) {
        AbstractC0738v abstractC0738v = this.k;
        q qVar = this.f11352h;
        if (abstractC0738v == null) {
            abstractC0738v = (AbstractC0738v) qVar.f11340g.getValue();
        }
        if (((Boolean) this.f11351g.getValue()).booleanValue() && eVar.getLayoutDirection() == LayoutDirection.Rtl) {
            long jT0 = eVar.t0();
            A3.a aVarN0 = eVar.n0();
            long jF0 = aVarN0.F0();
            aVarN0.B0().m();
            ((org.bouncycastle.jcajce.util.a) aVarN0.f49b).O(-1.0f, 1.0f, jT0);
            qVar.e(eVar, this.j, abstractC0738v);
            aVarN0.B0().h();
            aVarN0.Q0(jF0);
        } else {
            qVar.e(eVar, this.j, abstractC0738v);
        }
        this.f11354l = this.f11353i.k();
    }
}
