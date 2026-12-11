package p130jd;

import B5.b;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33683d;

    public n0(int i3, int i10, boolean z10, b bVar) {
        super(i3, i10, bVar);
        this.f33683d = z10;
    }

    @Override // p130jd.L, p130jd.q0
    public final AbstractC1924t d() {
        boolean z10 = this.f33683d;
        b bVar = this.c;
        int i3 = this.f33633a;
        int i10 = this.f33634b;
        if (z10) {
            return K.s(i3, i10, bVar.x());
        }
        K k = new K(4, i3, i10, new Y(((p0) ((u0) bVar.f320b)).c()), 2);
        return i3 != 64 ? k : new i0(k);
    }
}
