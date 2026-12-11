package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.G;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.InterfaceC0751h;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.node.D;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.node.InterfaceC0788u;
import androidx.compose.ui.node.L;
import androidx.compose.ui.o;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends o implements InterfaceC0788u, InterfaceC0781m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.ui.graphics.painter.b f11054n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11055o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.compose.ui.e f11056p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InterfaceC0751h f11057q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11058r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AbstractC0738v f11059s;

    public static boolean O0(long j) {
        if (F.f.a(j, F.f.c)) {
            return false;
        }
        float fB = F.f.b(j);
        return (Float.isInfinite(fB) || Float.isNaN(fB)) ? false : true;
    }

    public static boolean P0(long j) {
        if (F.f.a(j, F.f.c)) {
            return false;
        }
        float fD = F.f.d(j);
        return (Float.isInfinite(fD) || Float.isNaN(fD)) ? false : true;
    }

    @Override // androidx.compose.ui.o
    public final boolean C0() {
        return false;
    }

    public final boolean M0() {
        return this.f11055o && this.f11054n.c() != F.f.c;
    }

    public final long Q0(long j) {
        boolean z10 = false;
        boolean z11 = T.a.e(j) && T.a.d(j);
        if (T.a.g(j) && T.a.f(j)) {
            z10 = true;
        }
        if ((!M0() && z11) || z10) {
            return T.a.b(T.a.i(j), j, 0, T.a.h(j), 0, 10);
        }
        long jC = this.f11054n.c();
        long jA = com.bumptech.glide.d.a(kotlin.reflect.full.a.n(P0(jC) ? p078fc.b.X(F.f.d(jC)) : T.a.k(j), j), kotlin.reflect.full.a.m(O0(jC) ? p078fc.b.X(F.f.b(jC)) : T.a.j(j), j));
        if (M0()) {
            long jA2 = com.bumptech.glide.d.a(!P0(this.f11054n.c()) ? F.f.d(jA) : F.f.d(this.f11054n.c()), !O0(this.f11054n.c()) ? F.f.b(jA) : F.f.b(this.f11054n.c()));
            jA = (F.f.d(jA) == CropImageView.DEFAULT_ASPECT_RATIO || F.f.b(jA) == CropImageView.DEFAULT_ASPECT_RATIO) ? F.f.f1565b : AbstractC0760q.p(jA2, this.f11057q.a(jA2, jA));
        }
        return T.a.b(kotlin.reflect.full.a.n(p078fc.b.X(F.f.d(jA)), j), j, 0, kotlin.reflect.full.a.m(p078fc.b.X(F.f.b(jA)), j), 0, 10);
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int d(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        if (!M0()) {
            return interfaceC0755l.A(i3);
        }
        long jQ0 = Q0(kotlin.reflect.full.a.b(0, i3, 7));
        return Math.max(T.a.k(jQ0), interfaceC0755l.A(i3));
    }

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(D d10) {
        G.b bVar = d10.f11578a;
        long jC = this.f11054n.c();
        long jA = com.bumptech.glide.d.a(P0(jC) ? F.f.d(jC) : F.f.d(bVar.c()), O0(jC) ? F.f.b(jC) : F.f.b(bVar.c()));
        long jP = (F.f.d(bVar.c()) == CropImageView.DEFAULT_ASPECT_RATIO || F.f.b(bVar.c()) == CropImageView.DEFAULT_ASPECT_RATIO) ? F.f.f1565b : AbstractC0760q.p(jA, this.f11057q.a(jA, bVar.c()));
        long jA2 = ((androidx.compose.ui.i) this.f11056p).a(F0.a.a(p078fc.b.X(F.f.d(jP)), p078fc.b.X(F.f.b(jP))), F0.a.a(p078fc.b.X(F.f.d(bVar.c())), p078fc.b.X(F.f.b(bVar.c()))), d10.getLayoutDirection());
        int i3 = T.i.c;
        float f10 = (int) (jA2 >> 32);
        float f11 = (int) (jA2 & 4294967295L);
        ((org.bouncycastle.jcajce.util.a) bVar.f2093b.f49b).Q(f10, f11);
        androidx.compose.ui.graphics.painter.b bVar2 = this.f11054n;
        float f12 = this.f11058r;
        AbstractC0738v abstractC0738v = this.f11059s;
        if (bVar2.c != f12) {
            bVar2.a(f12);
            bVar2.c = f12;
        }
        if (!kotlin.jvm.internal.h.b(bVar2.f11256b, abstractC0738v)) {
            bVar2.b(abstractC0738v);
            bVar2.f11256b = abstractC0738v;
        }
        LayoutDirection layoutDirection = d10.getLayoutDirection();
        if (bVar2.f11257d != layoutDirection) {
            bVar2.f11257d = layoutDirection;
        }
        float fD = F.f.d(bVar.c()) - F.f.d(jP);
        float fB = F.f.b(bVar.c()) - F.f.b(jP);
        ((org.bouncycastle.jcajce.util.a) bVar.f2093b.f49b).H(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fD, fB);
        if (f12 > CropImageView.DEFAULT_ASPECT_RATIO && F.f.d(jP) > CropImageView.DEFAULT_ASPECT_RATIO && F.f.b(jP) > CropImageView.DEFAULT_ASPECT_RATIO) {
            bVar2.d(d10);
        }
        ((org.bouncycastle.jcajce.util.a) bVar.f2093b.f49b).H(-0.0f, -0.0f, -fD, -fB);
        ((org.bouncycastle.jcajce.util.a) bVar.f2093b.f49b).Q(-f10, -f11);
        d10.a();
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int p(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        if (!M0()) {
            return interfaceC0755l.t(i3);
        }
        long jQ0 = Q0(kotlin.reflect.full.a.b(i3, 0, 13));
        return Math.max(T.a.j(jQ0), interfaceC0755l.t(i3));
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int r(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        if (!M0()) {
            return interfaceC0755l.B(i3);
        }
        long jQ0 = Q0(kotlin.reflect.full.a.b(0, i3, 7));
        return Math.max(T.a.k(jQ0), interfaceC0755l.B(i3));
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final int s(L l3, InterfaceC0755l interfaceC0755l, int i3) {
        if (!M0()) {
            return interfaceC0755l.d(i3);
        }
        long jQ0 = Q0(kotlin.reflect.full.a.b(i3, 0, 13));
        return Math.max(T.a.j(jQ0), interfaceC0755l.d(i3));
    }

    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final I t(J j, G g3, long j2) {
        final V vC = g3.C(Q0(j2));
        return j.S(vC.f11483a, vC.f11484b, E.J(), new Function1() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return m.f33901a;
            }

            public final void invoke(U u3) {
                U.g(u3, vC, 0, 0);
            }
        });
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f11054n + ", sizeToIntrinsics=" + this.f11055o + ", alignment=" + this.f11056p + ", alpha=" + this.f11058r + ", colorFilter=" + this.f11059s + ')';
    }
}
