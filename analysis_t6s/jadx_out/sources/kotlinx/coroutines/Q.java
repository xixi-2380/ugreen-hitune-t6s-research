package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Q extends T {
    public final C2122k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f35060d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(V v3, long j, C2122k c2122k) {
        super(j);
        this.f35060d = v3;
        this.c = c2122k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.f35060d);
    }

    @Override // kotlinx.coroutines.T
    public final String toString() {
        return super.toString() + this.c;
    }
}
