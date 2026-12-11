package androidx.compose.foundation;

/* JADX INFO: renamed from: androidx.compose.foundation.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0493t extends androidx.compose.ui.o implements androidx.compose.ui.node.l0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9166n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f9167o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.compose.ui.semantics.h f9168p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p051dc.a f9169q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f9170r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p051dc.a f9171s;

    public C0493t(boolean z10, String str, androidx.compose.ui.semantics.h hVar, p051dc.a aVar, String str2, p051dc.a aVar2) {
        this.f9166n = z10;
        this.f9167o = str;
        this.f9168p = hVar;
        this.f9169q = aVar;
        this.f9170r = str2;
        this.f9171s = aVar2;
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        androidx.compose.ui.semantics.h hVar = this.f9168p;
        if (hVar != null) {
            androidx.compose.ui.semantics.t.p(vVar, hVar.f12103a);
        }
        String str = this.f9167o;
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.ClickableSemanticsNode$applySemantics$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                this.this$0.f9169q.invoke();
                return Boolean.TRUE;
            }
        };
        kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
        ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.j.f12107b, new androidx.compose.ui.semantics.a(str, aVar));
        if (this.f9171s != null) {
            androidx.compose.ui.semantics.t.i(vVar, this.f9170r, new p051dc.a() { // from class: androidx.compose.foundation.ClickableSemanticsNode$applySemantics$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Boolean invoke() {
                    p051dc.a aVar2 = this.this$0.f9171s;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                    return Boolean.TRUE;
                }
            });
        }
        if (this.f9166n) {
            return;
        }
        androidx.compose.ui.semantics.t.e(vVar);
    }

    @Override // androidx.compose.ui.node.l0
    public final boolean y0() {
        return true;
    }
}
