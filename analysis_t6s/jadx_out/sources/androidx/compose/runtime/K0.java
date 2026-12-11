package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class K0 extends androidx.compose.runtime.snapshots.z implements androidx.compose.runtime.snapshots.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L0 f10644b;
    public J0 c;

    public K0(Object obj, L0 l3) {
        this.f10644b = l3;
        J0 j2 = new J0(obj);
        if (androidx.compose.runtime.snapshots.l.f10937b.get() != null) {
            J0 j3 = new J0(obj);
            j3.f10894a = 1;
            j2.f10895b = j3;
        }
        this.c = j2;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(androidx.compose.runtime.snapshots.A a2) {
        this.c = (J0) a2;
    }

    @Override // androidx.compose.runtime.snapshots.n
    public final L0 c() {
        return this.f10644b;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A f() {
        return this.c;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final androidx.compose.runtime.snapshots.A g(androidx.compose.runtime.snapshots.A a2, androidx.compose.runtime.snapshots.A a10, androidx.compose.runtime.snapshots.A a11) {
        if (this.f10644b.a(((J0) a10).c, ((J0) a11).c)) {
            return a10;
        }
        return null;
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        return ((J0) androidx.compose.runtime.snapshots.l.t(this.c, this)).c;
    }

    @Override // androidx.compose.runtime.InterfaceC0662b0
    public final void setValue(Object obj) {
        androidx.compose.runtime.snapshots.g gVarK;
        J0 j2 = (J0) androidx.compose.runtime.snapshots.l.i(this.c);
        if (this.f10644b.a(j2.c, obj)) {
            return;
        }
        J0 j3 = this.c;
        synchronized (androidx.compose.runtime.snapshots.l.c) {
            gVarK = androidx.compose.runtime.snapshots.l.k();
            ((J0) androidx.compose.runtime.snapshots.l.o(j3, this, gVarK, j2)).c = obj;
        }
        androidx.compose.runtime.snapshots.l.n(gVarK, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((J0) androidx.compose.runtime.snapshots.l.i(this.c)).c + ")@" + hashCode();
    }
}
