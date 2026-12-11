package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N0 implements androidx.compose.ui.text.input.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p003a4.D f9947a;

    public N0(p003a4.D d10) {
        this.f9947a = d10;
    }

    @Override // androidx.compose.ui.text.input.q
    public final int e(int i3) {
        p003a4.D d10 = this.f9947a;
        if (i3 <= d10.f7130a - 1) {
            return i3;
        }
        if (i3 <= d10.f7131b - 1) {
            return i3 - 1;
        }
        int i10 = d10.c;
        return i3 <= i10 + 1 ? i3 - 2 : i10;
    }

    @Override // androidx.compose.ui.text.input.q
    public final int g(int i3) {
        p003a4.D d10 = this.f9947a;
        if (i3 < d10.f7130a) {
            return i3;
        }
        if (i3 < d10.f7131b) {
            return i3 + 1;
        }
        int i10 = d10.c;
        return i3 <= i10 ? i3 + 2 : i10 + 2;
    }
}
