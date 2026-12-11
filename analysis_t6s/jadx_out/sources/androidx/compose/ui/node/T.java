package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.o f11660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11661b;
    public androidx.compose.runtime.collection.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.runtime.collection.d f11662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ U f11664f;

    public T(U u3, androidx.compose.ui.o oVar, int i3, androidx.compose.runtime.collection.d dVar, androidx.compose.runtime.collection.d dVar2, boolean z10) {
        this.f11664f = u3;
        this.f11660a = oVar;
        this.f11661b = i3;
        this.c = dVar;
        this.f11662d = dVar2;
        this.f11663e = z10;
    }

    public final boolean a(int i3, int i10) {
        androidx.compose.runtime.collection.d dVar = this.c;
        int i11 = this.f11661b;
        return W.a((androidx.compose.ui.n) dVar.f10719a[i3 + i11], (androidx.compose.ui.n) this.f11662d.f10719a[i11 + i10]) != 0;
    }
}
