package p182o4;

import O3.a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends a implements e {
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f36275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f36276e;

    @Override // p182o4.e
    public final int e(long j) {
        e eVar = this.f36275d;
        eVar.getClass();
        return eVar.e(j - this.f36276e);
    }

    @Override // p182o4.e
    public final List h(long j) {
        e eVar = this.f36275d;
        eVar.getClass();
        return eVar.h(j - this.f36276e);
    }

    public abstract void k();

    @Override // p182o4.e
    public final long m(int i3) {
        e eVar = this.f36275d;
        eVar.getClass();
        return eVar.m(i3) + this.f36276e;
    }

    @Override // p182o4.e
    public final int p() {
        e eVar = this.f36275d;
        eVar.getClass();
        return eVar.p();
    }
}
