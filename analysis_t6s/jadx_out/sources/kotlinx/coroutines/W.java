package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class W extends AbstractC2133w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f35066f = 0;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlin.collections.o f35068e;

    @Override // kotlinx.coroutines.AbstractC2133w
    public final AbstractC2133w f0(int i3) {
        kotlinx.coroutines.internal.a.b(1);
        return this;
    }

    public final void g0(boolean z10) {
        long j = this.c - (z10 ? 4294967296L : 1L);
        this.c = j;
        if (j <= 0 && this.f35067d) {
            shutdown();
        }
    }

    public final void h0(K k) {
        kotlin.collections.o oVar = this.f35068e;
        if (oVar == null) {
            oVar = new kotlin.collections.o();
            this.f35068e = oVar;
        }
        oVar.addLast(k);
    }

    public abstract Thread i0();

    public final void j0(boolean z10) {
        this.c = (z10 ? 4294967296L : 1L) + this.c;
        if (z10) {
            return;
        }
        this.f35067d = true;
    }

    public abstract long k0();

    public final boolean l0() {
        kotlin.collections.o oVar = this.f35068e;
        if (oVar == null) {
            return false;
        }
        K k = (K) (oVar.isEmpty() ? null : oVar.removeFirst());
        if (k == null) {
            return false;
        }
        k.run();
        return true;
    }

    public void m0(long j, T t3) {
        E.j.q0(j, t3);
    }

    public abstract void shutdown();
}
