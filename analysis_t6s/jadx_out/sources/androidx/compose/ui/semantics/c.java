package androidx.compose.ui.semantics;

import androidx.compose.ui.node.l0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.compose.ui.o implements l0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12094n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f12095o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Function1 f12096p;

    public c(boolean z10, boolean z11, Function1 function1) {
        this.f12094n = z10;
        this.f12095o = z11;
        this.f12096p = function1;
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(v vVar) {
        this.f12096p.invoke(vVar);
    }

    @Override // androidx.compose.ui.node.l0
    public final boolean y() {
        return this.f12095o;
    }

    @Override // androidx.compose.ui.node.l0
    public final boolean y0() {
        return this.f12094n;
    }
}
