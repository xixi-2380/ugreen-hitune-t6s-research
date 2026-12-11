package C4;

/* JADX INFO: renamed from: C4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0168c implements coil.util.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f591a;

    public /* synthetic */ C0168c(boolean z10) {
        this.f591a = z10;
    }

    @Override // coil.util.m
    public boolean a(coil.p039size.f fVar) {
        return this.f591a;
    }

    @Override // coil.util.m
    public boolean b() {
        return this.f591a;
    }

    public synchronized boolean c() {
        if (this.f591a) {
            return false;
        }
        this.f591a = true;
        notifyAll();
        return true;
    }
}
