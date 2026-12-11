package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f11623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11624b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11630i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11633n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public G f11635p;
    public LayoutNode$LayoutState c = LayoutNode$LayoutState.Idle;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I f11634o = new I(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f11636q = kotlin.reflect.full.a.b(0, 0, 15);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p051dc.a f11637r = new p051dc.a() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performMeasureBlock$1
        {
            super(0);
        }

        @Override // p051dc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m320invoke();
            return kotlin.m.f33901a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m320invoke() {
            this.this$0.a().C(this.this$0.f11636q);
        }
    };

    public J(B b10) {
        this.f11623a = b10;
    }

    public final Y a() {
        return (Y) this.f11623a.f11577z.f11667d;
    }

    public final void b(int i3) {
        int i10 = this.f11633n;
        this.f11633n = i3;
        if ((i10 == 0) != (i3 == 0)) {
            B bP = this.f11623a.p();
            J j = bP != null ? bP.f11548A : null;
            if (j != null) {
                if (i3 == 0) {
                    j.b(j.f11633n - 1);
                } else {
                    j.b(j.f11633n + 1);
                }
            }
        }
    }

    public final void c(boolean z10) {
        if (this.f11632m != z10) {
            this.f11632m = z10;
            if (z10 && !this.f11631l) {
                b(this.f11633n + 1);
            } else {
                if (z10 || this.f11631l) {
                    return;
                }
                b(this.f11633n - 1);
            }
        }
    }

    public final void d(boolean z10) {
        if (this.f11631l != z10) {
            this.f11631l = z10;
            if (z10 && !this.f11632m) {
                b(this.f11633n + 1);
            } else {
                if (z10 || this.f11632m) {
                    return;
                }
                b(this.f11633n - 1);
            }
        }
    }

    public final void e() {
        I i3 = this.f11634o;
        J j = i3.f11605E;
        Object obj = i3.f11615q;
        B b10 = this.f11623a;
        if ((obj != null || j.a().q() != null) && i3.f11614p) {
            i3.f11614p = false;
            i3.f11615q = j.a().q();
            B bP = b10.p();
            if (bP != null) {
                B.O(bP, false, 3);
            }
        }
        G g3 = this.f11635p;
        if (g3 != null) {
            J j2 = g3.x;
            if (g3.f11598v == null) {
                M mM0 = j2.a().M0();
                kotlin.jvm.internal.h.d(mM0);
                if (mM0.f11645i.q() == null) {
                    return;
                }
            }
            if (g3.f11597u) {
                g3.f11597u = false;
                M mM1 = j2.a().M0();
                kotlin.jvm.internal.h.d(mM1);
                g3.f11598v = mM1.f11645i.q();
                if (E.w(b10)) {
                    B bP2 = b10.p();
                    if (bP2 != null) {
                        B.O(bP2, false, 3);
                        return;
                    }
                    return;
                }
                B bP3 = b10.p();
                if (bP3 != null) {
                    B.M(bP3, false, 3);
                }
            }
        }
    }
}
