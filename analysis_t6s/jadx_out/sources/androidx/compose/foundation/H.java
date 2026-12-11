package androidx.compose.foundation;

import androidx.compose.ui.focus.AbstractC0716a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends androidx.compose.ui.o implements androidx.compose.ui.node.l0, androidx.compose.ui.focus.q {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8351n;

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        boolean z10 = this.f8351n;
        kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.k;
        kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[4];
        uVar.a(vVar, Boolean.valueOf(z10));
        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
        kVar.d(androidx.compose.ui.semantics.j.f12122t, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.foundation.FocusableSemanticsNode$applySemantics$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf(AbstractC0716a.C(this.this$0));
            }
        }));
    }
}
