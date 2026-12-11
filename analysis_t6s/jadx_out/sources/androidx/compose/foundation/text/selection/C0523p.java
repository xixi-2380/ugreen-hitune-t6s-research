package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.AbstractC0498e;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0523p implements InterfaceC0509b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0523p f9464b = new C0523p(0);
    public static final C0523p c = new C0523p(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0522o f9465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0522o f9466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0522o f9467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0522o f9468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0522o f9469h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9470a;

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.foundation.text.selection.o] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.foundation.text.selection.o] */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.foundation.text.selection.o] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.foundation.text.selection.o] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.foundation.text.selection.o] */
    static {
        final int i3 = 0;
        f9465d = new InterfaceC0524q() { // from class: androidx.compose.foundation.text.selection.o
            @Override // androidx.compose.foundation.text.selection.InterfaceC0524q
            public final C0521n a(u uVar) {
                C0520m c0520mK;
                C0520m c0520mK2;
                switch (i3) {
                    case 0:
                        return new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED);
                    case 1:
                        return AbstractC0508a.q(new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED), uVar);
                    case 2:
                        return AbstractC0508a.g(uVar, C0523p.c);
                    case 3:
                        return AbstractC0508a.g(uVar, C0523p.f9464b);
                    default:
                        C0521n c0521nH = uVar.h();
                        if (c0521nH == null) {
                            return AbstractC0508a.g(uVar, C0523p.c);
                        }
                        C0520m c0520m = c0521nH.f9462b;
                        C0520m c0520m2 = c0521nH.f9461a;
                        if (uVar.b()) {
                            c0520mK2 = AbstractC0508a.k(uVar, uVar.l(), c0520m2);
                            c0520mK = c0520m;
                            c0520m = c0520m2;
                            c0520m2 = c0520mK2;
                        } else {
                            c0520mK = AbstractC0508a.k(uVar, uVar.k(), c0520m);
                            c0520mK2 = c0520mK;
                        }
                        if (kotlin.jvm.internal.h.b(c0520mK2, c0520m)) {
                            return c0521nH;
                        }
                        return AbstractC0508a.q(new C0521n(c0520m2, c0520mK, uVar.f() == CrossStatus.CROSSED || (uVar.f() == CrossStatus.COLLAPSED && c0520m2.f9460b > c0520mK.f9460b)), uVar);
                }
            }
        };
        final int i10 = 1;
        f9466e = new InterfaceC0524q() { // from class: androidx.compose.foundation.text.selection.o
            @Override // androidx.compose.foundation.text.selection.InterfaceC0524q
            public final C0521n a(u uVar) {
                C0520m c0520mK;
                C0520m c0520mK2;
                switch (i10) {
                    case 0:
                        return new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED);
                    case 1:
                        return AbstractC0508a.q(new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED), uVar);
                    case 2:
                        return AbstractC0508a.g(uVar, C0523p.c);
                    case 3:
                        return AbstractC0508a.g(uVar, C0523p.f9464b);
                    default:
                        C0521n c0521nH = uVar.h();
                        if (c0521nH == null) {
                            return AbstractC0508a.g(uVar, C0523p.c);
                        }
                        C0520m c0520m = c0521nH.f9462b;
                        C0520m c0520m2 = c0521nH.f9461a;
                        if (uVar.b()) {
                            c0520mK2 = AbstractC0508a.k(uVar, uVar.l(), c0520m2);
                            c0520mK = c0520m;
                            c0520m = c0520m2;
                            c0520m2 = c0520mK2;
                        } else {
                            c0520mK = AbstractC0508a.k(uVar, uVar.k(), c0520m);
                            c0520mK2 = c0520mK;
                        }
                        if (kotlin.jvm.internal.h.b(c0520mK2, c0520m)) {
                            return c0521nH;
                        }
                        return AbstractC0508a.q(new C0521n(c0520m2, c0520mK, uVar.f() == CrossStatus.CROSSED || (uVar.f() == CrossStatus.COLLAPSED && c0520m2.f9460b > c0520mK.f9460b)), uVar);
                }
            }
        };
        final int i11 = 2;
        f9467f = new InterfaceC0524q() { // from class: androidx.compose.foundation.text.selection.o
            @Override // androidx.compose.foundation.text.selection.InterfaceC0524q
            public final C0521n a(u uVar) {
                C0520m c0520mK;
                C0520m c0520mK2;
                switch (i11) {
                    case 0:
                        return new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED);
                    case 1:
                        return AbstractC0508a.q(new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED), uVar);
                    case 2:
                        return AbstractC0508a.g(uVar, C0523p.c);
                    case 3:
                        return AbstractC0508a.g(uVar, C0523p.f9464b);
                    default:
                        C0521n c0521nH = uVar.h();
                        if (c0521nH == null) {
                            return AbstractC0508a.g(uVar, C0523p.c);
                        }
                        C0520m c0520m = c0521nH.f9462b;
                        C0520m c0520m2 = c0521nH.f9461a;
                        if (uVar.b()) {
                            c0520mK2 = AbstractC0508a.k(uVar, uVar.l(), c0520m2);
                            c0520mK = c0520m;
                            c0520m = c0520m2;
                            c0520m2 = c0520mK2;
                        } else {
                            c0520mK = AbstractC0508a.k(uVar, uVar.k(), c0520m);
                            c0520mK2 = c0520mK;
                        }
                        if (kotlin.jvm.internal.h.b(c0520mK2, c0520m)) {
                            return c0521nH;
                        }
                        return AbstractC0508a.q(new C0521n(c0520m2, c0520mK, uVar.f() == CrossStatus.CROSSED || (uVar.f() == CrossStatus.COLLAPSED && c0520m2.f9460b > c0520mK.f9460b)), uVar);
                }
            }
        };
        final int i12 = 3;
        f9468g = new InterfaceC0524q() { // from class: androidx.compose.foundation.text.selection.o
            @Override // androidx.compose.foundation.text.selection.InterfaceC0524q
            public final C0521n a(u uVar) {
                C0520m c0520mK;
                C0520m c0520mK2;
                switch (i12) {
                    case 0:
                        return new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED);
                    case 1:
                        return AbstractC0508a.q(new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED), uVar);
                    case 2:
                        return AbstractC0508a.g(uVar, C0523p.c);
                    case 3:
                        return AbstractC0508a.g(uVar, C0523p.f9464b);
                    default:
                        C0521n c0521nH = uVar.h();
                        if (c0521nH == null) {
                            return AbstractC0508a.g(uVar, C0523p.c);
                        }
                        C0520m c0520m = c0521nH.f9462b;
                        C0520m c0520m2 = c0521nH.f9461a;
                        if (uVar.b()) {
                            c0520mK2 = AbstractC0508a.k(uVar, uVar.l(), c0520m2);
                            c0520mK = c0520m;
                            c0520m = c0520m2;
                            c0520m2 = c0520mK2;
                        } else {
                            c0520mK = AbstractC0508a.k(uVar, uVar.k(), c0520m);
                            c0520mK2 = c0520mK;
                        }
                        if (kotlin.jvm.internal.h.b(c0520mK2, c0520m)) {
                            return c0521nH;
                        }
                        return AbstractC0508a.q(new C0521n(c0520m2, c0520mK, uVar.f() == CrossStatus.CROSSED || (uVar.f() == CrossStatus.COLLAPSED && c0520m2.f9460b > c0520mK.f9460b)), uVar);
                }
            }
        };
        final int i13 = 4;
        f9469h = new InterfaceC0524q() { // from class: androidx.compose.foundation.text.selection.o
            @Override // androidx.compose.foundation.text.selection.InterfaceC0524q
            public final C0521n a(u uVar) {
                C0520m c0520mK;
                C0520m c0520mK2;
                switch (i13) {
                    case 0:
                        return new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED);
                    case 1:
                        return AbstractC0508a.q(new C0521n(uVar.l().a(uVar.l().c), uVar.k().a(uVar.k().f9456d), uVar.f() == CrossStatus.CROSSED), uVar);
                    case 2:
                        return AbstractC0508a.g(uVar, C0523p.c);
                    case 3:
                        return AbstractC0508a.g(uVar, C0523p.f9464b);
                    default:
                        C0521n c0521nH = uVar.h();
                        if (c0521nH == null) {
                            return AbstractC0508a.g(uVar, C0523p.c);
                        }
                        C0520m c0520m = c0521nH.f9462b;
                        C0520m c0520m2 = c0521nH.f9461a;
                        if (uVar.b()) {
                            c0520mK2 = AbstractC0508a.k(uVar, uVar.l(), c0520m2);
                            c0520mK = c0520m;
                            c0520m = c0520m2;
                            c0520m2 = c0520mK2;
                        } else {
                            c0520mK = AbstractC0508a.k(uVar, uVar.k(), c0520m);
                            c0520mK2 = c0520mK;
                        }
                        if (kotlin.jvm.internal.h.b(c0520mK2, c0520m)) {
                            return c0521nH;
                        }
                        return AbstractC0508a.q(new C0521n(c0520m2, c0520mK, uVar.f() == CrossStatus.CROSSED || (uVar.f() == CrossStatus.COLLAPSED && c0520m2.f9460b > c0520mK.f9460b)), uVar);
                }
            }
        };
    }

    public /* synthetic */ C0523p(int i3) {
        this.f9470a = i3;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0509b
    public long a(C0519l c0519l, int i3) {
        switch (this.f9470a) {
            case 0:
                String str = c0519l.f9458f.f12468a.f12460a.f12237a;
                return androidx.compose.ui.text.x.b(AbstractC0498e.q(str, i3), AbstractC0498e.p(str, i3));
            default:
                return c0519l.f9458f.o(i3);
        }
    }
}
