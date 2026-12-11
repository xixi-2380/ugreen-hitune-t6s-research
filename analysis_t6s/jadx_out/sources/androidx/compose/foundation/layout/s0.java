package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.runtime.snapshots.C0702a;
import androidx.core.view.AbstractC0883l;
import androidx.core.view.C0885m;
import androidx.core.view.L0;
import com.ugreen.iot.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {
    public static final WeakHashMap x = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0454e f8756a = C0466q.d(4, "captionBar");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0454e f8757b;
    public final C0454e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0454e f8758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0454e f8759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0454e f8760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0454e f8761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0454e f8762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0454e f8763i;
    public final p0 j;
    public final m0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m0 f8764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m0 f8765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p0 f8766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p0 f8767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p0 f8768p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p0 f8769q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p0 f8770r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p0 f8771s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p0 f8772t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f8773u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8774v;
    public final G w;

    public s0(View view) {
        C0454e c0454eD = C0466q.d(128, "displayCutout");
        this.f8757b = c0454eD;
        C0454e c0454eD2 = C0466q.d(8, "ime");
        this.c = c0454eD2;
        C0454e c0454eD3 = C0466q.d(32, "mandatorySystemGestures");
        this.f8758d = c0454eD3;
        this.f8759e = C0466q.d(2, "navigationBars");
        this.f8760f = C0466q.d(1, "statusBars");
        C0454e c0454eD4 = C0466q.d(519, "systemBars");
        this.f8761g = c0454eD4;
        C0454e c0454eD5 = C0466q.d(16, "systemGestures");
        this.f8762h = c0454eD5;
        C0454e c0454eD6 = C0466q.d(64, "tappableElement");
        this.f8763i = c0454eD6;
        p0 p0Var = new p0(new J(0, 0, 0, 0), "waterfall");
        this.j = p0Var;
        m0 m0Var = new m0(new m0(c0454eD4, c0454eD2), c0454eD);
        this.k = m0Var;
        m0 m0Var2 = new m0(new m0(new m0(c0454eD6, c0454eD3), c0454eD5), p0Var);
        this.f8764l = m0Var2;
        this.f8765m = new m0(m0Var, m0Var2);
        this.f8766n = C0466q.e(4, "captionBarIgnoringVisibility");
        this.f8767o = C0466q.e(2, "navigationBarsIgnoringVisibility");
        this.f8768p = C0466q.e(1, "statusBarsIgnoringVisibility");
        this.f8769q = C0466q.e(519, "systemBarsIgnoringVisibility");
        this.f8770r = C0466q.e(64, "tappableElementIgnoringVisibility");
        this.f8771s = C0466q.e(8, "imeAnimationTarget");
        this.f8772t = C0466q.e(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f8773u = bool != null ? bool.booleanValue() : true;
        this.w = new G(this);
    }

    public static void a(s0 s0Var, L0 l3) {
        boolean z10 = false;
        s0Var.f8756a.f(l3, 0);
        s0Var.c.f(l3, 0);
        s0Var.f8757b.f(l3, 0);
        s0Var.f8759e.f(l3, 0);
        s0Var.f8760f.f(l3, 0);
        s0Var.f8761g.f(l3, 0);
        s0Var.f8762h.f(l3, 0);
        s0Var.f8763i.f(l3, 0);
        s0Var.f8758d.f(l3, 0);
        s0Var.f8766n.f(AbstractC0451b.t(l3.f12715a.h(4)));
        s0Var.f8767o.f(AbstractC0451b.t(l3.f12715a.h(2)));
        s0Var.f8768p.f(AbstractC0451b.t(l3.f12715a.h(1)));
        s0Var.f8769q.f(AbstractC0451b.t(l3.f12715a.h(519)));
        s0Var.f8770r.f(AbstractC0451b.t(l3.f12715a.h(64)));
        C0885m c0885mF = l3.f12715a.f();
        if (c0885mF != null) {
            s0Var.j.f(AbstractC0451b.t(Build.VERSION.SDK_INT >= 30 ? p093h0.c.c(AbstractC0883l.a(c0885mF.f12766a)) : p093h0.c.f30714e));
        }
        synchronized (androidx.compose.runtime.snapshots.l.c) {
            androidx.collection.w wVar = ((C0702a) androidx.compose.runtime.snapshots.l.j.get()).f10914h;
            if (wVar != null && wVar.c()) {
                z10 = true;
            }
        }
        if (z10) {
            androidx.compose.runtime.snapshots.l.a();
        }
    }
}
