package androidx.compose.ui.text.android;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f12178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12179b = -1;
    public float c;

    public e(t tVar) {
        this.f12178a = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public final float a(boolean z10, boolean z11, int i3, boolean z12) {
        boolean z13;
        int i10 = 1;
        t tVar = this.f12178a;
        if (z10) {
            int iB = o.b(tVar.c, i3, z10);
            int lineStart = tVar.c.getLineStart(iB);
            int iE = tVar.e(iB);
            if (i3 == lineStart || i3 == iE) {
                z13 = true;
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
        }
        int i11 = i3 * 4;
        if (!z12) {
            i10 = z13 ? 2 : 3;
        } else if (z13) {
            i10 = 0;
        }
        int i12 = i11 + i10;
        if (this.f12179b == i12) {
            return this.c;
        }
        float fG = z12 ? tVar.g(i3, z10) : tVar.h(i3, z10);
        if (z11) {
            this.f12179b = i12;
            this.c = fG;
        }
        return fG;
    }
}
