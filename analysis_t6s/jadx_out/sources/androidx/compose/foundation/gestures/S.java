package androidx.compose.foundation.gestures;

import androidx.compose.ui.node.AbstractC0779k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S extends AbstractC0779k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b0 f8456p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.compose.ui.input.nestedscroll.b f8457q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final P f8458r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p051dc.a f8459s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p051dc.o f8460t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final H f8461u;

    public S(b0 b0Var, Orientation orientation, boolean z10, androidx.compose.ui.input.nestedscroll.b bVar, androidx.compose.foundation.interaction.m mVar) {
        this.f8456p = b0Var;
        this.f8457q = bVar;
        M0(new M(b0Var));
        P p3 = new P();
        p3.f8454a = b0Var;
        p3.f8455b = W.c;
        this.f8458r = p3;
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.gestures.ScrollableGesturesNode$startDragImmediately$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0027  */
            @Override // p051dc.a
            public final Boolean invoke() {
                boolean z11;
                b0 b0Var2 = this.this$0.f8456p;
                if (!b0Var2.f8502a.b() && !((Boolean) b0Var2.f8507g.getValue()).booleanValue()) {
                    androidx.compose.foundation.d0 d0Var = b0Var2.c;
                    z11 = d0Var != null ? d0Var.a() : false;
                }
                return Boolean.valueOf(z11);
            }
        };
        this.f8459s = aVar;
        ScrollableGesturesNode$onDragStopped$1 scrollableGesturesNode$onDragStopped$1 = new ScrollableGesturesNode$onDragStopped$1(this, null);
        this.f8460t = scrollableGesturesNode$onDragStopped$1;
        H h10 = new H(p3, W.f8469a, orientation, z10, mVar, aVar, W.f8470b, scrollableGesturesNode$onDragStopped$1, false);
        M0(h10);
        this.f8461u = h10;
    }
}
