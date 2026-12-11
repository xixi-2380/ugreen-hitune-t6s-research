package androidx.compose.foundation.text.selection;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9397b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0521n f9398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0519l f9399e;

    public J(boolean z10, int i3, int i10, C0521n c0521n, C0519l c0519l) {
        this.f9396a = z10;
        this.f9397b = i3;
        this.c = i10;
        this.f9398d = c0521n;
        this.f9399e = c0519l;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final int a() {
        return 1;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final boolean b() {
        return this.f9396a;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l c() {
        return this.f9399e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l d() {
        return this.f9399e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final int e() {
        return this.c;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final CrossStatus f() {
        return this.f9399e.b();
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0521n h() {
        return this.f9398d;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final Map i(C0521n c0521n) {
        boolean z10 = c0521n.c;
        C0520m c0520m = c0521n.f9462b;
        C0520m c0520m2 = c0521n.f9461a;
        if ((z10 && c0520m2.f9460b >= c0520m.f9460b) || (!z10 && c0520m2.f9460b <= c0520m.f9460b)) {
            return kotlin.collections.E.N(new Pair(Long.valueOf(this.f9399e.f9454a), c0521n));
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + c0521n).toString());
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final boolean j(u uVar) {
        if (this.f9398d == null || uVar == null || !(uVar instanceof J)) {
            return true;
        }
        J j = (J) uVar;
        if (this.f9396a != j.f9396a) {
            return true;
        }
        C0519l c0519l = j.f9399e;
        C0519l c0519l2 = this.f9399e;
        return (c0519l2.f9454a == c0519l.f9454a && c0519l2.c == c0519l.c && c0519l2.f9456d == c0519l.f9456d) ? false : true;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l k() {
        return this.f9399e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l l() {
        return this.f9399e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final int m() {
        return this.f9397b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SingleSelectionLayout(isStartHandle=");
        sb2.append(this.f9396a);
        sb2.append(", crossed=");
        C0519l c0519l = this.f9399e;
        sb2.append(c0519l.b());
        sb2.append(", info=\n\t");
        sb2.append(c0519l);
        sb2.append(')');
        return sb2.toString();
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final void g(Function1 function1) {
    }
}
