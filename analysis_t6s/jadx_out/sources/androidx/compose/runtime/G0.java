package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class G0 extends androidx.compose.runtime.snapshots.z implements Z, androidx.compose.runtime.snapshots.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F0 f10634b;

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(androidx.compose.runtime.snapshots.A a2) {
        this.f10634b = (F0) a2;
    }

    @Override // androidx.compose.runtime.snapshots.n
    public final L0 c() {
        return T.f10671f;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A f() {
        return this.f10634b;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A g(androidx.compose.runtime.snapshots.A a2, androidx.compose.runtime.snapshots.A a10, androidx.compose.runtime.snapshots.A a11) {
        if (((F0) a10).c == ((F0) a11).c) {
            return a10;
        }
        return null;
    }

    public final int k() {
        return ((F0) androidx.compose.runtime.snapshots.l.t(this.f10634b, this)).c;
    }

    public final void l(int i3) {
        androidx.compose.runtime.snapshots.g gVarK;
        F0 f10 = (F0) androidx.compose.runtime.snapshots.l.i(this.f10634b);
        if (f10.c != i3) {
            F0 f11 = this.f10634b;
            synchronized (androidx.compose.runtime.snapshots.l.c) {
                gVarK = androidx.compose.runtime.snapshots.l.k();
                ((F0) androidx.compose.runtime.snapshots.l.o(f11, this, gVarK, f10)).c = i3;
            }
            androidx.compose.runtime.snapshots.l.n(gVarK, this);
        }
    }

    public final String toString() {
        return "MutableIntState(value=" + ((F0) androidx.compose.runtime.snapshots.l.i(this.f10634b)).c + ")@" + hashCode();
    }
}
