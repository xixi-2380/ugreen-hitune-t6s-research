package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class E0 extends androidx.compose.runtime.snapshots.z implements Y, androidx.compose.runtime.snapshots.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D0 f10633b;

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(androidx.compose.runtime.snapshots.A a2) {
        this.f10633b = (D0) a2;
    }

    @Override // androidx.compose.runtime.snapshots.n
    public final L0 c() {
        return T.f10671f;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A f() {
        return this.f10633b;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A g(androidx.compose.runtime.snapshots.A a2, androidx.compose.runtime.snapshots.A a10, androidx.compose.runtime.snapshots.A a11) {
        if (((D0) a10).c == ((D0) a11).c) {
            return a10;
        }
        return null;
    }

    public final float k() {
        return ((D0) androidx.compose.runtime.snapshots.l.t(this.f10633b, this)).c;
    }

    public final void l(float f10) {
        androidx.compose.runtime.snapshots.g gVarK;
        D0 d10 = (D0) androidx.compose.runtime.snapshots.l.i(this.f10633b);
        if (d10.c == f10) {
            return;
        }
        D0 d11 = this.f10633b;
        synchronized (androidx.compose.runtime.snapshots.l.c) {
            gVarK = androidx.compose.runtime.snapshots.l.k();
            ((D0) androidx.compose.runtime.snapshots.l.o(d11, this, gVarK, d10)).c = f10;
        }
        androidx.compose.runtime.snapshots.l.n(gVarK, this);
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((D0) androidx.compose.runtime.snapshots.l.i(this.f10633b)).c + ")@" + hashCode();
    }
}
