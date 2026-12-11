package Y4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6235b;
    public int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6241i;
    public boolean j;
    public int k;

    public final void a() {
        int i3 = this.f6239g;
        if (i3 < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
        if (this.k < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f6240h == 0) {
            if (this.f6235b > 0 && i3 == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
