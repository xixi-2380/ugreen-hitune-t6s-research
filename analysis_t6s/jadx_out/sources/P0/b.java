package P0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3962b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3968i;
    public final /* synthetic */ c j;

    public b(c cVar, int i3, int i10) {
        this.j = cVar;
        this.f3961a = i3;
        this.f3962b = i10;
        a();
    }

    public final void a() {
        c cVar = this.j;
        int[] iArr = cVar.f3970a;
        int[] iArr2 = cVar.f3971b;
        int i3 = Integer.MAX_VALUE;
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MAX_VALUE;
        int i15 = Integer.MIN_VALUE;
        for (int i16 = this.f3961a; i16 <= this.f3962b; i16++) {
            int i17 = iArr[i16];
            i12 += iArr2[i17];
            int i18 = (i17 >> 10) & 31;
            int i19 = (i17 >> 5) & 31;
            int i20 = i17 & 31;
            if (i18 > i15) {
                i15 = i18;
            }
            if (i18 < i3) {
                i3 = i18;
            }
            if (i19 > i10) {
                i10 = i19;
            }
            if (i19 < i13) {
                i13 = i19;
            }
            if (i20 > i11) {
                i11 = i20;
            }
            if (i20 < i14) {
                i14 = i20;
            }
        }
        this.f3963d = i3;
        this.f3964e = i15;
        this.f3965f = i13;
        this.f3966g = i10;
        this.f3967h = i14;
        this.f3968i = i11;
        this.c = i12;
    }

    public final int b() {
        return ((this.f3968i - this.f3967h) + 1) * ((this.f3966g - this.f3965f) + 1) * ((this.f3964e - this.f3963d) + 1);
    }
}
