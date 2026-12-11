package A5;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f117e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f118a = new int[929];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f119b = new int[929];
    public final A3.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A3.a f120d;

    public a() {
        int i3 = 1;
        for (int i10 = 0; i10 < 929; i10++) {
            this.f118a[i10] = i3;
            i3 = (i3 * 3) % 929;
        }
        for (int i11 = 0; i11 < 928; i11++) {
            this.f119b[this.f118a[i11]] = i11;
        }
        this.c = new A3.a(this, new int[]{0});
        this.f120d = new A3.a(this, new int[]{1});
    }

    public final int a(int i3, int i10) {
        return (i3 + i10) % 929;
    }

    public final int b(int i3) {
        if (i3 == 0) {
            throw new ArithmeticException();
        }
        return this.f118a[928 - this.f119b[i3]];
    }

    public final int c(int i3, int i10) {
        if (i3 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = this.f119b;
        return this.f118a[(iArr[i3] + iArr[i10]) % 928];
    }
}
