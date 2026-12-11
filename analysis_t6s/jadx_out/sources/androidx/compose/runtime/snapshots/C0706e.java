package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.runtime.snapshots.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0706e extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f10922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10923f;

    public C0706e(int i3, k kVar, Function1 function1) {
        super(i3, kVar);
        this.f10922e = function1;
        this.f10923f = 1;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void c() {
        if (this.c) {
            return;
        }
        l();
        this.c = true;
        synchronized (l.c) {
            int i3 = this.f10927d;
            if (i3 >= 0) {
                l.u(i3);
                this.f10927d = -1;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final Function1 f() {
        return this.f10922e;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final boolean g() {
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final Function1 i() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void k() {
        this.f10923f++;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void l() {
        int i3 = this.f10923f - 1;
        this.f10923f = i3;
        if (i3 == 0) {
            a();
        }
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void n(y yVar) {
        Function1 function1 = l.f10936a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final g t(Function1 function1) {
        l.d(this);
        return new C0705d(this.f10926b, this.f10925a, l.l(true, function1, this.f10922e), this);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public final void m() {
    }
}
