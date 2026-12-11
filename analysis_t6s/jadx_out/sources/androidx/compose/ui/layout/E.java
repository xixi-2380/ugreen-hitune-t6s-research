package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0759p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.M f11470a;

    public E(androidx.compose.ui.node.M m2) {
        this.f11470a = m2;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final InterfaceC0759p H() {
        androidx.compose.ui.node.M mM0;
        if (!j()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.node.Y y6 = ((androidx.compose.ui.node.Y) this.f11470a.f11645i.f11682i.f11577z.f11667d).k;
        if (y6 == null || (mM0 = y6.M0()) == null) {
            return null;
        }
        return mM0.f11646l;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long K(long j) {
        return this.f11470a.f11645i.K(F.c.g(j, a()));
    }

    public final long a() {
        androidx.compose.ui.node.M m2 = this.f11470a;
        androidx.compose.ui.node.M mI = AbstractC0760q.i(m2);
        E e10 = mI.f11646l;
        int i3 = F.c.f1552e;
        long j = F.c.f1550b;
        return F.c.f(e(e10, j), m2.f11645i.e(mI.f11645i, j));
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long e(InterfaceC0759p interfaceC0759p, long j) {
        boolean z10 = interfaceC0759p instanceof E;
        androidx.compose.ui.node.M m2 = this.f11470a;
        if (!z10) {
            androidx.compose.ui.node.M mI = AbstractC0760q.i(m2);
            long jE = e(mI.f11646l, j);
            androidx.compose.ui.node.Y y6 = mI.f11645i;
            y6.getClass();
            return F.c.g(jE, y6.e(interfaceC0759p, F.c.f1550b));
        }
        androidx.compose.ui.node.M m3 = ((E) interfaceC0759p).f11470a;
        androidx.compose.ui.node.Y y10 = m3.f11645i;
        y10.V0();
        androidx.compose.ui.node.M mM0 = m2.f11645i.K0(y10).M0();
        if (mM0 != null) {
            long jE0 = m3.E0(mM0);
            long jK = ve.a.k(p078fc.b.X(F.c.d(j)), p078fc.b.X(F.c.e(j)));
            long jK2 = ve.a.k(((int) (jE0 >> 32)) + ((int) (jK >> 32)), ((int) (jE0 & 4294967295L)) + ((int) (jK & 4294967295L)));
            long jE1 = m2.E0(mM0);
            long jK3 = ve.a.k(((int) (jK2 >> 32)) - ((int) (jE1 >> 32)), ((int) (jK2 & 4294967295L)) - ((int) (jE1 & 4294967295L)));
            return p000a.a.b((int) (jK3 >> 32), (int) (jK3 & 4294967295L));
        }
        androidx.compose.ui.node.M mI2 = AbstractC0760q.i(m3);
        long jE2 = m3.E0(mI2);
        long j2 = mI2.j;
        long jK4 = ve.a.k(((int) (jE2 >> 32)) + ((int) (j2 >> 32)), ((int) (jE2 & 4294967295L)) + ((int) (j2 & 4294967295L)));
        long jK5 = ve.a.k(p078fc.b.X(F.c.d(j)), p078fc.b.X(F.c.e(j)));
        long jK6 = ve.a.k(((int) (jK4 >> 32)) + ((int) (jK5 >> 32)), ((int) (jK4 & 4294967295L)) + ((int) (jK5 & 4294967295L)));
        long jE3 = m2.E0(AbstractC0760q.i(m2));
        long j3 = AbstractC0760q.i(m2).j;
        long jK7 = ve.a.k(((int) (jE3 >> 32)) + ((int) (j3 >> 32)), ((int) (jE3 & 4294967295L)) + ((int) (j3 & 4294967295L)));
        long jK8 = ve.a.k(((int) (jK6 >> 32)) - ((int) (jK7 >> 32)), ((int) (jK6 & 4294967295L)) - ((int) (jK7 & 4294967295L)));
        androidx.compose.ui.node.Y y11 = AbstractC0760q.i(m2).f11645i.k;
        kotlin.jvm.internal.h.d(y11);
        androidx.compose.ui.node.Y y12 = mI2.f11645i.k;
        kotlin.jvm.internal.h.d(y12);
        return y11.e(y12, p000a.a.b((int) (jK8 >> 32), (int) (jK8 & 4294967295L)));
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final InterfaceC0759p h() {
        androidx.compose.ui.node.M mM0;
        if (!j()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.node.Y y6 = this.f11470a.f11645i.k;
        if (y6 == null || (mM0 = y6.M0()) == null) {
            return null;
        }
        return mM0.f11646l;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final boolean j() {
        return this.f11470a.f11645i.O0().f11766m;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long k() {
        androidx.compose.ui.node.M m2 = this.f11470a;
        return F0.a.a(m2.f11483a, m2.f11484b);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long m(long j) {
        return F.c.g(this.f11470a.f11645i.m(j), a());
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final void p(InterfaceC0759p interfaceC0759p, float[] fArr) {
        this.f11470a.f11645i.p(interfaceC0759p, fArr);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final long u(long j) {
        return this.f11470a.f11645i.u(F.c.g(j, a()));
    }

    @Override // androidx.compose.ui.layout.InterfaceC0759p
    public final F.d y(InterfaceC0759p interfaceC0759p, boolean z10) {
        return this.f11470a.f11645i.y(interfaceC0759p, z10);
    }
}
