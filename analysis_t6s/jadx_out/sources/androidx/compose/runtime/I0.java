package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class I0 extends androidx.compose.runtime.snapshots.z implements androidx.compose.runtime.snapshots.n, InterfaceC0662b0, Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public H0 f10637b;

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(androidx.compose.runtime.snapshots.A a2) {
        this.f10637b = (H0) a2;
    }

    @Override // androidx.compose.runtime.snapshots.n
    public final L0 c() {
        return T.f10671f;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A f() {
        return this.f10637b;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A g(androidx.compose.runtime.snapshots.A a2, androidx.compose.runtime.snapshots.A a10, androidx.compose.runtime.snapshots.A a11) {
        if (((H0) a10).c == ((H0) a11).c) {
            return a10;
        }
        return null;
    }

    @Override // androidx.compose.runtime.Q0
    public Object getValue() {
        return Long.valueOf(((H0) androidx.compose.runtime.snapshots.l.t(this.f10637b, this)).c);
    }

    public final void k(long j) {
        androidx.compose.runtime.snapshots.g gVarK;
        H0 h10 = (H0) androidx.compose.runtime.snapshots.l.i(this.f10637b);
        if (h10.c != j) {
            H0 h11 = this.f10637b;
            synchronized (androidx.compose.runtime.snapshots.l.c) {
                gVarK = androidx.compose.runtime.snapshots.l.k();
                ((H0) androidx.compose.runtime.snapshots.l.o(h11, this, gVarK, h10)).c = j;
            }
            androidx.compose.runtime.snapshots.l.n(gVarK, this);
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0662b0
    public void setValue(Object obj) {
        k(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((H0) androidx.compose.runtime.snapshots.l.i(this.f10637b)).c + ")@" + hashCode();
    }
}
