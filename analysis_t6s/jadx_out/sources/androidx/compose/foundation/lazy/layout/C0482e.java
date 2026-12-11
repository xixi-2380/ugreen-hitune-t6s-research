package androidx.compose.foundation.lazy.layout;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0482e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8941b;
    public final q c;

    public C0482e(int i3, int i10, q qVar) {
        this.f8940a = i3;
        this.f8941b = i10;
        this.c = qVar;
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "startIndex should be >= 0, but was ").toString());
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException(p167n.B.b(i10, "size should be >0, but was ").toString());
        }
    }
}
