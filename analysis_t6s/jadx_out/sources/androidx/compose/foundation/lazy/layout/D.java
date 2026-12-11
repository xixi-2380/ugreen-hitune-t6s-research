package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f8920a;

    public final C a(int i3, long j) {
        F f10 = this.f8920a;
        if (f10 == null) {
            return C0481d.f8939a;
        }
        E e10 = new E(i3, j);
        f10.f8927e.b(e10);
        if (!f10.f8930h) {
            f10.f8930h = true;
            f10.f8926d.post(f10);
        }
        return e10;
    }
}
